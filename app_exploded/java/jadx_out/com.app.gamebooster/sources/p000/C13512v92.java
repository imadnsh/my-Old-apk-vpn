package p000;

/* renamed from: v92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13512v92 {

    /* renamed from: b */
    public static final long f58875b = AbstractC10369bv2.m10785g(0, 0);

    /* renamed from: c */
    public static final /* synthetic */ int f58876c = 0;

    /* renamed from: a */
    public final long f58877a;

    public /* synthetic */ C13512v92(long j) {
        this.f58877a = j;
    }

    /* renamed from: a */
    public static boolean m35086a(long j, Object obj) {
        return (obj instanceof C13512v92) && j == ((C13512v92) obj).f58877a;
    }

    /* renamed from: b */
    public static final boolean m35087b(long j, long j2) {
        return j == j2;
    }

    /* renamed from: c */
    public static final boolean m35088c(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    /* renamed from: d */
    public static final int m35089d(long j) {
        return m35090e(j) - m35091f(j);
    }

    /* renamed from: e */
    public static final int m35090e(long j) {
        return Math.max((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* renamed from: f */
    public static final int m35091f(long j) {
        return Math.min((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* renamed from: g */
    public static final boolean m35092g(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    /* renamed from: h */
    public static String m35093h(long j) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return AbstractC8323vk.m35204o(sb, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return m35086a(this.f58877a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f58877a);
    }

    public final String toString() {
        return m35093h(this.f58877a);
    }
}
