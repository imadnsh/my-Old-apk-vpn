package com.app.gamebooster.turbomodule.dnsoptimizer;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.NativeDnsOptimizerSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC13032sC2;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C0567Ib;
import p000.C0952OG;
import p000.C1201S;
import p000.C12125mj0;
import p000.C1225SN;
import p000.C6552fG;
import p000.C6763iV;
import p000.C8433xN;
import p000.ExecutorC0554IO;
import p000.H51;
import p000.I51;
import p000.InterfaceC0560IU;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.J51;
import p000.Ti2;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;", "Lcom/app/gamebooster/turbomodule/NativeDnsOptimizerSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "LIU;", "dispatchers", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/Function0;", "LTi2;", "onSettled", "Lkotlin/Function1;", "Lcom/facebook/react/bridge/WritableMap;", "settleOnce", "(Lcom/facebook/react/bridge/Promise;Lte0;)Lkotlin/jvm/functions/Function1;", "LZA0;", "job", "settle", "settleIfNeverRan", "(LZA0;Lkotlin/jvm/functions/Function1;)V", "moduleInvalidatedError", "()Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/bridge/ReadableArray;", "servers", "benchmarkRound", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "getCurrentDnsServers", "(Lcom/facebook/react/bridge/Promise;)V", "invalidate", "()V", "LIU;", "LiV;", "admission", "LiV;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalidated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LSG;", "scope", "LSG;", "Companion", "H51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeDnsOptimizerModule extends NativeDnsOptimizerSpec {
    public static final int $stable = 8;
    public static final H51 Companion = new H51();
    public static final String NAME = "NativeDnsOptimizer";
    private final C6763iV admission;
    private final InterfaceC0560IU dispatchers;
    private final AtomicBoolean invalidated;
    private final InterfaceC1218SG scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeDnsOptimizerModule(ReactApplicationContext reactApplicationContext, InterfaceC0560IU interfaceC0560IU) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(interfaceC0560IU, "dispatchers");
        this.dispatchers = interfaceC0560IU;
        this.admission = new C6763iV();
        this.invalidated = new AtomicBoolean(false);
        this.scope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), new C0952OG("NativeDnsOptimizer")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 benchmarkRound$lambda$0(NativeDnsOptimizerModule nativeDnsOptimizerModule) {
        if (nativeDnsOptimizerModule.admission.f47143a.updateAndGet(new C8433xN(1)) >= 0) {
            return Ti2.f14964a;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WritableMap moduleInvalidatedError() {
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "DNS_OPTIMIZER_MODULE_INVALIDATED");
        m34589g.putString("message", "The DNS optimizer module is no longer available.");
        createMap.putMap("error", m34589g);
        return createMap;
    }

    private final void settleIfNeverRan(ZA0 job, Function1 settle) {
        job.mo8849A(new C1201S(20, settle, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 settleIfNeverRan$lambda$3(Function1 function1, NativeDnsOptimizerModule nativeDnsOptimizerModule, Throwable th) {
        function1.invoke(nativeDnsOptimizerModule.moduleInvalidatedError());
        return Ti2.f14964a;
    }

    private final Function1 settleOnce(Promise promise, InterfaceC13254te0 onSettled) {
        return new C0567Ib(new AtomicBoolean(false), onSettled, promise, 7);
    }

    public static /* synthetic */ Function1 settleOnce$default(NativeDnsOptimizerModule nativeDnsOptimizerModule, Promise promise, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        if ((i & 2) != 0) {
            interfaceC13254te0 = new C12125mj0(29);
        }
        return nativeDnsOptimizerModule.settleOnce(promise, interfaceC13254te0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 settleOnce$lambda$2(AtomicBoolean atomicBoolean, InterfaceC13254te0 interfaceC13254te0, Promise promise, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "result");
        if (atomicBoolean.compareAndSet(false, true)) {
            interfaceC13254te0.invoke();
            promise.resolve(writableMap);
        }
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeDnsOptimizerSpec
    public void benchmarkRound(ReadableArray servers, Promise promise) {
        int i;
        AbstractC10379bz0.m10865q(servers, "servers");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (this.invalidated.get()) {
            promise.resolve(moduleInvalidatedError());
            return;
        }
        try {
            List m31675e0 = AbstractC11621je0.m31675e0(servers);
            AtomicInteger atomicInteger = this.admission.f47143a;
            do {
                i = atomicInteger.get();
                if (i >= 2) {
                    WritableMap createMap = Arguments.createMap();
                    WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "DNS_OPTIMIZER_BUSY");
                    m34589g.putString("message", "Two DNS benchmark rounds are already active.");
                    createMap.putMap("error", m34589g);
                    promise.resolve(createMap);
                    return;
                }
            } while (!atomicInteger.compareAndSet(i, i + 1));
            Function1 function1 = settleOnce(promise, new C6552fG(this, 18));
            InterfaceC1218SG interfaceC1218SG = this.scope;
            ((C1225SN) this.dispatchers).getClass();
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            settleIfNeverRan(AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, new I51(this, function1, m31675e0, null), 2), function1);
        } catch (DnsOptimizerOperationException e) {
            String str = e.f26643a;
            AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
            String str2 = e.f26644b;
            AbstractC10379bz0.m10865q(str2, "message");
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            WritableMap createMap3 = Arguments.createMap();
            createMap3.putString(BackendInternalErrorDeserializer.CODE, str);
            createMap3.putString("message", str2);
            createMap2.putMap("error", createMap3);
            promise.resolve(createMap2);
        } catch (Throwable unused) {
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "DNS_OPTIMIZER_INTERNAL_FAILURE");
            m34589g2.putString("message", "Unexpected DNS optimizer failure.");
            createMap4.putMap("error", m34589g2);
            promise.resolve(createMap4);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeDnsOptimizerSpec
    public void getCurrentDnsServers(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (this.invalidated.get()) {
            promise.resolve(moduleInvalidatedError());
            return;
        }
        Function1 function1 = settleOnce$default(this, promise, null, 2, null);
        InterfaceC1218SG interfaceC1218SG = this.scope;
        ((C1225SN) this.dispatchers).getClass();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        settleIfNeverRan(AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, new J51(this, function1, null), 2), function1);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.invalidated.set(true);
        AbstractC1676ZI.m8932k(this.scope, null);
        super.invalidate();
    }
}
