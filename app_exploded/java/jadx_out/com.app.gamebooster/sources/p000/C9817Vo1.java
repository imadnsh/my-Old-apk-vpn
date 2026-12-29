package p000;

/* renamed from: Vo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9817Vo1 {

    /* renamed from: a */
    public final C9547Qo1 f16491a;

    /* renamed from: b */
    public final C8737Bo1 f16492b;

    public C9817Vo1(C9547Qo1 c9547Qo1, C8737Bo1 c8737Bo1) {
        this.f16491a = c9547Qo1;
        this.f16492b = c8737Bo1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9817Vo1)) {
            return false;
        }
        C9817Vo1 c9817Vo1 = (C9817Vo1) obj;
        return AbstractC10379bz0.m10859k(this.f16492b, c9817Vo1.f16492b) && AbstractC10379bz0.m10859k(this.f16491a, c9817Vo1.f16491a);
    }

    public final int hashCode() {
        C9547Qo1 c9547Qo1 = this.f16491a;
        int hashCode = (c9547Qo1 != null ? c9547Qo1.hashCode() : 0) * 31;
        C8737Bo1 c8737Bo1 = this.f16492b;
        return hashCode + (c8737Bo1 != null ? c8737Bo1.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f16491a + ", paragraphSyle=" + this.f16492b + ')';
    }

    public C9817Vo1() {
        this(null, new C8737Bo1());
    }
}
