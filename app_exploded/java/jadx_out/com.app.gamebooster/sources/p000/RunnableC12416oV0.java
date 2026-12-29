package p000;

import android.app.Activity;
import android.app.Dialog;
import android.location.Location;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.p004ui.PlayerView;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.app.gamebooster.turbomodule.logging.NativeLoggingModule;
import com.app.gamebooster.turbomodule.webview.NativeWebViewModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.views.view.WindowUtilKt;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.onesignal.NotificationOpenedActivityHMS;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.activities.NotificationOpenedActivityBase;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import com.shopify.reactnative.skia.PlatformContext;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import okhttp3.Call;

/* renamed from: oV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC12416oV0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54030a;

    /* renamed from: b */
    public final /* synthetic */ Object f54031b;

    public /* synthetic */ RunnableC12416oV0(Object obj, int i) {
        this.f54030a = i;
        this.f54031b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        UA1 ua1;
        C12207nA1 m7287a;
        switch (this.f54030a) {
            case 0:
                ((C12743qV0) this.f54031b).m33538a();
                break;
            case 1:
                MaterialButton.m16404a((MaterialButton) this.f54031b);
                break;
            case 2:
                ((MaxAdPlacer) this.f54031b).m15924b();
                break;
            case 3:
                ((MaxNativeAdView) this.f54031b).m15912a();
                break;
            case 4:
                MessageQueueThreadImpl.resetPerfStats$lambda$1((MessageQueueThreadImpl) this.f54031b);
                break;
            case 5:
                MessageQueueThreadImpl.Companion.startNewBackgroundThread$lambda$1((SimpleSettableFuture) this.f54031b);
                break;
            case 6:
                AppLovinBroadcastManager.sendBroadcastSync((CommunicatorMessageImpl) this.f54031b, null);
                break;
            case 7:
                ((C10754eG0) this.f54031b).m29032g(Boolean.FALSE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                break;
            case 8:
                C10754eG0 c10754eG0 = (C10754eG0) ((I01) this.f54031b).f6148d.invoke();
                if (c10754eG0 != null) {
                    c10754eG0.f43994n = false;
                    break;
                }
                break;
            case 9:
                NativeLoggingModule.getLogFilePath$lambda$5((Promise) this.f54031b);
                break;
            case 10:
                NativeWebViewModule.prewarmWebView$lambda$4((NativeWebViewModule) this.f54031b);
                break;
            case 11:
                NotificationOpenedActivityBase notificationOpenedActivityBase = (NotificationOpenedActivityBase) this.f54031b;
                AndroidUtils.f38450a.getClass();
                AbstractC10379bz0.m10865q(notificationOpenedActivityBase, "activity");
                if (!notificationOpenedActivityBase.isDestroyed() && !notificationOpenedActivityBase.isFinishing()) {
                    notificationOpenedActivityBase.finish();
                    break;
                }
                break;
            case 12:
                NotificationOpenedActivityHMS notificationOpenedActivityHMS = (NotificationOpenedActivityHMS) this.f54031b;
                AndroidUtils.f38450a.getClass();
                AbstractC10379bz0.m10865q(notificationOpenedActivityHMS, "activity");
                if (!notificationOpenedActivityHMS.isDestroyed() && !notificationOpenedActivityHMS.isFinishing()) {
                    notificationOpenedActivityHMS.finish();
                    break;
                }
                break;
            case 13:
                ((Call) this.f54031b).cancel();
                break;
            case 14:
                Go2 go2 = (Go2) this.f54031b;
                go2.measure(View.MeasureSpec.makeMeasureSpec(go2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(go2.getHeight(), 1073741824));
                go2.layout(go2.getLeft(), go2.getTop(), go2.getRight(), go2.getBottom());
                break;
            case 15:
                ((C71) this.f54031b).setDidSetInitialIndex(true);
                break;
            case 16:
                ((C11806kl1) this.f54031b).mo4104a(false);
                break;
            case 17:
                PassiveMeasurementsService passiveMeasurementsService = (PassiveMeasurementsService) ((C10831em1) this.f54031b).f44388b;
                Location m6882c = Sx2.m6880e(passiveMeasurementsService.getApplicationContext()).m6882c(Dz2.m1692h(passiveMeasurementsService.getApplicationContext()).m1698d(), PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(passiveMeasurementsService.getApplicationContext()).f3088b).getInt("LOCATION_HELPER_MAX_VALID_ACCURACY", 500), Dz2.m1692h(passiveMeasurementsService.getApplicationContext()).m1700f("LOCATION_HELPER_TIMEOUT", 10000L), Dz2.m1692h(passiveMeasurementsService.getApplicationContext()).m1700f("LOCATION_HELPER_MAX_VALID_TIME_MS", 60000L));
                if (m6882c != null) {
                    passiveMeasurementsService.f41296g.mo1250n(m6882c);
                    break;
                }
                break;
            case 18:
                C10251bA2 c10251bA2 = (C10251bA2) this.f54031b;
                Dialog dialog = (Dialog) c10251bA2.f21692b;
                if (dialog != null) {
                    dialog.dismiss();
                }
                c10251bA2.f21692b = null;
                break;
            case 19:
                ((PlatformContext) this.f54031b).notifyTaskReadyNative();
                break;
            case 20:
                ((C12307np1) this.f54031b).m32830o();
                break;
            case 21:
                ((PlayerView) this.f54031b).invalidate();
                break;
            case 22:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f54031b;
                ZN0 zn0 = processLifecycleOwner.f21158f;
                if (processLifecycleOwner.f21154b == 0) {
                    processLifecycleOwner.f21155c = true;
                    zn0.m8953e(EN0.ON_PAUSE);
                }
                if (processLifecycleOwner.f21153a == 0 && processLifecycleOwner.f21155c) {
                    zn0.m8953e(EN0.ON_STOP);
                    processLifecycleOwner.f21156d = true;
                    break;
                }
                break;
            case 23:
                RNGestureHandlerModule.install$lambda$1((RNGestureHandlerModule) this.f54031b);
                break;
            case 24:
                C9401Nw1 c9401Nw1 = ((C9455Ow1) this.f54031b).f11269c;
                if (c9401Nw1 != null && c9401Nw1.f50205f == 2) {
                    c9401Nw1.mo4104a(false);
                    c9401Nw1.m31718k();
                    break;
                }
                break;
            case 25:
                ((RNGoogleSigninModule) this.f54031b).lambda$signInSilently$1();
                break;
            case 26:
                ((AbstractC10214ay1) this.f54031b).mo10491m();
                break;
            case 27:
                ((C1306Te) ((RI0) this.f54031b)).m7048i();
                break;
            case 28:
                C14291zy1 c14291zy1 = (C14291zy1) this.f54031b;
                String mainComponentName = c14291zy1.getMainComponentName();
                Bundle composeLaunchOptions = c14291zy1.composeLaunchOptions();
                Activity activity = c14291zy1.f62142a;
                if (activity != null && (window = activity.getWindow()) != null) {
                    if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                        WindowUtilKt.enableEdgeToEdge(window);
                    }
                    if (c14291zy1.isWideColorGamutEnabled()) {
                        window.setColorMode(1);
                    }
                }
                if (AbstractC1676ZI.m8939r()) {
                    c14291zy1.f62146e = new C11359hz1(c14291zy1.getPlainActivity(), c14291zy1.getReactHost(), composeLaunchOptions);
                } else {
                    c14291zy1.f62146e = new C14129yy1(c14291zy1, c14291zy1.getPlainActivity(), c14291zy1.getReactNativeHost(), composeLaunchOptions, c14291zy1.isFabricEnabled());
                }
                if (mainComponentName != null) {
                    c14291zy1.loadApp(mainComponentName);
                    break;
                }
                break;
            default:
                C11359hz1 c11359hz1 = (C11359hz1) this.f54031b;
                UA1 ua12 = c11359hz1.f46744e;
                if (ua12 != null && ua12.m7291e()) {
                    UA1 ua13 = c11359hz1.f46744e;
                    if ((ua13 != null ? ua13.m7287a() : null) != null && (ua1 = c11359hz1.f46744e) != null && (m7287a = ua1.m7287a()) != null) {
                        R81.m6235l(m7287a.f52989s, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
                        m7287a.m32607k();
                        break;
                    }
                }
                break;
        }
    }
}
