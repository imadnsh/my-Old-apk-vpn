package p000;

/* renamed from: Yr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1646Yr extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C1646Yr f18852c = new C1646Yr(C6721hs.f46633a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC10379bz0.m10865q(bArr, "<this>");
        return bArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C1319Tr c1319Tr = (C1319Tr) obj;
        AbstractC10379bz0.m10865q(c1319Tr, "builder");
        byte mo2192h = interfaceC7519kC.mo2192h(this.f11934b, i);
        c1319Tr.mo4984b(c1319Tr.mo4985d() + 1);
        byte[] bArr = c1319Tr.f15018a;
        int i2 = c1319Tr.f15019b;
        c1319Tr.f15019b = i2 + 1;
        bArr[i2] = mo2192h;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC10379bz0.m10865q(bArr, "<this>");
        C1319Tr c1319Tr = new C1319Tr();
        c1319Tr.f15018a = bArr;
        c1319Tr.f15019b = bArr.length;
        c1319Tr.mo4984b(10);
        return c1319Tr;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new byte[0];
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        AbstractC10379bz0.m10865q(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3514m(this.f11934b, i2, bArr[i2]);
        }
    }
}
