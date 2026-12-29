package p000;

/* renamed from: uV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8240uV extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C8240uV f58485c = new C8240uV(C8574zV.f61850a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC10379bz0.m10865q(dArr, "<this>");
        return dArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C7962qV c7962qV = (C7962qV) obj;
        AbstractC10379bz0.m10865q(c7962qV, "builder");
        double mo2182F = interfaceC7519kC.mo2182F(this.f11934b, i);
        c7962qV.mo4984b(c7962qV.mo4985d() + 1);
        double[] dArr = c7962qV.f55619a;
        int i2 = c7962qV.f55620b;
        c7962qV.f55620b = i2 + 1;
        dArr[i2] = mo2182F;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC10379bz0.m10865q(dArr, "<this>");
        C7962qV c7962qV = new C7962qV();
        c7962qV.f55619a = dArr;
        c7962qV.f55620b = dArr.length;
        c7962qV.mo4984b(10);
        return c7962qV;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new double[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        double[] dArr = (double[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(dArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3513l(this.f11934b, i2, dArr[i2]);
        }
    }
}
