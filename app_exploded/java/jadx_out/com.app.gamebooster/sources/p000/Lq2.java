package p000;

import com.app.gamebooster.SoftrouterService;
import io.sentry.android.core.AbstractC6925S;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Lq2 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Nq2 f8977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8977f = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Lq2(this.f8977f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Lq2 lq2 = (Lq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        lq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        StringBuilder sb;
        C13781wq2 c13781wq2 = C13781wq2.f59991a;
        Nq2 nq2 = this.f8977f;
        C7496jr c7496jr = nq2.f10477i;
        InterfaceC12311nq2 interfaceC12311nq2 = nq2.f10469a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            InterfaceC12348o30 interfaceC12348o30 = nq2.f10470b.f11345a;
            SoftrouterService.stopClient();
            try {
                ((SoftrouterService) interfaceC12311nq2).m16022a();
            } catch (Throwable th) {
                th = th;
                sb = new StringBuilder("closeTunFd() error: ");
                sb.append(th);
                AbstractC6925S.m30751h("Softrouter service", sb.toString());
                c7496jr.mo30060l(c13781wq2);
                return Ti2.f14964a;
            }
        } catch (Throwable th2) {
            try {
                AbstractC6925S.m30751h("Softrouter service", "Error stopping client: " + th2);
                try {
                    ((SoftrouterService) interfaceC12311nq2).m16022a();
                } catch (Throwable th3) {
                    th = th3;
                    sb = new StringBuilder("closeTunFd() error: ");
                    sb.append(th);
                    AbstractC6925S.m30751h("Softrouter service", sb.toString());
                    c7496jr.mo30060l(c13781wq2);
                    return Ti2.f14964a;
                }
            } catch (Throwable th4) {
                try {
                    ((SoftrouterService) interfaceC12311nq2).m16022a();
                } catch (Throwable th5) {
                    AbstractC6925S.m30751h("Softrouter service", "closeTunFd() error: " + th5);
                }
                c7496jr.mo30060l(c13781wq2);
                throw th4;
            }
        }
        c7496jr.mo30060l(c13781wq2);
        return Ti2.f14964a;
    }
}
