package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.applauncher.AppLauncherActivity;
import com.stormvr.app.net.AuthorizedUi;
import com.stormvr.app.shizuku.ShizukuPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SettingsActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\fH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J?\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0!H\u0002¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0%H\u0002J\b\u0010&\u001a\u00020\fH\u0002J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001cH\u0002R\u0014\u0010\u0003\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/stormvr/app/SettingsActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "navId", "", "getNavId", "()I", "noticeStatus", "Landroid/widget/TextView;", "prefs", "Lcom/stormvr/app/Prefs;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "pageControls", "Landroid/widget/LinearLayout;", "pageHeadset", "pageMoonlight", "pageRoom", "pageSPen", "pageSupport", "pickStart", "title", "", "current", "names", "", "onPick", "Lkotlin/Function1;", "(Ljava/lang/String;I[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "pickVersion", "done", "Lkotlin/Function0;", "refreshNoticeStatus", "toast", "s", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SettingsActivity extends StormActivity {
    public static final String EXTRA_TAB = "tab";
    public static final int TAB_DEV = 8;
    public static final int TAB_HANDS = 1;
    public static final int TAB_SHIZUKU = 7;
    public static final int TAB_SUPPORT = 6;
    private TextView noticeStatus;
    private Prefs prefs;

    @Override // com.stormvr.app.StormActivity
    protected int getNavId() {
        return 5;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.prefs = new Prefs(this);
        float d = getResources().getDisplayMetrics().density;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        float f = 16;
        root.setPadding((int) (f * d), (int) (14 * d), (int) (f * d), (int) (8 * d));
        root.setBackground(Ui.INSTANCE.screenBg());
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(0);
        top.setGravity(16);
        TextView $this$onCreate_u24lambda_u243 = new TextView(this);
        $this$onCreate_u24lambda_u243.setText("‹");
        $this$onCreate_u24lambda_u243.setTextSize(26.0f);
        $this$onCreate_u24lambda_u243.setTextColor(-1);
        $this$onCreate_u24lambda_u243.setGravity(17);
        $this$onCreate_u24lambda_u243.setBackground(Ui.INSTANCE.soft(this, Ui.INSTANCE.getCARD(), 30));
        $this$onCreate_u24lambda_u243.setClickable(true);
        $this$onCreate_u24lambda_u243.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.onCreate$lambda$3$lambda$2(SettingsActivity.this, view);
            }
        });
        float f2 = 46;
        top.addView($this$onCreate_u24lambda_u243, new LinearLayout.LayoutParams((int) (f2 * d), (int) (f2 * d)));
        LinearLayout linearLayoutTitle = Ui.INSTANCE.title(this, "⚙  Configurações", "Tudo do WaterVR, separado por assunto");
        LinearLayout.LayoutParams $this$onCreate_u24lambda_u244 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$onCreate_u24lambda_u244.leftMargin = (int) (12 * d);
        Unit unit = Unit.INSTANCE;
        top.addView(linearLayoutTitle, $this$onCreate_u24lambda_u244);
        int tab = getIntent().getIntExtra(EXTRA_TAB, 0);
        root.addView(Ui.INSTANCE.tabs(this, (List) CollectionsKt.listOf(new Pair[]{TuplesKt.to("🎧 Headset", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageHeadset();
            }
        })), TuplesKt.to("✋ Mãos", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return HandsSettingsUi.INSTANCE.build(SettingsActivity.this);
            }
        })), TuplesKt.to("🥽 Sala VR", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageRoom();
            }
        })), TuplesKt.to("🕹 Controles", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageControls();
            }
        })), TuplesKt.to("✒️ S Pen", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageSPen();
            }
        })), TuplesKt.to("📺 Moonlight", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageMoonlight();
            }
        })), TuplesKt.to("💜 Apoie e redes", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return SettingsActivity.this.pageSupport();
            }
        })), TuplesKt.to("🔐 Shizuku", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return ShizukuPanel.INSTANCE.build(SettingsActivity.this);
            }
        })), TuplesKt.to("🧪 Desenvolvedor", Ui.INSTANCE.lazy(this, new Function0<View>() { // from class: com.stormvr.app.SettingsActivity.onCreate.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return DevUi.INSTANCE.build(SettingsActivity.this);
            }
        }))}), tab, top, 16), new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(SettingsActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (intent.hasExtra(EXTRA_TAB)) {
            setIntent(intent);
            recreate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r13v8, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r2v25, types: [T, android.widget.Button] */
    public final LinearLayout pageHeadset() {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        Button button5;
        Button button6;
        Button button7;
        Button button8;
        LinearLayout p = Ui.INSTANCE.page(this);
        LinearLayout pose = Ui.INSTANCE.section(this, "📐", "Posição do celular no headset", "Escolha o lado em que fica o TOPO do celular quando ele está no headset. Se o mundo aparecer de cabeça para baixo, troque. Não há rotação automática.");
        final Ref.ObjectRef b = new Ref.ObjectRef();
        b.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs = SettingsActivity.this.prefs;
                Prefs prefs2 = null;
                if (prefs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs = null;
                }
                Prefs prefs3 = SettingsActivity.this.prefs;
                if (prefs3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs2 = prefs3;
                }
                prefs.setOrientation(prefs2.getOrientation() == 1 ? 2 : 1);
                SettingsActivity.pageHeadset$upd(b, SettingsActivity.this);
            }
        }, 4, null);
        if (b.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b");
            button = null;
        } else {
            button = (Button) b.element;
        }
        pose.addView(button);
        pageHeadset$upd(b, this);
        p.addView(pose);
        LinearLayout net2 = Ui.INSTANCE.section(this, "📡", "Rede", "O IP do PC fica na tela inicial. Só mude a porta se o driver estiver usando outra.");
        net2.addView(Ui.label$default(Ui.INSTANCE, this, "Porta UDP da pose (cabeça e mãos)", 0.0f, 0, 12, null));
        Ui ui = Ui.INSTANCE;
        SettingsActivity settingsActivity = this;
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        final EditText et = ui.input(settingsActivity, "5556", String.valueOf(prefs.getPort()), true);
        et.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SettingsActivity.pageHeadset$lambda$5(SettingsActivity.this, et, view, z);
            }
        });
        net2.addView(et);
        net2.addView(Ui.INSTANCE.label(this, "Dica: o 6DoF vem desativado; libere em 🧪 Desenvolvedor e escolha 3DoF/6DoF na tela inicial.", 12.0f, Ui.INSTANCE.getMUTED()));
        p.addView(net2);
        LinearLayout sv = Ui.INSTANCE.section(this, "🛰", "SteamVR (atalho)", "Na tela inicial: escolhe o PC e a tela e já liga o rastreamento (3DoF ou 6DoF) apontado para o IP do PC, abrindo o Moonlight.");
        final Ref.ObjectRef bTile = new Ref.ObjectRef();
        final Ref.ObjectRef bAuto = new Ref.ObjectRef();
        final Ref.ObjectRef bScr = new Ref.ObjectRef();
        final Ref.ObjectRef bLaunch = new Ref.ObjectRef();
        bTile.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs2 = SettingsActivity.this.prefs;
                Prefs prefs3 = null;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs3 = prefs4;
                }
                prefs2.setSteamVrTile(!prefs3.getSteamVrTile());
                SettingsActivity.pageHeadset$svUpd(bTile, SettingsActivity.this, bAuto, bLaunch, bScr);
            }
        }, 4, null);
        bAuto.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs2 = SettingsActivity.this.prefs;
                Prefs prefs3 = null;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs3 = prefs4;
                }
                prefs2.setSteamVrAuto(!prefs3.getSteamVrAuto());
                SettingsActivity.pageHeadset$svUpd(bTile, SettingsActivity.this, bAuto, bLaunch, bScr);
            }
        }, 4, null);
        bScr.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs2 = SettingsActivity.this.prefs;
                Prefs prefs3 = null;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs3 = prefs4;
                }
                prefs2.setSteamVrScreen((prefs3.getSteamVrScreen() + 1) % 3);
                SettingsActivity.pageHeadset$svUpd(bTile, SettingsActivity.this, bAuto, bLaunch, bScr);
            }
        }, 4, null);
        bLaunch.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs2 = SettingsActivity.this.prefs;
                Prefs prefs3 = null;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs3 = prefs4;
                }
                prefs2.setSteamVrLaunch(!prefs3.getSteamVrLaunch());
                SettingsActivity.pageHeadset$svUpd(bTile, SettingsActivity.this, bAuto, bLaunch, bScr);
            }
        }, 4, null);
        if (bTile.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bTile");
            button2 = null;
        } else {
            button2 = (Button) bTile.element;
        }
        sv.addView(button2);
        if (bAuto.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAuto");
            button3 = null;
        } else {
            button3 = (Button) bAuto.element;
        }
        sv.addView(button3);
        if (bScr.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bScr");
            button4 = null;
        } else {
            button4 = (Button) bScr.element;
        }
        sv.addView(button4);
        if (bLaunch.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bLaunch");
            button5 = null;
        } else {
            button5 = (Button) bLaunch.element;
        }
        sv.addView(button5);
        pageHeadset$svUpd(bTile, this, bAuto, bLaunch, bScr);
        p.addView(sv);
        LinearLayout st = Ui.INSTANCE.section(this, "🚀", "Iniciar por padrão", "O que abrir sozinho ao iniciar cada modo. Cada modo tem a sua escolha; mudar uma não altera a outra.");
        final String[] names = {"Padrão (como era antes)", "Tela de seleção de aplicativos", "Moonlight", "Navegador", "StormSaber", "Aplicativos do Android"};
        final Ref.ObjectRef bNormal = new Ref.ObjectRef();
        final Ref.ObjectRef bVr = new Ref.ObjectRef();
        bNormal.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SettingsActivity settingsActivity2 = SettingsActivity.this;
                Prefs prefs2 = SettingsActivity.this.prefs;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                int startNormalApp = prefs2.getStartNormalApp();
                String[] strArr = names;
                final SettingsActivity settingsActivity3 = SettingsActivity.this;
                final Ref.ObjectRef<Button> objectRef = bNormal;
                final String[] strArr2 = names;
                final Ref.ObjectRef<Button> objectRef2 = bVr;
                settingsActivity2.pickStart("SteamVR em tela cheia (modo normal)", startNormalApp, strArr, new Function1<Integer, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.7.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int it) {
                        Prefs prefs3 = settingsActivity3.prefs;
                        if (prefs3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("prefs");
                            prefs3 = null;
                        }
                        prefs3.setStartNormalApp(it);
                        SettingsActivity.pageHeadset$stUpd(objectRef, strArr2, settingsActivity3, objectRef2);
                    }
                });
            }
        }, 4, null);
        bVr.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SettingsActivity settingsActivity2 = SettingsActivity.this;
                Prefs prefs2 = SettingsActivity.this.prefs;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                int startVrApp = prefs2.getStartVrApp();
                String[] strArr = names;
                final SettingsActivity settingsActivity3 = SettingsActivity.this;
                final Ref.ObjectRef<Button> objectRef = bNormal;
                final String[] strArr2 = names;
                final Ref.ObjectRef<Button> objectRef2 = bVr;
                settingsActivity2.pickStart("Modo VR (Sala 3D)", startVrApp, strArr, new Function1<Integer, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.8.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int it) {
                        Prefs prefs3 = settingsActivity3.prefs;
                        if (prefs3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("prefs");
                            prefs3 = null;
                        }
                        prefs3.setStartVrApp(it);
                        SettingsActivity.pageHeadset$stUpd(objectRef, strArr2, settingsActivity3, objectRef2);
                    }
                });
            }
        }, 4, null);
        if (bNormal.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bNormal");
            button6 = null;
        } else {
            button6 = (Button) bNormal.element;
        }
        st.addView(button6);
        if (bVr.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bVr");
            button7 = null;
        } else {
            button7 = (Button) bVr.element;
        }
        st.addView(button7);
        pageHeadset$stUpd(bNormal, names, this, bVr);
        p.addView(st);
        p.addView(Ui.INSTANCE.label(this, "3DoF avançado e 6DoF (experimentais) ficam na aba 🧪 Desenvolvedor. Tudo das mãos fica na aba ✋ Mãos.", 12.0f, Ui.INSTANCE.getMUTED()));
        LinearLayout upSec = Ui.INSTANCE.section(this, "⬆", "Atualizações", "Versão do APK: " + UpdateChecker.INSTANCE.realVersion(this) + ". O app mostra um card ao abrir quando houver no GitHub uma release MAIOR que a versão abaixo.");
        final Ref.ObjectRef verBtn = new Ref.ObjectRef();
        verBtn.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.9
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SettingsActivity settingsActivity2 = SettingsActivity.this;
                final SettingsActivity settingsActivity3 = SettingsActivity.this;
                final Ref.ObjectRef<Button> objectRef = verBtn;
                settingsActivity2.pickVersion(new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.9.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        SettingsActivity.pageHeadset$verTxt(settingsActivity3, objectRef);
                    }
                });
            }
        }, 4, null);
        pageHeadset$verTxt(this, verBtn);
        if (verBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verBtn");
            button8 = null;
        } else {
            button8 = (Button) verBtn.element;
        }
        upSec.addView(button8);
        Ui ui2 = Ui.INSTANCE;
        SettingsActivity settingsActivity2 = this;
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        String updateRepo = prefs2.getUpdateRepo();
        if (StringsKt.isBlank(updateRepo)) {
            updateRepo = UpdateChecker.DEFAULT_REPO;
        }
        EditText repoEt = Ui.input$default(ui2, settingsActivity2, "dono/repositorio  (vazio = repositório do WaterVR)", updateRepo, false, 8, null);
        repoEt.addTextChangedListener(new TextWatcher() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.10
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int a, int b2, int c) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int a, int b2, int c) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string;
                String string2;
                Prefs prefs3 = SettingsActivity.this.prefs;
                Prefs prefs4 = null;
                if (prefs3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs3 = null;
                }
                if (s == null || (string2 = s.toString()) == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                prefs3.setUpdateRepo(string);
                Prefs prefs5 = SettingsActivity.this.prefs;
                if (prefs5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs4 = prefs5;
                }
                prefs4.setUpdateCheckedAt(0L);
            }
        });
        upSec.addView(repoEt);
        upSec.addView(Ui.INSTANCE.button(this, "Verificar atualizações agora", true, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs3 = SettingsActivity.this.prefs;
                if (prefs3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs3 = null;
                }
                prefs3.setSkipVersion("");
                UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                SettingsActivity settingsActivity3 = SettingsActivity.this;
                final SettingsActivity settingsActivity4 = SettingsActivity.this;
                updateChecker.check(settingsActivity3, true, new Function2<UpdateChecker.Info, String, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.11.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(UpdateChecker.Info info, String str) {
                        invoke2(info, str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(UpdateChecker.Info info, String err) {
                        String str;
                        if (info == null) {
                            SettingsActivity settingsActivity5 = settingsActivity4;
                            if (err == null) {
                                str = "Você já está na versão mais recente (" + UpdateChecker.INSTANCE.currentVersion(settingsActivity4) + ").";
                            } else {
                                str = err;
                            }
                            settingsActivity5.toast(str);
                            return;
                        }
                        UpdateChecker.INSTANCE.showDialog(settingsActivity4, info);
                    }
                });
            }
        }));
        p.addView(upSec);
        LinearLayout help = Ui.INSTANCE.section(this, "❓", "Ajuda", "Rever as orientações do início.");
        help.addView(Ui.button$default(Ui.INSTANCE, this, "Rever a mensagem de boas-vindas", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FirstRunTip.INSTANCE.showDialog(SettingsActivity.this);
            }
        }, 4, null));
        help.addView(Ui.button$default(Ui.INSTANCE, this, "Como conectar e parear o PC (Moonlight)", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageHeadset.13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PairingHelp.INSTANCE.show(SettingsActivity.this, null);
            }
        }, 4, null));
        p.addView(help);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageHeadset$upd(Ref.ObjectRef<Button> objectRef, SettingsActivity this$0) {
        Button button;
        Prefs prefs = null;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b");
            button = null;
        } else {
            button = objectRef.element;
        }
        Prefs prefs2 = this$0.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs2;
        }
        button.setText(prefs.getOrientation() == 1 ? "Topo do celular à DIREITA  (tocar para trocar)" : "Topo do celular à ESQUERDA  (tocar para trocar)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageHeadset$lambda$5(SettingsActivity this$0, EditText et, View view, boolean f) {
        int port;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(et, "$et");
        if (f) {
            return;
        }
        Prefs prefs = this$0.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        Integer intOrNull = StringsKt.toIntOrNull(et.getText().toString());
        if (intOrNull != null) {
            port = RangesKt.coerceIn(intOrNull.intValue(), 1024, 65535);
        } else {
            Prefs prefs3 = this$0.prefs;
            if (prefs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs2 = prefs3;
            }
            port = prefs2.getPort();
        }
        prefs.setPort(port);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageHeadset$svUpd(Ref.ObjectRef<Button> objectRef, SettingsActivity this$0, Ref.ObjectRef<Button> objectRef2, Ref.ObjectRef<Button> objectRef3, Ref.ObjectRef<Button> objectRef4) {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        Prefs prefs = null;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bTile");
            button = null;
        } else {
            button = objectRef.element;
        }
        Prefs prefs2 = this$0.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        button.setText("Atalho na tela inicial: " + (prefs2.getSteamVrTile() ? "LIGADO" : "desligado"));
        if (objectRef2.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bAuto");
            button2 = null;
        } else {
            button2 = objectRef2.element;
        }
        Prefs prefs3 = this$0.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs3 = null;
        }
        button2.setText("PC: " + (prefs3.getSteamVrAuto() ? "usar o último, sem perguntar" : "perguntar sempre"));
        if (objectRef3.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bLaunch");
            button3 = null;
        } else {
            button3 = objectRef3.element;
        }
        Prefs prefs4 = this$0.prefs;
        if (prefs4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs4 = null;
        }
        button3.setText("Abrir o SteamVR no PC ao conectar: " + (prefs4.getSteamVrLaunch() ? "LIGADO" : "desligado"));
        if (objectRef4.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bScr");
            button4 = null;
        } else {
            button4 = objectRef4.element;
        }
        String[] strArr = {"perguntar sempre", "tela cheia (Moonlight)", "Sala 3D (tela flutuante)"};
        Prefs prefs5 = this$0.prefs;
        if (prefs5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs5;
        }
        button4.setText("Tela: " + strArr[prefs.getSteamVrScreen()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageHeadset$stUpd(Ref.ObjectRef<Button> objectRef, String[] names, SettingsActivity this$0, Ref.ObjectRef<Button> objectRef2) {
        Button button;
        Button button2;
        Prefs prefs = null;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bNormal");
            button = null;
        } else {
            button = objectRef.element;
        }
        Prefs prefs2 = this$0.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        button.setText("SteamVR em tela cheia (modo normal):  " + names[prefs2.getStartNormalApp()]);
        if (objectRef2.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bVr");
            button2 = null;
        } else {
            button2 = objectRef2.element;
        }
        Prefs prefs3 = this$0.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs3;
        }
        button2.setText("Modo VR (Sala 3D):  " + names[prefs.getStartVrApp()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageHeadset$verTxt(SettingsActivity this$0, Ref.ObjectRef<Button> objectRef) {
        StringBuilder sbAppend;
        String str;
        Prefs prefs = this$0.prefs;
        Button button = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        String o = prefs.getVersionOverride();
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verBtn");
        } else {
            button = objectRef.element;
        }
        if (StringsKt.isBlank(o)) {
            sbAppend = new StringBuilder().append(UpdateChecker.INSTANCE.realVersion(this$0));
            str = "  (a do APK)";
        } else {
            sbAppend = new StringBuilder().append(o);
            str = "  (escolhida)";
        }
        button.setText("Versão para comparar: " + sbAppend.append(str).toString() + "\ntocar para escolher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toast(String s) {
        Toast.makeText(this, s, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickVersion$set(SettingsActivity this$0, Function0<Unit> function0, String v) {
        StringBuilder sbAppend;
        String str;
        Prefs prefs = this$0.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.setVersionOverride(v);
        Prefs prefs3 = this$0.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs3 = null;
        }
        prefs3.setUpdateInfo("");
        Prefs prefs4 = this$0.prefs;
        if (prefs4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs4 = null;
        }
        prefs4.setUpdateCheckedAt(0L);
        Prefs prefs5 = this$0.prefs;
        if (prefs5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs2 = prefs5;
        }
        prefs2.setSkipVersion("");
        function0.invoke();
        if (StringsKt.isBlank(v)) {
            sbAppend = new StringBuilder().append("Comparando com a versão real do APK (").append(UpdateChecker.INSTANCE.realVersion(this$0));
            str = ").";
        } else {
            sbAppend = new StringBuilder().append("Comparando com a versão ").append(v);
            str = ".";
        }
        this$0.toast(sbAppend.append(str).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickVersion$askText(final SettingsActivity this$0, final Function0<Unit> function0) {
        Ui ui = Ui.INSTANCE;
        SettingsActivity settingsActivity = this$0;
        Prefs prefs = this$0.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        final EditText et = Ui.input$default(ui, settingsActivity, "ex.: 0.3.0", prefs.getVersionOverride(), false, 8, null);
        new AlertDialog.Builder(this$0).setTitle("Versão do app").setMessage("Número como na tag do GitHub (v0.3.0 → 0.3.0).").setView(et).setPositiveButton("Usar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.pickVersion$askText$lambda$7(et, this$0, function0, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickVersion$askText$lambda$7(EditText et, SettingsActivity this$0, Function0 done, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(et, "$et");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(done, "$done");
        String v = UpdateChecker.INSTANCE.cleanVersion(et.getText().toString());
        if (v.length() == 0) {
            this$0.toast("Versão inválida. Use números separados por ponto, ex.: 0.3.0.");
        } else {
            pickVersion$set(this$0, done, v);
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.SettingsActivity$pickVersion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "rel", "", "Lkotlin/Pair;", "", "", "err", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class C01081 implements Function2<List<? extends Pair<? extends String, ? extends Boolean>>, String, Unit> {
        final /* synthetic */ Function0<Unit> $done;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01081(Function0<Unit> function0) {
            this.$done = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Pair<? extends String, ? extends Boolean>> list, String str) {
            invoke2((List<Pair<String, Boolean>>) list, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<Pair<String, Boolean>> list, String err) {
            ArrayList labels = new ArrayList();
            final ArrayList values = new ArrayList();
            labels.add("Usar a versão real do APK (" + UpdateChecker.INSTANCE.realVersion(SettingsActivity.this) + ")");
            values.add(null);
            if (list != null) {
                for (Pair<String, Boolean> pair : list) {
                    String tag = pair.component1();
                    boolean pre = pair.component2().booleanValue();
                    labels.add(tag + (pre ? "   (pré-lançamento)" : ""));
                    values.add(UpdateChecker.INSTANCE.cleanVersion(tag));
                }
            }
            labels.add("Digitar outra versão…");
            values.add("");
            if (list == null && err != null) {
                SettingsActivity.this.toast(err);
            }
            AlertDialog.Builder title = new AlertDialog.Builder(SettingsActivity.this).setTitle("Versão do app (para comparar com o GitHub)");
            ArrayList $this$toTypedArray$iv = labels;
            CharSequence[] charSequenceArr = (CharSequence[]) $this$toTypedArray$iv.toArray(new String[0]);
            final SettingsActivity settingsActivity = SettingsActivity.this;
            final Function0<Unit> function0 = this.$done;
            title.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SettingsActivity$pickVersion$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SettingsActivity.C01081.invoke$lambda$0(values, settingsActivity, function0, dialogInterface, i);
                }
            }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ArrayList values, SettingsActivity this$0, Function0 done, DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(values, "$values");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(done, "$done");
            String v = (String) values.get(i);
            if (v == null) {
                SettingsActivity.pickVersion$set(this$0, done, "");
                return;
            }
            if (v.length() == 0) {
                SettingsActivity.pickVersion$askText(this$0, done);
            } else {
                SettingsActivity.pickVersion$set(this$0, done, v);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickVersion(Function0<Unit> done) {
        toast("Buscando as versões publicadas no GitHub…");
        UpdateChecker.INSTANCE.listReleases(this, new C01081(done));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickStart(String title, int current, String[] names, final Function1<? super Integer, Unit> onPick) {
        new AlertDialog.Builder(this).setTitle(title).setSingleChoiceItems(names, current, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.pickStart$lambda$8(onPick, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickStart$lambda$8(Function1 onPick, DialogInterface d, int i) {
        Intrinsics.checkNotNullParameter(onPick, "$onPick");
        onPick.invoke(Integer.valueOf(i));
        d.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout pageRoom() {
        LinearLayout p = Ui.INSTANCE.page(this);
        LinearLayout c = Ui.INSTANCE.section(this, "🥽", "Sala VR", "Navegador, TV, mãos, tela curva, posição e giro da tela, lente e estéreo. As opções ficam no painel que abre antes de entrar na sala, separadas por abas.");
        c.addView(Ui.INSTANCE.button(this, "Abrir a Sala VR", true, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, SettingsActivity.this, 1, null, 4, null);
            }
        }));
        p.addView(c);
        LinearLayout s = Ui.INSTANCE.section(this, "⚔️", "StormSaber", "Músicas em Android/data/com.watervr.app/files/Playlists/. Ajuste o tamanho, a posição da mão e o alcance do sabre dentro do jogo (“Ajustar sabres”).");
        s.addView(Ui.button$default(Ui.INSTANCE, this, "Abrir o StormSaber", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SettingsActivity.this.startActivity(new Intent(SettingsActivity.this, (Class<?>) StormSaberActivity.class));
            }
        }, 4, null));
        p.addView(s);
        LinearLayout a = Ui.INSTANCE.section(this, "📱", "Apps do Android na TV", "Abra apps do celular numa janela da Sala 3D (precisa de root).");
        a.addView(Ui.button$default(Ui.INSTANCE, this, "Abrir aplicativos", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SettingsActivity.this.startActivity(new Intent(SettingsActivity.this, (Class<?>) AppLauncherActivity.class));
            }
        }, 4, null));
        p.addView(a);
        LinearLayout n = Ui.INSTANCE.section(this, "🔔", "Teclado e avisos na Sala VR", "O teclado virtual escreve em qualquer app aberto na telona, e os avisos aparecem nos dois olhos.");
        final SharedPreferences vr = getSharedPreferences("vrroom", 0);
        n.addView(pageRoom$sw(this, "Teclado virtual automático nos apps", vr.getBoolean("autokb", true), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                vr.edit().putBoolean("autokb", it).apply();
            }
        }));
        n.addView(Ui.INSTANCE.label(this, "Quando um campo de texto do app (ex.: WhatsApp) pede o teclado do celular, ele é fechado e o teclado VIRTUAL abre no lugar. Também vale tocar no botão de teclado da barra da telona. Precisa do modo root/Shizuku dos apps na TV.", 12.0f, Ui.INSTANCE.getMUTED()));
        Prefs prefs = this.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        n.addView(pageRoom$sw(this, "Mostrar as notificações do celular dentro da Sala VR", prefs.getVrNotifs(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Prefs prefs3 = SettingsActivity.this.prefs;
                if (prefs3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs3 = null;
                }
                prefs3.setVrNotifs(it);
            }
        }));
        this.noticeStatus = Ui.INSTANCE.label(this, "", 12.5f, Ui.INSTANCE.getMUTED());
        n.addView(this.noticeStatus);
        n.addView(Ui.button$default(Ui.INSTANCE, this, "Permitir acesso às notificações", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    SettingsActivity.this.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                } catch (Throwable th) {
                    SettingsActivity.this.toast("Abra: Configurações › Notificações › Acesso às notificações");
                }
            }
        }, 4, null));
        Prefs prefs3 = this.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs2 = prefs3;
        }
        n.addView(pageRoom$sw(this, "Silenciar os banners do sistema enquanto estiver na Sala VR", prefs2.getVrMuteSystem(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs4 = null;
                }
                prefs4.setVrMuteSystem(it);
            }
        }));
        n.addView(Ui.INSTANCE.label(this, "Evita o aviso duplicado numa só metade da tela (usa o modo Não perturbe, só dentro da Sala VR; chamadas também são silenciadas). Precisa liberar o acesso ao Não perturbe.", 12.0f, Ui.INSTANCE.getMUTED()));
        n.addView(Ui.button$default(Ui.INSTANCE, this, "Permitir acesso ao Não perturbe", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageRoom.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    SettingsActivity.this.startActivity(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"));
                } catch (Throwable th) {
                    SettingsActivity.this.toast("Abra: Configurações › Notificações › Acesso ao Não perturbe");
                }
            }
        }, 4, null));
        refreshNoticeStatus();
        p.addView(n);
        return p;
    }

    private static final Switch pageRoom$sw(SettingsActivity this$0, String text, boolean on, final Function1<? super Boolean, Unit> function1) {
        Switch $this$pageRoom_u24sw_u24lambda_u2410 = new Switch(this$0);
        $this$pageRoom_u24sw_u24lambda_u2410.setText(text);
        $this$pageRoom_u24sw_u24lambda_u2410.setTextColor(-1);
        $this$pageRoom_u24sw_u24lambda_u2410.setTextSize(15.0f);
        $this$pageRoom_u24sw_u24lambda_u2410.setChecked(on);
        $this$pageRoom_u24sw_u24lambda_u2410.setPadding(0, Ui.INSTANCE.dp(this$0, 10), 0, Ui.INSTANCE.dp(this$0, 4));
        $this$pageRoom_u24sw_u24lambda_u2410.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SettingsActivity.pageRoom$sw$lambda$10$lambda$9(function1, compoundButton, z);
            }
        });
        return $this$pageRoom_u24sw_u24lambda_u2410;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageRoom$sw$lambda$10$lambda$9(Function1 f, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(f, "$f");
        f.invoke(Boolean.valueOf(c));
    }

    private final void refreshNoticeStatus() {
        String string = Settings.Secure.getString(getContentResolver(), "enabled_notification_listeners");
        if (string == null) {
            string = "";
        }
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        boolean enabled = KtDefaults.contains((CharSequence) string, (CharSequence) packageName, false, 2, (Object) null);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        TextView textView = this.noticeStatus;
        if (textView != null) {
            textView.setText("Acesso às notificações: " + (enabled ? "PERMITIDO ✓" : "não permitido — toque abaixo para liberar") + "\nAcesso ao Não perturbe: " + (nm.isNotificationPolicyAccessGranted() ? "PERMITIDO ✓" : "não permitido"));
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshNoticeStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, android.widget.Button] */
    public final LinearLayout pageControls() {
        Button button;
        LinearLayout p = Ui.INSTANCE.page(this);
        LinearLayout bt = Ui.INSTANCE.section(this, "📶", "Controles Bluetooth (ESP32)", "Envia os controles ESP32 ligados a este celular para o PC. Direita = porta 5555, esquerda = 5558. Sai junto com o rastreamento 3DoF e continua com a tela apagada.");
        Switch $this$pageControls_u24lambda_u2412 = new Switch(this);
        $this$pageControls_u24lambda_u2412.setText("Enviar controles Bluetooth ao PC");
        $this$pageControls_u24lambda_u2412.setTextColor(-1);
        $this$pageControls_u24lambda_u2412.setTextSize(15.0f);
        Prefs prefs = this.prefs;
        Button button2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        $this$pageControls_u24lambda_u2412.setChecked(prefs.getBtForward());
        $this$pageControls_u24lambda_u2412.setPadding(0, Ui.INSTANCE.dp(this, 10), 0, Ui.INSTANCE.dp(this, 6));
        $this$pageControls_u24lambda_u2412.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.SettingsActivity$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SettingsActivity.pageControls$lambda$12$lambda$11(SettingsActivity.this, compoundButton, z);
            }
        });
        bt.addView($this$pageControls_u24lambda_u2412);
        bt.addView(Ui.button$default(Ui.INSTANCE, this, "Permissões Bluetooth", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageControls.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!BleController.INSTANCE.hasPermission(SettingsActivity.this)) {
                    SettingsActivity.this.requestPermissions(BleController.INSTANCE.permissionsNeeded(), 2);
                } else {
                    Toast.makeText(SettingsActivity.this, "Permissões Bluetooth já concedidas.", 0).show();
                }
            }
        }, 4, null));
        p.addView(bt);
        LinearLayout m = Ui.INSTANCE.section(this, "🕹", "Este celular como controle", "Botões na tela editáveis, eixos, 6DoF (ARCore ou bolinhas), gamepad e S Pen — tudo em abas dentro do modo controle.");
        m.addView(Ui.INSTANCE.button(this, "Abrir o modo controle", true, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageControls.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, SettingsActivity.this, 3, null, 4, null);
            }
        }));
        p.addView(m);
        LinearLayout g = Ui.INSTANCE.section(this, "🎮", "Gamepad (USB / Bluetooth)", "Mapeie cada botão do gamepad. Vale no Moonlight, na Sala VR e no modo controle.");
        g.addView(Ui.button$default(Ui.INSTANCE, this, "Mapear gamepad", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageControls.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, SettingsActivity.this, 4, null, 4, null);
            }
        }, 4, null));
        final String[] padModes = {"MODO GAMEPAD (o gamepad joga no PC / navegador)", "MODO CONTROLE (o gamepad aponta o laser da Sala VR)"};
        final Ref.ObjectRef padModeBtn = new Ref.ObjectRef();
        padModeBtn.element = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageControls.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Button button3;
                Prefs prefs2 = SettingsActivity.this.prefs;
                Prefs prefs3 = null;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                Prefs prefs4 = SettingsActivity.this.prefs;
                if (prefs4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs4 = null;
                }
                prefs2.setPadDefault(1 - prefs4.getPadDefault());
                if (padModeBtn.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("padModeBtn");
                    button3 = null;
                } else {
                    button3 = (Button) padModeBtn.element;
                }
                String[] strArr = padModes;
                Prefs prefs5 = SettingsActivity.this.prefs;
                if (prefs5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    prefs3 = prefs5;
                }
                button3.setText("Modo padrão ao abrir a Sala VR / conectar gamepad:\n" + strArr[prefs3.getPadDefault()]);
            }
        }, 4, null);
        if (padModeBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padModeBtn");
            button = null;
        } else {
            button = (Button) padModeBtn.element;
        }
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        button.setText("Modo padrão ao abrir a Sala VR / conectar gamepad:\n" + padModes[prefs2.getPadDefault()]);
        if (padModeBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padModeBtn");
        } else {
            button2 = (Button) padModeBtn.element;
        }
        g.addView(button2);
        g.addView(Ui.INSTANCE.label(this, "Dentro da Sala VR: Start + Select alterna entre modo controle e modo gamepad · Start (segurado) + ↑ do direcional alterna estéreo (3D) ↔ tela cheia.", 12.0f, Ui.INSTANCE.getMUTED()));
        p.addView(g);
        AuthorizedUi.INSTANCE.addTo(this, p);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pageControls$lambda$12$lambda$11(SettingsActivity this$0, CompoundButton compoundButton, boolean on) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Prefs prefs = this$0.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.setBtForward(on);
        BtForward btForward = BtForward.INSTANCE;
        Prefs prefs3 = this$0.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs2 = prefs3;
        }
        btForward.setHost(prefs2.getHost());
        BtForward.INSTANCE.setEnabled(on);
        if (!on) {
            KeepAliveService.INSTANCE.stop(this$0);
        } else {
            ControllerHub.INSTANCE.start(this$0);
            KeepAliveService.INSTANCE.start(this$0, "Controles Bluetooth enviando ao PC");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout pageSPen() {
        LinearLayout p = Ui.INSTANCE.page(this);
        LinearLayout c = Ui.INSTANCE.section(this, "✒️", "S Pen como controle", "Com o WaterVR aberto, tire a S Pen do celular: o botão lateral é o trigger e mover a caneta no ar aponta. Funciona também com o S23 Ultra como HEADSET.");
        p.addView(c);
        SPenUi.addTo$default(SPenUi.INSTANCE, this, c, 0, 4, null);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout pageMoonlight() {
        LinearLayout p = Ui.INSTANCE.page(this);
        LinearLayout c = Ui.INSTANCE.section(this, "📺", "Moonlight (espelhar o PC)", "Qualidade, modo do mouse (absoluto, touchpad ou toque), gamepad e telona. Abra a tela do Moonlight para escolher o PC e ajustar.");
        c.addView(Ui.INSTANCE.button(this, "Abrir o Moonlight", true, new Function0<Unit>() { // from class: com.stormvr.app.SettingsActivity.pageMoonlight.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, SettingsActivity.this, 2, null, 4, null);
            }
        }));
        p.addView(c);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout pageSupport() {
        LinearLayout p = Ui.INSTANCE.page(this);
        SupportUi.INSTANCE.addTo(this, p);
        return p;
    }
}
