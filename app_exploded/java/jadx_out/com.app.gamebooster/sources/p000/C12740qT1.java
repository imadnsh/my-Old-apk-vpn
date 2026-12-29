package p000;

/* renamed from: qT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12740qT1 extends AbstractC1990c2 {

    /* renamed from: a */
    public long f55612a;

    /* renamed from: b */
    public C7770nu f55613b;

    @Override // p000.AbstractC1990c2
    /* renamed from: a */
    public final boolean mo10938a(AbstractC1926b2 abstractC1926b2) {
        C12577pT1 c12577pT1 = (C12577pT1) abstractC1926b2;
        if (this.f55612a >= 0) {
            return false;
        }
        long j = c12577pT1.f54837i;
        if (j < c12577pT1.f54838j) {
            c12577pT1.f54838j = j;
        }
        this.f55612a = j;
        return true;
    }

    @Override // p000.AbstractC1990c2
    /* renamed from: b */
    public final InterfaceC8489yF[] mo10939b(AbstractC1926b2 abstractC1926b2) {
        long j = this.f55612a;
        this.f55612a = -1L;
        this.f55613b = null;
        return ((C12577pT1) abstractC1926b2).m33246u(j);
    }
}
