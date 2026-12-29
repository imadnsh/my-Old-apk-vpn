package p000;

/* renamed from: Tk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1312Tk {

    /* renamed from: a */
    public final long f14971a;

    /* renamed from: b */
    public final C1572Xk f14972b;

    /* renamed from: c */
    public final C0853Mk f14973c;

    public C1312Tk(long j, C1572Xk c1572Xk, C0853Mk c0853Mk) {
        this.f14971a = j;
        this.f14972b = c1572Xk;
        this.f14973c = c0853Mk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1312Tk) {
            C1312Tk c1312Tk = (C1312Tk) obj;
            if (this.f14971a == c1312Tk.f14971a && this.f14972b.equals(c1312Tk.f14972b) && this.f14973c.equals(c1312Tk.f14973c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f14971a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f14972b.hashCode()) * 1000003) ^ this.f14973c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f14971a + ", transportContext=" + this.f14972b + ", event=" + this.f14973c + "}";
    }
}
