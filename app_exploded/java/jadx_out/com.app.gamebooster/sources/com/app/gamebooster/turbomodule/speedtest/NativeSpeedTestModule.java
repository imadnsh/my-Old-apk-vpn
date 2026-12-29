package com.app.gamebooster.turbomodule.speedtest;

import com.app.gamebooster.turbomodule.NativeSpeedTestSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import com.speedchecker.android.sdk.SpeedcheckerSDK;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.F61;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\r"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;", "Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "LTi2;", "startSpeedTest", "()V", "interruptSpeedTest", "invalidate", "Companion", "F61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NativeSpeedTestModule extends NativeSpeedTestSpec {
    public static final int $stable = 8;
    public static final F61 Companion = new F61();
    public static final String NAME = "NativeSpeedTest";
    private static volatile NativeSpeedTestModule instance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeSpeedTestModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        instance = this;
    }

    public static final void emitDownloadFinished(double d) {
        F61 f61 = Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("speedMbs", d);
        nativeSpeedTestModule.emitOnSpeedTestDownloadFinished(createMap);
    }

    public static final void emitDownloadProgress(int i, double d, double d2) {
        F61 f61 = Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        createMap.putDouble("speedMbs", d);
        createMap.putDouble("transferredMb", d2);
        nativeSpeedTestModule.emitOnSpeedTestDownloadProgress(createMap);
    }

    public static final void emitDownloadStarted() {
        Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestDownloadStarted();
    }

    public static final void emitError(String str) {
        Companion.getClass();
        AbstractC10379bz0.m10865q(str, "errorMessage");
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("errorMessage", str);
        nativeSpeedTestModule.emitOnSpeedTestError(createMap);
    }

    public static final void emitFetchServerFailed() {
        Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestFetchServerFailed();
    }

    public static final void emitFinished(SpeedTestResult speedTestResult) {
        Companion.getClass();
        F61.m2087a(speedTestResult);
    }

    public static final void emitPingFinished(int i) {
        Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("ping", i);
        nativeSpeedTestModule.emitOnSpeedTestPingFinished(createMap);
    }

    public static final void emitPingStarted() {
        Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestPingStarted();
    }

    public static final void emitUploadFinished(double d) {
        F61 f61 = Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("speedMbs", d);
        nativeSpeedTestModule.emitOnSpeedTestUploadFinished(createMap);
    }

    public static final void emitUploadProgress(int i, double d, double d2) {
        F61 f61 = Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        createMap.putDouble("speedMbs", d);
        createMap.putDouble("transferredMb", d2);
        nativeSpeedTestModule.emitOnSpeedTestUploadProgress(createMap);
    }

    public static final void emitUploadStarted() {
        Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestUploadStarted();
    }

    public static final void emitWarning(String str) {
        Companion.getClass();
        AbstractC10379bz0.m10865q(str, "warningMessage");
        NativeSpeedTestModule nativeSpeedTestModule = instance;
        if (nativeSpeedTestModule == null || nativeSpeedTestModule.mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("warningMessage", str);
        nativeSpeedTestModule.emitOnSpeedTestWarning(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativeSpeedTestSpec
    public void interruptSpeedTest() {
        SpeedcheckerSDK.SpeedTest.interruptTest();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        if (instance == this) {
            instance = null;
        }
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeSpeedTestSpec
    public void startSpeedTest() {
        SpeedcheckerSDK.SpeedTest.startTest(getReactApplicationContext().getCurrentActivity());
    }
}
