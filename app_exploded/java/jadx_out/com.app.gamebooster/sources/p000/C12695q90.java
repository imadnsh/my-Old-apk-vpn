package p000;

/* renamed from: q90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12695q90 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C12695q90 f55364c = new C12695q90(C13184t90.f57583a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC10379bz0.m10865q(fArr, "<this>");
        return fArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C12040m90 c12040m90 = (C12040m90) obj;
        AbstractC10379bz0.m10865q(c12040m90, "builder");
        float mo2207w = interfaceC7519kC.mo2207w(this.f11934b, i);
        c12040m90.mo4984b(c12040m90.mo4985d() + 1);
        float[] fArr = c12040m90.f52155a;
        int i2 = c12040m90.f52156b;
        c12040m90.f52156b = i2 + 1;
        fArr[i2] = mo2207w;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC10379bz0.m10865q(fArr, "<this>");
        C12040m90 c12040m90 = new C12040m90();
        c12040m90.f52155a = fArr;
        c12040m90.f52156b = fArr.length;
        c12040m90.mo4984b(10);
        return c12040m90;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new float[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        float[] fArr = (float[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(fArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3504F(this.f11934b, i2, fArr[i2]);
        }
    }
}
