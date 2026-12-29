package p000;

/* renamed from: yh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14079yh2 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C14079yh2 f61343c = new C14079yh2(C14241zh2.f61945a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        byte[] bArr = ((C13754wh2) obj).f59891a;
        AbstractC10379bz0.m10865q(bArr, "$this$collectionSize");
        return bArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C13917xh2 c13917xh2 = (C13917xh2) obj;
        AbstractC10379bz0.m10865q(c13917xh2, "builder");
        byte mo2181E = interfaceC7519kC.mo2188e(this.f11934b, i).mo2181E();
        c13917xh2.mo4984b(c13917xh2.mo4985d() + 1);
        byte[] bArr = c13917xh2.f60519a;
        int i2 = c13917xh2.f60520b;
        c13917xh2.f60520b = i2 + 1;
        bArr[i2] = mo2181E;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        byte[] bArr = ((C13754wh2) obj).f59891a;
        AbstractC10379bz0.m10865q(bArr, "$this$toBuilder");
        C13917xh2 c13917xh2 = new C13917xh2();
        c13917xh2.f60519a = bArr;
        c13917xh2.f60520b = bArr.length;
        c13917xh2.mo4984b(10);
        return c13917xh2;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new C13754wh2(new byte[0]);
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        byte[] bArr = ((C13754wh2) obj).f59891a;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3518s(this.f11934b, i2).mo3399h(bArr[i2]);
        }
    }
}
