package com.app.gamebooster.turbomodule.vpn;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.turbomodule.NativeVpnSpec;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13100sh0;
import p000.AbstractC13186t92;
import p000.AbstractC8207tz;
import p000.C0743L4;
import p000.C11170gq2;
import p000.C11356hy1;
import p000.C12148mq2;
import p000.C13333u41;
import p000.C7700mq;
import p000.Oq2;
import p000.Pq2;
import p000.Q61;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;", "Lcom/app/gamebooster/turbomodule/NativeVpnSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "LOq2;", "sessionRepository", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;LOq2;)V", "LTi2;", "startSoftrouterService", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "options", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "prepareVpn", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "disconnectVpn", "stopOptimizationEngine", "(Lcom/facebook/react/bridge/Promise;)V", "invalidate", "LOq2;", "LL4;", "activityResultDispatcher", "LL4;", "Lcom/facebook/react/bridge/ActivityEventListener;", "activityEventListener", "Lcom/facebook/react/bridge/ActivityEventListener;", "Companion", "Q61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NativeVpnModule extends NativeVpnSpec {
    public static final int $stable = 8;
    public static final Q61 Companion = new Q61();
    public static final String NAME = "NativeVpn";
    private static final String TAG = "NativeVpnModule";
    private static final int VPN_PERMISSION_REQUEST_CODE;
    private static NativeVpnModule instance;
    private final ActivityEventListener activityEventListener;
    private final C0743L4 activityResultDispatcher;
    private final Oq2 sessionRepository;

    static {
        AtomicInteger atomicInteger = C0743L4.f8400b;
        VPN_PERMISSION_REQUEST_CODE = C0743L4.f8400b.incrementAndGet();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeVpnModule(ReactApplicationContext reactApplicationContext, Oq2 oq2) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(oq2, "sessionRepository");
        this.sessionRepository = oq2;
        this.activityResultDispatcher = new C0743L4();
        C7700mq c7700mq = new C7700mq(this, 2);
        this.activityEventListener = c7700mq;
        instance = this;
        reactApplicationContext.addActivityEventListener(c7700mq);
    }

    public static final void emitAnalysisOutcome(String str, C11356hy1 c11356hy1) {
        Companion.getClass();
        Q61.m5876a(str, c11356hy1);
    }

    public static final void emitAnalysisProgress(C11170gq2 c11170gq2) {
        Companion.getClass();
        Q61.m5877b(c11170gq2);
    }

    public static final void emitVpnPrepareStatus(Pq2 pq2) {
        Companion.getClass();
        Q61.m5878c(pq2);
    }

    public static final void emitVpnStatus(Pq2 pq2) {
        Companion.getClass();
        Q61.m5879d(pq2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareVpn$lambda$2(NativeVpnModule nativeVpnModule, Promise promise, int i, Intent intent) {
        if (i != -1) {
            Q61 q61 = Companion;
            Pq2 pq2 = Pq2.f11918c;
            q61.getClass();
            Q61.m5878c(pq2);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            prepareVpn$lambda$2$lambda$1(createMap);
            promise.resolve(createMap);
            return;
        }
        Q61 q612 = Companion;
        Pq2 pq22 = Pq2.f11917b;
        q612.getClass();
        Q61.m5878c(pq22);
        nativeVpnModule.startSoftrouterService();
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        prepareVpn$lambda$2$lambda$0(createMap2);
        promise.resolve(createMap2);
    }

    private static final Ti2 prepareVpn$lambda$2$lambda$0(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        Pq2 pq2 = Pq2.f11917b;
        writableMap.putString("status", C5126m4.i.f35966g0);
        return Ti2.f14964a;
    }

    private static final Ti2 prepareVpn$lambda$2$lambda$1(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        Pq2 pq2 = Pq2.f11917b;
        writableMap.putString("status", "cancelled");
        return Ti2.f14964a;
    }

    private static final Ti2 prepareVpn$lambda$3(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        Pq2 pq2 = Pq2.f11917b;
        writableMap.putString("status", C5126m4.i.f35966g0);
        return Ti2.f14964a;
    }

    private final void startSoftrouterService() {
        C12148mq2 c12148mq2 = this.sessionRepository.f11171a;
        if (c12148mq2 == null) {
            AbstractC6925S.m30769z(TAG, "No prepared session; not starting the VPN service.");
            return;
        }
        int i = SoftrouterService.f26608j;
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = new Intent(currentActivity, (Class<?>) SoftrouterService.class);
            intent.setAction("com.app.gamebooster.START");
            intent.putExtra("com.app.gamebooster.SESSION_CONFIG", c12148mq2);
            currentActivity.startService(intent);
        }
    }

    private static final Ti2 stopOptimizationEngine$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeVpnSpec
    public void disconnectVpn() {
        int i = SoftrouterService.f26608j;
        AbstractC13100sh0.m34346X(getReactApplicationContext().getCurrentActivity());
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.activityResultDispatcher.m4240b(VPN_PERMISSION_REQUEST_CODE);
        getReactApplicationContext().removeActivityEventListener(this.activityEventListener);
        if (instance == this) {
            instance = null;
        }
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeVpnSpec
    public void prepareVpn(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(options, "options");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        List m7484S = Uv2.m7484S("finalServer", "regionId", "continent", "pingType", "pingExperiments", "pingPackets", "simultaneousPing", RemoteConfigConstants.RequestFieldKey.APP_ID, "rateLimitPercent", "tcpRoutes", "udpRoutes");
        Iterator it = AbstractC8207tz.m34810f1(Uv2.m7483R("packages"), AbstractC8207tz.m34810f1(Uv2.m7483R("dnsServers"), AbstractC8207tz.m34810f1(Uv2.m7484S("launcherRulesEnabled", "allowMultiBridgeRoute"), m7484S))).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!options.hasKey(str) || options.isNull(str)) {
                String str2 = "Missing required option: " + str + ".";
                AbstractC10379bz0.m10865q(str2, "message");
                WritableMap createMap = Arguments.createMap();
                WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_INVALID_OPTIONS");
                m34589g.putString("message", str2);
                createMap.putMap("error", m34589g);
                promise.resolve(createMap);
                return;
            }
        }
        double d = options.getDouble("finalServer");
        double d2 = options.getDouble("regionId");
        double d3 = options.getDouble("continent");
        double d4 = options.getDouble("pingType");
        double d5 = options.getDouble("pingExperiments");
        double d6 = options.getDouble("pingPackets");
        double d7 = options.getDouble("simultaneousPing");
        double d8 = options.getDouble(RemoteConfigConstants.RequestFieldKey.APP_ID);
        ReadableArray array = options.getArray("packages");
        AbstractC10379bz0.m10862n(array);
        String string = options.getString("dnsServers");
        AbstractC10379bz0.m10862n(string);
        boolean z = options.getBoolean("launcherRulesEnabled");
        double d9 = options.getDouble("rateLimitPercent");
        boolean z2 = options.getBoolean("allowMultiBridgeRoute");
        double d10 = options.getDouble("tcpRoutes");
        double d11 = options.getDouble("udpRoutes");
        String string2 = (!options.hasKey("proxyRules") || options.isNull("proxyRules")) ? null : options.getString("proxyRules");
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_INVALID_REGION");
            m34589g2.putString("message", "Region id should not be less than 0.");
            createMap2.putMap("error", m34589g2);
            promise.resolve(createMap2);
            return;
        }
        int i = (int) d8;
        if (i <= 0) {
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_INVALID_APP_ID");
            m34589g3.putString("message", "App id should be greater than 0.");
            createMap3.putMap("error", m34589g3);
            promise.resolve(createMap3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = array.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i;
            int i4 = size;
            if (array.getType(i2) != ReadableType.String) {
                String str3 = "Expected String at packages[" + i2 + "].";
                AbstractC10379bz0.m10865q(str3, "message");
                WritableMap createMap4 = Arguments.createMap();
                WritableMap m34589g4 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_INVALID_PACKAGE_TYPE");
                m34589g4.putString("message", str3);
                createMap4.putMap("error", m34589g4);
                promise.resolve(createMap4);
                return;
            }
            String string3 = array.getString(i2);
            if (string3 == null) {
                String str4 = "Package at index " + i2 + " is null.";
                AbstractC10379bz0.m10865q(str4, "message");
                WritableMap createMap5 = Arguments.createMap();
                WritableMap m34589g5 = AbstractC13186t92.m34589g(createMap5, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_NULL_PACKAGE");
                m34589g5.putString("message", str4);
                createMap5.putMap("error", m34589g5);
                promise.resolve(createMap5);
                return;
            }
            arrayList.add(string3);
            i2++;
            size = i4;
            i = i3;
        }
        int i5 = i;
        Oq2 oq2 = this.sessionRepository;
        C12148mq2 c12148mq2 = new C12148mq2((int) d, (int) d2, (int) d3, (int) d4, (int) d5, (int) d6, (int) d7, i5, arrayList, string, z, (int) d9, z2, (int) d10, (int) d11, string2);
        oq2.getClass();
        oq2.f11171a = c12148mq2;
        Intent prepare = VpnService.prepare(getReactApplicationContext());
        if (prepare == null) {
            Q61 q61 = Companion;
            Pq2 pq2 = Pq2.f11917b;
            q61.getClass();
            Q61.m5878c(pq2);
            startSoftrouterService();
            WritableMap createMap6 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap6, "createMap(...)");
            prepareVpn$lambda$3(createMap6);
            promise.resolve(createMap6);
            return;
        }
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap7 = Arguments.createMap();
            WritableMap m34589g6 = AbstractC13186t92.m34589g(createMap7, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_NO_ACTIVITY");
            m34589g6.putString("message", "Activity doesn't exist.");
            createMap7.putMap("error", m34589g6);
            promise.resolve(createMap7);
            return;
        }
        try {
            if (this.activityResultDispatcher.m4241c(VPN_PERMISSION_REQUEST_CODE, currentActivity, prepare, new C13333u41(this, promise))) {
                return;
            }
            WritableMap createMap8 = Arguments.createMap();
            WritableMap m34589g7 = AbstractC13186t92.m34589g(createMap8, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_ALREADY_IN_FLIGHT");
            m34589g7.putString("message", "A VPN permission request is already in flight.");
            createMap8.putMap("error", m34589g7);
            promise.resolve(createMap8);
        } catch (Throwable th) {
            this.activityResultDispatcher.m4240b(VPN_PERMISSION_REQUEST_CODE);
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to request VPN preparation.";
            }
            WritableMap createMap9 = Arguments.createMap();
            WritableMap m34589g8 = AbstractC13186t92.m34589g(createMap9, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_PREPARE_PERMISSION_EXCEPTION");
            m34589g8.putString("message", message);
            createMap9.putMap("error", m34589g8);
            promise.resolve(createMap9);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeVpnSpec
    public void stopOptimizationEngine(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            SoftrouterService.stopClient();
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            stopOptimizationEngine$lambda$4(createMap);
            promise.resolve(createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to stop the optimization engine.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "VPN_STOP_OPTIMIZATION_ENGINE_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
    }
}
