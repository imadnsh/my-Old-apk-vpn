package p000;

/* renamed from: Sz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1263Sz implements D82 {

    /* renamed from: a */
    public final long f14281a;

    public C1263Sz(long j) {
        this.f14281a = j;
        if (j != 16) {
            return;
        }
        AbstractC13308tw0.m34767a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // p000.D82
    /* renamed from: a */
    public final float mo1046a() {
        return C8604zz.m36410d(this.f14281a);
    }

    @Override // p000.D82
    /* renamed from: b */
    public final long mo1047b() {
        return this.f14281a;
    }

    @Override // p000.D82
    /* renamed from: c */
    public final AbstractC1191Rq mo1048c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1263Sz) && C8604zz.m36409c(this.f14281a, ((C1263Sz) obj).f14281a);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f14281a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C8604zz.m36415i(this.f14281a)) + ')';
    }
}
