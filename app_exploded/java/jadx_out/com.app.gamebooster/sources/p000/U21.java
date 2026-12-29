package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U21 implements X62 {

    /* renamed from: a */
    public C10738e92 f15151a;

    /* renamed from: b */
    public final /* synthetic */ V21 f15152b;

    public U21(V21 v21) {
        this.f15152b = v21;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        if (!M92.m4650d(j)) {
            return getDensity() * mo1661n(j);
        }
        V21 v21 = this.f15152b;
        if (M92.m4650d(v21.f15967l.f4060a.f11632b)) {
            throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
        }
        long j2 = v21.f15967l.f4060a.f11632b;
        N92[] n92Arr = M92.f9202b;
        if (M92.m4647a(j2, M92.f9203c)) {
            throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
        }
        return M92.m4649c(j) * mo1650I(v21.f15967l.f4060a.f11632b);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        InterfaceC2015cR interfaceC2015cR = this.f15152b.f15966k;
        AbstractC10379bz0.m10862n(interfaceC2015cR);
        return interfaceC2015cR.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        InterfaceC2015cR interfaceC2015cR = this.f15152b.f15966k;
        AbstractC10379bz0.m10862n(interfaceC2015cR);
        return interfaceC2015cR.getDensity();
    }
}
