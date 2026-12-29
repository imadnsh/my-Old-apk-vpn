package p000;

/* renamed from: yk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14087yk1 implements InterfaceC13701wL0 {

    /* renamed from: a */
    public final AbstractC9917Xk1 f61371a;

    /* renamed from: b */
    public final int f61372b;

    public C14087yk1(AbstractC9917Xk1 abstractC9917Xk1, int i) {
        this.f61371a = abstractC9917Xk1;
        this.f61372b = i;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: a */
    public final int mo30045a() {
        return this.f61371a.mo8258m();
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: b */
    public final int mo30046b() {
        int i;
        AbstractC9917Xk1 abstractC9917Xk1 = this.f61371a;
        if (abstractC9917Xk1.m8257l().f8158a.size() == 0) {
            return 0;
        }
        int m7476I = Uv2.m7476I(abstractC9917Xk1.m8257l());
        int i2 = abstractC9917Xk1.m8257l().f8159b + abstractC9917Xk1.m8257l().f8160c;
        if (i2 != 0 && (i = m7476I / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: c */
    public final boolean mo30047c() {
        return !this.f61371a.m8257l().f8158a.isEmpty();
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: d */
    public final int mo30048d() {
        return Math.max(0, this.f61371a.f17953e - this.f61372b);
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: e */
    public final int mo30049e() {
        return Math.min(r0.mo8258m() - 1, ((C12747qX0) AbstractC8207tz.m34804Z0(this.f61371a.m8257l().f8158a)).f55634a + this.f61372b);
    }
}
