package p000;

/* renamed from: za2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14220za2 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public InterfaceC9672Sx0 f61884a;

    /* renamed from: b */
    public boolean f61885b;

    /* renamed from: c */
    public boolean f61886c;

    /* renamed from: d */
    public C0844Mb f61887d;

    /* renamed from: e */
    public C0844Mb f61888e;

    /* renamed from: f */
    public float f61889f;

    /* renamed from: g */
    public float f61890g;

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        float mo1656f0 = interfaceC12584pX0.mo1656f0(this.f61886c ? AbstractC12682q42.f55299a : ((interfaceC11440iX0.mo937c(C7945qE.m33513h(j)) != 0 && interfaceC11440iX0.mo935N(C7945qE.m33512g(j)) != 0) || this.f61885b) ? AbstractC12519p42.f54554a : AbstractC12519p42.f54555b);
        C0844Mb c0844Mb = this.f61888e;
        int floatValue = (int) (c0844Mb != null ? ((Number) c0844Mb.m4754d()).floatValue() : mo1656f0);
        if (!((floatValue >= 0) & (floatValue >= 0))) {
            AbstractC13471uw0.m35010a("width and height must be >= 0");
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34618h(floatValue, floatValue, floatValue, floatValue));
        float mo1656f02 = interfaceC12584pX0.mo1656f0((AbstractC12519p42.f54557d - interfaceC12584pX0.mo1652Y(mo1656f0)) / 2.0f);
        float mo1656f03 = interfaceC12584pX0.mo1656f0((AbstractC12519p42.f54556c - AbstractC12519p42.f54554a) - AbstractC12519p42.f54558e);
        boolean z = this.f61886c;
        if (z && this.f61885b) {
            mo1656f02 = mo1656f03 - interfaceC12584pX0.mo1656f0(AbstractC12682q42.f55303e);
        } else if (z && !this.f61885b) {
            mo1656f02 = interfaceC12584pX0.mo1656f0(AbstractC12682q42.f55303e);
        } else if (this.f61885b) {
            mo1656f02 = mo1656f03;
        }
        C0844Mb c0844Mb2 = this.f61888e;
        if (!AbstractC10379bz0.m10858j(mo1656f0, c0844Mb2 != null ? (Float) c0844Mb2.f9414e.getValue() : null)) {
            AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C13570va2(this, mo1656f0, null), 3);
        }
        C0844Mb c0844Mb3 = this.f61887d;
        if (!AbstractC10379bz0.m10858j(mo1656f02, c0844Mb3 != null ? (Float) c0844Mb3.f9414e.getValue() : null)) {
            AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C13733wa2(this, mo1656f02, null), 3);
        }
        if (Float.isNaN(this.f61890g) && Float.isNaN(this.f61889f)) {
            this.f61890g = mo1656f0;
            this.f61889f = mo1656f02;
        }
        return interfaceC12584pX0.mo3059R(floatValue, floatValue, C13157t00.f57499a, new C13896xa2(mo936P, this, mo1656f02));
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C14058ya2(this, null), 3);
    }
}
