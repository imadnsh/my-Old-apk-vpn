package com.app.gamebooster.turbomodule.deviceinfo;

import android.app.ActivityManager;
import android.os.Environment;
import android.os.StatFs;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.BuildConfig;
import com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC1676ZI;
import p000.B00;
import p000.C1357US;
import p000.C8195tn;
import p000.FB1;
import p000.G51;
import p000.RunnableC10383c01;
import p000.Ti2;
import p000.U02;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/deviceinfo/NativeDeviceInfoModule;", "Lcom/app/gamebooster/turbomodule/NativeappDeviceInfoSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "getHardwareId", "(Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/WritableMap;", "isEmulatorAndroid", "()Lcom/facebook/react/bridge/WritableMap;", "getMemoryInfo", "getBatteryInfo", "getInternalStorageFreeSize", "getInternalStorageTotalSize", "getInternalStorageInfo", "getClientVersion", "getBuildVersion", "getSystemThermalStateIOS", "invalidate", "()V", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "blockingExecutor", "Ljava/util/concurrent/ExecutorService;", "Companion", "G51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NativeDeviceInfoModule extends NativeappDeviceInfoSpec {
    public static final int $stable = 8;
    public static final G51 Companion = new G51();
    public static final String NAME = "NativeappDeviceInfo";
    private final ExecutorService blockingExecutor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeDeviceInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.blockingExecutor = Executors.newSingleThreadExecutor();
    }

    private static final Ti2 getBatteryInfo$lambda$4(C8195tn c8195tn, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putInt("level", c8195tn.f57997a);
        writableMap.putInt("scale", c8195tn.f57998b);
        writableMap.putDouble("temperature", c8195tn.f57999c);
        return Ti2.f14964a;
    }

    private static final Ti2 getBuildVersion$lambda$9(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", "139");
        return Ti2.f14964a;
    }

    private static final Ti2 getClientVersion$lambda$8(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", BuildConfig.VERSION_NAME);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHardwareId$lambda$1(NativeDeviceInfoModule nativeDeviceInfoModule, Promise promise) {
        try {
            String m7314a = C1357US.m7314a(nativeDeviceInfoModule.getReactApplicationContext().getApplicationContext());
            if (m7314a != null) {
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                getHardwareId$lambda$1$lambda$0(m7314a, createMap);
                promise.resolve(createMap);
                return;
            }
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            WritableMap createMap3 = Arguments.createMap();
            createMap3.putString(BackendInternalErrorDeserializer.CODE, "HARDWARE_ID_UNAVAILABLE");
            createMap3.putString("message", "Failed to get hardware id.");
            createMap2.putMap("error", createMap3);
            promise.resolve(createMap2);
        } catch (Throwable th) {
            String message = th.getMessage();
            String str = message != null ? message : "Failed to get hardware id.";
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "HARDWARE_ID_READ_FAILED");
            m34589g.putString("message", str);
            createMap4.putMap("error", m34589g);
            promise.resolve(createMap4);
        }
    }

    private static final Ti2 getHardwareId$lambda$1$lambda$0(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    private static final Ti2 getInternalStorageFreeSize$lambda$5(long j, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putDouble("value", j);
        return Ti2.f14964a;
    }

    private static final Ti2 getInternalStorageInfo$lambda$7(U02 u02, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putDouble(C5126m4.i.f35975l, u02.f15135a);
        writableMap.putDouble("free", u02.f15136b);
        writableMap.putDouble("used", u02.f15137c);
        return Ti2.f14964a;
    }

    private static final Ti2 getInternalStorageTotalSize$lambda$6(long j, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putDouble("value", j);
        return Ti2.f14964a;
    }

    private static final Ti2 getMemoryInfo$lambda$3(long j, long j2, long j3, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putDouble(C5126m4.i.f35975l, j);
        writableMap.putDouble("available", j2);
        writableMap.putDouble("used", j3);
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r4.getDefaultSensor(4) == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final p000.Ti2 isEmulatorAndroid$lambda$2(p000.B00 r4, com.facebook.react.bridge.WritableMap r5) {
        /*
            java.lang.String r0 = "$this$ok"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            r4.getClass()
            r0 = 0
            boolean r1 = p000.B00.m421a()     // Catch: java.lang.Exception -> L56
            r2 = 1
            if (r1 != 0) goto L55
            kotlin.jvm.functions.Function1 r1 = r4.f750b     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = "ro.kernel.qemu"
            java.lang.Object r1 = r1.invoke(r3)     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = "1"
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r3)     // Catch: java.lang.Exception -> L56
            if (r1 != 0) goto L55
            java.lang.String[] r1 = android.os.Build.SUPPORTED_ABIS     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = "SUPPORTED_ABIS"
            p000.AbstractC10379bz0.m10864p(r1, r3)     // Catch: java.lang.Exception -> L56
            java.lang.Object r1 = p000.AbstractC7626li.m32304w0(r1)     // Catch: java.lang.Exception -> L56
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L56
            if (r1 == 0) goto L38
            java.lang.String r3 = "x86"
            boolean r1 = p000.AbstractC13814x12.m35631y0(r1, r3, r0)     // Catch: java.lang.Exception -> L56
            if (r1 != r2) goto L38
            goto L55
        L38:
            android.content.Context r4 = r4.f749a     // Catch: java.lang.Exception -> L56
            if (r4 != 0) goto L3d
            goto L56
        L3d:
            java.lang.String r1 = "sensor"
            java.lang.Object r4 = r4.getSystemService(r1)     // Catch: java.lang.Exception -> L56
            android.hardware.SensorManager r4 = (android.hardware.SensorManager) r4     // Catch: java.lang.Exception -> L56
            if (r4 != 0) goto L48
            goto L55
        L48:
            android.hardware.Sensor r1 = r4.getDefaultSensor(r2)     // Catch: java.lang.Exception -> L56
            if (r1 == 0) goto L55
            r1 = 4
            android.hardware.Sensor r4 = r4.getDefaultSensor(r1)     // Catch: java.lang.Exception -> L56
            if (r4 != 0) goto L56
        L55:
            r0 = r2
        L56:
            java.lang.String r4 = "value"
            r5.putBoolean(r4, r0)
            Ti2 r4 = p000.Ti2.f14964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.turbomodule.deviceinfo.NativeDeviceInfoModule.isEmulatorAndroid$lambda$2(B00, com.facebook.react.bridge.WritableMap):Ti2");
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getBatteryInfo() {
        C8195tn c8195tn = AbstractC1676ZI.f19139d;
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        getBatteryInfo$lambda$4(c8195tn, createMap);
        return createMap;
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getBuildVersion() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        getBuildVersion$lambda$9(createMap);
        return createMap;
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getClientVersion() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        getClientVersion$lambda$8(createMap);
        return createMap;
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public void getHardwareId(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        this.blockingExecutor.execute(new RunnableC10383c01(3, this, promise));
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getInternalStorageFreeSize() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            long m2156c0 = FB1.m2156c0(reactApplicationContext);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getInternalStorageFreeSize$lambda$5(m2156c0, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read free internal storage size.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "STORAGE_FREE_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getInternalStorageInfo() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            U02 m2151W = FB1.m2151W(reactApplicationContext);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getInternalStorageInfo$lambda$7(m2151W, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read internal storage info.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "STORAGE_INFO_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getInternalStorageTotalSize() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long blockSizeLong = statFs.getBlockSizeLong() * statFs.getBlockCountLong();
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getInternalStorageTotalSize$lambda$6(blockSizeLong, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read total internal storage size.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "STORAGE_TOTAL_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getMemoryInfo() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            Object systemService = reactApplicationContext.getSystemService("activity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            Object systemService2 = reactApplicationContext.getSystemService("activity");
            AbstractC10379bz0.m10863o(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService2).getMemoryInfo(memoryInfo2);
            long j2 = memoryInfo2.availMem;
            long j3 = j - j2;
            long j4 = j3 < 0 ? 0L : j3;
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getMemoryInfo$lambda$3(j, j2, j4, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read memory info.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "MEMORY_INFO_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap getSystemThermalStateIOS() {
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "SYSTEM_THERMAL_STATE_UNAVAILABLE");
        m34589g.putString("message", "getSystemThermalStateIOS is an iOS-only diagnostic; call it from a platform guard.");
        createMap.putMap("error", m34589g);
        return createMap;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.blockingExecutor.shutdown();
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeappDeviceInfoSpec
    public WritableMap isEmulatorAndroid() {
        try {
            B00 b00 = new B00(getReactApplicationContext());
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            isEmulatorAndroid$lambda$2(b00, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to check if device is an emulator.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "IS_EMULATOR_REQUEST_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }
}
