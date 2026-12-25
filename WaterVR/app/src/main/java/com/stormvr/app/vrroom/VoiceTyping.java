package com.stormvr.app.vrroom;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import java.util.Locale;

/** Escuta uma frase por vez, só depois do toque na tecla de voz. Usar apenas na thread principal. */
final class VoiceTyping {
    interface Host {
        void voiceState(boolean listening);

        void voiceText(String text);

        void voiceError(String message);
    }

    /** O serviço pode morrer sem avisar; o microfone não pode ficar aberto. */
    private static final long LIMIT_MS = 30000L;

    private final Context ctx;
    private final Host host;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable limit = () -> fail(1);
    private SpeechRecognizer rec;

    VoiceTyping(Context ctx, Host host) {
        this.ctx = ctx;
        this.host = host;
    }

    static boolean allowed(Context ctx) {
        return ctx.checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;
    }

    static boolean available(Context ctx) {
        return SpeechRecognizer.isRecognitionAvailable(ctx);
    }

    boolean listening() {
        return this.rec != null;
    }

    /** Primeiro toque começa; o segundo encerra a fala e usa o que já foi dito. */
    void toggle() {
        if (this.rec != null) {
            this.rec.stopListening();
            return;
        }
        if (!allowed(this.ctx)) {
            this.host.voiceError(VoiceText.error(SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS));
            return;
        }
        if (!available(this.ctx)) {
            this.host.voiceError("Este celular não tem um serviço de voz ativo.");
            return;
        }
        try {
            SpeechRecognizer r = SpeechRecognizer.createSpeechRecognizer(this.ctx);
            this.rec = r;
            r.setRecognitionListener(new Ear(r));
            r.startListening(new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault().toLanguageTag())
                    .putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1));
            this.main.postDelayed(this.limit, LIMIT_MS);
            this.host.voiceState(true);
        } catch (RuntimeException e) {
            Log.w("VRRoom", "voz: " + e);
            fail(5);
        }
    }

    void cancel() {
        SpeechRecognizer r = this.rec;
        if (r == null) {
            return;
        }
        this.rec = null;
        this.main.removeCallbacks(this.limit);
        try {
            r.cancel();
            r.destroy();
        } catch (RuntimeException e) {
            Log.w("VRRoom", "voz: " + e);
        }
        this.host.voiceState(false);
    }

    private void fail(int code) {
        Log.i("VRRoom", "voz: erro " + code);
        cancel();
        this.host.voiceError(VoiceText.error(code));
    }

    private final class Ear implements RecognitionListener {
        private final SpeechRecognizer mine;

        Ear(SpeechRecognizer mine) {
            this.mine = mine;
        }

        @Override
        public void onResults(Bundle b) {
            if (this.mine != rec) {
                return;
            }
            String t = VoiceText.pick(b == null ? null : b.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION));
            if (t.isEmpty()) {
                fail(SpeechRecognizer.ERROR_NO_MATCH);
                return;
            }
            cancel();
            host.voiceText(t);
        }

        @Override
        public void onError(int code) {
            if (this.mine == rec) {
                fail(code);
            }
        }

        @Override
        public void onReadyForSpeech(Bundle b) {
        }

        @Override
        public void onBeginningOfSpeech() {
        }

        @Override
        public void onRmsChanged(float v) {
        }

        @Override
        public void onBufferReceived(byte[] b) {
        }

        @Override
        public void onEndOfSpeech() {
        }

        @Override
        public void onPartialResults(Bundle b) {
        }

        @Override
        public void onEvent(int type, Bundle b) {
        }
    }
}
