package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.utils.Logger;

/* renamed from: jR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11591jR0 implements InterfaceC6673h7 {

    /* renamed from: a */
    public final /* synthetic */ C10449cR0 f50001a;

    /* renamed from: b */
    public final /* synthetic */ Activity f50002b;

    public C11591jR0(C10449cR0 c10449cR0, Activity activity) {
        this.f50001a = c10449cR0;
        this.f50002b = activity;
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
        C10449cR0 c10449cR0 = this.f50001a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10449cR0.f22499b).m24992b(new C11265hR0(c10449cR0));
        Y61.f18261a.getClass();
        Activity activity = this.f50002b;
        AbstractC10379bz0.m10865q(activity, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(activity, intent);
    }

    @Override // p000.InterfaceC6673h7
    /* renamed from: b */
    public final void mo29983b() {
        C10449cR0 c10449cR0 = this.f50001a;
        c10449cR0.f22500c.m7429a(Boolean.FALSE);
        c10449cR0.f22501d.m2065a(C11428iR0.f47104i);
    }
}
