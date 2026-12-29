package p000;

/* renamed from: rx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12985rx0 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C12985rx0 f56571c = new C12985rx0(C8916Ex0.f3867a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC10379bz0.m10865q(iArr, "<this>");
        return iArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C12330nx0 c12330nx0 = (C12330nx0) obj;
        AbstractC10379bz0.m10865q(c12330nx0, "builder");
        int mo2197l = interfaceC7519kC.mo2197l(this.f11934b, i);
        c12330nx0.mo4984b(c12330nx0.mo4985d() + 1);
        int[] iArr = c12330nx0.f53645a;
        int i2 = c12330nx0.f53646b;
        c12330nx0.f53646b = i2 + 1;
        iArr[i2] = mo2197l;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC10379bz0.m10865q(iArr, "<this>");
        C12330nx0 c12330nx0 = new C12330nx0();
        c12330nx0.f53645a = iArr;
        c12330nx0.f53646b = iArr.length;
        c12330nx0.mo4984b(10);
        return c12330nx0;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new int[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        int[] iArr = (int[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3502B(i2, iArr[i2], this.f11934b);
        }
    }
}
