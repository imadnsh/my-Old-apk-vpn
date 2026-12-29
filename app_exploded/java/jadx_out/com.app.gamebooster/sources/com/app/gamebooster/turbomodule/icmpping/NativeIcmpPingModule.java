package com.app.gamebooster.turbomodule.icmpping;

import android.content.Intent;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.features.ping.NetworkPingService;
import com.app.gamebooster.turbomodule.NativeIcmpPingSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C0952OG;
import p000.C10571d81;
import p000.C10734e81;
import p000.C8224uF;
import p000.C9548Qp0;
import p000.ExecutorC0554IO;
import p000.InterfaceC0560IU;
import p000.InterfaceC1218SG;
import p000.Q51;
import p000.S51;
import p000.T51;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;", "Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "LQp0;", "eventBus", "LIU;", "dispatchers", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;LQp0;LIU;)V", "", "forceTcp", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "icmpSinglePing", "(ZLcom/facebook/react/bridge/Promise;)V", "", "intervalMillis", "Lcom/facebook/react/bridge/WritableMap;", "startIcmpPingService", "(DZ)Lcom/facebook/react/bridge/WritableMap;", "stopIcmpPingService", "()Lcom/facebook/react/bridge/WritableMap;", "cancelIcmpPingIOS", "()V", "invalidate", "LSG;", "scope", "LSG;", "Companion", "T51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NativeIcmpPingModule extends NativeIcmpPingSpec {
    public static final int $stable = 8;
    public static final T51 Companion = new T51();
    public static final String NAME = "NativeIcmpPing";
    private static final String TAG = "NativeIcmpPingModule";
    private final InterfaceC1218SG scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeIcmpPingModule(ReactApplicationContext reactApplicationContext, C9548Qp0 c9548Qp0, InterfaceC0560IU interfaceC0560IU) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(c9548Qp0, "eventBus");
        AbstractC10379bz0.m10865q(interfaceC0560IU, "dispatchers");
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), AbstractC0624JU.f7176a).plus(new C0952OG("NativeIcmpPing")));
        this.scope = m8923b;
        AbstractC13263th0.m34687G(m8923b, null, null, new S51(c9548Qp0, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 icmpSinglePing$lambda$1(Promise promise, String str) {
        AbstractC10379bz0.m10865q(str, "metricsJson");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        icmpSinglePing$lambda$1$lambda$0(str, createMap);
        promise.resolve(createMap);
        return Ti2.f14964a;
    }

    private static final Ti2 icmpSinglePing$lambda$1$lambda$0(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 icmpSinglePing$lambda$2(Promise promise, String str) {
        AbstractC10379bz0.m10865q(str, "error");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putString(BackendInternalErrorDeserializer.CODE, "ICMP_PING_SINGLE_PING_FAILED");
        createMap2.putString("message", str);
        createMap.putMap("error", createMap2);
        promise.resolve(createMap);
        return Ti2.f14964a;
    }

    private static final Ti2 startIcmpPingService$lambda$3(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 stopIcmpPingService$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeIcmpPingSpec
    public void cancelIcmpPingIOS() {
    }

    @Override // com.app.gamebooster.turbomodule.NativeIcmpPingSpec
    public void icmpSinglePing(boolean forceTcp, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        String m10800v = AbstractC10369bv2.m10800v(reactApplicationContext);
        Q51 q51 = new Q51(0, promise);
        Q51 q512 = new Q51(1, promise);
        AtomicReference atomicReference = C10734e81.f43844b;
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) atomicReference.get();
        if (interfaceC1218SG != null) {
            AbstractC1676ZI.m8932k(interfaceC1218SG, null);
        }
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        C8224uF m8923b = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()));
        atomicReference.set(m8923b);
        AbstractC13263th0.m34687G(m8923b, null, null, new C10571d81(forceTcp, m10800v, m8923b, q51, q512, null), 3);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        AbstractC1676ZI.m8932k(this.scope, null);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeIcmpPingSpec
    public WritableMap startIcmpPingService(double intervalMillis, boolean forceTcp) {
        try {
            Intent intent = new Intent(getReactApplicationContext(), (Class<?>) NetworkPingService.class);
            int i = (int) intervalMillis;
            if (i < 1) {
                i = 1;
            }
            intent.putExtra("intervalMillis", i);
            intent.putExtra("forceTcp", forceTcp);
            getReactApplicationContext().startForegroundService(intent);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            startIcmpPingService$lambda$3(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to start ping service.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ICMP_PING_SERVICE_START_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeIcmpPingSpec
    public WritableMap stopIcmpPingService() {
        try {
            Intent intent = new Intent(getReactApplicationContext(), (Class<?>) NetworkPingService.class);
            intent.setAction("com.app.gamebooster.STOP_NETWORK_PING");
            getReactApplicationContext().startService(intent);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            stopIcmpPingService$lambda$4(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to stop ping service.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ICMP_PING_SERVICE_STOP_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }
}
