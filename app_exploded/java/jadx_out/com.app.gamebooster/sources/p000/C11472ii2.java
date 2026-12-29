package p000;

/* renamed from: ii2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11472ii2 extends AbstractC9499Pr1 {

    /* renamed from: c */
    public static final C11472ii2 f47275c = new C11472ii2(C11635ji2.f50276a);

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        int[] iArr = ((C11146gi2) obj).f45776a;
        AbstractC10379bz0.m10865q(iArr, "$this$collectionSize");
        return iArr.length;
    }

    @Override // p000.AbstractC7995qz, p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        C11309hi2 c11309hi2 = (C11309hi2) obj;
        AbstractC10379bz0.m10865q(c11309hi2, "builder");
        int mo2195j = interfaceC7519kC.mo2188e(this.f11934b, i).mo2195j();
        c11309hi2.mo4984b(c11309hi2.mo4985d() + 1);
        int[] iArr = c11309hi2.f46527a;
        int i2 = c11309hi2.f46528b;
        c11309hi2.f46528b = i2 + 1;
        iArr[i2] = mo2195j;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        int[] iArr = ((C11146gi2) obj).f45776a;
        AbstractC10379bz0.m10865q(iArr, "$this$toBuilder");
        C11309hi2 c11309hi2 = new C11309hi2();
        c11309hi2.f46527a = iArr;
        c11309hi2.f46528b = iArr.length;
        c11309hi2.mo4984b(10);
        return c11309hi2;
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: j */
    public final Object mo5208j() {
        return new C11146gi2(new int[0]);
    }

    @Override // p000.AbstractC9499Pr1
    /* renamed from: k */
    public final void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i) {
        int[] iArr = ((C11146gi2) obj).f45776a;
        AbstractC10379bz0.m10865q(interfaceC7592lC, "encoder");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7592lC.mo3518s(this.f11934b, i2).mo3394D(iArr[i2]);
        }
    }
}
