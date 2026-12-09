package com.ghost.browser;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* Helpers replacing synthetic Kotlin "$default" calls that Java cannot see. */
final class KX {
    private KX() {}

    static boolean startsWith$default(String s, String p, boolean ic, int m, Object o) { return StringsKt.startsWith(s, p, ic); }
    static boolean endsWith$default(String s, String p, boolean ic, int m, Object o) { return StringsKt.endsWith(s, p, ic); }
    static boolean contains$default(CharSequence s, CharSequence p, boolean ic, int m, Object o) { return StringsKt.contains(s, p, ic); }
    static boolean contains$default(CharSequence s, char c, boolean ic, int m, Object o) { return StringsKt.contains(s, c, ic); }
    static List<String> split$default(CharSequence s, String[] d, boolean ic, int limit, int m, Object o) { return StringsKt.split(s, d, ic, limit); }
    static int indexOf$default(CharSequence s, char c, int from, boolean ic, int m, Object o) { return StringsKt.indexOf(s, c, from, ic); }
    static int indexOf$default(CharSequence s, String p, int from, boolean ic, int m, Object o) { return StringsKt.indexOf(s, p, from, ic); }
    static String replace$default(String s, String a, String b, boolean ic, int m, Object o) { return StringsKt.replace(s, a, b, ic); }
    static String substringBefore$default(String s, char d, String miss, int m, Object o) { return StringsKt.substringBefore(s, d, miss == null ? s : miss); }
    static String substringBefore$default(String s, String d, String miss, int m, Object o) { return StringsKt.substringBefore(s, d, miss == null ? s : miss); }
    static String substringAfter$default(String s, char d, String miss, int m, Object o) { return StringsKt.substringAfter(s, d, miss == null ? s : miss); }
    static String substringAfter$default(String s, String d, String miss, int m, Object o) { return StringsKt.substringAfter(s, d, miss == null ? s : miss); }
    static String substringAfterLast$default(String s, char d, String miss, int m, Object o) { return StringsKt.substringAfterLast(s, d, miss == null ? s : miss); }
    static String joinToString$default(Iterable<?> it, CharSequence sep, CharSequence pre, CharSequence post, int limit, CharSequence trunc, kotlin.jvm.functions.Function1<Object, CharSequence> t, int m, Object o) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Object x : it) { if (!first) sb.append(sep); first = false; sb.append(String.valueOf(x)); }
        return sb.toString();
    }
    @SafeVarargs static <T> List<T> listOf(T... a) { return java.util.Arrays.asList(a); }
}
