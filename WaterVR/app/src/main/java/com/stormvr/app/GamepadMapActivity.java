package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: GamepadMapActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0012H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bRB\u0010\t\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\nj\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/stormvr/app/GamepadMapActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "capturing", "Lcom/stormvr/app/GamepadMap$Fn;", "navId", "", "getNavId", "()I", "rows", "Ljava/util/HashMap;", "Lkotlin/Pair;", "Landroid/widget/TextView;", "Landroid/widget/Button;", "Lkotlin/collections/HashMap;", "tvHint", "tvPads", "dispatchGenericMotionEvent", "", "ev", "Landroid/view/MotionEvent;", "dispatchKeyEvent", "e", "Landroid/view/KeyEvent;", "done", "", "f", "s", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onWindowFocusChanged", "hasFocus", "refresh", "startCapture", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GamepadMapActivity extends StormActivity {
    private GamepadMap.Fn capturing;
    private final HashMap<GamepadMap.Fn, Pair<TextView, Button>> rows = new HashMap<>();
    private TextView tvHint;
    private TextView tvPads;

    @Override // com.stormvr.app.StormActivity
    protected int getNavId() {
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, android.widget.Button] */
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Button button;
        super.onCreate(savedInstanceState);
        Immersive.INSTANCE.apply(this);
        GamepadMap.INSTANCE.init(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(Ui.INSTANCE.dp(this, 18), Ui.INSTANCE.dp(this, 36), Ui.INSTANCE.dp(this, 18), Ui.INSTANCE.dp(this, 28));
        root.setBackgroundColor(Ui.INSTANCE.getBG());
        root.addView(Ui.INSTANCE.title(this, "Mapear gamepad", "Funciona com gamepad USB, Bluetooth ou qualquer outro que o Android reconheça. Vale no Moonlight, na Sala VR e no Modo controle."));
        this.tvPads = Ui.INSTANCE.label(this, "", 14.0f, -1);
        TextView textView = this.tvPads;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPads");
            textView = null;
        }
        root.addView(textView);
        this.tvHint = Ui.INSTANCE.label(this, "Toque em \"Mapear\" e depois aperte o botão (ou mova o eixo) no gamepad.", 13.0f, Ui.INSTANCE.getMUTED());
        TextView textView2 = this.tvHint;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHint");
            textView2 = null;
        }
        root.addView(textView2);
        for (final GamepadMap.Fn f : GamepadMap.Fn.values()) {
            LinearLayout card = Ui.INSTANCE.card(this);
            TextView $this$onCreate_u24lambda_u241 = new TextView(this);
            $this$onCreate_u24lambda_u241.setText(f.getLabel());
            $this$onCreate_u24lambda_u241.setTextSize(16.0f);
            $this$onCreate_u24lambda_u241.setTextColor(-1);
            card.addView($this$onCreate_u24lambda_u241);
            TextView cur = new TextView(this);
            cur.setTextSize(13.0f);
            cur.setTextColor(Ui.INSTANCE.getMUTED());
            card.addView(cur);
            Button b = Ui.button$default(Ui.INSTANCE, this, "Mapear", false, new Function0<Unit>() { // from class: com.stormvr.app.GamepadMapActivity$onCreate$b$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    GamepadMapActivity.this.startCapture(f);
                }
            }, 4, null);
            card.addView(b);
            root.addView(card);
            this.rows.put(f, TuplesKt.to(cur, b));
        }
        LinearLayout invCard = Ui.INSTANCE.section(this, "↕", "Inverter analógicos", "Vale em tudo: Moonlight, Sala VR e Modo controle.");
        GamepadMap.Fn[] fnArr = {GamepadMap.Fn.LSX, GamepadMap.Fn.LSY, GamepadMap.Fn.RSX, GamepadMap.Fn.RSY};
        for (int i = 0; i < 4; i++) {
            final GamepadMap.Fn f2 = fnArr[i];
            final Ref.ObjectRef b2 = new Ref.ObjectRef();
            b2.element = Ui.button$default(Ui.INSTANCE, this, onCreate$txt(f2), false, new Function0<Unit>() { // from class: com.stormvr.app.GamepadMapActivity.onCreate.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Button button2;
                    GamepadMap.INSTANCE.setInverted(f2, !GamepadMap.INSTANCE.isInverted(f2));
                    if (b2.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b");
                        button2 = null;
                    } else {
                        button2 = (Button) b2.element;
                    }
                    button2.setText(GamepadMapActivity.onCreate$txt(f2));
                }
            }, 4, null);
            if (b2.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b");
                button = null;
            } else {
                button = (Button) b2.element;
            }
            invCard.addView(button);
        }
        root.addView(invCard);
        root.addView(tuneCard());
        root.addView(motionCard());
        root.addView(buttonCard());
        root.addView(Ui.button$default(Ui.INSTANCE, this, "Restaurar padrão", false, new Function0<Unit>() { // from class: com.stormvr.app.GamepadMapActivity.onCreate.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GamepadMap.INSTANCE.reset();
                GamepadMapActivity.this.capturing = null;
                GamepadMapActivity.this.zoneBox.setValue(StickTune.label(GamepadMap.INSTANCE.getDeadZone()));
                GamepadMapActivity.this.rumbleBox.setValue(PadRumble.NAMES[GamepadMap.INSTANCE.getRumble()]);
                GamepadMapActivity.this.syncMotion();
                GamepadMapActivity.this.syncSpeed();
                GamepadMapActivity.this.syncButtons();
                GamepadMapActivity.this.refresh();
            }
        }, 4, null));
        root.addView(Ui.INSTANCE.button(this, "Voltar", true, new Function0<Unit>() { // from class: com.stormvr.app.GamepadMapActivity.onCreate.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GamepadMapActivity.this.finish();
            }
        }));
        ScrollView $this$onCreate_u24lambda_u243 = new ScrollView(this);
        $this$onCreate_u24lambda_u243.addView(root, new ViewGroup.LayoutParams(-1, -2));
        $this$onCreate_u24lambda_u243.setBackgroundColor(Ui.INSTANCE.getBG());
        setContentView($this$onCreate_u24lambda_u243);
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$txt(GamepadMap.Fn f) {
        return f.getLabel() + ": " + (GamepadMap.INSTANCE.isInverted(f) ? "INVERTIDO" : "normal");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            Immersive.INSTANCE.apply(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refresh() {
        List<String> listConnectedPads = GamepadMap.INSTANCE.connectedPads();
        TextView textView = this.tvPads;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPads");
            textView = null;
        }
        textView.setText(listConnectedPads.isEmpty() ? "Nenhum gamepad detectado. Conecte por USB ou pareie por Bluetooth." : "Gamepad: " + KtDefaults.joinToString(listConnectedPads, ", ", null, null, 0, null, null, 62, null));
        for (Map.Entry<GamepadMap.Fn, Pair<TextView, Button>> entry : this.rows.entrySet()) {
            GamepadMap.Fn f = entry.getKey();
            Pair<TextView, Button> value = entry.getValue();
            value.getFirst().setText("Atual: " + GamepadMap.INSTANCE.describe(GamepadMap.INSTANCE.sourceOf(f)));
            value.getSecond().setText(this.capturing == f ? "Aguardando o gamepad…" : "Mapear");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCapture(GamepadMap.Fn f) {
        this.capturing = f;
        refresh();
        TextView textView = this.tvHint;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHint");
            textView = null;
        }
        textView.setText("Aperte agora: " + f.getLabel());
    }

    private Ui.ChoiceBox zoneBox;
    private Ui.ChoiceBox rumbleBox;
    private TextView driftText;

    private final PadMotion motion = new PadMotion();
    private final android.os.Handler clock = new android.os.Handler(android.os.Looper.getMainLooper());
    private Ui.ChoiceBox motionBox;
    private Ui.ChoiceBox invertBox;
    private TextView motionText;
    private boolean motionZeroed;
    private static final String[] INVERT = {"Não", "Esquerda e direita", "Cima e baixo", "Os dois"};

    private static final String[] POINTER = {"Desligado", "Analógicos", "Movimento (experimental)"};

    private int invertIndex() {
        return (GamepadMap.INSTANCE.motionInvYaw() ? 1 : 0) + (GamepadMap.INSTANCE.motionInvPitch() ? 2 : 0);
    }

    private TextView speedText;
    private SeekBar speedBar;
    private Ui.ChoiceBox speedBox;

    private void syncSpeed() {
        int pct = GamepadMap.INSTANCE.getAimSpeed();
        this.speedText.setText("Sensibilidade dos analógicos: " + pct + "%" + (pct == AimSpeed.DEFAULT ? " (padrão)" : ""));
        this.speedBar.setProgress((pct - AimSpeed.MIN) / AimSpeed.STEP);
        this.speedBox.setValue(GamepadMap.INSTANCE.isAimFixed() ? "Fixa" : "Progressiva");
    }

    private void addSpeed(LinearLayout box) {
        this.speedText = Ui.INSTANCE.label(this, "", 15.0f, -1);
        box.addView(this.speedText);
        this.speedBar = new SeekBar(this);
        this.speedBar.setMax((AimSpeed.MAX - AimSpeed.MIN) / AimSpeed.STEP);
        this.speedBar.setProgressTintList(android.content.res.ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        this.speedBar.setThumbTintList(android.content.res.ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        this.speedBar.setContentDescription("Sensibilidade dos analógicos");
        this.speedBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                if (fromUser) {
                    GamepadMap.INSTANCE.setAimSpeed(AimSpeed.MIN + p * AimSpeed.STEP);
                    syncSpeed();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar s) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar s) {
            }
        });
        int pad = Ui.INSTANCE.dp(this, 14);
        this.speedBar.setPadding(pad, pad, pad, pad);
        box.addView(this.speedBar, new LinearLayout.LayoutParams(-1, -2));
        this.speedBox = new Ui.ChoiceBox(this, "Velocidade do laser", "", () -> {
            ArrayList<Ui.Opt> opts = new ArrayList<>();
            opts.add(new Ui.Opt("Progressiva", "padrão: quanto mais você empurra, mais rápido anda", true));
            opts.add(new Ui.Opt("Fixa", "anda sempre na mesma velocidade, empurrando pouco ou muito", true));
            Ui.INSTANCE.pickCard(this, "Velocidade do laser", "A sensibilidade em % vale para as duas.", opts, GamepadMap.INSTANCE.isAimFixed() ? 1 : 0, i -> {
                GamepadMap.INSTANCE.setAimFixed(i == 1);
                syncSpeed();
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(this.speedBox);
        syncSpeed();
    }

    private void syncMotion() {
        this.motionBox.setValue(POINTER[GamepadMap.INSTANCE.getPointer()]);
        this.invertBox.setValue(INVERT[invertIndex()]);
        this.motion.aim.setInvert(GamepadMap.INSTANCE.motionInvYaw(), GamepadMap.INSTANCE.motionInvPitch());
        this.motionZeroed = false;
    }

    private LinearLayout motionCard() {
        LinearLayout box = Ui.INSTANCE.section(this, "🎯", "Apontar com o controle", "Move os lasers da Sala VR. L2 clica com o esquerdo e R2 com o direito.");
        this.motionBox = new Ui.ChoiceBox(this, "Como apontar", "", () -> {
            ArrayList<Ui.Opt> opts = new ArrayList<>();
            opts.add(new Ui.Opt(POINTER[0], "padrão: o controle entra como gamepad de jogo", true));
            opts.add(new Ui.Opt(POINTER[1], "o esquerdo move o laser esquerdo e o direito, o direito", true));
            opts.add(new Ui.Opt(POINTER[2], "mover o controle aponta o laser direito; o analógico esquerdo move o esquerdo. Precisa de sensores, como os do DualSense, e do Android 12", true));
            Ui.INSTANCE.pickCard(this, "Como apontar", "OPTIONS (Start) traz a mira para onde você olha. Start + Select alterna entre apontar e gamepad de jogo.", opts, GamepadMap.INSTANCE.getPointer(), i -> {
                GamepadMap.INSTANCE.setPointer(i);
                syncMotion();
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(this.motionBox);
        addSpeed(box);
        this.invertBox = new Ui.ChoiceBox(this, "Inverter a mira por movimento", "", () -> {
            ArrayList<Ui.Opt> opts = new ArrayList<>();
            for (String s : INVERT) {
                opts.add(new Ui.Opt(s, "", true));
            }
            Ui.INSTANCE.pickCard(this, "Inverter a mira", "Use se a mira andar para o lado contrário do controle.", opts, invertIndex(), i -> {
                GamepadMap.INSTANCE.setMotionInvert((i & 1) != 0, (i & 2) != 0);
                syncMotion();
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(this.invertBox);
        this.motionText = Ui.INSTANCE.label(this, "", 13.0f, Ui.INSTANCE.getMUTED());
        box.addView(this.motionText);
        syncMotion();
        return box;
    }

    /** Leitura ao vivo, para conferir os lados antes de entrar na sala. */
    private final Runnable motionTick = new Runnable() {
        @Override
        public void run() {
            GamepadMapActivity.this.showMotion();
            GamepadMapActivity.this.clock.postDelayed(this, 100L);
        }
    };

    private void showMotion() {
        if (!GamepadMap.INSTANCE.motionOn()) {
            this.motion.stop();
            this.motionText.setText("No modo Movimento, a leitura dos sensores aparece aqui.");
            return;
        }
        if (!this.motion.ensure()) {
            this.motionZeroed = false;
            this.motionText.setText("Nenhum controle com sensores de movimento encontrado.");
            return;
        }
        if (!this.motion.active()) {
            this.motionText.setText("Esperando os sensores do controle…");
            return;
        }
        if (!this.motionZeroed) {
            this.motionZeroed = true;
            this.motion.aim.recenter(0.0f, 0.0f);
        }
        float[] a = this.motion.aim.aim(0.0f, 0.1f);
        int h = Math.round(Math.abs(a[0]));
        int v = Math.round(Math.abs(a[1]));
        this.motionText.setText("Apontando " + h + "° para a " + (a[0] >= 0.0f ? "direita" : "esquerda") + " e " + v + "° para " + (a[1] >= 0.0f ? "cima" : "baixo") + ".");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Estes ajustes também mudam dentro da sala.
        syncMotion();
        syncSpeed();
        this.clock.removeCallbacks(this.motionTick);
        this.clock.post(this.motionTick);
    }

    @Override
    protected void onPause() {
        this.clock.removeCallbacks(this.motionTick);
        this.motion.stop();
        super.onPause();
    }

    private final Ui.ChoiceBox[] buttonBox = new Ui.ChoiceBox[PadKeys.COUNT];

    private void syncButtons() {
        for (int b = 0; b < PadKeys.COUNT; b++) {
            this.buttonBox[b].setValue(PadKeys.label(b, GamepadMap.INSTANCE.getButtonAction(b)));
        }
    }

    private LinearLayout buttonCard() {
        LinearLayout box = Ui.INSTANCE.section(this, "🔘", "Botões na Sala VR", "Valem quando o controle aponta os lasers, com o teclado fechado. No modo gamepad, os botões vão para o jogo. L2, R2, Start e Select têm função fixa.");
        for (int b = 0; b < PadKeys.COUNT; b++) {
            final int button = b;
            this.buttonBox[b] = new Ui.ChoiceBox(this, PadKeys.NAMES[b], "", () -> {
                ArrayList<Ui.Opt> opts = new ArrayList<>();
                for (int a = 0; a < PadKeys.ACTIONS.length; a++) {
                    opts.add(new Ui.Opt(PadKeys.ACTIONS[a], a == PadKeys.DEFAULT ? PadKeys.NORMAL[button] : PadKeys.HINTS[a], true));
                }
                Ui.INSTANCE.pickCard(this, PadKeys.NAMES[button], "O que este botão faz na Sala VR.", opts, GamepadMap.INSTANCE.getButtonAction(button), i -> {
                    GamepadMap.INSTANCE.setButtonAction(button, i);
                    syncButtons();
                    return Unit.INSTANCE;
                });
                return Unit.INSTANCE;
            });
            box.addView(this.buttonBox[b]);
        }
        syncButtons();
        return box;
    }

    private LinearLayout tuneCard() {
        LinearLayout box = Ui.INSTANCE.section(this, "🕹", "Analógicos e vibração", "Vale no Moonlight, na Sala VR e no Modo controle.");
        this.zoneBox = new Ui.ChoiceBox(this, "Zona morta dos analógicos", StickTune.label(GamepadMap.INSTANCE.getDeadZone()), () -> {
            ArrayList<Ui.Opt> opts = new ArrayList<>();
            int now = 0;
            for (int i = 0; i < StickTune.CHOICES.length; i++) {
                int pct = StickTune.CHOICES[i];
                opts.add(new Ui.Opt(StickTune.label(pct), pct < StickTune.DEFAULT_PCT ? "mais preciso, para controle novo" : pct == StickTune.DEFAULT_PCT ? "serve para a maioria" : "para analógico que anda sozinho", true));
                if (pct == GamepadMap.INSTANCE.getDeadZone()) {
                    now = i;
                }
            }
            Ui.INSTANCE.pickCard(this, "Zona morta dos analógicos", "Aumente se a mira ou o personagem anda sozinho com o analógico solto.", opts, now, i -> {
                GamepadMap.INSTANCE.setDeadZone(StickTune.CHOICES[i]);
                this.zoneBox.setValue(StickTune.label(StickTune.CHOICES[i]));
                showDrift();
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(this.zoneBox);
        this.driftText = Ui.INSTANCE.label(this, "Mexa os analógicos e solte: o desvio aparece aqui.", 13.0f, Ui.INSTANCE.getMUTED());
        box.addView(this.driftText);
        this.rumbleBox = new Ui.ChoiceBox(this, "Vibração do jogo (Moonlight)", PadRumble.NAMES[GamepadMap.INSTANCE.getRumble()], () -> {
            ArrayList<Ui.Opt> opts = new ArrayList<>();
            opts.add(new Ui.Opt(PadRumble.NAMES[0], "nunca vibra", true));
            opts.add(new Ui.Opt(PadRumble.NAMES[1], "padrão", true));
            opts.add(new Ui.Opt(PadRumble.NAMES[2], "vibra o celular se o controle não vibrar", true));
            Ui.INSTANCE.pickCard(this, "Vibração do jogo", "Com o celular nos óculos, a vibração dele é sentida no rosto.", opts, GamepadMap.INSTANCE.getRumble(), i -> {
                GamepadMap.INSTANCE.setRumble(i);
                this.rumbleBox.setValue(PadRumble.NAMES[i]);
                if (i == PadRumble.OFF) {
                    PadRumble.stop(this);
                }
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(this.rumbleBox);
        box.addView(Ui.INSTANCE.button(this, "Testar vibração", false, () -> {
            int mode = GamepadMap.INSTANCE.getRumble();
            boolean ok = PadRumble.play(this, mode, (short) 0xc000, (short) 0x8000, 600L);
            android.widget.Toast.makeText(this, mode == PadRumble.OFF ? "A vibração está desligada." : ok ? "Vibrando…" : "Nenhum controle com vibração encontrado.", android.widget.Toast.LENGTH_SHORT).show();
            return Unit.INSTANCE;
        }));
        return box;
    }

    /** Mostra o desvio ao vivo; com o analógico solto, ele precisa caber na zona morta. */
    private void showDrift() {
        if (this.driftText == null) {
            return;
        }
        float l = GamepadMap.INSTANCE.stickOffset(true);
        float r = GamepadMap.INSTANCE.stickOffset(false);
        String s = String.format(java.util.Locale.ROOT, "Fora do centro: esquerdo %.0f%%, direito %.0f%%.", l * 100.0f, r * 100.0f);
        float worst = Math.max(l, r);
        if (worst <= 0.45f) {
            int fit = StickTune.suggest(worst);
            s += fit < 0 ? " Se estão soltos, o desvio é grande demais: o controle precisa de reparo."
                    : fit > GamepadMap.INSTANCE.getDeadZone() ? " Se estão soltos, use " + fit + "%." : " Se estão soltos, a zona morta atual serve.";
        }
        this.driftText.setText(s);
    }

    private final void done(GamepadMap.Fn f, String s) {
        GamepadMap.INSTANCE.setSource(f, s);
        TextView textView = null;
        this.capturing = null;
        TextView textView2 = this.tvHint;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHint");
        } else {
            textView = textView2;
        }
        textView.setText("Salvo: " + f.getLabel() + " = " + GamepadMap.INSTANCE.describe(s));
        refresh();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GamepadMap.Fn f = this.capturing;
        if (f == null || !GamepadMap.INSTANCE.isPad(e)) {
            return super.dispatchKeyEvent(e);
        }
        String it = GamepadMap.INSTANCE.captureKey(e);
        if (it == null) {
            return true;
        }
        if (f.getAnalog() && f != GamepadMap.Fn.LT && f != GamepadMap.Fn.RT) {
            return true;
        }
        done(f, it);
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        String it;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2 && GamepadMap.INSTANCE.onMotion(ev)) {
            showDrift();
        }
        GamepadMap.Fn f = this.capturing;
        if (f != null && ev.getAction() == 2 && (it = GamepadMap.INSTANCE.captureMotion(ev, f)) != null) {
            done(f, it);
            return true;
        }
        return super.dispatchGenericMotionEvent(ev);
    }
}
