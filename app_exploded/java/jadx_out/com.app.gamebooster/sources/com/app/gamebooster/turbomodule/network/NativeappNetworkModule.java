package com.app.gamebooster.turbomodule.network;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeappNetworkSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5047i4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13186t92;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C0952OG;
import p000.C11599jV0;
import p000.C1225SN;
import p000.C1465W4;
import p000.ExecutorC0554IO;
import p000.InterfaceC0560IU;
import p000.InterfaceC1218SG;
import p000.Ki2;
import p000.M51;
import p000.N51;
import p000.O51;
import p000.Ti2;
import p000.U51;
import p000.Ys2;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;", "Lcom/app/gamebooster/turbomodule/NativeappNetworkSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "LIU;", "dispatchers", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V", "", "type", "LTi2;", "emitNetworkTypeChanged", "(I)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getNetworkType", "(Lcom/facebook/react/bridge/Promise;)V", "isIPV6NetworkSupported", "", "dnsServer", "dnsUdpTester", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "endpoints", "setWSEndpoints", "(Ljava/lang/String;)V", "isNetworkConnectedAndroid", "getWifiInfoAndroid", "invalidate", "()V", "LIU;", "LSG;", "scope", "LSG;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "canEmitNetworkTypeChanged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LKi2;", "underlyingNetworkMonitor", "LKi2;", "Companion", "M51", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NativeappNetworkModule extends NativeappNetworkSpec {
    public static final int $stable = 8;
    public static final M51 Companion = new M51();
    private static final int DNS_PROBE_TIMEOUT_MS = 7000;
    public static final String NAME = "NativeappNetwork";
    private final AtomicBoolean canEmitNetworkTypeChanged;
    private final InterfaceC0560IU dispatchers;
    private final InterfaceC1218SG scope;
    private final Ki2 underlyingNetworkMonitor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeappNetworkModule(ReactApplicationContext reactApplicationContext, InterfaceC0560IU interfaceC0560IU) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(interfaceC0560IU, "dispatchers");
        this.dispatchers = interfaceC0560IU;
        this.scope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), new C0952OG("NativeappNetwork")));
        this.canEmitNetworkTypeChanged = new AtomicBoolean(true);
        Ki2 ki2 = new Ki2(reactApplicationContext, new C11599jV0(this, 5));
        this.underlyingNetworkMonitor = ki2;
        reactApplicationContext.addLifecycleEventListener(ki2);
        ConnectivityManager connectivityManager = (ConnectivityManager) reactApplicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return;
        }
        C1465W4 c1465w4 = new C1465W4(ki2, 4);
        try {
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), c1465w4);
            ki2.f8143e = c1465w4;
        } catch (SecurityException unused) {
        }
    }

    private final void emitNetworkTypeChanged(int type) {
        if (!this.canEmitNetworkTypeChanged.get() || this.mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("type", type);
        emitOnNetworkTypeChanged(createMap);
    }

    private static final Ti2 getNetworkType$lambda$2(int i, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putInt("value", i);
        return Ti2.f14964a;
    }

    private static final Ti2 getWifiInfoAndroid$lambda$4(Ys2 ys2, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putInt("level", ys2.f18879a);
        writableMap.putInt("rssi", ys2.f18880b);
        writableMap.putInt("percent", ys2.f18881c);
        return Ti2.f14964a;
    }

    private static final Ti2 isNetworkConnectedAndroid$lambda$3(boolean z, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", z);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 underlyingNetworkMonitor$lambda$0(NativeappNetworkModule nativeappNetworkModule, int i) {
        nativeappNetworkModule.emitNetworkTypeChanged(i);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void dnsUdpTester(String dnsServer, Promise promise) {
        AbstractC10379bz0.m10865q(dnsServer, "dnsServer");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        InterfaceC1218SG interfaceC1218SG = this.scope;
        ((C1225SN) this.dispatchers).getClass();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, new N51(dnsServer, promise, null), 2);
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void getNetworkType(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            int m7228A = U51.m7228A(getReactApplicationContext());
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getNetworkType$lambda$2(m7228A, createMap);
            promise.resolve(createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read network type.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "NETWORK_TYPE_UNAVAILABLE");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void getWifiInfoAndroid(Promise promise) {
        Ys2 ys2;
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            Activity currentActivity = getReactApplicationContext().getCurrentActivity();
            if (currentActivity == null) {
                ys2 = null;
            } else if (Build.VERSION.SDK_INT >= 31) {
                ys2 = AbstractC1676ZI.f19138c;
            } else {
                Object systemService = currentActivity.getApplicationContext().getSystemService(C5047i4.f35225b);
                AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                int rssi = ((WifiManager) systemService).getConnectionInfo().getRssi();
                int calculateSignalLevel = WifiManager.calculateSignalLevel(rssi, 20);
                ys2 = new Ys2(calculateSignalLevel, rssi, calculateSignalLevel * 5);
            }
            if (ys2 != null) {
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                getWifiInfoAndroid$lambda$4(ys2, createMap);
                promise.resolve(createMap);
                return;
            }
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            WritableMap createMap3 = Arguments.createMap();
            createMap3.putString(BackendInternalErrorDeserializer.CODE, "WIFI_INFO_UNAVAILABLE");
            createMap3.putString("message", "Wi-Fi info is not available (no association or permission).");
            createMap2.putMap("error", createMap3);
            promise.resolve(createMap2);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read Wi-Fi info.";
            }
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WIFI_INFO_READ_FAILED");
            m34589g.putString("message", message);
            createMap4.putMap("error", m34589g);
            promise.resolve(createMap4);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.canEmitNetworkTypeChanged.set(false);
        Ki2 ki2 = this.underlyingNetworkMonitor;
        ki2.f8139a.removeLifecycleEventListener(ki2);
        ki2.f8141c.removeCallbacks(ki2.f8142d);
        C1465W4 c1465w4 = ki2.f8143e;
        if (c1465w4 != null) {
            ki2.f8143e = null;
            ConnectivityManager connectivityManager = (ConnectivityManager) ki2.f8139a.getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                try {
                    connectivityManager.unregisterNetworkCallback(c1465w4);
                } catch (IllegalArgumentException | SecurityException unused) {
                }
            }
        }
        AbstractC1676ZI.m8932k(this.scope, null);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void isIPV6NetworkSupported(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        InterfaceC1218SG interfaceC1218SG = this.scope;
        ((C1225SN) this.dispatchers).getClass();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, new O51(this, promise, null), 2);
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void isNetworkConnectedAndroid(Promise promise) {
        Network activeNetwork;
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = (ConnectivityManager) (reactApplicationContext != null ? reactApplicationContext.getSystemService("connectivity") : null);
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            boolean z = false;
            if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(0))) {
                z = true;
            }
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            isNetworkConnectedAndroid$lambda$3(z, createMap);
            promise.resolve(createMap);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to determine connectivity status.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "NETWORK_CONNECTIVITY_UNAVAILABLE");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeappNetworkSpec
    public void setWSEndpoints(String endpoints) {
        AbstractC10379bz0.m10865q(endpoints, "endpoints");
        Utils.setWSEndpoints(endpoints);
    }
}
