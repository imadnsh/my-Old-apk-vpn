package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: fR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10939fR0 implements InterfaceC9702Tl0 {

    /* renamed from: a */
    public final /* synthetic */ C10449cR0 f44973a;

    public C10939fR0(C10449cR0 c10449cR0) {
        this.f44973a = c10449cR0;
    }

    @Override // p000.InterfaceC9702Tl0
    /* renamed from: a */
    public final void mo77a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        if (activity instanceof PermissionsActivity) {
            return;
        }
        C10449cR0 c10449cR0 = this.f44973a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10449cR0.f22499b).m24996f(this);
        C10449cR0.m11039c(c10449cR0, activity);
    }

    @Override // p000.InterfaceC9702Tl0
    public final void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }
}
