package com.adjust.sdk;

/* renamed from: com.adjust.sdk.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2354e implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22928a;

    /* renamed from: b */
    public final /* synthetic */ SessionResponseData f22929b;

    /* renamed from: c */
    public final /* synthetic */ ActivityHandler f22930c;

    public /* synthetic */ RunnableC2354e(ActivityHandler activityHandler, SessionResponseData sessionResponseData, int i) {
        this.f22928a = i;
        this.f22930c = activityHandler;
        this.f22929b = sessionResponseData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        OnSessionTrackingSucceededListener onSessionTrackingSucceededListener;
        AdjustConfig adjustConfig2;
        OnSessionTrackingFailedListener onSessionTrackingFailedListener;
        switch (this.f22928a) {
            case 0:
                adjustConfig = this.f22930c.adjustConfig;
                if (adjustConfig != null && (onSessionTrackingSucceededListener = adjustConfig.onSessionTrackingSucceededListener) != null) {
                    onSessionTrackingSucceededListener.onSessionTrackingSucceeded(this.f22929b.getSuccessResponseData());
                    break;
                }
                break;
            default:
                adjustConfig2 = this.f22930c.adjustConfig;
                if (adjustConfig2 != null && (onSessionTrackingFailedListener = adjustConfig2.onSessionTrackingFailedListener) != null) {
                    onSessionTrackingFailedListener.onSessionTrackingFailed(this.f22929b.getFailureResponseData());
                    break;
                }
                break;
        }
    }
}
