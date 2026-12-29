package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RY0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f13205a;

    /* renamed from: b */
    public final VY0 f13206b;

    /* renamed from: c */
    public final C13140su1 f13207c;

    /* renamed from: d */
    public final C7471jS f13208d;

    public /* synthetic */ RY0(VY0 vy0, C13140su1 c13140su1, C7471jS c7471jS, int i) {
        this.f13205a = i;
        this.f13206b = vy0;
        this.f13207c = c13140su1;
        this.f13208d = c7471jS;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f13205a) {
            case 0:
                VY0 vy0 = this.f13206b;
                C14038yR0 c14038yR0 = (C14038yR0) ((C0834MR) vy0.f16319a.f987a).f9334a;
                RY0 ry0 = new RY0(vy0, this.f13207c, this.f13208d, 2);
                c14038yR0.getClass();
                return new C13387uR0(c14038yR0, ry0);
            case 1:
                VY0 vy02 = this.f13206b;
                C14038yR0 c14038yR02 = (C14038yR0) ((C0834MR) vy02.f16319a.f987a).f9334a;
                RY0 ry02 = new RY0(vy02, this.f13207c, this.f13208d, 3);
                c14038yR02.getClass();
                return new C13387uR0(c14038yR02, ry02);
            case 2:
                VY0 vy03 = this.f13206b;
                BL0 bl0 = vy03.f16319a;
                AbstractC0392G m7665a = vy03.m7665a((InterfaceC7602lM) bl0.f989c);
                AbstractC10379bz0.m10862n(m7665a);
                InterfaceC0107Bd interfaceC0107Bd = (InterfaceC0107Bd) ((C0834MR) bl0.f987a).f9338e;
                AbstractC13206tI0 returnType = this.f13208d.getReturnType();
                AbstractC10379bz0.m10864p(returnType, "getReturnType(...)");
                return (AbstractC0682KD) interfaceC0107Bd.mo703q(m7665a, this.f13207c, returnType);
            default:
                VY0 vy04 = this.f13206b;
                BL0 bl02 = vy04.f16319a;
                AbstractC0392G m7665a2 = vy04.m7665a((InterfaceC7602lM) bl02.f989c);
                AbstractC10379bz0.m10862n(m7665a2);
                InterfaceC0107Bd interfaceC0107Bd2 = (InterfaceC0107Bd) ((C0834MR) bl02.f987a).f9338e;
                AbstractC13206tI0 returnType2 = this.f13208d.getReturnType();
                AbstractC10379bz0.m10864p(returnType2, "getReturnType(...)");
                return (AbstractC0682KD) interfaceC0107Bd2.mo704x(m7665a2, this.f13207c, returnType2);
        }
    }
}
