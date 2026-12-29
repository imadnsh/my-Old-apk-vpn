package p000;

import android.app.Activity;
import android.content.Intent;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.utils.Logger;

/* renamed from: yH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14019yH1 implements InterfaceC9702Tl0 {

    /* renamed from: a */
    public final /* synthetic */ C14181zH1 f60996a;

    /* renamed from: b */
    public final /* synthetic */ String f60997b;

    /* renamed from: c */
    public final /* synthetic */ String f60998c;

    /* renamed from: d */
    public final /* synthetic */ Class f60999d;

    public C14019yH1(C14181zH1 c14181zH1, String str, String str2, Class<?> cls) {
        this.f60996a = c14181zH1;
        this.f60997b = str;
        this.f60998c = str2;
        this.f60999d = cls;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC9702Tl0
    /* renamed from: a */
    public final void mo77a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        if (activity.getClass().equals(PermissionsActivity.class)) {
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f60996a.f61758a).m24996f(this);
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) PermissionsActivity.class);
        intent.setFlags(131072);
        intent.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.f60997b).putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.f60998c).putExtra("INTENT_EXTRA_CALLBACK_CLASS", this.f60999d.getName());
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
        activity.overridePendingTransition(2130772035, 2130772036);
    }

    @Override // p000.InterfaceC9702Tl0
    public final void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }
}
