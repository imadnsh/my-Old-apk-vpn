package p000;

/* renamed from: zW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8575zW extends AbstractC7743nW {

    /* renamed from: u */
    public C10297bW1 f61854u;

    /* renamed from: v */
    public EnumC8937Fg1 f61855v;

    /* renamed from: w */
    public boolean f61856w;

    /* renamed from: x */
    public InterfaceC9040He0 f61857x;

    /* renamed from: y */
    public InterfaceC9040He0 f61858y;

    /* renamed from: z */
    public boolean f61859z;

    @Override // p000.AbstractC7743nW
    /* renamed from: D0 */
    public final void mo11030D0(long j) {
        if (!isAttached() || AbstractC10379bz0.m10859k(this.f61857x, AbstractC8307vW.f59088a)) {
            return;
        }
        AbstractC13263th0.m34687G(getCoroutineScope(), null, EnumC1408VG.f16170d, new C8442xW(this, j, null), 1);
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: E0 */
    public final void mo11031E0(C1557XV c1557xv) {
        if (!isAttached() || AbstractC10379bz0.m10859k(this.f61858y, AbstractC8307vW.f59089b)) {
            return;
        }
        AbstractC13263th0.m34687G(getCoroutineScope(), null, EnumC1408VG.f16170d, new C8510yW(this, c1557xv, null), 1);
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: J0 */
    public final boolean mo11032J0() {
        return this.f61856w;
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: y0 */
    public final Object mo11034y0(C7614lW c7614lW, C7680mW c7680mW) {
        C10297bW1 c10297bW1 = this.f61854u;
        Z31 z31 = Z31.f18970a;
        C8373wW c8373wW = new C8373wW(c7614lW, this, null);
        c10297bW1.getClass();
        Object m8934m = AbstractC1676ZI.m8934m(new ZV1(c10297bW1, c8373wW, null), c7680mW);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        Ti2 ti2 = Ti2.f14964a;
        if (m8934m != enumC1281TG) {
            m8934m = ti2;
        }
        return m8934m == enumC1281TG ? m8934m : ti2;
    }
}
