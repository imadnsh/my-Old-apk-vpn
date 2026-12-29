package p000;

/* renamed from: Wy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1523Wy extends AbstractC8140t0 {

    /* renamed from: h */
    public final C12411oS1 f17330h;

    /* renamed from: i */
    public final C13477uy0 f17331i;

    /* renamed from: j */
    public final /* synthetic */ int f17332j;

    public C1523Wy(InterfaceC13460us1 interfaceC13460us1, C12411oS1 c12411oS1, C13477uy0 c13477uy0, int i) {
        this.f17332j = i;
        AbstractC10379bz0.m10865q(interfaceC13460us1, "producer");
        this.f17330h = c12411oS1;
        this.f17331i = c13477uy0;
        AbstractC12602pe0.m33331F();
        this.f57492a = c12411oS1.f2892f;
        AbstractC12602pe0.m33331F();
        c13477uy0.mo3613g(c12411oS1);
        AbstractC12602pe0.m33331F();
        interfaceC13460us1.mo1850b(new C0807M1(this, 0), c12411oS1);
    }

    @Override // p000.AbstractC8140t0
    /* renamed from: b */
    public void mo8092b(Object obj) {
        switch (this.f17332j) {
            case 0:
                C0025AN.m164h((C0025AN) obj);
                break;
        }
    }

    @Override // p000.AbstractC8140t0, p000.InterfaceC0890NJ
    public final boolean close() {
        if (!super.close()) {
            return false;
        }
        if (m34533f()) {
            return true;
        }
        C13477uy0 c13477uy0 = this.f17331i;
        C12411oS1 c12411oS1 = this.f17330h;
        c13477uy0.mo3615i(c12411oS1);
        c12411oS1.m1590e();
        return true;
    }

    @Override // p000.AbstractC8140t0, p000.InterfaceC0890NJ
    public Object getResult() {
        switch (this.f17332j) {
            case 0:
                return C0025AN.m163g((C0025AN) super.getResult());
            default:
                return super.getResult();
        }
    }

    /* renamed from: m */
    public final void m8093m(Object obj, int i, InterfaceC13623vs1 interfaceC13623vs1) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        boolean m31763a = AbstractC7491jm.m31763a(i);
        if (m34537j(obj, m31763a, ((C0249Dm) interfaceC13623vs1).f2892f) && m31763a) {
            this.f17331i.mo3611e(this.f17330h);
        }
    }
}
