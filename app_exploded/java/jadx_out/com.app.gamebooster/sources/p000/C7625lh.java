package p000;

import android.app.Activity;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: lh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7625lh extends C0006A4 {

    /* renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC5477a f51725a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f51726b;

    /* renamed from: c */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC5477a f51727c;

    public C7625lh(ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a, Runnable runnable, ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a2) {
        this.f51725a = viewTreeObserverOnGlobalLayoutListenerC5477a;
        this.f51726b = runnable;
        this.f51727c = viewTreeObserverOnGlobalLayoutListenerC5477a2;
    }

    @Override // p000.C0006A4, p000.InterfaceC9702Tl0
    /* renamed from: a */
    public final void mo77a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "currentActivity");
        this.f51725a.m24996f(this);
        AndroidUtils.f38450a.getClass();
        boolean m24984f = AndroidUtils.m24984f(activity);
        Runnable runnable = this.f51726b;
        if (m24984f) {
            runnable.run();
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = this.f51727c;
        viewTreeObserverOnGlobalLayoutListenerC5477a.getClass();
        AbstractC10379bz0.m10865q(runnable, "runnable");
        runnable.toString();
        activity.getWindow().getDecorView().post(new RunnableC0400G7(viewTreeObserverOnGlobalLayoutListenerC5477a, runnable, viewTreeObserverOnGlobalLayoutListenerC5477a, 5));
    }
}
