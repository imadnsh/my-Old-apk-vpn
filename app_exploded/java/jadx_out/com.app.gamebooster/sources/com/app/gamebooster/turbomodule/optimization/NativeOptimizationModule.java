package com.app.gamebooster.turbomodule.optimization;

import android.app.Activity;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.FinalServerData;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeOptimizationSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13032sC2;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.C0027AP;
import p000.C11543j61;
import p000.C11599jV0;
import p000.C11698k32;
import p000.C11706k61;
import p000.C14119yv0;
import p000.C6552fG;
import p000.C7485jg;
import p000.C8579za;
import p000.C8696Av0;
import p000.C8750Bv0;
import p000.C9128Iv0;
import p000.C9182Jv0;
import p000.C9236Kv0;
import p000.E12;
import p000.ExecutorC0554IO;
import p000.G01;
import p000.InterfaceC1218SG;
import p000.InterfaceC12348o30;
import p000.InterfaceC9290Lv0;
import p000.Q51;
import p000.Ti2;
import p000.W70;
import p000.X70;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010\u0011J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b/\u0010\u001bJ\u000f\u00100\u001a\u00020\u0019H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;", "Lcom/app/gamebooster/turbomodule/NativeOptimizationSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "LX70;", "finalServers", "LG01;", "mobileIsp", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;LX70;LG01;)V", "Lcom/app/gamebooster/FinalServerData;", "finalServerData", "Lorg/json/JSONObject;", "createFinalServerJson", "(Lcom/app/gamebooster/FinalServerData;)Lorg/json/JSONObject;", "Lcom/facebook/react/bridge/WritableMap;", "getappApplications", "()Lcom/facebook/react/bridge/WritableMap;", "", RemoteConfigConstants.RequestFieldKey.APP_ID, "getFinalServers", "(D)Lcom/facebook/react/bridge/WritableMap;", "getAppRegions", "", "enabled", "LTi2;", "setIPv4Enabled", "(Z)V", "setIPv6Enabled", "finalServerId", "finalServerHasIPv6Route", "(D)Z", "", "packageName", "getAppData", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "cancelInitialDataDownload", "(Lcom/facebook/react/bridge/Promise;)V", "perEndpointTimeoutSecs", "downloadInitialData", "(DLcom/facebook/react/bridge/Promise;)V", "getInitialPingRule", "isMobileISP", "getPingRule", "(ZLcom/facebook/react/bridge/Promise;)V", "setIsMobileISP", "invalidate", "()V", "LX70;", "LG01;", "LIv0;", "initialDataLoadController", "LIv0;", "LSG;", "moduleScope", "LSG;", "Companion", "j61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeOptimizationModule extends NativeOptimizationSpec {
    public static final int $stable = 8;
    public static final C11543j61 Companion = new C11543j61();
    private static final int MAX_INITIAL_DATA_PER_ENDPOINT_TIMEOUT_SECS = Integer.MAX_VALUE;
    public static final String NAME = "NativeOptimization";
    private final X70 finalServers;
    private final C9128Iv0 initialDataLoadController;
    private final G01 mobileIsp;
    private final InterfaceC1218SG moduleScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeOptimizationModule(ReactApplicationContext reactApplicationContext, X70 x70, G01 g01) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(x70, "finalServers");
        AbstractC10379bz0.m10865q(g01, "mobileIsp");
        this.finalServers = x70;
        this.mobileIsp = g01;
        this.initialDataLoadController = new C9128Iv0(new C11599jV0(this, 6));
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        this.moduleScope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(m8520b, ExecutorC0554IO.f6345b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 cancelInitialDataDownload$lambda$6(Promise promise) {
        promise.resolve(null);
        return Ti2.f14964a;
    }

    private final JSONObject createFinalServerJson(FinalServerData finalServerData) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", finalServerData.f26601id);
        jSONObject.put("alias", finalServerData.alias);
        jSONObject.put("name", finalServerData.name);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 downloadInitialData$lambda$7(Promise promise, InterfaceC9290Lv0 interfaceC9290Lv0) {
        AbstractC10379bz0.m10865q(interfaceC9290Lv0, "result");
        if (interfaceC9290Lv0 instanceof C9236Kv0) {
            promise.resolve(Double.valueOf(((C9236Kv0) interfaceC9290Lv0).f8277a));
        } else {
            if (!interfaceC9290Lv0.equals(C9182Jv0.f7514a)) {
                throw new NoWhenBranchMatchedException();
            }
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_INITIAL_DATA_LOAD_ALREADY_IN_PROGRESS");
            m34589g.putString("message", "An initial optimization data load is already in progress.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
        }
        return Ti2.f14964a;
    }

    private static final Ti2 getAppRegions$lambda$4(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    private static final Ti2 getappApplications$lambda$2(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    private static final Ti2 getFinalServers$lambda$3(JSONArray jSONArray, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", jSONArray.toString());
        return Ti2.f14964a;
    }

    private static final Ti2 getInitialPingRule$lambda$8(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 initialDataLoadController$lambda$1(NativeOptimizationModule nativeOptimizationModule, int i) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        nativeOptimizationModule.emitOnInitialDataLoadProgress(createMap);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void cancelInitialDataDownload(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        C9128Iv0 c9128Iv0 = this.initialDataLoadController;
        C6552fG c6552fG = new C6552fG(promise, 19);
        c9128Iv0.getClass();
        AbstractC13263th0.m34687G(c9128Iv0.f6693c, null, null, new C14119yv0(c9128Iv0, c6552fG, null), 3);
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void downloadInitialData(double perEndpointTimeoutSecs, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (!Double.isNaN(perEndpointTimeoutSecs) && !Double.isInfinite(perEndpointTimeoutSecs) && perEndpointTimeoutSecs >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && perEndpointTimeoutSecs <= 2.147483647E9d) {
            C9128Iv0 c9128Iv0 = this.initialDataLoadController;
            Q51 q51 = new Q51(2, promise);
            c9128Iv0.getClass();
            AbstractC13263th0.m34687G(c9128Iv0.f6693c, null, null, new C8696Av0(c9128Iv0, q51, (int) perEndpointTimeoutSecs, null), 3);
            return;
        }
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_INITIAL_DATA_LOAD_INVALID_PER_ENDPOINT_TIMEOUT");
        m34589g.putString("message", "perEndpointTimeoutSecs must be finite, greater than or equal to 0, and less than or equal to 2147483647.");
        createMap.putMap("error", m34589g);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public boolean finalServerHasIPv6Route(double finalServerId) {
        return Utils.hasIPv6Route((int) finalServerId);
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public WritableMap getAppData(String packageName) {
        AbstractC10379bz0.m10865q(packageName, "packageName");
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_APP_DATA_ACTIVITY_UNAVAILABLE");
            m34589g.putString("message", "Activity unavailable.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        C7485jg m34100i = AbstractC13019s81.m34100i(currentActivity, 0, packageName);
        if (m34100i != null) {
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            createMap2.putString("package", m34100i.f50188c);
            createMap2.putString("name", m34100i.f50186a);
            createMap2.putString(C5126m4.i.f35933K0, m34100i.f50187b);
            return createMap2;
        }
        String str = "Package " + packageName + " was not found.";
        AbstractC10379bz0.m10865q(str, "message");
        WritableMap createMap3 = Arguments.createMap();
        WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_APP_DATA_PACKAGE_NOT_FOUND");
        m34589g2.putString("message", str);
        createMap3.putMap("error", m34589g2);
        return createMap3;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public WritableMap getAppRegions(double appId) {
        String regions = Utils.getRegions((int) appId);
        if (regions != null) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getAppRegions$lambda$4(regions, createMap);
            return createMap;
        }
        WritableMap createMap2 = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_APP_REGIONS_UNAVAILABLE");
        m34589g.putString("message", "App regions are unavailable for the requested app.");
        createMap2.putMap("error", m34589g);
        return createMap2;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public WritableMap getappApplications() {
        String applicationList = Utils.getApplicationList();
        if (applicationList == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_APP_LIST_UNAVAILABLE");
            m34589g.putString("message", "Failed to get app application list.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        if (applicationList.length() == 0) {
            applicationList = "[]";
        }
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        getappApplications$lambda$2(applicationList, createMap2);
        return createMap2;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public WritableMap getFinalServers(double appId) {
        List m34819o1;
        InterfaceC12348o30 interfaceC12348o30 = this.finalServers.f17420a;
        FinalServerData[] finalServersList = Utils.getFinalServersList((int) appId);
        if (finalServersList == null) {
            m34819o1 = null;
        } else {
            List m32302u0 = AbstractC7626li.m32302u0(finalServersList);
            E12.m1727n0();
            AbstractC10379bz0.m10865q(String.CASE_INSENSITIVE_ORDER, "comparator");
            m34819o1 = AbstractC8207tz.m34819o1(new W70(new C8579za(3), 0), m32302u0);
        }
        if (m34819o1 == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_FINAL_SERVERS_UNAVAILABLE");
            m34589g.putString("message", "No final servers available for the requested app.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = m34819o1.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(createFinalServerJson((FinalServerData) it.next()));
            } catch (JSONException unused) {
                WritableMap createMap2 = Arguments.createMap();
                WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_FINAL_SERVERS_UNAVAILABLE");
                m34589g2.putString("message", "Failed to build final servers payload.");
                createMap2.putMap("error", m34589g2);
                return createMap2;
            }
        }
        WritableMap createMap3 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
        getFinalServers$lambda$3(jSONArray, createMap3);
        return createMap3;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public WritableMap getInitialPingRule() {
        String initialPingRule = Utils.getInitialPingRule();
        if (initialPingRule != null) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getInitialPingRule$lambda$8(initialPingRule, createMap);
            return createMap;
        }
        WritableMap createMap2 = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "OPTIMIZATION_INITIAL_PING_RULE_UNAVAILABLE");
        m34589g.putString("message", "No initial ping rule available.");
        createMap2.putMap("error", m34589g);
        return createMap2;
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void getPingRule(boolean isMobileISP, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        AbstractC13263th0.m34687G(this.moduleScope, null, null, new C11706k61(isMobileISP, promise, null), 3);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        C9128Iv0 c9128Iv0 = this.initialDataLoadController;
        if (c9128Iv0.f6699i.compareAndSet(false, true)) {
            c9128Iv0.f6704n = false;
            AbstractC13263th0.m34699T(c9128Iv0.f6692b, new C8750Bv0(c9128Iv0, null));
            AbstractC1676ZI.m8932k(c9128Iv0.f6693c, null);
            c9128Iv0.f6692b.close();
        }
        AbstractC1676ZI.m8932k(this.moduleScope, null);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void setIPv4Enabled(boolean enabled) {
        Utils.setIPv4Enabled(enabled);
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void setIPv6Enabled(boolean enabled) {
        Utils.setIPv6Enabled(enabled);
    }

    @Override // com.app.gamebooster.turbomodule.NativeOptimizationSpec
    public void setIsMobileISP(boolean isMobileISP) {
        this.mobileIsp.f4726a = isMobileISP;
    }
}
