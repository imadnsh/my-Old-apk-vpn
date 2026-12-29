package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;

/* renamed from: ic1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11453ic1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C11127gc1 f47209i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11453ic1(C11127gc1 c11127gc1) {
        super(0);
        this.f47209i = c11127gc1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C11127gc1 c11127gc1 = this.f47209i;
        InterfaceC9598Rn0 interfaceC9598Rn0 = c11127gc1.f45691c;
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) c11127gc1.f45689a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        ((NotificationRestoreWorkManager) interfaceC9598Rn0).m25006a(context, false);
        C13243ta1 c13243ta1 = C13243ta1.f57823a;
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context2);
        c13243ta1.getClass();
        c11127gc1.m29799n(C13243ta1.m34654a(context2, null));
        return Ti2.f14964a;
    }
}
