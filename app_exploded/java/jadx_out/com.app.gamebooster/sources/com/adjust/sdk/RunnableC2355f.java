package com.adjust.sdk;

import android.content.Intent;
import android.net.Uri;

/* renamed from: com.adjust.sdk.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2355f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Uri f22931a;

    /* renamed from: b */
    public final /* synthetic */ Intent f22932b;

    /* renamed from: c */
    public final /* synthetic */ ActivityHandler f22933c;

    public RunnableC2355f(Intent intent, Uri uri, ActivityHandler activityHandler) {
        this.f22933c = activityHandler;
        this.f22931a = uri;
        this.f22932b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        ActivityHandler activityHandler = this.f22933c;
        adjustConfig = activityHandler.adjustConfig;
        if (adjustConfig == null) {
            return;
        }
        OnDeferredDeeplinkResponseListener onDeferredDeeplinkResponseListener = adjustConfig.onDeferredDeeplinkResponseListener;
        Uri uri = this.f22931a;
        if (onDeferredDeeplinkResponseListener != null ? onDeferredDeeplinkResponseListener.launchReceivedDeeplink(uri) : true) {
            activityHandler.launchDeeplinkMain(this.f22932b, uri);
        }
    }
}
