package com.app.gamebooster.turbomodule.eventdispatch;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.app.gamebooster.SessionStatisticsData;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeEventDispatchSpec;
import com.app.gamebooster.turbomodule.eventdispatch.NativeEventDispatchModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.C0419GQ;
import p000.C0493HQ;
import p000.C0746L7;
import p000.C0813M7;
import p000.C10483cf1;
import p000.C10930fM1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12019m20;
import p000.C12182n20;
import p000.C12345o20;
import p000.C12511p20;
import p000.C12837r20;
import p000.C13157t00;
import p000.C1401V9;
import p000.E12;
import p000.InterfaceC12674q20;
import p000.InterfaceC13254te0;
import p000.L51;
import p000.RunnableC7631ln;
import p000.ThreadFactoryC2030cd;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u001bR\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001c\u0010:\u001a\n 9*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;", "Lcom/app/gamebooster/turbomodule/NativeEventDispatchSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "LfM1;", "request", "LTi2;", "schedule", "(LfM1;)V", "LL7;", "event", "", "", "", "runtimeProps", "deliver", "(LfM1;LL7;Ljava/util/Map;)V", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "postToMetricEdge", "(LfM1;Ljava/lang/String;Ljava/util/Map;)V", "Lq20;", "Lcom/facebook/react/bridge/WritableMap;", "toNativeResult", "(Lq20;)Lcom/facebook/react/bridge/WritableMap;", "invalidate", "()V", "baseUrl", "path", "authToken", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "sendEventBatch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "config", "prepareEngagedConnectionEvent", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "cancelEngagedConnectionEvent", "Lr20;", "httpClient", "Lr20;", "LHQ;", "scheduler", "LHQ;", "LM7;", "analyticsDispatcher$delegate", "Lkotlin/Lazy;", "getAnalyticsDispatcher", "()LM7;", "analyticsDispatcher", "Lcf1;", "oneTimeEventStore$delegate", "getOneTimeEventStore", "()Lcf1;", "oneTimeEventStore", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "dispatchExecutor", "Ljava/util/concurrent/ExecutorService;", "Companion", "L51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeEventDispatchModule extends NativeEventDispatchSpec {
    public static final int $stable = 8;
    public static final L51 Companion = new L51();
    private static final int DISPATCH_THREAD_COUNT = 2;
    private static final String DISPATCH_THREAD_NAME = "EventDispatch";
    private static final String ENGAGED_TIMER_THREAD_NAME = "EngagedConnectionTimer";
    public static final String NAME = "NativeEventDispatch";
    private static final String TAG = "EventDispatch";

    /* renamed from: analyticsDispatcher$delegate, reason: from kotlin metadata */
    private final Lazy analyticsDispatcher;
    private final ExecutorService dispatchExecutor;
    private final C12837r20 httpClient;

    /* renamed from: oneTimeEventStore$delegate, reason: from kotlin metadata */
    private final Lazy oneTimeEventStore;
    private final C0493HQ scheduler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeEventDispatchModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.httpClient = new C12837r20();
        this.scheduler = new C0493HQ();
        final int i = 0;
        this.analyticsDispatcher = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: K51

            /* renamed from: b */
            public final /* synthetic */ NativeEventDispatchModule f7629b;

            {
                this.f7629b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                C0813M7 analyticsDispatcher_delegate$lambda$0;
                C10483cf1 oneTimeEventStore_delegate$lambda$1;
                switch (i) {
                    case 0:
                        analyticsDispatcher_delegate$lambda$0 = NativeEventDispatchModule.analyticsDispatcher_delegate$lambda$0(this.f7629b);
                        return analyticsDispatcher_delegate$lambda$0;
                    default:
                        oneTimeEventStore_delegate$lambda$1 = NativeEventDispatchModule.oneTimeEventStore_delegate$lambda$1(this.f7629b);
                        return oneTimeEventStore_delegate$lambda$1;
                }
            }
        });
        final int i2 = 1;
        this.oneTimeEventStore = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: K51

            /* renamed from: b */
            public final /* synthetic */ NativeEventDispatchModule f7629b;

            {
                this.f7629b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                C0813M7 analyticsDispatcher_delegate$lambda$0;
                C10483cf1 oneTimeEventStore_delegate$lambda$1;
                switch (i2) {
                    case 0:
                        analyticsDispatcher_delegate$lambda$0 = NativeEventDispatchModule.analyticsDispatcher_delegate$lambda$0(this.f7629b);
                        return analyticsDispatcher_delegate$lambda$0;
                    default:
                        oneTimeEventStore_delegate$lambda$1 = NativeEventDispatchModule.oneTimeEventStore_delegate$lambda$1(this.f7629b);
                        return oneTimeEventStore_delegate$lambda$1;
                }
            }
        });
        this.dispatchExecutor = Executors.newFixedThreadPool(2, new ThreadFactoryC2030cd(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0813M7 analyticsDispatcher_delegate$lambda$0(NativeEventDispatchModule nativeEventDispatchModule) {
        ReactApplicationContext reactApplicationContext = nativeEventDispatchModule.getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        return new C0813M7(reactApplicationContext);
    }

    private final void deliver(C10930fM1 request, C0746L7 event, Map<String, ? extends Object> runtimeProps) {
        Object m34972o;
        boolean z;
        boolean z2;
        String str = event.f8439d;
        if (str != null) {
            C10483cf1 oneTimeEventStore = getOneTimeEventStore();
            oneTimeEventStore.getClass();
            synchronized (C10483cf1.f22696b) {
                if (oneTimeEventStore.f22697a.getBoolean(str, false)) {
                    return;
                } else {
                    oneTimeEventStore.f22697a.edit().putBoolean(str, true).commit();
                }
            }
        }
        String str2 = event.f8436a;
        if (str2 != null) {
            postToMetricEdge(request, str2, runtimeProps);
        }
        C0813M7 analyticsDispatcher = getAnalyticsDispatcher();
        analyticsDispatcher.getClass();
        Object obj = Ti2.f14964a;
        Map map = event.f8440e;
        String str3 = event.f8437b;
        if (str3 != null) {
            try {
                FirebaseAnalytics.getInstance(analyticsDispatcher.f9181a).logEvent(str3, C0813M7.m4635a(map));
                m34972o = obj;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                AbstractC6925S.m30742A("AnalyticsEventDispatch", "Firebase rejected " + str3 + ".", m31478a);
            }
            z = !(m34972o instanceof C11411iI1);
        } else {
            z = false;
        }
        String str4 = event.f8438c;
        if (str4 != null) {
            try {
                AdjustEvent adjustEvent = new AdjustEvent(str4);
                for (Map.Entry entry : map.entrySet()) {
                    adjustEvent.addCallbackParameter((String) entry.getKey(), entry.getValue().toString());
                }
                Adjust.trackEvent(adjustEvent);
            } catch (Throwable th2) {
                obj = AbstractC13426uh0.m34972o(th2);
            }
            Throwable m31478a2 = C11574jI1.m31478a(obj);
            if (m31478a2 != null) {
                AbstractC6925S.m30742A("AnalyticsEventDispatch", "Adjust rejected " + str4 + ".", m31478a2);
            }
            z2 = !(obj instanceof C11411iI1);
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        if (str == null || z3) {
            return;
        }
        AbstractC6925S.m30769z("EventDispatch", "No SDK took " + str + "; releasing it for a later firing.");
        C10483cf1 oneTimeEventStore2 = getOneTimeEventStore();
        oneTimeEventStore2.getClass();
        synchronized (C10483cf1.f22696b) {
            oneTimeEventStore2.f22697a.edit().remove(str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread dispatchExecutor$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "EventDispatch");
        thread.setDaemon(true);
        return thread;
    }

    private final C0813M7 getAnalyticsDispatcher() {
        return (C0813M7) this.analyticsDispatcher.getValue();
    }

    private final C10483cf1 getOneTimeEventStore() {
        return (C10483cf1) this.oneTimeEventStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C10483cf1 oneTimeEventStore_delegate$lambda$1(NativeEventDispatchModule nativeEventDispatchModule) {
        ReactApplicationContext reactApplicationContext = nativeEventDispatchModule.getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        return new C10483cf1(reactApplicationContext);
    }

    private final void postToMetricEdge(C10930fM1 request, String payload, Map<String, ? extends Object> runtimeProps) {
        C12837r20 c12837r20 = this.httpClient;
        String str = request.f44913a;
        String str2 = request.f44914b;
        String str3 = request.f44915c;
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC10379bz0.m10865q(payload, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        AbstractC10379bz0.m10865q(runtimeProps, "extraProps");
        String m1732s0 = E12.m1732s0(payload, "\"__REPLACE_AT_FIRE_TIME__\"", String.valueOf(currentTimeMillis));
        if (!runtimeProps.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(m1732s0);
                JSONArray jSONArray = jSONObject.getJSONArray("events");
                if (jSONArray.length() != 0) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(0).getJSONObject("props");
                    for (Map.Entry<String, ? extends Object> entry : runtimeProps.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                    String jSONObject3 = jSONObject.toString();
                    AbstractC10379bz0.m10862n(jSONObject3);
                    m1732s0 = jSONObject3;
                }
            } catch (Exception unused) {
            }
        }
        c12837r20.m33748a(str, str2, str3, m1732s0);
    }

    private static final Ti2 prepareEngagedConnectionEvent$lambda$5(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private final void schedule(C10930fM1 request) {
        C0493HQ c0493hq = this.scheduler;
        long j = request.f44916d * 1000;
        C1401V9 c1401v9 = new C1401V9(22, this, request);
        c0493hq.getClass();
        Timer timer = new Timer(ENGAGED_TIMER_THREAD_NAME, true);
        timer.schedule(new C0419GQ(c1401v9, c0493hq, timer), j);
        Timer timer2 = (Timer) c0493hq.f5768a.getAndSet(timer);
        if (timer2 != null) {
            timer2.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 schedule$lambda$7(NativeEventDispatchModule nativeEventDispatchModule, C10930fM1 c10930fM1) {
        Object m34972o;
        try {
            m34972o = Utils.getSessionStatistics();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        SessionStatisticsData sessionStatisticsData = (SessionStatisticsData) m34972o;
        Map<String, ? extends Object> m29437j0 = sessionStatisticsData == null ? C13157t00.f57499a : AbstractC10949fW0.m29437j0(new Pair("ping_min", Integer.valueOf(sessionStatisticsData.min_ping)), new Pair("ping_max", Integer.valueOf(sessionStatisticsData.max_ping)), new Pair("ping_avg", Integer.valueOf(sessionStatisticsData.avg_ping)));
        nativeEventDispatchModule.postToMetricEdge(c10930fM1, c10930fM1.f44917e, m29437j0);
        for (C0746L7 c0746l7 : (Iterable) c10930fM1.f44918f) {
            c0746l7.getClass();
            nativeEventDispatchModule.deliver(c10930fM1, new C0746L7(c0746l7.f8436a, c0746l7.f8437b, c0746l7.f8438c, c0746l7.f8439d, AbstractC10949fW0.m29441n0(c0746l7.f8440e, m29437j0)), m29437j0);
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEventBatch$lambda$4(NativeEventDispatchModule nativeEventDispatchModule, String str, String str2, String str3, String str4, Promise promise) {
        promise.resolve(nativeEventDispatchModule.toNativeResult(nativeEventDispatchModule.httpClient.m33748a(str, str2, str3, str4)));
    }

    private final WritableMap toNativeResult(InterfaceC12674q20 interfaceC12674q20) {
        if (interfaceC12674q20 instanceof C12511p20) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            toNativeResult$lambda$9(createMap);
            return createMap;
        }
        if (interfaceC12674q20 instanceof C12182n20) {
            String str = "EventService responded with status " + ((C12182n20) interfaceC12674q20).f52885a + ".";
            AbstractC10379bz0.m10865q(str, "message");
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "EVENT_DISPATCH_RESPONSE_ERROR");
            m34589g.putString("message", str);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
        if (interfaceC12674q20 instanceof C12345o20) {
            String str2 = "Invalid URL: " + ((C12345o20) interfaceC12674q20).f53709a;
            AbstractC10379bz0.m10865q(str2, "message");
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "EVENT_DISPATCH_INVALID_URL");
            m34589g2.putString("message", str2);
            createMap3.putMap("error", m34589g2);
            return createMap3;
        }
        if (!(interfaceC12674q20 instanceof C12019m20)) {
            throw new NoWhenBranchMatchedException();
        }
        String str3 = ((C12019m20) interfaceC12674q20).f52035a;
        AbstractC10379bz0.m10865q(str3, "message");
        WritableMap createMap4 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
        WritableMap createMap5 = Arguments.createMap();
        createMap5.putString(BackendInternalErrorDeserializer.CODE, "EVENT_DISPATCH_REQUEST_FAILED");
        createMap5.putString("message", str3);
        createMap4.putMap("error", createMap5);
        return createMap4;
    }

    private static final Ti2 toNativeResult$lambda$9(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeEventDispatchSpec
    public void cancelEngagedConnectionEvent() {
        Timer timer = (Timer) this.scheduler.f5768a.getAndSet(null);
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        Timer timer = (Timer) this.scheduler.f5768a.getAndSet(null);
        if (timer != null) {
            timer.cancel();
        }
        this.dispatchExecutor.shutdown();
        super.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0164  */
    @Override // com.app.gamebooster.turbomodule.NativeEventDispatchSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.react.bridge.WritableMap prepareEngagedConnectionEvent(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.turbomodule.eventdispatch.NativeEventDispatchModule.prepareEngagedConnectionEvent(java.lang.String):com.facebook.react.bridge.WritableMap");
    }

    @Override // com.app.gamebooster.turbomodule.NativeEventDispatchSpec
    public void sendEventBatch(String baseUrl, String path, String authToken, String payload, Promise promise) {
        Promise promise2;
        AbstractC10379bz0.m10865q(baseUrl, "baseUrl");
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(authToken, "authToken");
        AbstractC10379bz0.m10865q(payload, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            promise2 = promise;
            try {
                this.dispatchExecutor.execute(new RunnableC7631ln(this, baseUrl, path, authToken, payload, promise2, 3));
            } catch (RejectedExecutionException unused) {
                WritableMap createMap = Arguments.createMap();
                WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "EVENT_DISPATCH_REQUEST_FAILED");
                m34589g.putString("message", "Event dispatch is shutting down.");
                createMap.putMap("error", m34589g);
                promise2.resolve(createMap);
            }
        } catch (RejectedExecutionException unused2) {
            promise2 = promise;
        }
    }
}
