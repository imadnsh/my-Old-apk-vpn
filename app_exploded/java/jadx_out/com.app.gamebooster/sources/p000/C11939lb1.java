package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: lb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11939lb1 implements InterfaceC9702Tl0 {

    /* renamed from: a */
    public final /* synthetic */ C10471cb1 f51660a;

    public C11939lb1(C10471cb1 c10471cb1) {
        this.f51660a = c10471cb1;
    }

    @Override // p000.InterfaceC9702Tl0
    /* renamed from: a */
    public final void mo77a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        if (activity instanceof PermissionsActivity) {
            return;
        }
        C10471cb1 c10471cb1 = this.f51660a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10471cb1.f22620a).m24996f(this);
        C10471cb1.m11066h(c10471cb1, activity);
    }

    @Override // p000.InterfaceC9702Tl0
    public final void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }
}
