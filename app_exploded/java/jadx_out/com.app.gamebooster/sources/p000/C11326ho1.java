package p000;

/* renamed from: ho1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11326ho1 {

    /* renamed from: a */
    public final long f46609a;

    /* renamed from: b */
    public final long f46610b;

    public C11326ho1(long j, long j2) {
        this.f46609a = j;
        this.f46610b = j2;
        N92[] n92Arr = M92.f9202b;
        if ((j & 1095216660480L) == 0) {
            AbstractC13308tw0.m34767a("width cannot be TextUnit.Unspecified");
        }
        if ((j2 & 1095216660480L) == 0) {
            AbstractC13308tw0.m34767a("height cannot be TextUnit.Unspecified");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11326ho1)) {
            return false;
        }
        C11326ho1 c11326ho1 = (C11326ho1) obj;
        return M92.m4647a(this.f46609a, c11326ho1.f46609a) && M92.m4647a(this.f46610b, c11326ho1.f46610b);
    }

    public final int hashCode() {
        N92[] n92Arr = M92.f9202b;
        return Integer.hashCode(1) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f46609a) * 31, 31, this.f46610b);
    }

    public final String toString() {
        return "Placeholder(width=" + ((Object) M92.m4651e(this.f46609a)) + ", height=" + ((Object) M92.m4651e(this.f46610b)) + ", placeholderVerticalAlign=" + ((Object) "AboveBaseline") + ')';
    }
}
