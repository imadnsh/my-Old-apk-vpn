package p000;

/* renamed from: Ly */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0803Ly extends AbstractC0766LQ implements InterfaceC9927Xp1, InterfaceC0882NC, TI0 {

    /* renamed from: c */
    public C0335F7 f9052c;

    /* renamed from: d */
    public boolean f9053d;

    /* renamed from: e */
    public int f9054e;

    /* renamed from: f */
    public float f9055f;

    /* renamed from: g */
    public float f9056g;

    /* renamed from: h */
    public long f9057h = 0;

    /* renamed from: i */
    public final Z32 f9058i;

    /* renamed from: j */
    public final Z32 f9059j;

    public C0803Ly(C0335F7 c0335f7, boolean z, int i) {
        this.f9052c = c0335f7;
        this.f9053d = z;
        this.f9054e = i;
        C0665Jy c0665Jy = new C0665Jy(this, null);
        C9279Lp1 c9279Lp1 = S32.f13612a;
        T32 t32 = T32.f14371a;
        Z32 z32 = new Z32(null, null, t32);
        z32.f18976c = c0665Jy;
        m4337r0(z32);
        this.f9058i = z32;
        C0461Gy c0461Gy = new C0461Gy(this, null);
        Z32 z322 = new Z32(null, null, t32);
        z322.f18976c = c0461Gy;
        m4337r0(z322);
        this.f9059j = z322;
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        this.f9058i.mo4502V();
        this.f9059j.mo4502V();
    }

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
        this.f9057h = H02.m2949x(j);
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        this.f9058i.mo4505m(c9279Lp1, enumC9387Np1, j);
        this.f9059j.mo4505m(c9279Lp1, enumC9387Np1, j);
    }
}
