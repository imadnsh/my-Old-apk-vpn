package p000;

/* renamed from: zr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8596zr extends AbstractC9807Vj1 implements InterfaceC9753Uj1 {

    /* renamed from: h */
    public final C8330vr f62059h;

    /* renamed from: i */
    public final C10251bA2 f62060i;

    /* renamed from: j */
    public final C1320Ts f62061j;

    /* renamed from: k */
    public C12814qu1 f62062k;

    /* renamed from: l */
    public C6760iS f62063l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8596zr(C9576Rc0 c9576Rc0, C14038yR0 c14038yR0, InterfaceC12998s11 interfaceC12998s11, C12814qu1 c12814qu1, C8330vr c8330vr) {
        super(interfaceC12998s11, c9576Rc0);
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        this.f62059h = c8330vr;
        C13955xu1 c13955xu1 = c12814qu1.f55847d;
        AbstractC10379bz0.m10864p(c13955xu1, "getStrings(...)");
        C13792wu1 c13792wu1 = c12814qu1.f55848e;
        AbstractC10379bz0.m10864p(c13792wu1, "getQualifiedNames(...)");
        AbstractC10379bz0.m10865q(c13955xu1, "strings");
        AbstractC10379bz0.m10865q(c13792wu1, "qualifiedNames");
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21691a = c13955xu1;
        c10251bA2.f21692b = c13792wu1;
        this.f62060i = c10251bA2;
        this.f62061j = new C1320Ts(c12814qu1, c10251bA2, c8330vr, new C0824MH(this, 2));
        this.f62062k = c12814qu1;
    }

    /* renamed from: I0 */
    public final void m36359I0(C0834MR c0834mr) {
        AbstractC10379bz0.m10865q(c0834mr, "components");
        C12814qu1 c12814qu1 = this.f62062k;
        if (c12814qu1 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f62062k = null;
        C12488ou1 c12488ou1 = c12814qu1.f55849f;
        AbstractC10379bz0.m10864p(c12488ou1, "getPackage(...)");
        this.f62063l = new C6760iS(this, c12488ou1, this.f62060i, this.f62059h, null, c0834mr, "scope of " + this, new C6733i2(this, 10));
    }

    @Override // p000.AbstractC9807Vj1, p000.AbstractC7670mM, p000.AbstractC0000A
    public final String toString() {
        return "builtins package fragment for " + this.f16453f + " from " + AbstractC0557IR.m3549j(this);
    }

    @Override // p000.InterfaceC9753Uj1
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo7405y() {
        C6760iS c6760iS = this.f62063l;
        if (c6760iS != null) {
            return c6760iS;
        }
        AbstractC10379bz0.m10851d0("_memberScope");
        throw null;
    }
}
