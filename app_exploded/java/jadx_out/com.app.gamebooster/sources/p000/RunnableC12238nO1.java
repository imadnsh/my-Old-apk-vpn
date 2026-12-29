package p000;

import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.SdkClickHandler;
import java.util.List;

/* renamed from: nO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC12238nO1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f53179a;

    /* renamed from: b */
    public final /* synthetic */ ActivityPackage f53180b;

    /* renamed from: c */
    public final /* synthetic */ SdkClickHandler f53181c;

    public /* synthetic */ RunnableC12238nO1(SdkClickHandler sdkClickHandler, ActivityPackage activityPackage, int i) {
        this.f53179a = i;
        this.f53181c = sdkClickHandler;
        this.f53180b = activityPackage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ILogger iLogger;
        List list2;
        ILogger iLogger2;
        switch (this.f53179a) {
            case 0:
                SdkClickHandler sdkClickHandler = this.f53181c;
                list = sdkClickHandler.packageQueue;
                ActivityPackage activityPackage = this.f53180b;
                list.add(activityPackage);
                iLogger = sdkClickHandler.logger;
                list2 = sdkClickHandler.packageQueue;
                iLogger.debug("Added sdk_click %d", Integer.valueOf(list2.size()));
                iLogger2 = sdkClickHandler.logger;
                iLogger2.verbose("%s", activityPackage.getExtendedString());
                sdkClickHandler.sendNextSdkClick();
                break;
            default:
                ActivityPackage activityPackage2 = this.f53180b;
                SdkClickHandler sdkClickHandler2 = this.f53181c;
                sdkClickHandler2.sendSdkClickI(activityPackage2);
                sdkClickHandler2.sendNextSdkClick();
                break;
        }
    }
}
