package p000;

import java.util.LinkedHashMap;

/* renamed from: Oq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9443Oq1 {

    /* renamed from: a */
    public static final RA0 f11167a = new RA0(EnumC13901xc1.f60468b, false);

    /* renamed from: b */
    public static final RA0 f11168b;

    /* renamed from: c */
    public static final RA0 f11169c;

    /* renamed from: d */
    public static final LinkedHashMap f11170d;

    static {
        EnumC13901xc1 enumC13901xc1 = EnumC13901xc1.f60469c;
        f11168b = new RA0(enumC13901xc1, false);
        f11169c = new RA0(enumC13901xc1, true);
        String concat = "java/lang/".concat("Object");
        String concat2 = "java/util/function/".concat("Predicate");
        String concat3 = "java/util/function/".concat("Function");
        String concat4 = "java/util/function/".concat("Consumer");
        String concat5 = "java/util/function/".concat("BiFunction");
        String concat6 = "java/util/function/".concat("BiConsumer");
        String concat7 = "java/util/function/".concat("UnaryOperator");
        String concat8 = "java/util/".concat("stream/Stream");
        String concat9 = "java/util/".concat("Optional");
        Q71 q71 = new Q71(29);
        new C11250hJ1(q71, "java/util/".concat("Iterator")).m30027e("forEachRemaining", null, new C9281Lq1(concat4, 0));
        new C11250hJ1(q71, "java/lang/".concat("Iterable")).m30027e("spliterator", null, new C0824MH(21));
        C11250hJ1 c11250hJ1 = new C11250hJ1(q71, "java/util/".concat("Collection"));
        c11250hJ1.m30027e("removeIf", null, new C9281Lq1(concat2, 17));
        c11250hJ1.m30027e("stream", null, new C9281Lq1(concat8, 26));
        c11250hJ1.m30027e("parallelStream", null, new C9389Nq1(concat8, 1));
        C11250hJ1 c11250hJ12 = new C11250hJ1(q71, "java/util/".concat("List"));
        c11250hJ12.m30027e("replaceAll", null, new C9389Nq1(concat7, 2));
        c11250hJ12.m30027e("addFirst", "2.1", new C9389Nq1(concat, 3));
        c11250hJ12.m30027e("addLast", "2.1", new C9389Nq1(concat, 4));
        c11250hJ12.m30027e("removeFirst", "2.1", new C9389Nq1(concat, 5));
        c11250hJ12.m30027e("removeLast", "2.1", new C9389Nq1(concat, 6));
        C11250hJ1 c11250hJ13 = new C11250hJ1(q71, "java/util/".concat("LinkedList"));
        c11250hJ13.m30027e("addFirst", "2.1", new C9281Lq1(concat, 1));
        c11250hJ13.m30027e("addLast", "2.1", new C9281Lq1(concat, 2));
        c11250hJ13.m30027e("removeFirst", "2.1", new C9281Lq1(concat, 3));
        c11250hJ13.m30027e("removeLast", "2.1", new C9281Lq1(concat, 4));
        C11250hJ1 c11250hJ14 = new C11250hJ1(q71, "java/util/".concat("LinkedHashSet"));
        c11250hJ14.m30027e("addFirst", "2.2", new C9281Lq1(concat, 5));
        c11250hJ14.m30027e("addLast", "2.2", new C9281Lq1(concat, 6));
        c11250hJ14.m30027e("removeFirst", "2.2", new C9281Lq1(concat, 7));
        c11250hJ14.m30027e("removeLast", "2.2", new C9281Lq1(concat, 8));
        c11250hJ14.m30027e("getFirst", "2.2", new C9281Lq1(concat, 9));
        c11250hJ14.m30027e("getLast", "2.2", new C9281Lq1(concat, 10));
        C11250hJ1 c11250hJ15 = new C11250hJ1(q71, "java/util/".concat("Map"));
        c11250hJ15.m30027e("forEach", null, new C9281Lq1(concat6, 11));
        c11250hJ15.m30027e("putIfAbsent", null, new C9281Lq1(concat, 12));
        c11250hJ15.m30027e("replace", null, new C9281Lq1(concat, 13));
        c11250hJ15.m30027e("replace", null, new C9281Lq1(concat, 14));
        c11250hJ15.m30027e("replaceAll", null, new C9281Lq1(concat5, 15));
        c11250hJ15.m30027e("compute", null, new C9335Mq1(concat, concat5, 0));
        c11250hJ15.m30027e("computeIfAbsent", null, new C9335Mq1(concat, concat3, 1));
        c11250hJ15.m30027e("computeIfPresent", null, new C9335Mq1(concat, concat5, 2));
        c11250hJ15.m30027e("merge", null, new C9335Mq1(concat, concat5, 3));
        C11250hJ1 c11250hJ16 = new C11250hJ1(q71, "java/util/".concat("LinkedHashMap"));
        c11250hJ16.m30027e("putFirst", "2.2", new C9281Lq1(concat, 16));
        c11250hJ16.m30027e("putLast", "2.2", new C9281Lq1(concat, 18));
        C11250hJ1 c11250hJ17 = new C11250hJ1(q71, concat9);
        c11250hJ17.m30027e("empty", null, new C9281Lq1(concat9, 19));
        c11250hJ17.m30027e("of", null, new C9335Mq1(concat, concat9, 4));
        c11250hJ17.m30027e("ofNullable", null, new C9335Mq1(concat, concat9, 5));
        c11250hJ17.m30027e("get", null, new C9281Lq1(concat, 20));
        c11250hJ17.m30027e("ifPresent", null, new C9281Lq1(concat4, 21));
        new C11250hJ1(q71, "java/lang/".concat("ref/Reference")).m30027e("get", null, new C9281Lq1(concat, 22));
        new C11250hJ1(q71, concat2).m30027e("test", null, new C9281Lq1(concat, 23));
        new C11250hJ1(q71, "java/util/function/".concat("BiPredicate")).m30027e("test", null, new C9281Lq1(concat, 24));
        new C11250hJ1(q71, concat4).m30027e("accept", null, new C9281Lq1(concat, 25));
        new C11250hJ1(q71, concat6).m30027e("accept", null, new C9281Lq1(concat, 27));
        new C11250hJ1(q71, concat3).m30027e("apply", null, new C9281Lq1(concat, 28));
        new C11250hJ1(q71, concat5).m30027e("apply", null, new C9281Lq1(concat, 29));
        new C11250hJ1(q71, "java/util/function/".concat("Supplier")).m30027e("get", null, new C9389Nq1(concat, 0));
        f11170d = (LinkedHashMap) q71.f12243a;
    }
}
