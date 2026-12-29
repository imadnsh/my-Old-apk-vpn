package com.adjust.sdk;

import android.content.Context;

/* renamed from: com.adjust.sdk.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC2352c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22923a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f22924b;

    public /* synthetic */ RunnableC2352c(ActivityHandler activityHandler, int i) {
        this.f22923a = i;
        this.f22924b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        ILogger iLogger;
        ILogger iLogger2;
        DeviceInfo deviceInfo;
        AdjustConfig adjustConfig2;
        OnAttributionChangedListener onAttributionChangedListener;
        AdjustAttribution adjustAttribution;
        AdjustConfig adjustConfig3;
        OnThirdPartySharingSettingsChangedListener onThirdPartySharingSettingsChangedListener;
        AdjustThirdPartySharingResult adjustThirdPartySharingResult;
        switch (this.f22923a) {
            case 0:
                ActivityHandler activityHandler = this.f22924b;
                Context context = activityHandler.getContext();
                adjustConfig = activityHandler.adjustConfig;
                String str = adjustConfig.fbAppId;
                iLogger = activityHandler.logger;
                ReferrerDetails metaReferrer = Reflection.getMetaReferrer(context, str, iLogger);
                if (metaReferrer != null) {
                    activityHandler.sendInstallReferrer(metaReferrer, "meta");
                    break;
                }
                break;
            case 1:
                ActivityHandler activityHandler2 = this.f22924b;
                if (!SharedPreferencesManager.getDefaultInstance(activityHandler2.getContext()).getLicenseVerificationTracked()) {
                    Context context2 = activityHandler2.getContext();
                    iLogger2 = activityHandler2.logger;
                    deviceInfo = activityHandler2.deviceInfo;
                    LicenseData licenseRequiredData = Reflection.getLicenseRequiredData(context2, iLogger2, deviceInfo.appInstallTime);
                    if (licenseRequiredData != null) {
                        activityHandler2.sendLicenseVerificationData(licenseRequiredData);
                        break;
                    }
                }
                break;
            case 2:
                ActivityHandler activityHandler3 = this.f22924b;
                adjustConfig2 = activityHandler3.adjustConfig;
                if (adjustConfig2 != null && (onAttributionChangedListener = adjustConfig2.onAttributionChangedListener) != null) {
                    adjustAttribution = activityHandler3.attribution;
                    onAttributionChangedListener.onAttributionChanged(adjustAttribution);
                    break;
                }
                break;
            default:
                ActivityHandler activityHandler4 = this.f22924b;
                adjustConfig3 = activityHandler4.adjustConfig;
                if (adjustConfig3 != null && (onThirdPartySharingSettingsChangedListener = adjustConfig3.onThirdPartySharingSettingsChangedListener) != null) {
                    adjustThirdPartySharingResult = activityHandler4.thirdPartySharingResult;
                    onThirdPartySharingSettingsChangedListener.onThirdPartySharingSettingsChanged(adjustThirdPartySharingResult);
                    break;
                }
                break;
        }
    }
}
