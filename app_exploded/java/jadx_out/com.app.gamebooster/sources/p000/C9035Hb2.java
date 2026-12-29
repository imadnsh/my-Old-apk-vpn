package p000;

/* renamed from: Hb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9035Hb2 {

    /* renamed from: a */
    public final Boolean f5864a;

    /* renamed from: b */
    public final long f5865b;

    public C9035Hb2(Boolean bool, long j) {
        this.f5864a = bool;
        this.f5865b = j;
    }

    /* renamed from: a */
    public final long m3238a() {
        return this.f5865b;
    }

    /* renamed from: b */
    public final Object m3239b() {
        return this.f5864a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9035Hb2)) {
            return false;
        }
        C9035Hb2 c9035Hb2 = (C9035Hb2) obj;
        return this.f5864a.equals(c9035Hb2.f5864a) && C1691ZX.m8999e(this.f5865b, c9035Hb2.f5865b);
    }

    public final int hashCode() {
        int hashCode = this.f5864a.hashCode() * 31;
        C1624YX c1624yx = C1691ZX.f19391b;
        return Long.hashCode(this.f5865b) + hashCode;
    }

    public final String toString() {
        return "TimedValue(value=" + this.f5864a + ", duration=" + ((Object) C1691ZX.m9006l(this.f5865b)) + ')';
    }
}
