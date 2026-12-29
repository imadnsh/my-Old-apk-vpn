package p000;

/* renamed from: BD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0081BD extends C0146CD {

    /* renamed from: e */
    public final XI1 f916e;

    /* renamed from: f */
    public final XI1 f917f;

    /* renamed from: g */
    public final float[] f918g;

    public C0081BD(XI1 xi1, XI1 xi12) {
        super(xi12, xi1, xi12, null);
        float[] m34156J;
        this.f916e = xi1;
        this.f917f = xi12;
        float[] fArr = (float[]) C0941O5.f10637c.f10640b;
        Gs2 gs2 = xi1.f17566d;
        float[] fArr2 = xi1.f17571i;
        Gs2 gs22 = xi12.f17566d;
        float[] fArr3 = xi12.f17572j;
        if (AbstractC13032sC2.m34188l(gs2, gs22)) {
            m34156J = AbstractC13032sC2.m34156J(fArr3, fArr2);
        } else {
            float[] m2804a = gs2.m2804a();
            float[] m2804a2 = gs22.m2804a();
            Gs2 gs23 = AbstractC10369bv2.f22153d;
            m34156J = AbstractC13032sC2.m34156J(AbstractC13032sC2.m34188l(gs22, gs23) ? fArr3 : AbstractC13032sC2.m34152F(AbstractC13032sC2.m34156J(AbstractC13032sC2.m34186j(fArr, m2804a2, new float[]{0.964212f, 1.0f, 0.825188f}), xi12.f17571i)), AbstractC13032sC2.m34188l(gs2, gs23) ? fArr2 : AbstractC13032sC2.m34156J(AbstractC13032sC2.m34186j(fArr, m2804a, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f918g = m34156J;
    }

    @Override // p000.C0146CD
    /* renamed from: a */
    public final long mo121a(long j) {
        float m36414h = C8604zz.m36414h(j);
        float m36413g = C8604zz.m36413g(j);
        float m36411e = C8604zz.m36411e(j);
        float m36410d = C8604zz.m36410d(j);
        TI1 ti1 = this.f916e.f17578p;
        float mo5718c = (float) ti1.mo5718c(m36414h);
        float mo5718c2 = (float) ti1.mo5718c(m36413g);
        float mo5718c3 = (float) ti1.mo5718c(m36411e);
        float[] fArr = this.f918g;
        float f = (fArr[6] * mo5718c3) + (fArr[3] * mo5718c2) + (fArr[0] * mo5718c);
        float f2 = (fArr[7] * mo5718c3) + (fArr[4] * mo5718c2) + (fArr[1] * mo5718c);
        float f3 = (fArr[8] * mo5718c3) + (fArr[5] * mo5718c2) + (fArr[2] * mo5718c);
        XI1 xi1 = this.f917f;
        float mo5718c4 = (float) xi1.f17575m.mo5718c(f);
        TI1 ti12 = xi1.f17575m;
        return AbstractC14007yB2.m36026d(mo5718c4, (float) ti12.mo5718c(f2), (float) ti12.mo5718c(f3), m36410d, xi1);
    }
}
