package com.stormvr.app.vrroom;

/** Quem segura o gamepad não usa as mãos: enquanto ele está em uso, a câmera não precisa procurá-las. */
final class PadRest {
    static final long KEEP_MS = 4000L;
    private long lastUse;
    private boolean used;

    /** Um botão pode começar e terminar entre dois quadros. */
    synchronized void touch(long nowMs) {
        this.used = true;
        this.lastUse = nowMs;
    }

    synchronized void reset() {
        this.used = false;
    }

    /** handsNeeded = as mãos são o próprio controle do que está aberto (sabres, SteamVR). */
    synchronized boolean tick(boolean on, boolean busy, boolean handsNeeded, long nowMs) {
        if (busy) {
            this.used = true;
            this.lastUse = nowMs;
        }
        if (this.used && nowMs - this.lastUse >= KEEP_MS) {
            this.used = false;
        }
        return on && this.used && !handsNeeded;
    }
}
