package com.stormvr.app;

/**
 * Para onde o controle aponta, a partir do giroscópio (rad/s) e do acelerômetro dele.
 * Eixos do controle deitado na mão: X para a direita, Y para cima, Z para quem segura.
 * Mede só direção. A inclinação se corrige pela gravidade; o giro para os lados não tem referência e desvia aos poucos.
 */
public final class MotionAim {
    private static final float GRAVITY = 9.81f;
    /** Abaixo disto, por meio segundo, o controle está parado e a leitura é erro do sensor. */
    private static final float STILL = 0.06f;
    private static final float STILL_S = 0.5f;
    private static final float MAX_BIAS = 0.1f;
    /** Puxar o gatilho balança o controle: até este ângulo a mira não sai do lugar. */
    private static final float HOLD_DEG = 2.5f;

    private float w = 1.0f;
    private float x;
    private float y;
    private float z;
    private float bx;
    private float by;
    private float bz;
    private float ux;
    private float uy = 1.0f;
    private float uz;
    private boolean hasUp;
    private boolean started;
    private long lastNs;
    private float stillS;
    private float yawOff;
    private float pitchOff;
    private float holdYaw;
    private float holdPitch;
    private float slackYaw;
    private float slackPitch;
    private boolean holding;
    private boolean squeezed;
    private float invYaw = 1.0f;
    private float invPitch = 1.0f;

    public synchronized void reset() {
        this.w = 1.0f;
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = 0.0f;
        this.hasUp = false;
        this.started = false;
        this.lastNs = 0L;
        this.stillS = 0.0f;
        this.yawOff = 0.0f;
        this.pitchOff = 0.0f;
        this.holding = false;
        this.squeezed = false;
        this.slackYaw = 0.0f;
        this.slackPitch = 0.0f;
    }

    public synchronized void setInvert(boolean yaw, boolean pitch) {
        this.invYaw = yaw ? -1.0f : 1.0f;
        this.invPitch = pitch ? -1.0f : 1.0f;
    }

    /** Aceleração em m/s². Em movimento brusco ela não aponta para baixo e é ignorada. */
    public synchronized void accel(float ax, float ay, float az) {
        float m = (float) Math.sqrt(ax * ax + ay * ay + az * az);
        this.hasUp = m > GRAVITY * 0.85f && m < GRAVITY * 1.15f;
        if (this.hasUp) {
            this.ux = ax / m;
            this.uy = ay / m;
            this.uz = az / m;
        }
    }

    public synchronized void gyro(float gx, float gy, float gz, long ns) {
        if (!this.started) {
            if (!this.hasUp) {
                return;
            }
            // Primeira leitura: a inclinação vem inteira da gravidade.
            level(1.0f);
            this.started = true;
            this.lastNs = ns;
            return;
        }
        float dt = (ns - this.lastNs) / 1.0E9f;
        this.lastNs = ns;
        if (dt <= 0.0f || dt > 0.25f) {
            return;
        }
        float m = (float) Math.sqrt(gx * gx + gy * gy + gz * gz);
        if (m < STILL && this.hasUp) {
            this.stillS += dt;
            if (this.stillS > STILL_S) {
                float k = Math.min(1.0f, dt * 2.0f);
                this.bx = limit(this.bx + (gx - this.bx) * k);
                this.by = limit(this.by + (gy - this.by) * k);
                this.bz = limit(this.bz + (gz - this.bz) * k);
            }
        } else {
            this.stillS = 0.0f;
        }
        float hx = (gx - this.bx) * dt * 0.5f;
        float hy = (gy - this.by) * dt * 0.5f;
        float hz = (gz - this.bz) * dt * 0.5f;
        set(this.w - this.x * hx - this.y * hy - this.z * hz,
                this.x + this.w * hx + this.y * hz - this.z * hy,
                this.y + this.w * hy + this.z * hx - this.x * hz,
                this.z + this.w * hz + this.x * hy - this.y * hx);
        if (this.hasUp) {
            level(Math.min(1.0f, dt * 1.5f));
        }
    }

    private static float limit(float v) {
        return Math.max(-MAX_BIAS, Math.min(MAX_BIAS, v));
    }

    /** Gira o mínimo para o "para cima" medido coincidir com o real, sem mexer no giro para os lados. */
    private void level(float k) {
        float[] u = toWorld(this.ux, this.uy, this.uz);
        float ax = -u[2];
        float az = u[0];
        float s = (float) Math.sqrt(ax * ax + az * az);
        float ang = (float) Math.atan2(s, u[1]) * k;
        if (s < 1.0E-6f) {
            if (u[1] > 0.0f) {
                return;
            }
            ax = 1.0f;
            az = 0.0f;
            s = 1.0f;
        }
        float h = (float) Math.sin(ang * 0.5f) / s;
        float c = (float) Math.cos(ang * 0.5f);
        float qx = ax * h;
        float qz = az * h;
        set(c * this.w - qx * this.x - qz * this.z,
                c * this.x + qx * this.w - qz * this.y,
                c * this.y - qx * this.z + qz * this.x,
                c * this.z + qx * this.y + qz * this.w);
    }

    private void set(float nw, float nx, float ny, float nz) {
        float m = (float) Math.sqrt(nw * nw + nx * nx + ny * ny + nz * nz);
        this.w = nw / m;
        this.x = nx / m;
        this.y = ny / m;
        this.z = nz / m;
    }

    private float[] toWorld(float vx, float vy, float vz) {
        float tx = 2.0f * (this.y * vz - this.z * vy);
        float ty = 2.0f * (this.z * vx - this.x * vz);
        float tz = 2.0f * (this.x * vy - this.y * vx);
        return new float[]{vx + this.w * tx + this.y * tz - this.z * ty,
                vy + this.w * ty + this.z * tx - this.x * tz,
                vz + this.w * tz + this.x * ty - this.y * tx};
    }

    public synchronized boolean ready() {
        return this.started;
    }

    /** Segundos parado. */
    public synchronized float still() {
        return this.stillS;
    }

    private float rawYaw() {
        float[] f = toWorld(0.0f, 0.0f, -1.0f);
        return (float) Math.toDegrees(Math.atan2(f[0], -f[2])) * this.invYaw;
    }

    private float rawPitch() {
        return (float) Math.toDegrees(Math.asin(Math.max(-1.0f, Math.min(1.0f, toWorld(0.0f, 0.0f, -1.0f)[1])))) * this.invPitch;
    }

    /** A direção atual do controle passa a valer como yaw/pitch (graus, direita e cima positivos). */
    public synchronized void recenter(float yaw, float pitch) {
        this.yawOff = wrap(yaw - rawYaw());
        this.pitchOff = pitch - rawPitch();
        this.holding = false;
        this.slackYaw = 0.0f;
        this.slackPitch = 0.0f;
    }

    /** Mira pronta para uso: {yaw, pitch}. trigger = quanto o gatilho está puxado, 0 a 1. */
    public synchronized float[] aim(float trigger, float dt) {
        float yaw = wrap(rawYaw() + this.yawOff);
        float pitch = rawPitch() + this.pitchOff;
        if (trigger < 0.08f) {
            this.squeezed = false;
            this.holding = false;
        } else if (!this.squeezed) {
            this.squeezed = true;
            this.holding = true;
            this.holdYaw = yaw + this.slackYaw;
            this.holdPitch = pitch + this.slackPitch;
        }
        if (this.holding) {
            this.slackYaw = wrap(this.holdYaw - yaw);
            this.slackPitch = this.holdPitch - pitch;
            // Passou do limite: é arraste. A diferença vai embora aos poucos, sem salto.
            this.holding = Math.hypot(this.slackYaw, this.slackPitch) <= HOLD_DEG;
        } else {
            float k = (float) Math.exp(-dt / 0.15f);
            this.slackYaw *= k;
            this.slackPitch *= k;
        }
        return new float[]{wrap(yaw + this.slackYaw), Math.max(-85.0f, Math.min(85.0f, pitch + this.slackPitch))};
    }

    static float wrap(float d) {
        while (d > 180.0f) {
            d -= 360.0f;
        }
        while (d < -180.0f) {
            d += 360.0f;
        }
        return d;
    }
}
