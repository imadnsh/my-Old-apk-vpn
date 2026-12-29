package com.adjust.sdk;

/* renamed from: com.adjust.sdk.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2353d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22925a;

    /* renamed from: b */
    public final /* synthetic */ EventResponseData f22926b;

    /* renamed from: c */
    public final /* synthetic */ ActivityHandler f22927c;

    public /* synthetic */ RunnableC2353d(ActivityHandler activityHandler, EventResponseData eventResponseData, int i) {
        this.f22925a = i;
        this.f22927c = activityHandler;
        this.f22926b = eventResponseData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        OnEventTrackingSucceededListener onEventTrackingSucceededListener;
        AdjustConfig adjustConfig2;
        OnEventTrackingFailedListener onEventTrackingFailedListener;
        switch (this.f22925a) {
            case 0:
                adjustConfig = this.f22927c.adjustConfig;
                if (adjustConfig != null && (onEventTrackingSucceededListener = adjustConfig.onEventTrackingSucceededListener) != null) {
                    onEventTrackingSucceededListener.onEventTrackingSucceeded(this.f22926b.getSuccessResponseData());
                    break;
                }
                break;
            default:
                adjustConfig2 = this.f22927c.adjustConfig;
                if (adjustConfig2 != null && (onEventTrackingFailedListener = adjustConfig2.onEventTrackingFailedListener) != null) {
                    onEventTrackingFailedListener.onEventTrackingFailed(this.f22926b.getFailureResponseData());
                    break;
                }
                break;
        }
    }
}
