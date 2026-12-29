package p000;

/* renamed from: tM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C13215tM1 extends AbstractC7931q0 implements InterfaceC1345UG {

    /* renamed from: d */
    public final InterfaceC8489yF f57676d;

    public C13215tM1(InterfaceC8489yF interfaceC8489yF, InterfaceC0481HG interfaceC0481HG) {
        super(interfaceC0481HG, true);
        this.f57676d = interfaceC8489yF;
    }

    @Override // p000.C12209nB0
    /* renamed from: S */
    public final boolean mo32622S() {
        return true;
    }

    @Override // p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.f57676d;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    /* renamed from: j0 */
    public void mo4764j0() {
    }

    @Override // p000.C12209nB0
    /* renamed from: p */
    public void mo1891p(Object obj) {
        AbstractC12602pe0.m33343R(AbstractC10369bv2.m10803y(this.f57676d), AbstractC11621je0.m31652M(obj));
    }

    @Override // p000.C12209nB0
    /* renamed from: r */
    public void mo1892r(Object obj) {
        this.f57676d.resumeWith(AbstractC11621je0.m31652M(obj));
    }
}
