package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XM0 extends AbstractC11039g11 implements InterfaceC0882NC, InterfaceC8938Fh0, InterfaceC0620JQ {

    /* renamed from: a */
    public C1078Q9 f17625a;

    /* renamed from: b */
    public C10768eN0 f17626b;

    /* renamed from: c */
    public C12694q82 f17627c;

    /* renamed from: d */
    public final C9433Ol1 f17628d = AbstractC11621je0.m31648I(null);

    public XM0(C1078Q9 c1078q9, C10768eN0 c10768eN0, C12694q82 c12694q82) {
        this.f17625a = c1078q9;
        this.f17626b = c10768eN0;
        this.f17627c = c12694q82;
    }

    @Override // p000.InterfaceC8938Fh0
    /* renamed from: A */
    public final void mo2338A(AbstractC11715k91 abstractC11715k91) {
        this.f17628d.setValue(abstractC11715k91);
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        C1078Q9 c1078q9 = this.f17625a;
        if (c1078q9.f12276a != null) {
            AbstractC13634vw0.m35246c("Expected textInputModifierNode to be null");
        }
        c1078q9.f12276a = this;
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        this.f17625a.m5926k(this);
    }
}
