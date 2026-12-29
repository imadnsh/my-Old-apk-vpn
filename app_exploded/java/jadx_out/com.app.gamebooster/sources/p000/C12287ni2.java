package p000;

/* renamed from: ni2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12287ni2 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C12287ni2 f53404c = new C12287ni2(C12452oi2.f54233a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        long[] jArr = ((C11961li2) obj).f51760a;
        AbstractC10379bz0.m10865q(jArr, "$this$collectionSize");
        return jArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C12124mi2 c12124mi2 = (C12124mi2) obj;
        AbstractC10379bz0.m10865q(c12124mi2, "builder");
        long mo2198m = interfaceC7519kC.mo2188e(this.f11934b, i).mo2198m();
        c12124mi2.mo4984b(c12124mi2.mo4985d() + 1);
        long[] jArr = c12124mi2.f52651a;
        int i2 = c12124mi2.f52652b;
        c12124mi2.f52652b = i2 + 1;
        jArr[i2] = mo2198m;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        long[] jArr = ((C11961li2) obj).f51760a;
        AbstractC10379bz0.m10865q(jArr, "$this$toBuilder");
        C12124mi2 c12124mi2 = new C12124mi2();
        c12124mi2.f52651a = jArr;
        c12124mi2.f52652b = jArr.length;
        c12124mi2.mo4984b(10);
        return c12124mi2;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new C11961li2(new long[0]);
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        long[] jArr = ((C11961li2) obj).f51760a;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3518s(this.f11934b, i2).mo3402r(jArr[i2]);
        }
    }
}
