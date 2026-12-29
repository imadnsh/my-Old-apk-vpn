package p000;

/* renamed from: Wv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1520Wv extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C1520Wv f17286c = new C1520Wv(C6398cw.f42898a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC10379bz0.m10865q(cArr, "<this>");
        return cArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C1323Tv c1323Tv = (C1323Tv) obj;
        AbstractC10379bz0.m10865q(c1323Tv, "builder");
        char mo2190f = interfaceC7519kC.mo2190f(this.f11934b, i);
        c1323Tv.mo4984b(c1323Tv.mo4985d() + 1);
        char[] cArr = c1323Tv.f15080a;
        int i2 = c1323Tv.f15081b;
        c1323Tv.f15081b = i2 + 1;
        cArr[i2] = mo2190f;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC10379bz0.m10865q(cArr, "<this>");
        C1323Tv c1323Tv = new C1323Tv();
        c1323Tv.f15080a = cArr;
        c1323Tv.f15081b = cArr.length;
        c1323Tv.mo4984b(10);
        return c1323Tv;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new char[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        char[] cArr = (char[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(cArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3503C(this.f11934b, i2, cArr[i2]);
        }
    }
}
