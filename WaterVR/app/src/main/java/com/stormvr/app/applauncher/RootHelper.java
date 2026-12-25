package com.stormvr.app.applauncher;

import com.stormvr.app.util.KtDefaults;

import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import android.view.InputEvent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: RootHelper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0019\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001aH\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0007J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0002J\u0018\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u001b\u0010'\u001a\u00020!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0)H\u0007¢\u0006\u0002\u0010*J/\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u001a2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0)2\u0006\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000bH\u0002J\b\u00101\u001a\u00020!H\u0002J(\u00102\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H\u0002J\u0018\u00106\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000fH\u0002J\u0010\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/stormvr/app/applauncher/RootHelper;", "", "()V", "downAt", "", "downTime", "downX", "", "downY", "im", "injectArgs", "", "injectM", "Ljava/lang/reflect/Method;", "injectWhy", "", "kcm", "Landroid/view/KeyCharacterMap;", "getKcm", "()Landroid/view/KeyCharacterMap;", "kcm$delegate", "Lkotlin/Lazy;", "setDisplayM", "setupDone", "", "findManager", "Lkotlin/Pair;", "Ljava/lang/Class;", "handle", "line", "handleLine", "imeShown", "inject", "", "ev", "Landroid/view/InputEvent;", "display", "key", "code", "main", "args", "", "([Ljava/lang/String;)V", "run", "cmd", "cap", "([Ljava/lang/String;I)Lkotlin/Pair;", "setImePolicy", "policy", "setupInput", "touch", "action", "x", "y", "typeText", "s", "where", "pkg", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RootHelper {
    private static long downAt;
    private static long downTime;
    private static float downX;
    private static float downY;
    private static Object im;
    private static Method injectM;
    private static Method setDisplayM;
    private static volatile boolean setupDone;
    public static final RootHelper INSTANCE = new RootHelper();
    private static int injectArgs = 2;
    private static String injectWhy = "";

    /* JADX INFO: renamed from: kcm$delegate, reason: from kotlin metadata */
    private static final Lazy kcm = LazyKt.lazy(new Function0<KeyCharacterMap>() { // from class: com.stormvr.app.applauncher.RootHelper$kcm$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final KeyCharacterMap invoke() {
            return KeyCharacterMap.load(-1);
        }
    });

    private RootHelper() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fd  */
    @JvmStatic
    public static final void main(String[] args) throws NoSuchMethodException, IOException {
        String str;
        Intrinsics.checkNotNullParameter(args, "args");
        PrintStream out = new PrintStream((OutputStream) new FileOutputStream(FileDescriptor.out), true, "UTF-8");
        INSTANCE.setupInput();
        int iMyUid = Process.myUid();
        int i = Build.VERSION.SDK_INT;
        if (injectM != null) {
            str = "ok";
        } else {
            str = "fallback(" + injectWhy + ")";
        }
        out.println("READY uid=" + iMyUid + " sdk=" + i + " inject=" + str);
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(FileDescriptor.in), "UTF-8"));
        while (true) {
            String line = br.readLine();
            if (line == null || Intrinsics.areEqual(line, "QUIT")) {
                break;
            }
            String first = KtDefaults.substringBefore(line, ' ', (String) null, 2, (Object) null);
            String reply;
            try {
                reply = INSTANCE.handle(line);
            } catch (Throwable t) {
                String m = t.getClass().getSimpleName() + ": " + (t.getMessage() == null ? "" : t.getMessage());
                // Comandos de entrada não esperam resposta: o erro vai como evento.
                boolean input = first.equals("K") || first.equals("T") || first.equals("X");
                reply = input ? "EVT erro em " + first + ": " + m : "ERR " + m;
            }
            if (reply != null) {
                out.println(KtDefaults.replace(reply, '\n', Typography.paragraph, false, 4, (Object) null));
            }
        }
        out.println("EVT encerrado");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final String handleLine(String line) {
        try {
            String str;
            Intrinsics.checkNotNullParameter(line, "line");
            if (!setupDone) {
                synchronized (INSTANCE) {
                    if (!setupDone) {
                        INSTANCE.setupInput();
                        setupDone = true;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            String first = KtDefaults.substringBefore(line, ' ', (String) null, 2, (Object) null);
            try {
                if (!Intrinsics.areEqual(line, "READY?")) {
                    String strHandle = INSTANCE.handle(line);
                    if (strHandle != null) {
                        return KtDefaults.replace(strHandle, '\n', Typography.paragraph, false, 4, (Object) null);
                    }
                    return null;
                }
                int iMyUid = Process.myUid();
                int i = Build.VERSION.SDK_INT;
                if (injectM != null) {
                    str = "ok";
                } else {
                    str = "fallback(" + injectWhy + ")";
                }
                return "READY uid=" + iMyUid + " sdk=" + i + " inject=" + str;
            } catch (Throwable t) {
                String simpleName = t.getClass().getSimpleName();
                String message = t.getMessage();
                if (message == null) {
                    message = "";
                }
                String m = simpleName + ": " + message;
                switch (first.hashCode()) {
                    case 75:
                        if (first.equals("K")) {
                            return null;
                        }
                        break;
                    case 84 /* 84 */:
                        if (first.equals("T")) {
                            return null;
                        }
                        break;
                    case 88:
                        if (first.equals("X")) {
                            return null;
                        }
                        break;
                }
                return "ERR " + m;
            }
        } catch (NoSuchMethodException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final String handle(String line) throws Throwable {
        List<String> p = KtDefaults.split((CharSequence) StringsKt.trim((CharSequence) line).toString(), new char[]{' '}, false, 0, 6, (Object) null);
        String str = (String) p.get(0);
        switch (str.hashCode()) {
            case -2056513613:
                if (str.equals("LAUNCH")) {
                    Pair<Integer, String> pairRun = run(new String[]{"/system/bin/am", "start", "--display", p.get(1), "-n", p.get(2), "-f", "0x18000000"}, 3000);
                    return "LAUNCHED " + pairRun.getFirst() + " " + StringsKt.trim((CharSequence) pairRun.getSecond()).toString();
                }
                break;
            case 75:
                if (str.equals("K")) {
                    key(Integer.parseInt((String) p.get(1)), Integer.parseInt((String) p.get(2)));
                    return null;
                }
                break;
            case 84 /* 84 */:
                if (str.equals("T")) {
                    touch(Integer.parseInt((String) p.get(1)), Integer.parseInt((String) p.get(2)), Float.parseFloat((String) p.get(3)), Float.parseFloat((String) p.get(4)));
                    return null;
                }
                break;
            case 88:
                if (str.equals("X")) {
                    int i = Integer.parseInt((String) p.get(1));
                    byte[] bArrDecode = Base64.decode((String) p.get(2), 2);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    typeText(i, new String(bArrDecode, Charsets.UTF_8));
                    return null;
                }
                break;
            case 2250942:
                if (str.equals("IME?")) {
                    return "IME " + (imeShown() ? "1" : "0");
                }
                break;
            case 2455922:
                if (str.equals("PING")) {
                    return "PONG";
                }
                break;
            case 2555906:
                if (str.equals("STOP")) {
                    run(new String[]{"/system/bin/am", "force-stop", p.get(1)}, 500);
                    return "STOPPED";
                }
                break;
            case 82560199:
                if (str.equals("WHERE")) {
                    return where((String) p.get(1));
                }
                break;
            case 1431091219:
                if (str.equals("IMEPOLICY")) {
                    return "IMEPOLICY " + setImePolicy(Integer.parseInt((String) p.get(1)), Integer.parseInt((String) p.get(2)));
                }
                break;
        }
        return "ERR comando desconhecido: " + p.get(0);
    }

    private final Pair<Class<?>, Object> findManager() {
        String[] strArr = {"android.hardware.input.InputManagerGlobal", "android.hardware.input.InputManager"};
        for (int i = 0; i < 2; i++) {
            String name = strArr[i];
            try {
                Class<?> cls = Class.forName(name);
                Method m = cls.getDeclaredMethod("getInstance", new Class[0]);
                m.setAccessible(true);
                Object o = m.invoke(null, new Object[0]);
                if (o != null) {
                    return new Pair<>(cls, o);
                }
                continue;
            } catch (Throwable t) {
                String simpleName = t.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                injectWhy = simpleName;
            }
        }
        return null;
    }

    private final void setupInput() throws NoSuchMethodException {
        Pair<Class<?>, Object> pairFindManager = findManager();
        if (pairFindManager == null) {
            injectWhy = "sem InputManager (" + injectWhy + ")";
            return;
        }
        Class<?> first = pairFindManager.getFirst();
        Method m = null;
        try {
            m = first.getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
            injectArgs = 2;
        } catch (Throwable th) {
        }
        if (m == null) {
            try {
                m = first.getMethod("injectInputEvent", InputEvent.class, Integer.TYPE, Integer.TYPE);
                injectArgs = 3;
            } catch (Throwable th2) {
            }
        }
        Method sd = null;
        try {
            sd = InputEvent.class.getMethod("setDisplayId", Integer.TYPE);
        } catch (Throwable th3) {
        }
        if (m == null || sd == null) {
            injectWhy = "injectInputEvent/setDisplayId não encontrados";
            return;
        }
        im = pairFindManager.getSecond();
        injectM = m;
        setDisplayM = sd;
    }

    private final void inject(InputEvent ev, int display) throws IllegalAccessException, InvocationTargetException {
        Method m = injectM;
        if (m == null) {
            return;
        }
        Method method = setDisplayM;
        if (method != null) {
            method.invoke(ev, Integer.valueOf(display));
        }
        if (injectArgs == 2) {
            m.invoke(im, ev, 0);
        } else {
            m.invoke(im, ev, 0, -1);
        }
    }

    private final void touch(int display, int action, float x, float y) throws Throwable {
        long now = SystemClock.uptimeMillis();
        if (action == 0) {
            downTime = now;
            downX = x;
            downY = y;
            downAt = now;
        } else if (downTime == 0) {
            return;
        }
        if (injectM != null) {
            MotionEvent ev = MotionEvent.obtain(downTime, now, action, x, y, action == 1 ? 0.0f : 1.0f, 1.0f, 0, 1.0f, 1.0f, 0, 0);
            ev.setSource(4098);
            try {
                inject(ev, display);
            } finally {
                ev.recycle();
            }
        } else if (action == 1) {
            float dist = Math.abs(x - downX) + Math.abs(y - downY);
            if (dist < 16.0f) {
                run(new String[]{"/system/bin/input", "-d", String.valueOf(display), "tap", String.valueOf((int) x), String.valueOf((int) y)}, 200);
            } else {
                run(new String[]{"/system/bin/input", "-d", String.valueOf(display), "swipe", String.valueOf((int) downX), String.valueOf((int) downY), String.valueOf((int) x), String.valueOf((int) y), String.valueOf(Math.max(80L, now - downAt))}, 200);
            }
        }
        if (action == 1 || action == 3) {
            downTime = 0L;
        }
    }

    private final KeyCharacterMap getKcm() {
        Object value = kcm.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (KeyCharacterMap) value;
    }

    private final void typeText(int display, String s) throws IllegalAccessException, InterruptedException, IOException, InvocationTargetException {
        KeyEvent[] evs;
        int i = 0;
        while (i < s.length()) {
            int cp = s.codePointAt(i);
            int n = Character.charCount(cp);
            String chunk = s.substring(i, i + n);
            Intrinsics.checkNotNullExpressionValue(chunk, "substring(...)");
            int i2 = i + n;
            if (injectM == null) {
                run(new String[]{"/system/bin/input", "-d", String.valueOf(display), "text", KtDefaults.replace(chunk, " ", "%s", false, 4, (Object) null)}, 500);
            } else {
                try {
                    KeyCharacterMap kcm2 = getKcm();
                    char[] charArray = chunk.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                    evs = kcm2.getEvents(charArray);
                } catch (Throwable th) {
                    evs = null;
                }
                if (evs == null) {
                    inject(new KeyEvent(SystemClock.uptimeMillis(), chunk, -1, 0), display);
                } else {
                    Iterator it = ArrayIteratorKt.iterator(evs);
                    while (it.hasNext()) {
                        KeyEvent e = (KeyEvent) it.next();
                        inject(new KeyEvent(e.getDownTime(), e.getEventTime(), e.getAction(), e.getKeyCode(), e.getRepeatCount(), e.getMetaState(), -1, 0, 0, 257), display);
                    }
                }
            }
            i = i2;
        }
    }

    private final String setImePolicy(int display, int policy) {
        try {
            Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "window");
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
            IBinder binder = (IBinder) objInvoke;
            Object wm = Class.forName("android.view.IWindowManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, binder);
            Class.forName("android.view.IWindowManager").getMethod("setDisplayImePolicy", Integer.TYPE, Integer.TYPE).invoke(wm, Integer.valueOf(display), Integer.valueOf(policy));
            return "ok";
        } catch (Throwable t) {
            Throwable c = t.getCause();
            if (c == null) {
                c = t;
            }
            String simpleName = c.getClass().getSimpleName();
            String message = c.getMessage();
            if (message == null) {
                message = "";
            }
            return "falhou(" + simpleName + ": " + message + ")";
        }
    }

    private final boolean imeShown() {
        try {
            try {
                String t = run(new String[]{"/system/bin/dumpsys", "input_method"}, 600000).getSecond();
                return KtDefaults.contains((CharSequence) t, (CharSequence) "mInputShown=true", false, 2, (Object) null) || KtDefaults.contains((CharSequence) t, (CharSequence) "isInputViewShown=true", false, 2, (Object) null) || KtDefaults.contains((CharSequence) t, (CharSequence) "mIsInputViewShown=true", false, 2, (Object) null) || KtDefaults.contains((CharSequence) t, (CharSequence) "mShowRequested=true", false, 2, (Object) null) || (KtDefaults.contains((CharSequence) t, (CharSequence) "mWindowVisible=true", false, 2, (Object) null) && KtDefaults.contains((CharSequence) t, (CharSequence) "mShowInputRequested=true", false, 2, (Object) null));
            } catch (InterruptedException e) {
                throw KtDefaults.sneaky(e);
            }
        } catch (IOException verificada) {
            throw KtDefaults.sneaky(verificada);
        }
    }

    private final void key(int display, int code) throws IllegalAccessException, InterruptedException, IOException, InvocationTargetException {
        if (injectM == null) {
            run(new String[]{"/system/bin/input", "-d", String.valueOf(display), "keyevent", String.valueOf(code)}, 200);
            return;
        }
        long t = SystemClock.uptimeMillis();
        int[] iArr = {0, 1};
        for (int i = 0; i < 2; i++) {
            int a = iArr[i];
            inject(new KeyEvent(t, SystemClock.uptimeMillis(), a, code, 0, 0, -1, 0, 0, 257), display);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5 A[SYNTHETIC] */
    private final String where(String pkg) throws InterruptedException, IOException {
        List<String> groupValues;
        Pair<Integer, String> pairRun = run(new String[]{"/system/bin/dumpsys", "activity", "activities"}, 8000000);
        LinkedHashSet found = new LinkedHashSet();
        ArrayList evidence = new ArrayList();
        Regex dispRe = new Regex("Display #(\\d+)");
        Regex idRe = new Regex("displayId=(\\d+)");
        String needle = pkg + "/";
        int cur = -1;
        for (String raw : StringsKt.lines(pairRun.getSecond())) {
            MatchResult m = KtDefaults.find(dispRe, raw, 0, 2, null);
            if (m != null) {
                cur = Integer.parseInt(m.getGroupValues().get(1));
            }
            if (KtDefaults.contains((CharSequence) raw, (CharSequence) needle, false, 2, (Object) null) && KtDefaults.contains((CharSequence) raw, (CharSequence) "ActivityRecord{", false, 2, (Object) null)) {
                MatchResult matchResultFind$default = KtDefaults.find(idRe, raw, 0, 2, null);
                Integer found2 = null;
                if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && groupValues.get(1) != null) {
                    found2 = StringsKt.toIntOrNull(groupValues.get(1));
                }
                // Sem displayId na própria linha, vale o último "Display #" lido.
                int id = found2 != null ? found2.intValue() : cur;
                if (id >= 0) {
                    found.add(Integer.valueOf(id));
                }
                if (evidence.size() < 6) {
                    evidence.add(StringsKt.take(StringsKt.trim((CharSequence) raw).toString(), 180));
                }
            }
        }
        return "WHERE " + (found.isEmpty() ? "-" : KtDefaults.joinToString(found, ",", null, null, 0, null, null, 62, null)) + " :: " + KtDefaults.joinToString(evidence, " ¦ ", null, null, 0, null, null, 62, null);
    }

    private final Pair<Integer, String> run(String[] cmd, int cap) throws InterruptedException, IOException {
        String strSubstring;
        java.lang.Process p = new ProcessBuilder((String[]) Arrays.copyOf(cmd, cmd.length)).redirectErrorStream(true).start();
        p.getOutputStream().close();
        InputStream inputStream = p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        String txt = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        int code = p.waitFor();
        Integer numValueOf = Integer.valueOf(code);
        if (txt.length() > cap) {
            strSubstring = txt.substring(0, cap);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = txt;
        }
        return new Pair<>(numValueOf, strSubstring);
    }
}
