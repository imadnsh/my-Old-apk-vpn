package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WC0 {

    /* renamed from: a */
    public static final LinkedHashSet f16787a = AbstractC11920lS1.m32221u0(TA1.m6954m("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");

    /* renamed from: b */
    public static final LinkedHashSet f16788b;

    /* renamed from: c */
    public static final LinkedHashSet f16789c;

    /* renamed from: d */
    public static final LinkedHashSet f16790d;

    /* renamed from: e */
    public static final LinkedHashSet f16791e;

    /* renamed from: f */
    public static final LinkedHashSet f16792f;

    /* renamed from: g */
    public static final LinkedHashSet f16793g;

    static {
        List<EnumC12215nD0> m7484S = Uv2.m7484S(EnumC12215nD0.BOOLEAN, EnumC12215nD0.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC12215nD0 enumC12215nD0 : m7484S) {
            C9576Rc0 c9576Rc0 = enumC12215nD0.f53046d;
            if (c9576Rc0 == null) {
                EnumC12215nD0.m32648a(15);
                throw null;
            }
            String m32911b = c9576Rc0.f13237a.m6762f().m32911b();
            AbstractC10379bz0.m10864p(m32911b, "asString(...)");
            AbstractC8539yz.m36252x0(TA1.m6953l(m32911b, enumC12215nD0.f53044b + "Value()" + enumC12215nD0.m32650c()), linkedHashSet);
        }
        f16788b = AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(linkedHashSet, TA1.m6954m("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), TA1.m6953l("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), TA1.m6953l("Double", "isInfinite()Z", "isNaN()Z")), TA1.m6953l("Float", "isInfinite()Z", "isNaN()Z")), TA1.m6953l("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), TA1.m6953l("CharSequence", "isEmpty()Z"));
        f16789c = TA1.m6954m("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f16790d = AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(TA1.m6953l("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), TA1.m6954m("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), TA1.m6953l("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), TA1.m6953l("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), TA1.m6954m("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), TA1.m6954m("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), TA1.m6954m("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f16791e = AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(TA1.m6954m("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), TA1.m6954m("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), TA1.m6954m("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        EnumC12215nD0 enumC12215nD02 = EnumC12215nD0.BOOLEAN;
        EnumC12215nD0 enumC12215nD03 = EnumC12215nD0.BYTE;
        List m7484S2 = Uv2.m7484S(enumC12215nD02, enumC12215nD03, EnumC12215nD0.DOUBLE, EnumC12215nD0.FLOAT, enumC12215nD03, EnumC12215nD0.INT, EnumC12215nD0.LONG, EnumC12215nD0.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = m7484S2.iterator();
        while (it.hasNext()) {
            C9576Rc0 c9576Rc02 = ((EnumC12215nD0) it.next()).f53046d;
            if (c9576Rc02 == null) {
                EnumC12215nD0.m32648a(15);
                throw null;
            }
            String m32911b2 = c9576Rc02.f13237a.m6762f().m32911b();
            AbstractC10379bz0.m10864p(m32911b2, "asString(...)");
            String[] m6947f = TA1.m6947f("Ljava/lang/String;");
            AbstractC8539yz.m36252x0(TA1.m6953l(m32911b2, (String[]) Arrays.copyOf(m6947f, m6947f.length)), linkedHashSet2);
        }
        String[] m6947f2 = TA1.m6947f("D");
        LinkedHashSet m32220t0 = AbstractC11920lS1.m32220t0(linkedHashSet2, TA1.m6953l("Float", (String[]) Arrays.copyOf(m6947f2, m6947f2.length)));
        String[] m6947f3 = TA1.m6947f("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f16792f = AbstractC11920lS1.m32220t0(m32220t0, TA1.m6953l("String", (String[]) Arrays.copyOf(m6947f3, m6947f3.length)));
        String[] m6947f4 = TA1.m6947f("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f16793g = TA1.m6953l("Throwable", (String[]) Arrays.copyOf(m6947f4, m6947f4.length));
    }
}
