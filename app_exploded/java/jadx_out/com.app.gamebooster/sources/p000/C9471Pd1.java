package p000;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* renamed from: Pd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9471Pd1 {

    /* renamed from: a */
    public static final C9471Pd1 f11725a = new C9471Pd1();

    /* renamed from: a */
    public final OnBackInvokedCallback m5657a(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onBackInvoked");
        return new C8450xe(interfaceC13254te0, 1);
    }

    /* renamed from: b */
    public final void m5658b(Object obj, int i, Object obj2) {
        AbstractC10379bz0.m10865q(obj, "dispatcher");
        AbstractC10379bz0.m10865q(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: c */
    public final void m5659c(Object obj, Object obj2) {
        AbstractC10379bz0.m10865q(obj, "dispatcher");
        AbstractC10379bz0.m10865q(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
