package p000;

/* renamed from: wf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13747wf1 extends S80 {

    /* renamed from: e */
    public static final C13747wf1 f59853e;

    /* renamed from: f */
    public static final C13747wf1 f59854f;

    /* renamed from: g */
    public static final C13747wf1 f59855g;

    /* renamed from: h */
    public static final C13747wf1 f59856h;

    /* renamed from: d */
    public final /* synthetic */ int f59857d;

    static {
        int i = 1;
        f59853e = new C13747wf1(i, 2, 0);
        int i2 = 1;
        f59854f = new C13747wf1(i2, i2, 1);
        f59855g = new C13747wf1(i, 2, 2);
        int i3 = 1;
        f59856h = new C13747wf1(i3, i3, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13747wf1(int i, int i2, int i3) {
        super(i, i2, 1, (byte) 0);
        this.f59857d = i3;
    }

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        switch (this.f59857d) {
            case 0:
                Object invoke = ((InterfaceC13254te0) c0997Ow.m5449f(0)).invoke();
                C1009P7 c1009p7 = (C1009P7) c0997Ow.m5449f(1);
                int m5448e = c0997Ow.m5448e(0);
                c1009p7.getClass();
                c11602jW1.m31561U(c11602jW1.m31564c(c1009p7), invoke);
                interfaceC8521yh.mo242f(m5448e, invoke);
                interfaceC8521yh.mo248n(invoke);
                break;
            case 1:
                C1009P7 c1009p72 = (C1009P7) c0997Ow.m5449f(0);
                int m5448e2 = c0997Ow.m5448e(0);
                interfaceC8521yh.mo252r();
                c1009p72.getClass();
                interfaceC8521yh.mo247m(m5448e2, c11602jW1.m31544D(c11602jW1.m31564c(c1009p72)));
                break;
            case 2:
                Object m5449f = c0997Ow.m5449f(0);
                C1009P7 c1009p73 = (C1009P7) c0997Ow.m5449f(1);
                int m5448e3 = c0997Ow.m5448e(0);
                if (m5449f instanceof C13692wG1) {
                    C13692wG1 c13692wG1 = (C13692wG1) m5449f;
                    c13366uG1.f58320e.m8107b(c13692wG1);
                    c13366uG1.f58319d.m5519a(c13692wG1);
                }
                Object m31551K = c11602jW1.m31551K(c11602jW1.m31564c(c1009p73), m5448e3, m5449f);
                if (!(m31551K instanceof C13692wG1)) {
                    if (m31551K instanceof ND1) {
                        ((ND1) m31551K).m4906d();
                        break;
                    }
                } else {
                    c13366uG1.m34868e((C13692wG1) m31551K);
                    break;
                }
                break;
            default:
                Object m5449f2 = c0997Ow.m5449f(0);
                int m5448e4 = c0997Ow.m5448e(0);
                if (m5449f2 instanceof C13692wG1) {
                    C13692wG1 c13692wG12 = (C13692wG1) m5449f2;
                    c13366uG1.f58320e.m8107b(c13692wG12);
                    c13366uG1.f58319d.m5519a(c13692wG12);
                }
                Object m31551K2 = c11602jW1.m31551K(c11602jW1.f50063t, m5448e4, m5449f2);
                if (!(m31551K2 instanceof C13692wG1)) {
                    if (m31551K2 instanceof ND1) {
                        ((ND1) m31551K2).m4906d();
                        break;
                    }
                } else {
                    c13366uG1.m34868e((C13692wG1) m31551K2);
                    break;
                }
                break;
        }
    }

    @Override // p000.S80
    /* renamed from: e */
    public C1009P7 mo6662e(C0997Ow c0997Ow) {
        switch (this.f59857d) {
            case 0:
                return (C1009P7) c0997Ow.m5449f(1);
            case 1:
                return (C1009P7) c0997Ow.m5449f(0);
            default:
                return super.mo6662e(c0997Ow);
        }
    }
}
