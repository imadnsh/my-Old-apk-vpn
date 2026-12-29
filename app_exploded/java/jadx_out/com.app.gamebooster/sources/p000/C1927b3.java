package p000;

import java.util.Map;

/* renamed from: b3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1927b3 implements InterfaceC0966OU {

    /* renamed from: a */
    public final /* synthetic */ int f21634a;

    /* renamed from: b */
    public final /* synthetic */ Object f21635b;

    /* renamed from: c */
    public final /* synthetic */ Object f21636c;

    /* renamed from: d */
    public final /* synthetic */ Object f21637d;

    public /* synthetic */ C1927b3(Object obj, Object obj2, Object obj3, int i) {
        this.f21634a = i;
        this.f21635b = obj;
        this.f21636c = obj2;
        this.f21637d = obj3;
    }

    @Override // p000.InterfaceC0966OU
    public final void dispose() {
        switch (this.f21634a) {
            case 0:
                ((InterfaceC13254te0) this.f21635b).invoke();
                ((XN0) this.f21636c).getLifecycle().mo3079b((C1726a3) this.f21637d);
                break;
            case 1:
                C11930lX1 c11930lX1 = (C11930lX1) this.f21635b;
                Object obj = this.f21636c;
                c11930lX1.remove(obj);
                ((C7969qc) this.f21637d).f55691c.m5139k(obj);
                break;
            case 2:
                ((XN0) this.f21636c).getLifecycle().mo3079b((NN0) this.f21635b);
                InterfaceC11096gO0 interfaceC11096gO0 = (InterfaceC11096gO0) ((YE1) this.f21637d).f18428a;
                if (interfaceC11096gO0 != null) {
                    interfaceC11096gO0.runStopOrDisposeEffect();
                    break;
                }
                break;
            default:
                C12887rL1 c12887rL1 = (C12887rL1) this.f21635b;
                O31 o31 = c12887rL1.f56082b;
                Object obj2 = this.f21636c;
                Object m5139k = o31.m5139k(obj2);
                C13702wL1 c13702wL1 = (C13702wL1) this.f21637d;
                if (m5139k == c13702wL1) {
                    Map map = c12887rL1.f56081a;
                    Map mo1167d = c13702wL1.mo1167d();
                    if (!mo1167d.isEmpty()) {
                        map.put(obj2, mo1167d);
                        break;
                    } else {
                        map.remove(obj2);
                        break;
                    }
                }
                break;
        }
    }

    public C1927b3(XN0 xn0, NN0 nn0, YE1 ye1) {
        this.f21634a = 2;
        this.f21636c = xn0;
        this.f21635b = nn0;
        this.f21637d = ye1;
    }
}
