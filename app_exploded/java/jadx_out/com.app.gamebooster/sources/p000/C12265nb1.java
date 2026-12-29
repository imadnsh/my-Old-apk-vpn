package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.utils.Logger;

/* renamed from: nb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12265nb1 implements InterfaceC6673h7 {

    /* renamed from: a */
    public final /* synthetic */ C10471cb1 f53336a;

    /* renamed from: b */
    public final /* synthetic */ Activity f53337b;

    public C12265nb1(C10471cb1 c10471cb1, Activity activity) {
        this.f53336a = c10471cb1;
        this.f53337b = activity;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC6673h7
    /* renamed from: a */
    public final void mo29982a() {
        C10471cb1 c10471cb1 = this.f53336a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10471cb1.f22622c).m24992b(new C12102mb1(c10471cb1));
        Z61.f19016a.getClass();
        Activity activity = this.f53337b;
        AbstractC10379bz0.m10865q(activity, "context");
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.addFlags(268435456);
        intent.putExtra("app_package", activity.getPackageName());
        intent.putExtra("app_uid", activity.getApplicationInfo().uid);
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(activity, intent);
    }

    @Override // p000.InterfaceC6673h7
    /* renamed from: b */
    public final void mo29983b() {
        int i = C10471cb1.f22619l;
        this.f53336a.m11068f(false);
    }
}
