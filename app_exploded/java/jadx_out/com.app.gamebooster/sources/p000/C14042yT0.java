package p000;

/* renamed from: yT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14042yT0 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C14042yT0 f61166c = new C14042yT0(QT0.f12489a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC10379bz0.m10865q(jArr, "<this>");
        return jArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C13391uT0 c13391uT0 = (C13391uT0) obj;
        AbstractC10379bz0.m10865q(c13391uT0, "builder");
        long mo2202r = interfaceC7519kC.mo2202r(this.f11934b, i);
        c13391uT0.mo4984b(c13391uT0.mo4985d() + 1);
        long[] jArr = c13391uT0.f58456a;
        int i2 = c13391uT0.f58457b;
        c13391uT0.f58457b = i2 + 1;
        jArr[i2] = mo2202r;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC10379bz0.m10865q(jArr, "<this>");
        C13391uT0 c13391uT0 = new C13391uT0();
        c13391uT0.f58456a = jArr;
        c13391uT0.f58457b = jArr.length;
        c13391uT0.mo4984b(10);
        return c13391uT0;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new long[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        long[] jArr = (long[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3510g(this.f11934b, i2, jArr[i2]);
        }
    }
}
