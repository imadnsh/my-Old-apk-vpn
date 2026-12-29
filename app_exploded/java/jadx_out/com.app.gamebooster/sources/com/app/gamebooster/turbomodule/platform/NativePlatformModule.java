package com.app.gamebooster.turbomodule.platform;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Log;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.MainApplication;
import com.app.gamebooster.turbomodule.NativePlatformSpec;
import com.app.gamebooster.turbomodule.platform.NativePlatformModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.install.InstallException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3335Cc;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5668j;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.AbstractC6855S1;
import io.sentry.C6826L;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import p000.A62;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC12296nl2;
import p000.AbstractC12767qe2;
import p000.AbstractC12937rh0;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC14007yB2;
import p000.C0718Kg;
import p000.C11725kC2;
import p000.C11869l61;
import p000.C12195n61;
import p000.C12358o61;
import p000.C12524p61;
import p000.C12851r62;
import p000.C12869rC2;
import p000.C13154sz0;
import p000.C13847xC2;
import p000.C14213zX1;
import p000.C1930b6;
import p000.C7437iw;
import p000.InterfaceC11555jA1;
import p000.InterfaceC12866rB2;
import p000.InterfaceC9029Gz1;
import p000.InterfaceC9675Sy1;
import p000.Q51;
import p000.RunnableC10383c01;
import p000.Ti2;
import p000.WX0;
import p000.ZB2;

@Metadata(m32049d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0007\u0018\u0000 T2\u00020\u0001:\u0002LUB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010 \u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u00020\u0015H\u0016¢\u0006\u0004\b(\u0010\u001cJ\u000f\u0010)\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010\u001cJ\u001f\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010&J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\f2\u0006\u00105\u001a\u0002022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\u000eJ\u001f\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u000eJ\u001f\u0010?\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@JG\u0010J\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010KJ9\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010=\u001a\u00020<2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020C2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0GH\u0002¢\u0006\u0004\bM\u0010NJ'\u0010R\u001a\u00020\f2\u0006\u0010O\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020P2\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\bR\u0010S¨\u0006V"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;", "Lcom/app/gamebooster/turbomodule/NativePlatformSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "generateUuidV7", "()Ljava/lang/String;", "appIdentifier", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "launchApp", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "isAppInstalled", "", "isApkAutoUpdaterEnabledAndroid", "()Z", "isWebPaywallEnabledAndroid", "packageName", "Lcom/facebook/react/bridge/WritableMap;", "openAppInPlayStoreAndroid", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "isAppAvailableInPlayStoreAndroid", "clearPlayStoreAvailabilityCacheAndroid", "()V", "openBatterySummaryAndroid", "()Lcom/facebook/react/bridge/WritableMap;", "openAppDetailsSettingsAndroid", "openBatteryOptimizationsSettingsAndroid", "language", "setUserLanguageAndroid", "languageId", "data", "setLanguageDataAndroid", "(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "getUpdateInfoAndroid", "(Lcom/facebook/react/bridge/Promise;)V", "clearAppCacheAndroid", "restartAppAndroid", "restartAppIOS", "Lcom/facebook/react/bridge/ReadableArray;", "appIdentifiers", "checkMultipleAppsInstalledIOS", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/WritableArray;", "getDeclaredURLSchemesIOS", "()Lcom/facebook/react/bridge/WritableArray;", "requestTrackingPermissionIOS", "", "getTrackingPermissionStatusIOS", "()D", "appStoreId", "openAppStoreIOS", "(DLcom/facebook/react/bridge/Promise;)V", "appStoreURL", "openAppStoreURLIOS", InAppPurchaseMetaData.KEY_PRODUCT_ID, "beginRefundRequestIOS", "LGz1;", "reactHost", "isRetry", "dispatchReactReload", "(LGz1;Z)V", "Lcom/facebook/react/bridge/ReactContext;", "previousReactContext", "Ljava/util/concurrent/atomic/AtomicBoolean;", "didInitializeNewContext", "LjA1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LA62;", "Ljava/lang/Void;", "reloadTask", "observeReactReload", "(LGz1;Lcom/facebook/react/bridge/ReactContext;Ljava/util/concurrent/atomic/AtomicBoolean;LjA1;LA62;Z)V", "Lo61;", "classifyReactReload", "(LGz1;Lcom/facebook/react/bridge/ReactContext;Ljava/util/concurrent/atomic/AtomicBoolean;LA62;)Lo61;", "reason", "", "error", "captureNativeRestartFailure", "(Ljava/lang/String;Ljava/lang/Throwable;Z)V", "Companion", "n61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativePlatformModule extends NativePlatformSpec {
    public static final int $stable = 8;
    public static final String NAME = "NativePlatform";
    private static final String REACT_RELOAD_REASON = "app global error boundary restart";
    private static final String REACT_RELOAD_RETRY_REASON = "app global error boundary restart retry";
    private static final String RESTART_FAILURE_REASON_OBSERVER_FAILED = "reload-observer-failed";
    private static final String RESTART_FAILURE_REASON_OBSERVER_INTERRUPTED = "reload-observer-interrupted";
    private static final String RESTART_FAILURE_REASON_OBSERVER_START_FAILED = "reload-observer-start-failed";
    private static final String RESTART_FAILURE_REASON_RETRY_DISPATCH_FAILED = "reload-retry-dispatch-failed";
    private static final String RESTART_FAILURE_REASON_RUNTIME_MISSING = "reload-completed-without-runtime";
    private static final String RESTART_FAILURE_REASON_TASK_CANCELLED = "reload-task-cancelled";
    private static final String RESTART_FAILURE_REASON_TASK_FAULTED = "reload-task-faulted";
    private static final String RESTART_FAILURE_REASON_TASK_TIMEOUT = "reload-task-timeout";
    private static final String RESTART_OBSERVER_THREAD_NAME = "appReactReloadObserver";
    private static final long RESTART_OBSERVER_TIMEOUT_SECONDS = 30;
    private static final String SENTRY_ERROR_BOUNDARY_TAG = "error_boundary";
    private static final String SENTRY_RESTART_FAILURE_ATTEMPT_TAG = "restart_failure_attempt";
    private static final String SENTRY_RESTART_FAILURE_REASON_TAG = "restart_failure_reason";
    private static final String SENTRY_RESTART_FAILURE_TAG_VALUE = "restart-failure";
    private static final String TAG = "NativePlatformModule";
    public static final C12195n61 Companion = new C12195n61();
    private static final ConcurrentHashMap<String, Boolean> playStoreAvailabilityCache = new ConcurrentHashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePlatformModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
    }

    private static final Ti2 beginRefundRequestIOS$lambda$30(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", false);
        return Ti2.f14964a;
    }

    private final void captureNativeRestartFailure(String reason, Throwable error, boolean isRetry) {
        AbstractC6925S.m30752i(TAG, "restartAppAndroid — " + reason, error);
        try {
            C11869l61 c11869l61 = new C11869l61(reason, isRetry ? "retry" : "initial", 0);
            InterfaceC7182h0 m30601d = AbstractC6855S1.m30601d();
            m30601d.getClass();
            AbstractC10379bz0.m10862n(m30601d.mo30563m(error, new C6826L(), c11869l61));
        } catch (Throwable th) {
            AbstractC6925S.m30752i(TAG, "restartAppAndroid — failed to report reload failure", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureNativeRestartFailure$lambda$26(String str, String str2, InterfaceC7168f0 interfaceC7168f0) {
        AbstractC10379bz0.m10865q(interfaceC7168f0, "scope");
        interfaceC7168f0.mo30486m(SENTRY_ERROR_BOUNDARY_TAG, SENTRY_RESTART_FAILURE_TAG_VALUE);
        interfaceC7168f0.mo30486m(SENTRY_RESTART_FAILURE_REASON_TAG, str);
        interfaceC7168f0.mo30486m(SENTRY_RESTART_FAILURE_ATTEMPT_TAG, str2);
        interfaceC7168f0.mo30469P(AbstractC10949fW0.m29437j0(new Pair("platform", "android"), new Pair("reason", str), new Pair("attempt", str2)), "restart");
    }

    private final C12358o61 classifyReactReload(InterfaceC9029Gz1 reactHost, ReactContext previousReactContext, AtomicBoolean didInitializeNewContext, A62 reloadTask) throws InterruptedException {
        boolean z;
        boolean z2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C12851r62 c12851r62 = (C12851r62) reloadTask;
        c12851r62.getClass();
        AbstractC10379bz0.m10865q(timeUnit, "timeUnit");
        synchronized (c12851r62.f55955a) {
            try {
                synchronized (c12851r62.f55955a) {
                    z = c12851r62.f55956b;
                }
                if (!z) {
                    c12851r62.f55955a.wait(timeUnit.toMillis(RESTART_OBSERVER_TIMEOUT_SECONDS));
                }
                synchronized (c12851r62.f55955a) {
                    z2 = c12851r62.f55956b;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ReactContext m16219b = ((ReactHostImpl) reactHost).m16219b();
        boolean z3 = (m16219b == null || m16219b == previousReactContext) ? false : true;
        boolean z4 = z3 && didInitializeNewContext.get();
        if (previousReactContext != null && m16219b == previousReactContext) {
            return null;
        }
        if (!z2 && z4) {
            return null;
        }
        if (!z2) {
            return new C12358o61(RESTART_FAILURE_REASON_TASK_TIMEOUT, new IllegalStateException("ReactHost reload task timed out."), false);
        }
        if (c12851r62.m33765e()) {
            return new C12358o61(RESTART_FAILURE_REASON_TASK_CANCELLED, new IllegalStateException("ReactHost reload task was cancelled."), m16219b == null);
        }
        if (!c12851r62.m33766f()) {
            if (z3) {
                return null;
            }
            return new C12358o61(RESTART_FAILURE_REASON_RUNTIME_MISSING, new IllegalStateException("ReactHost reload completed without a new ReactContext."), true);
        }
        Exception m33763c = c12851r62.m33763c();
        if (m33763c == null) {
            m33763c = new IllegalStateException("ReactHost reload task faulted without an error.");
        }
        return new C12358o61(RESTART_FAILURE_REASON_TASK_FAULTED, m33763c, m16219b == null);
    }

    private static final Ti2 clearAppCacheAndroid$lambda$21(NativePlatformModule nativePlatformModule, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        File cacheDir = nativePlatformModule.getReactApplicationContext().getCacheDir();
        writableMap.putBoolean("value", cacheDir != null && AbstractC12937rh0.m33925s(cacheDir));
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final void dispatchReactReload(InterfaceC9029Gz1 reactHost, boolean isRetry) {
        ReactHostImpl reactHostImpl = (ReactHostImpl) reactHost;
        ReactContext m16219b = reactHostImpl.m16219b();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C12524p61 c12524p61 = new C12524p61(m16219b, atomicBoolean);
        reactHostImpl.f26823u.add(c12524p61);
        try {
            try {
                observeReactReload(reactHostImpl, m16219b, atomicBoolean, c12524p61, reactHostImpl.m16227j(isRetry ? REACT_RELOAD_RETRY_REASON : REACT_RELOAD_REASON), isRetry);
            } catch (Throwable th) {
                reactHostImpl.m16228k(c12524p61);
                captureNativeRestartFailure(RESTART_FAILURE_REASON_OBSERVER_START_FAILED, th, isRetry);
            }
        } catch (Throwable th2) {
            reactHostImpl.m16228k(c12524p61);
            if (isRetry) {
                captureNativeRestartFailure(RESTART_FAILURE_REASON_RETRY_DISPATCH_FAILED, th2, isRetry);
            } else {
                AbstractC6925S.m30752i(TAG, "restartAppAndroid — reload dispatch failed on the UI thread", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 getUpdateInfoAndroid$lambda$18(Promise promise, C0718Kg c0718Kg) {
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean("isUpdateAvailable", c0718Kg.f8099b == 2);
        createMap.putInt(C5668j.f41196h, c0718Kg.f8098a);
        promise.resolve(createMap);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUpdateInfoAndroid$lambda$20(Promise promise, Exception exc) {
        AbstractC10379bz0.m10865q(exc, "error");
        String message = exc.getMessage();
        if (message == null) {
            message = "Failed to get update info.";
        }
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_UPDATE_INFO_CHECK_FAILED");
        m34589g.putString("message", message);
        createMap.putMap("error", m34589g);
        promise.resolve(createMap);
    }

    private static final Ti2 isAppAvailableInPlayStoreAndroid$lambda$6$lambda$5(boolean z, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", z);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isAppAvailableInPlayStoreAndroid$lambda$9(String str, Promise promise) {
        try {
            URLConnection openConnection = new URL("https://play.google.com/store/apps/details?id=" + str).openConnection();
            AbstractC10379bz0.m10863o(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod(C3335Cc.f28222a);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            boolean z = httpURLConnection.getResponseCode() == 200;
            playStoreAvailabilityCache.put(str, Boolean.valueOf(z));
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            isAppAvailableInPlayStoreAndroid$lambda$9$lambda$8(z, createMap);
            promise.resolve(createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to check Play Store availability.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_AVAILABILITY_CHECK_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
    }

    private static final Ti2 isAppAvailableInPlayStoreAndroid$lambda$9$lambda$8(boolean z, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", z);
        return Ti2.f14964a;
    }

    private static final Ti2 launchApp$lambda$0(Activity activity, String str, WritableMap writableMap) {
        Intent launchIntentForPackage;
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        AbstractC10379bz0.m10865q(str, "packageName");
        boolean z = false;
        if (activity != null && (launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(str)) != null) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, launchIntentForPackage);
            z = true;
        }
        writableMap.putBoolean("value", z);
        return Ti2.f14964a;
    }

    private final void observeReactReload(final InterfaceC9029Gz1 reactHost, final ReactContext previousReactContext, final AtomicBoolean didInitializeNewContext, final InterfaceC11555jA1 listener, final A62 reloadTask, final boolean isRetry) {
        new Thread(new Runnable() { // from class: m61
            @Override // java.lang.Runnable
            public final void run() {
                NativePlatformModule.observeReactReload$lambda$25(NativePlatformModule.this, reactHost, previousReactContext, didInitializeNewContext, reloadTask, listener, isRetry);
            }
        }, RESTART_OBSERVER_THREAD_NAME).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void observeReactReload$lambda$25(com.app.gamebooster.turbomodule.platform.NativePlatformModule r1, p000.InterfaceC9029Gz1 r2, com.facebook.react.bridge.ReactContext r3, java.util.concurrent.atomic.AtomicBoolean r4, p000.A62 r5, p000.InterfaceC11555jA1 r6, boolean r7) {
        /*
            r0 = 0
            o61 r3 = r1.classifyReactReload(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lc java.lang.InterruptedException -> L1e
            r4 = r2
            com.facebook.react.runtime.ReactHostImpl r4 = (com.facebook.react.runtime.ReactHostImpl) r4
            r4.m16228k(r6)
            goto L2e
        Lc:
            r3 = move-exception
            o61 r4 = new o61     // Catch: java.lang.Throwable -> L1c
            java.lang.String r5 = "reload-observer-failed"
            r4.<init>(r5, r3, r0)     // Catch: java.lang.Throwable -> L1c
        L14:
            r3 = r2
            com.facebook.react.runtime.ReactHostImpl r3 = (com.facebook.react.runtime.ReactHostImpl) r3
            r3.m16228k(r6)
            r3 = r4
            goto L2e
        L1c:
            r1 = move-exception
            goto L4f
        L1e:
            r3 = move-exception
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L1c
            r4.interrupt()     // Catch: java.lang.Throwable -> L1c
            o61 r4 = new o61     // Catch: java.lang.Throwable -> L1c
            java.lang.String r5 = "reload-observer-interrupted"
            r4.<init>(r5, r3, r0)     // Catch: java.lang.Throwable -> L1c
            goto L14
        L2e:
            if (r3 == 0) goto L4e
            java.lang.String r4 = r3.f53747a
            java.lang.Throwable r5 = r3.f53748b
            r1.captureNativeRestartFailure(r4, r5, r7)
            if (r7 != 0) goto L4e
            boolean r3 = r3.f53749c
            if (r3 == 0) goto L4e
            c01 r3 = new c01     // Catch: java.lang.Throwable -> L47
            r4 = 5
            r3.<init>(r4, r1, r2)     // Catch: java.lang.Throwable -> L47
            com.facebook.react.bridge.UiThreadUtil.runOnUiThread(r3)     // Catch: java.lang.Throwable -> L47
            goto L4e
        L47:
            r2 = move-exception
            java.lang.String r3 = "reload-retry-dispatch-failed"
            r4 = 1
            r1.captureNativeRestartFailure(r3, r2, r4)
        L4e:
            return
        L4f:
            com.facebook.react.runtime.ReactHostImpl r2 = (com.facebook.react.runtime.ReactHostImpl) r2
            r2.m16228k(r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.turbomodule.platform.NativePlatformModule.observeReactReload$lambda$25(com.app.gamebooster.turbomodule.platform.NativePlatformModule, Gz1, com.facebook.react.bridge.ReactContext, java.util.concurrent.atomic.AtomicBoolean, A62, jA1, boolean):void");
    }

    private static final Ti2 openAppDetailsSettingsAndroid$lambda$13(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 openAppInPlayStoreAndroid$lambda$2(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 openAppInPlayStoreAndroid$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 openAppStoreIOS$lambda$28(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", false);
        return Ti2.f14964a;
    }

    private static final Ti2 openAppStoreURLIOS$lambda$29(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", false);
        return Ti2.f14964a;
    }

    private static final Ti2 openBatteryOptimizationsSettingsAndroid$lambda$14(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 openBatterySummaryAndroid$lambda$11(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 restartAppAndroid$lambda$23(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 restartAppIOS$lambda$27(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", false);
        return Ti2.f14964a;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivity(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivity(p1);
    }

    private static final Ti2 setLanguageDataAndroid$lambda$16(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 setUserLanguageAndroid$lambda$15(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void beginRefundRequestIOS(String productId, Promise promise) {
        AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        beginRefundRequestIOS$lambda$30(createMap);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void checkMultipleAppsInstalledIOS(ReadableArray appIdentifiers, Promise promise) {
        AbstractC10379bz0.m10865q(appIdentifiers, "appIdentifiers");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        promise.resolve(Arguments.createArray());
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap clearAppCacheAndroid() {
        try {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            clearAppCacheAndroid$lambda$21(this, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to clear app cache.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_APP_CACHE_CLEAR_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void clearPlayStoreAvailabilityCacheAndroid() {
        playStoreAvailabilityCache.clear();
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public String generateUuidV7() {
        String uuid = AbstractC12296nl2.f53439a.mo6038a().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        return uuid;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableArray getDeclaredURLSchemesIOS() {
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        return createArray;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public double getTrackingPermissionStatusIOS() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void getUpdateInfoAndroid(Promise promise) {
        C14213zX1 c14213zX1;
        Task task;
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        Context currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_UPDATE_INFO_CONTEXT_UNAVAILABLE");
            m34589g.putString("message", "Cannot get update info because the current activity is unavailable.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return;
        }
        synchronized (AbstractC14007yB2.class) {
            try {
                if (AbstractC14007yB2.f60957a == null) {
                    Context applicationContext = currentActivity.getApplicationContext();
                    if (applicationContext != null) {
                        currentActivity = applicationContext;
                    }
                    AbstractC14007yB2.f60957a = new C14213zX1(new C7437iw(currentActivity));
                }
                c14213zX1 = AbstractC14007yB2.f60957a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ZB2 zb2 = (ZB2) ((InterfaceC12866rB2) c14213zX1.f61867a).zza();
        C12869rC2 c12869rC2 = zb2.f19075a;
        String packageName = zb2.f19076b.getPackageName();
        C13154sz0 c13154sz0 = C12869rC2.f56003e;
        C13847xC2 c13847xC2 = c12869rC2.f56005a;
        if (c13847xC2 == null) {
            Object[] objArr = {-9};
            c13154sz0.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                AbstractC6925S.m30751h("PlayCore", C13154sz0.m34517c(c13154sz0.f57455a, "onError(%d)", objArr));
            }
            task = Tasks.forException(new InstallException(-9));
        } else {
            c13154sz0.m34518a("requestUpdateInfo(%s)", packageName);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            c13847xC2.m35670a().post(new C11725kC2(c13847xC2, taskCompletionSource, taskCompletionSource, new C11725kC2(c12869rC2, taskCompletionSource, packageName, taskCompletionSource)));
            task = taskCompletionSource.getTask();
        }
        task.addOnSuccessListener(new WX0(new Q51(3, promise), 1)).addOnFailureListener(new C1930b6(2, promise));
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public boolean isApkAutoUpdaterEnabledAndroid() {
        return false;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void isAppAvailableInPlayStoreAndroid(String packageName, Promise promise) {
        AbstractC10379bz0.m10865q(packageName, "packageName");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (AbstractC13814x12.m35599K0(packageName)) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_INVALID_PACKAGE_NAME");
            m34589g.putString("message", "Package name cannot be empty.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return;
        }
        Boolean bool = playStoreAvailabilityCache.get(packageName);
        if (bool == null) {
            new Thread(new RunnableC10383c01(6, packageName, promise)).start();
            return;
        }
        boolean booleanValue = bool.booleanValue();
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        isAppAvailableInPlayStoreAndroid$lambda$6$lambda$5(booleanValue, createMap2);
        promise.resolve(createMap2);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void isAppInstalled(String appIdentifier, Promise promise) {
        AbstractC10379bz0.m10865q(appIdentifier, "appIdentifier");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        boolean z = false;
        try {
            reactApplicationContext.getPackageManager().getApplicationInfo(appIdentifier, 0);
            z = true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        promise.resolve(Boolean.valueOf(z));
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public boolean isWebPaywallEnabledAndroid() {
        return false;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void launchApp(String appIdentifier, Promise promise) {
        WritableMap createMap;
        AbstractC10379bz0.m10865q(appIdentifier, "appIdentifier");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_LAUNCH_ACTIVITY_UNAVAILABLE");
            m34589g.putString("message", "Cannot launch app because the current activity is unavailable.");
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
            return;
        }
        try {
            createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            launchApp$lambda$0(currentActivity, appIdentifier, createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to launch app.";
            }
            createMap = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_LAUNCH_FAILED");
            m34589g2.putString("message", message);
            createMap.putMap("error", m34589g2);
        }
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap openAppDetailsSettingsAndroid() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addFlags(268435456);
            intent.setData(Uri.fromParts("package", "com.app.gamebooster", null));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getReactApplicationContext(), intent);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            openAppDetailsSettingsAndroid$lambda$13(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to open app details settings.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_APP_DETAILS_SETTINGS_OPEN_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap openAppInPlayStoreAndroid(String packageName) {
        Object obj;
        AbstractC10379bz0.m10865q(packageName, "packageName");
        if (AbstractC13814x12.m35599K0(packageName)) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_INVALID_PACKAGE_NAME");
            m34589g.putString("message", "Package name cannot be empty.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_ACTIVITY_UNAVAILABLE");
            m34589g2.putString("message", "Cannot open Play Store because the current activity is unavailable.");
            createMap2.putMap("error", m34589g2);
            return createMap2;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(packageName)));
        List<ResolveInfo> queryIntentActivities = currentActivity.getPackageManager().queryIntentActivities(intent, 0);
        AbstractC10379bz0.m10864p(queryIntentActivities, "queryIntentActivities(...)");
        Iterator<T> it = queryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((ResolveInfo) obj).activityInfo.applicationInfo.packageName, "com.android.vending")) {
                break;
            }
        }
        ResolveInfo resolveInfo = (ResolveInfo) obj;
        if (resolveInfo == null) {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=".concat(packageName)));
            intent2.addFlags(268435456);
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getReactApplicationContext(), intent2);
                WritableMap createMap3 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                openAppInPlayStoreAndroid$lambda$4(createMap3);
                return createMap3;
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Failed to open the Play Store web fallback page.";
                }
                WritableMap createMap4 = Arguments.createMap();
                WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_WEB_OPEN_FAILED");
                m34589g3.putString("message", message);
                createMap4.putMap("error", m34589g3);
                return createMap4;
            }
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
        try {
            intent.addFlags(268435456);
            intent.addFlags(2097152);
            intent.addFlags(67108864);
            intent.setComponent(componentName);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getReactApplicationContext(), intent);
            WritableMap createMap5 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap5, "createMap(...)");
            openAppInPlayStoreAndroid$lambda$2(createMap5);
            return createMap5;
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            if (message2 == null) {
                message2 = "Failed to open the native Play Store page.";
            }
            WritableMap createMap6 = Arguments.createMap();
            WritableMap m34589g4 = AbstractC13186t92.m34589g(createMap6, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_PLAY_STORE_NATIVE_OPEN_FAILED");
            m34589g4.putString("message", message2);
            createMap6.putMap("error", m34589g4);
            return createMap6;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void openAppStoreIOS(double appStoreId, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        openAppStoreIOS$lambda$28(createMap);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void openAppStoreURLIOS(String appStoreURL, Promise promise) {
        AbstractC10379bz0.m10865q(appStoreURL, "appStoreURL");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        openAppStoreURLIOS$lambda$29(createMap);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap openBatteryOptimizationsSettingsAndroid() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            AbstractC13426uh0.m34943G(reactApplicationContext);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            openBatteryOptimizationsSettingsAndroid$lambda$14(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to open battery optimization settings.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_BATTERY_OPTIMIZATIONS_SETTINGS_OPEN_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap openBatterySummaryAndroid() {
        try {
            Intent intent = new Intent("android.intent.action.POWER_USAGE_SUMMARY");
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getReactApplicationContext(), intent);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            openBatterySummaryAndroid$lambda$11(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to open battery summary settings.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_BATTERY_SUMMARY_OPEN_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public void requestTrackingPermissionIOS(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        promise.resolve(0);
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap restartAppAndroid() {
        Object applicationContext = getReactApplicationContext().getApplicationContext();
        InterfaceC9675Sy1 interfaceC9675Sy1 = applicationContext instanceof InterfaceC9675Sy1 ? (InterfaceC9675Sy1) applicationContext : null;
        if (interfaceC9675Sy1 == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_RESTART_REACT_HOST_UNAVAILABLE");
            m34589g.putString("message", "Cannot restart the app because the ReactHost is unavailable.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        try {
            UiThreadUtil.runOnUiThread(new RunnableC10383c01(7, this, ((MainApplication) interfaceC9675Sy1).m16020a()));
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            restartAppAndroid$lambda$23(createMap2);
            return createMap2;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to restart the app.";
            }
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_RESTART_FAILED");
            m34589g2.putString("message", message);
            createMap3.putMap("error", m34589g2);
            return createMap3;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap restartAppIOS() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        restartAppIOS$lambda$27(createMap);
        return createMap;
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap setLanguageDataAndroid(String languageId, String data) {
        AbstractC10379bz0.m10865q(languageId, "languageId");
        AbstractC10379bz0.m10865q(data, "data");
        try {
            AbstractC12767qe2.m33566b(languageId, data);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            setLanguageDataAndroid$lambda$16(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to set language data.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_LANGUAGE_DATA_SET_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativePlatformSpec
    public WritableMap setUserLanguageAndroid(String language) {
        AbstractC10379bz0.m10865q(language, "language");
        try {
            AbstractC12767qe2.m33565a(getReactApplicationContext().getCurrentActivity(), language);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            setUserLanguageAndroid$lambda$15(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to set user language.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PLATFORM_USER_LANGUAGE_SET_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }
}
