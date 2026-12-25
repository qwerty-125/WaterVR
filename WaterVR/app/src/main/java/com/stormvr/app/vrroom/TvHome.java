package com.stormvr.app.vrroom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.stormvr.app.Ui;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** VR Home: aplicativos, continuar de onde parou e ajustes rápidos na tela da sala (1600 x 900). */
public final class TvHome extends LinearLayout {
    static final int RECENTER = 0;
    static final int SEE_THROUGH = 1;
    static final int PROFILE = 2;
    static final int AREA = 3;
    static final int BACKGROUND = 4;
    static final int COMFORT = 5;
    static final int PAD = 6;
    private static final int ACTIONS = 7;

    static final int PAD_MODE = 0;
    static final int PAD_SPEED = 1;
    static final int PAD_FIXED = 2;
    static final int PAD_REST = 3;
    private static final String[] PAD_NAMES = {"Como apontar", "Sensibilidade dos analógicos", "Velocidade do laser", "Descansar as mãos com o controle"};
    private static final int COLS = 5;
    private static final int ROWS = 5;
    private static final long REFRESH_MS = 5000L;

    private static final int[] APP_ID = {1, 2, 3, 4, 5, 6};
    private static final String[] APP_ICON = {"🌐", "🖥", "⚔", "📱", "🎮", "🕹"};
    private static final String[] APP_NAME = {"Navegador", "Moonlight", "StormSaber", "Apps", "SteamVR", "Controles"};

    interface Host {
        void open(int app);

        /** Último aplicativo aberto; 0 = nenhum. */
        int lastApp();

        String status();

        String actionValue(int action);

        void runAction(int action);

        String lensValue(int item);

        void lensStep(int item, int dir);

        void lensReset();

        void lensDone();

        String padValue(int item);

        void padStep(int item, int dir);

        void padReset();
    }

    private final Host host;
    private final TextView clock;
    private final TextView status;
    private final TextView resume;
    private final TextView[] values = new TextView[ACTIONS];
    private final TextView[] lensValues = new TextView[EyeCare.ITEMS];
    private final View body;
    private final View comfort;
    private final View pad;
    private final TextView[] padValues = new TextView[PAD_NAMES.length];
    private final TextView[] cells = new TextView[COLS * ROWS];
    private TextView score;
    private int target = COLS * ROWS / 2;
    private int hits;
    private final Runnable tick = new Runnable() {
        @Override
        public void run() {
            refresh();
            postDelayed(this, REFRESH_MS);
        }
    };

    TvHome(Context ctx, Host host) {
        super(ctx);
        this.host = host;
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER_VERTICAL);
        setPadding(56, 28, 56, 28);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.rgb(3, 7, 11), Color.rgb(9, 30, 56)}));

        LinearLayout head = new LinearLayout(ctx);
        head.setGravity(Gravity.CENTER_VERTICAL);
        TextView name = text(ctx, "WaterVR", 50.0f, -1);
        name.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        head.addView(name, new LayoutParams(0, -2, 1.0f));
        this.status = text(ctx, "", 28.0f, Color.rgb(170, 200, 230));
        head.addView(this.status);
        this.clock = text(ctx, "", 50.0f, -1);
        this.clock.setPadding(36, 0, 0, 0);
        head.addView(this.clock);
        addView(head, new LayoutParams(-1, -2));

        this.resume = text(ctx, "", 32.0f, -1);
        this.resume.setGravity(Gravity.CENTER);
        this.resume.setBackground(face(Color.rgb(0, 96, 204), Color.rgb(0, 119, 247), 28));
        this.resume.setClickable(true);
        this.resume.setOnClickListener(v -> host.open(host.lastApp()));
        LayoutParams rp = new LayoutParams(-1, 84);
        rp.topMargin = 18;
        addView(this.resume, rp);

        LinearLayout body = new LinearLayout(ctx);
        LayoutParams bp = new LayoutParams(-1, 570);
        bp.topMargin = 22;
        addView(body, bp);
        body.addView(apps(ctx), new LayoutParams(0, -1, 1.35f));
        LayoutParams qp = new LayoutParams(0, -1, 1.0f);
        qp.leftMargin = 28;
        body.addView(quick(ctx), qp);
        this.body = body;
        this.comfort = comfort(ctx);
        this.comfort.setVisibility(GONE);
        LayoutParams cp = new LayoutParams(-1, 700);
        cp.topMargin = 18;
        addView(this.comfort, cp);
        this.pad = pad(ctx);
        this.pad.setVisibility(GONE);
        LayoutParams gp = new LayoutParams(-1, 700);
        gp.topMargin = 18;
        addView(this.pad, gp);
        refresh();
    }

    private View apps(Context ctx) {
        LinearLayout col = new LinearLayout(ctx);
        col.setOrientation(VERTICAL);
        for (int r = 0; r < 2; r++) {
            LinearLayout row = new LinearLayout(ctx);
            for (int i = r * 3; i < r * 3 + 3; i++) {
                final int id = APP_ID[i];
                LinearLayout tile = new LinearLayout(ctx);
                tile.setOrientation(VERTICAL);
                tile.setGravity(Gravity.CENTER);
                tile.setBackground(face(Ui.INSTANCE.getCARD(), Color.rgb(0, 96, 204), 34));
                tile.setPadding(12, 0, 12, 0);
                tile.setClickable(true);
                tile.setOnClickListener(v -> this.host.open(id));
                TextView icon = text(ctx, APP_ICON[i], 84.0f, -1);
                icon.setGravity(Gravity.CENTER);
                tile.addView(icon);
                TextView label = text(ctx, APP_NAME[i], 32.0f, -1);
                label.setGravity(Gravity.CENTER);
                label.setPadding(0, 10, 0, 0);
                fit(label, 32);
                tile.addView(label, new LayoutParams(-1, 56));
                LayoutParams p = new LayoutParams(0, -1, 1.0f);
                p.leftMargin = i % 3 == 0 ? 0 : 18;
                row.addView(tile, p);
            }
            LayoutParams p = new LayoutParams(-1, 0, 1.0f);
            p.topMargin = r == 0 ? 0 : 18;
            col.addView(row, p);
        }
        return col;
    }

    /** null = página inicial. */
    private void show(View page) {
        this.comfort.setVisibility(page == this.comfort ? VISIBLE : GONE);
        this.pad.setVisibility(page == this.pad ? VISIBLE : GONE);
        this.body.setVisibility(page == null ? VISIBLE : GONE);
        refresh();
    }

    private View pad(Context ctx) {
        LinearLayout page = new LinearLayout(ctx);
        LinearLayout left = new LinearLayout(ctx);
        left.setOrientation(VERTICAL);
        this.score = text(ctx, "", 28.0f, Color.rgb(170, 200, 230));
        this.score.setPadding(4, 0, 0, 14);
        left.addView(this.score);
        for (int r = 0; r < ROWS; r++) {
            LinearLayout row = new LinearLayout(ctx);
            for (int c = 0; c < COLS; c++) {
                final int cell = r * COLS + c;
                TextView t = text(ctx, "", 40.0f, -1);
                t.setGravity(Gravity.CENTER);
                t.setClickable(true);
                t.setOnClickListener(v -> hit(cell));
                this.cells[cell] = t;
                LayoutParams p = new LayoutParams(0, -1, 1.0f);
                p.leftMargin = c == 0 ? 0 : 12;
                row.addView(t, p);
            }
            LayoutParams p = new LayoutParams(-1, 0, 1.0f);
            p.topMargin = r == 0 ? 0 : 12;
            left.addView(row, p);
        }
        paintTarget();
        page.addView(left, new LayoutParams(0, -1, 1.0f));

        LinearLayout col = new LinearLayout(ctx);
        col.setOrientation(VERTICAL);
        for (int i = 0; i < PAD_NAMES.length; i++) {
            final int item = i;
            this.padValues[i] = text(ctx, "", 34.0f, -1);
            col.addView(stepper(ctx, PAD_NAMES[i], this.padValues[i], dir -> this.host.padStep(item, dir)), new LayoutParams(-1, 108));
            ((LayoutParams) col.getChildAt(i).getLayoutParams()).bottomMargin = 14;
        }
        TextView help = text(ctx, "L2 clica com o laser esquerdo e R2 com o direito.\nOPTIONS (Start) traz os lasers para onde você olha.\nTriângulo (Y) recentra a tela.", 26.0f, Color.rgb(170, 200, 230));
        help.setSingleLine(false);
        col.addView(help, new LayoutParams(-1, 0, 1.0f));
        LinearLayout foot = new LinearLayout(ctx);
        foot.addView(button(ctx, "Velocidade ao padrão", 30.0f, this.host::padReset), new LayoutParams(0, -1, 1.0f));
        LayoutParams done = new LayoutParams(0, -1, 1.0f);
        done.leftMargin = 16;
        foot.addView(button(ctx, "Pronto", 30.0f, () -> {
            this.host.lensDone();
            show(null);
        }), done);
        col.addView(foot, new LayoutParams(-1, 88));
        LayoutParams cp = new LayoutParams(0, -1, 1.0f);
        cp.leftMargin = 36;
        page.addView(col, cp);
        return page;
    }

    private void hit(int cell) {
        if (cell != this.target) {
            return;
        }
        this.hits++;
        this.target = nextTarget(cell, this.hits);
        paintTarget();
    }

    /** Alvo seguinte: sempre outro quadrado, alternando saltos longos e curtos. */
    static int nextTarget(int cell, int hits) {
        return (cell + (hits % 2 == 0 ? 7 : 16)) % (COLS * ROWS);
    }

    private void paintTarget() {
        this.score.setText("Treino: clique no alvo azul. Acertos: " + this.hits);
        for (int i = 0; i < this.cells.length; i++) {
            boolean on = i == this.target;
            this.cells[i].setText(on ? "●" : "");
            this.cells[i].setBackground(on ? face(Color.rgb(0, 96, 204), Color.rgb(40, 160, 255), 18) : shape(Color.rgb(6, 12, 20), 18));
        }
    }

    private interface Step {
        void go(int dir);
    }

    private LinearLayout stepper(Context ctx, String name, TextView value, Step step) {
        LinearLayout row = new LinearLayout(ctx);
        row.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout names = new LinearLayout(ctx);
        names.setOrientation(VERTICAL);
        names.setGravity(Gravity.CENTER_VERTICAL);
        TextView label = text(ctx, name, 28.0f, Color.rgb(170, 200, 230));
        fit(label, 28);
        names.addView(label, new LayoutParams(-1, 36));
        names.addView(value);
        row.addView(names, new LayoutParams(0, -1, 1.0f));
        for (int d = -1; d <= 1; d += 2) {
            final int dir = d;
            LayoutParams p = new LayoutParams(130, -1);
            p.leftMargin = 16;
            row.addView(button(ctx, d < 0 ? "−" : "+", 60.0f, () -> step.go(dir)), p);
        }
        return row;
    }

    private View comfort(Context ctx) {
        LinearLayout page = new LinearLayout(ctx);
        LinearLayout left = new LinearLayout(ctx);
        left.setOrientation(VERTICAL);
        left.addView(new Target(ctx), new LayoutParams(-1, 0, 1.0f));
        TextView help = text(ctx, "Olhe para a cruz.\nImagem dupla ou olhos cansados: mude a distância.\nLinhas tortas nas bordas: mude a curvatura.\nO mundo balança ao virar a cabeça: mude o tamanho.", 26.0f, Color.rgb(170, 200, 230));
        help.setSingleLine(false);
        help.setPadding(4, 16, 0, 0);
        left.addView(help);
        page.addView(left, new LayoutParams(0, -1, 1.0f));

        LinearLayout col = new LinearLayout(ctx);
        col.setOrientation(VERTICAL);
        for (int i = 0; i < EyeCare.ITEMS; i++) {
            final int item = i;
            this.lensValues[i] = text(ctx, "", 28.0f, -1);
            LinearLayout row = stepper(ctx, i < LensTune.COUNT ? LensTune.NAMES[i] : EyeCare.TITLES[i - LensTune.COUNT], this.lensValues[i], dir -> this.host.lensStep(item, dir));
            LayoutParams p = new LayoutParams(-1, 0, 1.0f);
            p.bottomMargin = 12;
            col.addView(row, p);
        }
        LinearLayout foot = new LinearLayout(ctx);
        foot.addView(button(ctx, "Lentes ao padrão", 30.0f, this.host::lensReset), new LayoutParams(0, -1, 1.0f));
        LayoutParams done = new LayoutParams(0, -1, 1.0f);
        done.leftMargin = 16;
        foot.addView(button(ctx, "Pronto", 30.0f, () -> {
            this.host.lensDone();
            show(null);
        }), done);
        col.addView(foot, new LayoutParams(-1, 88));
        LayoutParams cp = new LayoutParams(0, -1, 1.0f);
        cp.leftMargin = 36;
        page.addView(col, cp);
        return page;
    }

    private TextView button(Context ctx, String label, float px, Runnable action) {
        TextView b = text(ctx, label, px, -1);
        b.setGravity(Gravity.CENTER);
        b.setBackground(face(Ui.INSTANCE.getCARD(), Color.rgb(0, 96, 204), 26));
        b.setClickable(true);
        b.setOnClickListener(v -> {
            action.run();
            refresh();
        });
        return b;
    }

    /** Grade reta com uma cruz: mostra na hora imagem dupla e linhas tortas. */
    private static final class Target extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        Target(Context ctx) {
            super(ctx);
        }

        @Override
        protected void onDraw(Canvas c) {
            float w = getWidth();
            float h = getHeight();
            float cx = w / 2.0f;
            float cy = h / 2.0f;
            float step = h / 8.0f;
            c.drawColor(Color.rgb(6, 12, 20));
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(3.0f);
            this.paint.setColor(Color.rgb(60, 110, 170));
            for (float d = 0.0f; d <= Math.max(cx, cy); d += step) {
                c.drawLine(cx - d, 0.0f, cx - d, h, this.paint);
                c.drawLine(cx + d, 0.0f, cx + d, h, this.paint);
                c.drawLine(0.0f, cy - d, w, cy - d, this.paint);
                c.drawLine(0.0f, cy + d, w, cy + d, this.paint);
            }
            this.paint.setStrokeWidth(8.0f);
            this.paint.setColor(Color.WHITE);
            c.drawLine(cx - step, cy, cx + step, cy, this.paint);
            c.drawLine(cx, cy - step, cx, cy + step, this.paint);
            c.drawCircle(cx, cy, step * 2.0f, this.paint);
        }
    }

    private View quick(Context ctx) {
        String[] names = {"Recentrar", "Visão real", "Desempenho", "Limite de área", "Brilho do fundo", "Conforto visual", "Laser do controle"};
        String[] icons = {"🎯", "👁", "⚡", "🛡", "💡", "👓", "🎮"};
        LinearLayout col = new LinearLayout(ctx);
        col.setOrientation(VERTICAL);
        for (int i = 0; i < ACTIONS; i++) {
            final int action = i;
            LinearLayout row = new LinearLayout(ctx);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(28, 0, 28, 0);
            row.setBackground(face(Ui.INSTANCE.getCARD(), Color.rgb(0, 96, 204), 26));
            row.setClickable(true);
            row.setOnClickListener(v -> {
                this.host.runAction(action);
                if (action == COMFORT) {
                    show(this.comfort);
                } else if (action == PAD) {
                    show(this.pad);
                }
                refresh();
            });
            TextView label = text(ctx, icons[i] + "  " + names[i], 29.0f, -1);
            label.setGravity(Gravity.CENTER_VERTICAL);
            fit(label, 29);
            row.addView(label, new LayoutParams(0, -1, 1.0f));
            this.values[i] = text(ctx, "", 27.0f, Color.rgb(140, 200, 255));
            row.addView(this.values[i]);
            LayoutParams p = new LayoutParams(-1, 0, 1.0f);
            p.topMargin = i == 0 ? 0 : 10;
            col.addView(row, p);
        }
        return col;
    }

    void refresh() {
        this.clock.setText(new SimpleDateFormat("HH:mm", Locale.ROOT).format(new Date()));
        this.status.setText(this.host.status());
        int last = this.host.lastApp();
        this.resume.setVisibility(last > 0 && this.body.getVisibility() == VISIBLE ? VISIBLE : GONE);
        for (int i = 0; i < EyeCare.ITEMS; i++) {
            this.lensValues[i].setText(this.host.lensValue(i));
        }
        for (int i = 0; i < PAD_NAMES.length; i++) {
            this.padValues[i].setText(this.host.padValue(i));
        }
        if (last > 0) {
            this.resume.setText("▶  Continuar: " + appName(last));
        }
        for (int i = 0; i < ACTIONS; i++) {
            this.values[i].setText(this.host.actionValue(i));
        }
    }

    static String appName(int id) {
        for (int i = 0; i < APP_ID.length; i++) {
            if (APP_ID[i] == id) {
                return APP_NAME[i];
            }
        }
        return "";
    }

    /** Próximo item de uma lista de valores; o que não estiver nela volta ao padrão. */
    static int next(int[] options, int current, int fallback) {
        for (int i = 0; i < options.length; i++) {
            if (options[i] == current) {
                return options[(i + 1) % options.length];
            }
        }
        return fallback;
    }

    @Override
    protected void onVisibilityChanged(View changed, int visibility) {
        super.onVisibilityChanged(changed, visibility);
        // Pode ser chamado pelo construtor da classe mãe, antes dos campos existirem.
        if (this.tick == null) {
            return;
        }
        removeCallbacks(this.tick);
        if (isShown() && this.values[ACTIONS - 1] != null) {
            post(this.tick);
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.tick);
        if (getVisibility() == VISIBLE) {
            post(this.tick);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        removeCallbacks(this.tick);
        super.onDetachedFromWindow();
    }

    private static StateListDrawable face(int normal, int active, int radius) {
        StateListDrawable s = new StateListDrawable();
        s.addState(new int[]{android.R.attr.state_pressed}, shape(active, radius));
        s.addState(new int[]{android.R.attr.state_hovered}, shape(active, radius));
        s.addState(new int[0], shape(normal, radius));
        return s;
    }

    private static GradientDrawable shape(int color, int radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(radius);
        g.setStroke(2, Color.argb(120, 60, 150, 255));
        return g;
    }

    /** Fontes largas do sistema não cabem no tamanho cheio: encolhe em vez de cortar. */
    private static void fit(TextView t, int px) {
        t.setSingleLine(false);
        t.setMaxLines(1);
        t.setAutoSizeTextTypeUniformWithConfiguration(16, px, 1, TypedValue.COMPLEX_UNIT_PX);
    }

    private static TextView text(Context ctx, String s, float px, int color) {
        TextView t = new TextView(ctx);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_PX, px);
        t.setTextColor(color);
        t.setSingleLine(true);
        return t;
    }
}
