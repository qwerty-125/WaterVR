package com.stormvr.app;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.stormvr.app.moonlight.MoonlightActivity;
import com.stormvr.app.vrroom.VrRoomActivity;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00120\u0017J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/stormvr/app/AppNav;", "", "()V", "CTRL", "", "HOME", "MOON", "OPT", "PAD", "VR", "items", "", "Lcom/stormvr/app/AppNav$Item;", "getItems", "()Ljava/util/List;", "items$delegate", "Lkotlin/Lazy;", "go", "", "from", "Landroid/app/Activity;", "id", "extras", "Lkotlin/Function1;", "Landroid/content/Intent;", "wrap", "Landroid/view/View;", "a", "content", "current", "Item", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppNav {
    public static final int CTRL = 3;
    public static final int HOME = 0;
    public static final int MOON = 2;
    public static final int OPT = 5;
    public static final int PAD = 4;
    public static final int VR = 1;
    public static final AppNav INSTANCE = new AppNav();

    /* JADX INFO: renamed from: items$delegate, reason: from kotlin metadata */
    private static final Lazy items = LazyKt.lazy(new Function0<List<? extends Item>>() { // from class: com.stormvr.app.AppNav$items$2
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends AppNav.Item> invoke() {
            return CollectionsKt.listOf(new AppNav.Item[]{new AppNav.Item(0, "🏠", "Início", MainActivity.class), new AppNav.Item(1, "🥽", "Sala VR", VrRoomActivity.class), new AppNav.Item(2, "📺", "Moonlight", MoonlightActivity.class), new AppNav.Item(3, "🕹", "Controle", ControllerActivity.class), new AppNav.Item(4, "🎮", "Gamepad", GamepadMapActivity.class), new AppNav.Item(5, "⚙", "Opções", SettingsActivity.class)});
        }
    });

    private AppNav() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StormActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0002\u0010\tR\u0015\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/AppNav$Item;", "", "id", "", "emoji", "", "label", "cls", "Ljava/lang/Class;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V", "getCls", "()Ljava/lang/Class;", "getEmoji", "()Ljava/lang/String;", "getId", "()I", "getLabel", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class Item {
        private final Class<?> cls;
        private final String emoji;
        private final int id;
        private final String label;

        public Item(int id, String emoji, String label, Class<?> cls) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(cls, "cls");
            this.id = id;
            this.emoji = emoji;
            this.label = label;
            this.cls = cls;
        }

        public final Class<?> getCls() {
            return this.cls;
        }

        public final String getEmoji() {
            return this.emoji;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    private final List<Item> getItems() {
        return (List) items.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void go$default(AppNav appNav, Activity activity, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = new Function1<Intent, Unit>() { // from class: com.stormvr.app.AppNav.go.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                    invoke2(intent);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Intent it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            };
        }
        appNav.go(activity, i, function1);
    }

    public final void go(Activity from, int id, Function1<? super Intent, Unit> extras) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Iterable $this$first$iv = getItems();
        for (Object element$iv : $this$first$iv) {
            Item x = (Item) element$iv;
            if (x.getId() == id) {
                Item target = (Item) element$iv;
                Intent i = new Intent(from, target.getCls()).addFlags(196608);
                Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
                extras.invoke(i);
                from.startActivity(i);
                from.overridePendingTransition(0, 0);
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v18 */
    public final View wrap(final Activity a, View content, int current) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(content, "content");
        LinearLayout col = new LinearLayout(a);
        Object r5 = 1;
        col.setOrientation(1);
        col.setBackgroundColor(Ui.INSTANCE.getBG());
        ViewParent parent = content.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(content);
        }
        int i = 0;
        col.addView(content, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout pill = new LinearLayout(a);
        pill.setOrientation(0);
        int i2 = 17;
        pill.setGravity(17);
        pill.setBackground(Ui.INSTANCE.soft(a, Ui.INSTANCE.getCARD(), 36));
        pill.setPadding(Ui.INSTANCE.dp(a, 8), Ui.INSTANCE.dp(a, 7), Ui.INSTANCE.dp(a, 8), Ui.INSTANCE.dp(a, 7));
        pill.setElevation(Ui.INSTANCE.dp(a, 8));
        for (final Item item : getItems()) {
            final boolean z = item.getId() == current;
            LinearLayout linearLayout = new LinearLayout(a);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(i2);
            linearLayout.setClickable(true);
            linearLayout.setPadding(i, Ui.INSTANCE.dp(a, 5), i, Ui.INSTANCE.dp(a, 5));
            linearLayout.setBackground(z ? Ui.gradient$default(Ui.INSTANCE, a, 26, 0, 0, 12, null) : null);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.AppNav$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppNav.wrap$lambda$4$lambda$3(z, a, item, view);
                }
            });
            View g = Ui.INSTANCE.glyph(a, item.getEmoji(), 24, 19.0f);
            if (z && (g instanceof ImageView)) {
                ((ImageView) g).setImageTintList(ColorStateList.valueOf(-1));
            }
            LinearLayout.LayoutParams $this$wrap_u24lambda_u245 = new LinearLayout.LayoutParams(Ui.INSTANCE.dp(a, 24), Ui.INSTANCE.dp(a, 24));
            $this$wrap_u24lambda_u245.gravity = 1;
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(g, $this$wrap_u24lambda_u245);
            TextView $this$wrap_u24lambda_u246 = new TextView(a);
            $this$wrap_u24lambda_u246.setText(item.getLabel());
            $this$wrap_u24lambda_u246.setTextSize(10.0f);
            $this$wrap_u24lambda_u246.setGravity(17);
            $this$wrap_u24lambda_u246.setSingleLine(true);
            $this$wrap_u24lambda_u246.setTextColor(z ? -1 : Ui.INSTANCE.getMUTED());
            $this$wrap_u24lambda_u246.setTypeface(Typeface.create("sans-serif-medium", i));
            linearLayout.addView($this$wrap_u24lambda_u246);
            LinearLayout linearLayout2 = linearLayout;
            LinearLayout.LayoutParams $this$wrap_u24lambda_u247 = new LinearLayout.LayoutParams(i, -2, 1.0f);
            $this$wrap_u24lambda_u247.leftMargin = Ui.INSTANCE.dp(a, 1);
            $this$wrap_u24lambda_u247.rightMargin = Ui.INSTANCE.dp(a, 1);
            Unit unit2 = Unit.INSTANCE;
            pill.addView(linearLayout2, $this$wrap_u24lambda_u247);
            r5 = 1;
            i = 0;
            i2 = 17;
        }
        LinearLayout holder = new LinearLayout(a);
        holder.setPadding(Ui.INSTANCE.dp(a, 12), Ui.INSTANCE.dp(a, 4), Ui.INSTANCE.dp(a, 12), Ui.INSTANCE.dp(a, 12));
        holder.setBackgroundColor(Ui.INSTANCE.getBG());
        holder.addView(pill, new LinearLayout.LayoutParams(-1, -2));
        col.addView(holder, new LinearLayout.LayoutParams(-1, -2));
        return col;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wrap$lambda$4$lambda$3(boolean $on, Activity a, Item item, View it) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intrinsics.checkNotNullParameter(item, "$item");
        if ($on) {
            return;
        }
        go$default(INSTANCE, a, item.getId(), null, 4, null);
    }
}
