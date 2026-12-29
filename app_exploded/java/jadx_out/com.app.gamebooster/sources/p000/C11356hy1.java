package p000;

/* renamed from: hy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11356hy1 {

    /* renamed from: a */
    public final boolean f46729a;

    /* renamed from: b */
    public final int f46730b;

    public C11356hy1(boolean z, int i) {
        this.f46729a = z;
        this.f46730b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11356hy1)) {
            return false;
        }
        C11356hy1 c11356hy1 = (C11356hy1) obj;
        return this.f46729a == c11356hy1.f46729a && this.f46730b == c11356hy1.f46730b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46730b) + (Boolean.hashCode(this.f46729a) * 31);
    }

    public final String toString() {
        return "RateLimitResult(limited=" + this.f46729a + ", method=" + this.f46730b + ")";
    }
}
