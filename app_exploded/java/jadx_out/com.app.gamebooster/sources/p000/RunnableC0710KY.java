package p000;

import com.ironsource.C3360E1;
import com.ironsource.InterfaceC3333Ca;

/* renamed from: KY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0710KY implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f8029a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC3333Ca f8030b;

    public /* synthetic */ RunnableC0710KY(InterfaceC3333Ca interfaceC3333Ca, int i) {
        this.f8029a = i;
        this.f8030b = interfaceC3333Ca;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8029a) {
            case 0:
                C3360E1.m18179d(this.f8030b);
                break;
            default:
                C3360E1.m18178c(this.f8030b);
                break;
        }
    }
}
