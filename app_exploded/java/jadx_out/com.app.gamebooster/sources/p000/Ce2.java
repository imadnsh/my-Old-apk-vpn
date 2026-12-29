package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ce2 implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final Rg2 f2107a;

    /* renamed from: b */
    public final boolean f2108b;

    /* renamed from: c */
    public final Class f2109c;

    /* renamed from: d */
    public final InterfaceC13030sC0 f2110d;

    /* renamed from: e */
    public final MB0 f2111e;

    public Ce2(Object obj, Rg2 rg2, boolean z, Class cls) {
        InterfaceC13030sC0 interfaceC13030sC0 = obj instanceof InterfaceC13030sC0 ? (InterfaceC13030sC0) obj : null;
        this.f2110d = interfaceC13030sC0;
        MB0 mb0 = obj instanceof MB0 ? (MB0) obj : null;
        this.f2111e = mb0;
        AbstractC10075a61.m9203u((interfaceC13030sC0 == null && mb0 == null) ? false : true);
        this.f2107a = rg2;
        this.f2108b = z;
        this.f2109c = cls;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Rg2 rg22 = this.f2107a;
        if (rg22 != null ? rg22.equals(rg2) || (this.f2108b && rg22.getType() == rg2.getRawType()) : this.f2109c.isAssignableFrom(rg2.getRawType())) {
            return new De2(this.f2110d, this.f2111e, c9696Ti0, rg2, this, true);
        }
        return null;
    }
}
