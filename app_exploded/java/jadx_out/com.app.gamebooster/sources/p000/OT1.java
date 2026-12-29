package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OT1 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final OT1 f10911c = new OT1(RT1.f13137a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC10379bz0.m10865q(sArr, "<this>");
        return sArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        NT1 nt1 = (NT1) obj;
        AbstractC10379bz0.m10865q(nt1, "builder");
        short mo2208y = interfaceC7519kC.mo2208y(this.f11934b, i);
        nt1.mo4984b(nt1.mo4985d() + 1);
        short[] sArr = nt1.f10148a;
        int i2 = nt1.f10149b;
        nt1.f10149b = i2 + 1;
        sArr[i2] = mo2208y;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC10379bz0.m10865q(sArr, "<this>");
        NT1 nt1 = new NT1();
        nt1.f10148a = sArr;
        nt1.f10149b = sArr.length;
        nt1.mo4984b(10);
        return nt1;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new short[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        short[] sArr = (short[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3515o(this.f11934b, i2, sArr[i2]);
        }
    }
}
