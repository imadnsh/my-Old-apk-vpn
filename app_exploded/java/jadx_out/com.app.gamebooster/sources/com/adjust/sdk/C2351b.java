package com.adjust.sdk;

/* renamed from: com.adjust.sdk.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2351b implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ ActivityHandler f22922a;

    public C2351b(ActivityHandler activityHandler) {
        this.f22922a = activityHandler;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        AdjustConfig adjustConfig;
        adjustConfig = this.f22922a.adjustConfig;
        activityHandler.lambda$setEnabled$5(adjustConfig.startEnabled.booleanValue());
    }
}
