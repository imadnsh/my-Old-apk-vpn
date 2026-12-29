package com.app.gamebooster.turbomodule.connectionstats;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeConnectionStatsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C11698k32;
import p000.C12684q51;
import p000.C12847r51;
import p000.C13010s51;
import p000.ExecutorC0554IO;
import p000.InterfaceC1218SG;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;", "Lcom/app/gamebooster/turbomodule/NativeConnectionStatsSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "getAllConnections", "(Lcom/facebook/react/bridge/Promise;)V", "getAllConnectionsCount", "", "enabled", "setRttStatEnabled", "(Z)V", "getLastRttStat", "invalidate", "()V", "LSG;", "moduleScope", "LSG;", "Companion", "q51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeConnectionStatsModule extends NativeConnectionStatsSpec {
    public static final int $stable = 8;
    public static final C12684q51 Companion = new C12684q51();
    public static final String NAME = "NativeConnectionStats";
    private final InterfaceC1218SG moduleScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeConnectionStatsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        this.moduleScope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(m8520b, ExecutorC0554IO.f6345b));
    }

    private static final Ti2 getLastRttStat$lambda$0(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeConnectionStatsSpec
    public void getAllConnections(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        AbstractC13263th0.m34687G(this.moduleScope, null, null, new C12847r51(promise, null), 3);
    }

    @Override // com.app.gamebooster.turbomodule.NativeConnectionStatsSpec
    public void getAllConnectionsCount(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        AbstractC13263th0.m34687G(this.moduleScope, null, null, new C13010s51(promise, null), 3);
    }

    @Override // com.app.gamebooster.turbomodule.NativeConnectionStatsSpec
    public void getLastRttStat(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String lastRttStat = Utils.getLastRttStat();
        if (lastRttStat != null) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getLastRttStat$lambda$0(lastRttStat, createMap);
            promise.resolve(createMap);
            return;
        }
        WritableMap createMap2 = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "CONNECTION_STATS_LAST_RTT_STAT_UNAVAILABLE");
        m34589g.putString("message", "Last RTT statistics are not available.");
        createMap2.putMap("error", m34589g);
        promise.resolve(createMap2);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        AbstractC1676ZI.m8932k(this.moduleScope, null);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeConnectionStatsSpec
    public void setRttStatEnabled(boolean enabled) {
        Utils.setRttStatEnabled(enabled);
    }
}
