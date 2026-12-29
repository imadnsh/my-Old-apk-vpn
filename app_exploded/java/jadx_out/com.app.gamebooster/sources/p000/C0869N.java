package p000;

import java.util.List;

/* renamed from: N */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C0869N implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f9818a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0935O f9819b;

    public /* synthetic */ C0869N(AbstractC0935O abstractC0935O, int i) {
        this.f9818a = i;
        this.f9819b = abstractC0935O;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f9818a;
        AbstractC0935O abstractC0935O = this.f9819b;
        switch (i) {
            case 0:
                InterfaceC10139aZ0 mo4951O = abstractC0935O.mo4951O();
                C0463H c0463h = new C0463H(this, 1);
                T10 t10 = Ug2.f15641a;
                if (X10.m8104f(abstractC0935O)) {
                    return X10.m8101c(W10.f16659k, abstractC0935O.toString());
                }
                InterfaceC11466ig2 mo2811o = abstractC0935O.mo2811o();
                if (mo2811o == null) {
                    Ug2.m7388a(12);
                    throw null;
                }
                if (mo4951O == null) {
                    Ug2.m7388a(13);
                    throw null;
                }
                List m7391d = Ug2.m7391d(mo2811o.getParameters());
                C10651dg2.f43522b.getClass();
                return AbstractC11621je0.m31658S(C10651dg2.f43523c, mo2811o, m7391d, false, mo4951O, c0463h);
            case 1:
                return new C8698Aw0(abstractC0935O.mo4951O());
            default:
                return new C11251hK0(abstractC0935O);
        }
    }
}
