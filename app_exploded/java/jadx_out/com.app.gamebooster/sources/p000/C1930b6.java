package p000;

import com.adapty.internal.crossplatform.ResultCallback;
import com.adapty.react.AdaptyReactModule;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.app.gamebooster.turbomodule.platform.NativePlatformModule;
import com.facebook.react.bridge.Promise;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import io.invertase.firebase.utils.NativeRNFBTurboUtils;

/* renamed from: b6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1930b6 implements ResultCallback, AppLovinCmpService.OnCompletedListener, OnFailureListener, OnCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ int f21658a;

    /* renamed from: b */
    public final /* synthetic */ Promise f21659b;

    public /* synthetic */ C1930b6(int i, Promise promise) {
        this.f21658a = i;
        this.f21659b = promise;
    }

    @Override // com.adapty.internal.crossplatform.ResultCallback
    public void invoke(Object obj) {
        AdaptyReactModule.handle$lambda$4(this.f21659b, (String) obj);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f21658a) {
            case 3:
                NativeRNFBTurboAnalytics.lambda$setUserId$6(this.f21659b, task);
                break;
            case 4:
                NativeRNFBTurboAnalytics.lambda$setSessionTimeoutDuration$2(this.f21659b, task);
                break;
            case 5:
                NativeRNFBTurboAnalytics.lambda$setUserProperty$7(this.f21659b, task);
                break;
            case 6:
                NativeRNFBTurboAnalytics.lambda$setDefaultEventParameters$10(this.f21659b, task);
                break;
            case 7:
                NativeRNFBTurboAnalytics.lambda$setUserProperties$8(this.f21659b, task);
                break;
            case 8:
                NativeRNFBTurboAnalytics.lambda$logEvent$0(this.f21659b, task);
                break;
            case 9:
                NativeRNFBTurboAnalytics.lambda$setAnalyticsCollectionEnabled$1(this.f21659b, task);
                break;
            case 10:
                NativeRNFBTurboAnalytics.lambda$resetAnalyticsData$9(this.f21659b, task);
                break;
            case 11:
                NativeRNFBTurboAnalytics.lambda$getAppInstanceId$3(this.f21659b, task);
                break;
            case 12:
                NativeRNFBTurboAnalytics.lambda$setConsent$11(this.f21659b, task);
                break;
            case 13:
                NativeRNFBTurboMessaging.lambda$unsubscribeFromTopic$15(this.f21659b, task);
                break;
            case 14:
                NativeRNFBTurboMessaging.lambda$deleteToken$9(this.f21659b, task);
                break;
            case 15:
                NativeRNFBTurboMessaging.lambda$setDeliveryMetricsExportToBigQuery$17(this.f21659b, task);
                break;
            case 16:
                NativeRNFBTurboMessaging.lambda$setAutoInitEnabled$1(this.f21659b, task);
                break;
            case 17:
                NativeRNFBTurboMessaging.lambda$getToken$7(this.f21659b, task);
                break;
            case 18:
                NativeRNFBTurboMessaging.lambda$sendMessage$13(this.f21659b, task);
                break;
            case 19:
                NativeRNFBTurboMessaging.lambda$isNotificationDelegationEnabled$3(this.f21659b, task);
                break;
            case 20:
                NativeRNFBTurboMessaging.lambda$setNotificationDelegationEnabled$5(this.f21659b, task);
                break;
            case 21:
                NativeRNFBTurboMessaging.lambda$hasPermission$11(this.f21659b, task);
                break;
            case 22:
                NativeRNFBTurboMessaging.lambda$subscribeToTopic$14(this.f21659b, task);
                break;
            default:
                NativeRNFBTurboUtils.lambda$androidMakePlayServicesAvailable$0(this.f21659b, task);
                break;
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService.OnCompletedListener
    public void onCompleted(AppLovinCmpError appLovinCmpError) {
        AppLovinMAXModuleImpl.lambda$showCmpForExistingUser$1(this.f21659b, appLovinCmpError);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        NativePlatformModule.getUpdateInfoAndroid$lambda$20(this.f21659b, exc);
    }
}
