package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FM0 extends C14217zZ1 {

    /* renamed from: d */
    public final InterfaceC8489yF f4181d;

    public FM0(InterfaceC0481HG interfaceC0481HG, Function2 function2) {
        super(interfaceC0481HG, false);
        this.f4181d = AbstractC10369bv2.m10795q(this, this, function2);
    }

    @Override // p000.C12209nB0
    /* renamed from: Z */
    public final void mo2257Z() {
        try {
            AbstractC12602pe0.m33343R(AbstractC10369bv2.m10803y(this.f4181d), Ti2.f14964a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).f51160a;
            }
            resumeWith(AbstractC13426uh0.m34972o(th));
            throw th;
        }
    }
}
