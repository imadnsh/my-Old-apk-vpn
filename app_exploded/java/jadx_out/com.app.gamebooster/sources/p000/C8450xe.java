package p000;

import android.window.OnBackInvokedCallback;

/* renamed from: xe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8450xe implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f60495a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC13254te0 f60496b;

    public /* synthetic */ C8450xe(InterfaceC13254te0 interfaceC13254te0, int i) {
        this.f60495a = i;
        this.f60496b = interfaceC13254te0;
    }

    public final void onBackInvoked() {
        switch (this.f60495a) {
            case 0:
                InterfaceC13254te0 interfaceC13254te0 = this.f60496b;
                if (interfaceC13254te0 != null) {
                    interfaceC13254te0.invoke();
                    break;
                }
                break;
            default:
                InterfaceC13254te0 interfaceC13254te02 = this.f60496b;
                AbstractC10379bz0.m10865q(interfaceC13254te02, "$onBackInvoked");
                interfaceC13254te02.invoke();
                break;
        }
    }
}
