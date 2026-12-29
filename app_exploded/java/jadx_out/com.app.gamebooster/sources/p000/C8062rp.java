package p000;

/* renamed from: rp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8062rp extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C8062rp f56475c = new C8062rp(C8125sp.f57232a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC10379bz0.m10865q(zArr, "<this>");
        return zArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C7765np c7765np = (C7765np) obj;
        AbstractC10379bz0.m10865q(c7765np, "builder");
        boolean mo2180D = interfaceC7519kC.mo2180D(this.f11934b, i);
        c7765np.mo4984b(c7765np.mo4985d() + 1);
        boolean[] zArr = c7765np.f53462a;
        int i2 = c7765np.f53463b;
        c7765np.f53463b = i2 + 1;
        zArr[i2] = mo2180D;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC10379bz0.m10865q(zArr, "<this>");
        C7765np c7765np = new C7765np();
        c7765np.f53462a = zArr;
        c7765np.f53463b = zArr.length;
        c7765np.mo4984b(10);
        return c7765np;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new boolean[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(zArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3511j(this.f11934b, i2, zArr[i2]);
        }
    }
}
