package p000;

import android.content.Context;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.Constants;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.ReferrerDetails;
import com.adjust.sdk.Reflection;

/* renamed from: r4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8001r4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55927a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f55928b;

    public /* synthetic */ RunnableC8001r4(ActivityHandler activityHandler, int i) {
        this.f55927a = i;
        this.f55928b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ILogger iLogger;
        ILogger iLogger2;
        ILogger iLogger3;
        ILogger iLogger4;
        ILogger iLogger5;
        switch (this.f55927a) {
            case 0:
                this.f55928b.gotOptOutResponseI();
                break;
            case 1:
                this.f55928b.foregroundTimerFiredI();
                break;
            case 2:
                this.f55928b.backgroundTimerFiredI();
                break;
            case 3:
                this.f55928b.foregroundTimerFired();
                break;
            case 4:
                this.f55928b.backgroundTimerFired();
                break;
            case 5:
                ActivityHandler activityHandler = this.f55928b;
                Context context = activityHandler.getContext();
                iLogger = activityHandler.logger;
                ReferrerDetails huaweiAdsReferrer = Reflection.getHuaweiAdsReferrer(context, iLogger);
                if (huaweiAdsReferrer != null) {
                    activityHandler.sendInstallReferrer(huaweiAdsReferrer, Constants.REFERRER_API_HUAWEI_ADS);
                    break;
                }
                break;
            case 6:
                ActivityHandler activityHandler2 = this.f55928b;
                Context context2 = activityHandler2.getContext();
                iLogger2 = activityHandler2.logger;
                ReferrerDetails huaweiAppGalleryReferrer = Reflection.getHuaweiAppGalleryReferrer(context2, iLogger2);
                if (huaweiAppGalleryReferrer != null) {
                    activityHandler2.sendInstallReferrer(huaweiAppGalleryReferrer, Constants.REFERRER_API_HUAWEI_APP_GALLERY);
                    break;
                }
                break;
            case 7:
                ActivityHandler activityHandler3 = this.f55928b;
                Context context3 = activityHandler3.getContext();
                iLogger3 = activityHandler3.logger;
                ReferrerDetails samsungReferrer = Reflection.getSamsungReferrer(context3, iLogger3);
                if (samsungReferrer != null) {
                    activityHandler3.sendInstallReferrer(samsungReferrer, Constants.REFERRER_API_SAMSUNG);
                    break;
                }
                break;
            case 8:
                ActivityHandler activityHandler4 = this.f55928b;
                Context context4 = activityHandler4.getContext();
                iLogger4 = activityHandler4.logger;
                ReferrerDetails xiaomiReferrer = Reflection.getXiaomiReferrer(context4, iLogger4);
                if (xiaomiReferrer != null) {
                    activityHandler4.sendInstallReferrer(xiaomiReferrer, Constants.REFERRER_API_XIAOMI);
                    break;
                }
                break;
            default:
                ActivityHandler activityHandler5 = this.f55928b;
                Context context5 = activityHandler5.getContext();
                iLogger5 = activityHandler5.logger;
                ReferrerDetails vivoReferrer = Reflection.getVivoReferrer(context5, iLogger5);
                if (vivoReferrer != null) {
                    activityHandler5.sendInstallReferrer(vivoReferrer, Constants.REFERRER_API_VIVO);
                    break;
                }
                break;
        }
    }
}
