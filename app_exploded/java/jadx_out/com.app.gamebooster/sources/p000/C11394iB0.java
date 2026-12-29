package p000;

/* renamed from: iB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11394iB0 extends AbstractC10579dB0 {

    /* renamed from: e */
    public final C12209nB0 f46972e;

    /* renamed from: f */
    public final C11557jB0 f46973f;

    /* renamed from: g */
    public final C7992qw f46974g;

    /* renamed from: h */
    public final Object f46975h;

    public C11394iB0(C12209nB0 c12209nB0, C11557jB0 c11557jB0, C7992qw c7992qw, Object obj) {
        this.f46972e = c12209nB0;
        this.f46973f = c11557jB0;
        this.f46974g = c7992qw;
        this.f46975h = obj;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        return false;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        C7992qw c7992qw = this.f46974g;
        C7992qw m32611W = C12209nB0.m32611W(c7992qw);
        C12209nB0 c12209nB0 = this.f46972e;
        C11557jB0 c11557jB0 = this.f46973f;
        Object obj = this.f46975h;
        if (m32611W == null || !c12209nB0.m32632f0(c11557jB0, m32611W, obj)) {
            c11557jB0.f49861a.m36311c(new ZO0(2), 2);
            C7992qw m32611W2 = C12209nB0.m32611W(c7992qw);
            if (m32611W2 == null || !c12209nB0.m32632f0(c11557jB0, m32611W2, obj)) {
                c12209nB0.mo1891p(c12209nB0.m32613B(c11557jB0, obj));
            }
        }
    }
}
