package p000;

/* renamed from: Ns */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0927Ns {

    /* renamed from: a */
    public final int f10496a;

    /* renamed from: b */
    public final boolean f10497b;

    public C0927Ns(int i, boolean z) {
        this.f10496a = i;
        this.f10497b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0927Ns)) {
            return false;
        }
        C0927Ns c0927Ns = (C0927Ns) obj;
        return this.f10496a == c0927Ns.f10496a && this.f10497b == c0927Ns.f10497b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10497b) + (Integer.hashCode(this.f10496a) * 31);
    }

    public final String toString() {
        return "CacheKey(fontSize=" + this.f10496a + ", isTitleEmpty=" + this.f10497b + ")";
    }
}
