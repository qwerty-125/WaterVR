package com.stormvr.app.util;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/**
 * Versões visíveis ao Java das funções do Kotlin com argumentos padrão.
 * O bit N de {@code mask} ligado indica que o argumento N foi omitido e vale o padrão do Kotlin.
 */
public final class KtDefaults {
    private KtDefaults() {}

    /** O Kotlin não tem exceção verificada: relança qualquer uma com o tipo original. */
    @SuppressWarnings("unchecked")
    public static <T extends Throwable> RuntimeException sneaky(Throwable e) throws T {
        throw (T) e;
    }

    private static boolean omitted(int mask, int arg) {
        return (mask & (1 << arg)) != 0;
    }

    public static boolean contains(CharSequence s, CharSequence other, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.contains(s, other, !omitted(mask, 1) && ignoreCase);
    }

    public static boolean contains(CharSequence s, char other, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.contains(s, other, !omitted(mask, 1) && ignoreCase);
    }

    public static boolean startsWith(String s, String prefix, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.startsWith(s, prefix, !omitted(mask, 1) && ignoreCase);
    }

    public static boolean endsWith(String s, String suffix, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.endsWith(s, suffix, !omitted(mask, 1) && ignoreCase);
    }

    public static List<String> split(CharSequence s, char[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
        return StringsKt.split(s, delimiters, !omitted(mask, 1) && ignoreCase, omitted(mask, 2) ? 0 : limit);
    }

    public static List<String> split(CharSequence s, String[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
        return StringsKt.split(s, delimiters, !omitted(mask, 1) && ignoreCase, omitted(mask, 2) ? 0 : limit);
    }

    public static String replace(String s, char oldChar, char newChar, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.replace(s, oldChar, newChar, !omitted(mask, 2) && ignoreCase);
    }

    public static String replace(String s, String oldValue, String newValue, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.replace(s, oldValue, newValue, !omitted(mask, 2) && ignoreCase);
    }

    public static String substringBefore(String s, char delimiter, String missing, int mask, Object marker) {
        return StringsKt.substringBefore(s, delimiter, omitted(mask, 1) ? s : missing);
    }

    public static String substringBefore(String s, String delimiter, String missing, int mask, Object marker) {
        return StringsKt.substringBefore(s, delimiter, omitted(mask, 1) ? s : missing);
    }

    public static String substringAfterLast(String s, char delimiter, String missing, int mask, Object marker) {
        return StringsKt.substringAfterLast(s, delimiter, omitted(mask, 1) ? s : missing);
    }

    public static int indexOf(CharSequence s, String value, int start, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.indexOf(s, value, omitted(mask, 1) ? 0 : start, !omitted(mask, 2) && ignoreCase);
    }

    public static int indexOf(CharSequence s, char value, int start, boolean ignoreCase, int mask, Object marker) {
        return StringsKt.indexOf(s, value, omitted(mask, 1) ? 0 : start, !omitted(mask, 2) && ignoreCase);
    }

    public static MatchResult find(Regex regex, CharSequence input, int start, int mask, Object marker) {
        return regex.find(input, omitted(mask, 1) ? 0 : start);
    }

    public static String readText(File file, Charset charset, int mask, Object marker) {
        return FilesKt.readText(file, omitted(mask, 0) ? Charsets.UTF_8 : charset);
    }

    public static void writeText(File file, String text, Charset charset, int mask, Object marker) {
        FilesKt.writeText(file, text, omitted(mask, 1) ? Charsets.UTF_8 : charset);
    }

    public static long copyTo(InputStream in, OutputStream out, int bufferSize, int mask, Object marker) throws java.io.IOException {
        return ByteStreamsKt.copyTo(in, out, omitted(mask, 1) ? 8192 : bufferSize);
    }

    public static void fill(float[] a, float value, int from, int to, int mask, Object marker) {
        ArraysKt.fill(a, value, omitted(mask, 1) ? 0 : from, omitted(mask, 2) ? a.length : to);
    }

    public static <T> String joinToString(Iterable<? extends T> items, CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated, Function1<? super T, ? extends CharSequence> transform, int mask, Object marker) {
        return CollectionsKt.joinToString(items, omitted(mask, 0) ? ", " : separator, omitted(mask, 1) ? "" : prefix,
                omitted(mask, 2) ? "" : postfix, omitted(mask, 3) ? -1 : limit, omitted(mask, 4) ? "..." : truncated,
                omitted(mask, 5) ? null : transform);
    }

    public static <T> String joinToString(T[] items, CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated, Function1<? super T, ? extends CharSequence> transform, int mask, Object marker) {
        return ArraysKt.joinToString(items, omitted(mask, 0) ? ", " : separator, omitted(mask, 1) ? "" : prefix,
                omitted(mask, 2) ? "" : postfix, omitted(mask, 3) ? -1 : limit, omitted(mask, 4) ? "..." : truncated,
                omitted(mask, 5) ? null : transform);
    }

    public static String joinToString(char[] items, CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated, Function1<? super Character, ? extends CharSequence> transform, int mask, Object marker) {
        return ArraysKt.joinToString(items, omitted(mask, 0) ? ", " : separator, omitted(mask, 1) ? "" : prefix,
                omitted(mask, 2) ? "" : postfix, omitted(mask, 3) ? -1 : limit, omitted(mask, 4) ? "..." : truncated,
                omitted(mask, 5) ? null : transform);
    }
}
