package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: LK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0760LK implements InterfaceC11808km0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f8624a;

    /* renamed from: b */
    public final Object f8625b;

    /* renamed from: c */
    public C8875Ec1 f8626c;

    public C0760LK(InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_application");
        this.f8624a = interfaceC9864Wl0;
        this.f8625b = new Object();
    }

    /* renamed from: a */
    public final C8875Ec1 m4331a() {
        if (this.f8626c == null) {
            synchronized (this.f8625b) {
                if (this.f8626c == null) {
                    C12938rh1 c12938rh1 = new C12938rh1();
                    Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f8624a).f38468e;
                    AbstractC10379bz0.m10862n(context);
                    this.f8626c = new C8875Ec1(c12938rh1, context, 0, 4, null);
                }
            }
        }
        C8875Ec1 c8875Ec1 = this.f8626c;
        AbstractC10379bz0.m10862n(c8875Ec1);
        return c8875Ec1;
    }
}
