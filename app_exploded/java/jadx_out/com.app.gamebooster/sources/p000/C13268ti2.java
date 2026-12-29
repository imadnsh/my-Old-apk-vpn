package p000;

/* renamed from: ti2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13268ti2 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C13268ti2 f57951c = new C13268ti2(C13431ui2.f58621a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        short[] sArr = ((C12942ri2) obj).f56392a;
        AbstractC10379bz0.m10865q(sArr, "$this$collectionSize");
        return sArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C13105si2 c13105si2 = (C13105si2) obj;
        AbstractC10379bz0.m10865q(c13105si2, "builder");
        short mo2200p = interfaceC7519kC.mo2188e(this.f11934b, i).mo2200p();
        c13105si2.mo4984b(c13105si2.mo4985d() + 1);
        short[] sArr = c13105si2.f57173a;
        int i2 = c13105si2.f57174b;
        c13105si2.f57174b = i2 + 1;
        sArr[i2] = mo2200p;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        short[] sArr = ((C12942ri2) obj).f56392a;
        AbstractC10379bz0.m10865q(sArr, "$this$toBuilder");
        C13105si2 c13105si2 = new C13105si2();
        c13105si2.f57173a = sArr;
        c13105si2.f57174b = sArr.length;
        c13105si2.mo4984b(10);
        return c13105si2;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new C12942ri2(new short[0]);
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        short[] sArr = ((C12942ri2) obj).f56392a;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3518s(this.f11934b, i2).mo3406w(sArr[i2]);
        }
    }
}
