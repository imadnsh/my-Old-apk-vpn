package com.adjust.sdk;

/* renamed from: com.adjust.sdk.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2350a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22919a;

    /* renamed from: b */
    public final /* synthetic */ Object f22920b;

    /* renamed from: c */
    public final /* synthetic */ ActivityHandler f22921c;

    public /* synthetic */ RunnableC2350a(ActivityHandler activityHandler, Object obj, int i) {
        this.f22919a = i;
        this.f22921c = activityHandler;
        this.f22920b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityState activityState;
        ActivityState activityState2;
        AdjustConfig adjustConfig;
        switch (this.f22919a) {
            case 0:
                OnAdidReadListener onAdidReadListener = (OnAdidReadListener) this.f22920b;
                activityState = this.f22921c.activityState;
                onAdidReadListener.onAdidRead(activityState.adid);
                break;
            case 1:
                OnAdidReadListener onAdidReadListener2 = (OnAdidReadListener) this.f22920b;
                activityState2 = this.f22921c.activityState;
                onAdidReadListener2.onAdidRead(activityState2.adid);
                break;
            default:
                adjustConfig = this.f22921c.adjustConfig;
                OnRemoteTriggerListener onRemoteTriggerListener = adjustConfig.onRemoteTriggerListener;
                if (onRemoteTriggerListener != null) {
                    onRemoteTriggerListener.onRemoteTrigger((AdjustRemoteTrigger) this.f22920b);
                    break;
                }
                break;
        }
    }
}
