package com.app.gamebooster.turbomodule.webview;

import android.app.Activity;
import android.content.Intent;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.NativeWebViewSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11502is2;
import p000.AbstractC13186t92;
import p000.AbstractC13386uQ1;
import p000.AbstractC13426uh0;
import p000.C0676K7;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C11665js2;
import p000.C11823kr0;
import p000.C13157t00;
import p000.C9510Px0;
import p000.Dr2;
import p000.Kr2;
import p000.Nr2;
import p000.R61;
import p000.RunnableC12416oV0;
import p000.S61;
import p000.T72;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 E2\u00020\u0001:\u0002F\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\bJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0000¢\u0006\u0004\b#\u0010 J/\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0000¢\u0006\u0004\b(\u0010)J/\u00100\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\tH\u0000¢\u0006\u0004\b.\u0010/J7\u00107\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106J'\u0010<\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\bR\u0014\u0010>\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;", "Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "LTi2;", "settleHostDestroyed", "()V", "", "instanceId", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "reservePending", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Z", "", "result", "resolvePending", "(Ljava/lang/String;Ljava/lang/Object;)V", "expectedInstanceId", "LS61;", "takePending", "(Ljava/lang/String;)LS61;", "Lcom/facebook/react/bridge/ReadableMap;", "options", "openWebView", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "closeWebView", "(Ljava/lang/String;)V", "json", "postMessageToWebView", "(Ljava/lang/String;Ljava/lang/String;)V", "prewarmWebView", "body", "dispatchMessage$app_productionRelease", "dispatchMessage", "url", "loading", "canGoBack", "dispatchNavigation$app_productionRelease", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "dispatchNavigation", "", BackendInternalErrorDeserializer.CODE, "description", "dispatchError$app_productionRelease", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "dispatchError", "reason", "matchedPattern", "", "durationMs", "dispatchOutcome$app_productionRelease", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "dispatchOutcome", "errorCode", "errorMessage", "dispatchFailure$app_productionRelease", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "dispatchFailure", "invalidate", "pendingLock", "Ljava/lang/Object;", "pendingPresentation", "LS61;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "lifecycleEventListener", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Companion", "R61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NativeWebViewModule extends NativeWebViewSpec {
    public static final int $stable = 8;
    public static final String NAME = "NativeWebView";
    private static final String TAG = "NativeWebView";
    private final LifecycleEventListener lifecycleEventListener;
    private final Object pendingLock;
    private S61 pendingPresentation;
    public static final R61 Companion = new R61();
    private static final AtomicBoolean prewarmed = new AtomicBoolean(false);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeWebViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.pendingLock = new Object();
        C9510Px0 c9510Px0 = new C9510Px0(this, 1);
        this.lifecycleEventListener = c9510Px0;
        Nr2.f10493a = new WeakReference(this);
        reactApplicationContext.addLifecycleEventListener(c9510Px0);
    }

    private static final Ti2 dispatchOutcome$lambda$8(String str, String str2, String str3, long j, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("reason", str);
        writableMap.putString("url", str2);
        writableMap.putString("matchedPattern", str3);
        writableMap.putDouble("durationMs", j);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prewarmWebView$lambda$4(NativeWebViewModule nativeWebViewModule) {
        Object m34972o;
        try {
            new WebView(nativeWebViewModule.getReactApplicationContext().getApplicationContext()).destroy();
            m34972o = CookieManager.getInstance();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            AbstractC6925S.m30742A("NativeWebView", "WebView prewarm failed", m31478a);
        }
    }

    private final boolean reservePending(String instanceId, Promise promise) {
        boolean z;
        synchronized (this.pendingLock) {
            if (this.pendingPresentation != null) {
                z = false;
            } else {
                this.pendingPresentation = new S61(promise, instanceId);
                z = true;
            }
        }
        return z;
    }

    private final void resolvePending(String instanceId, Object result) {
        Promise promise;
        S61 takePending = takePending(instanceId);
        if (takePending == null || (promise = takePending.f13648b) == null) {
            return;
        }
        promise.resolve(result);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivity(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void settleHostDestroyed() {
        S61 takePending$default = takePending$default(this, null, 1, null);
        if (takePending$default == null) {
            return;
        }
        Promise promise = takePending$default.f13648b;
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WEBVIEW_HOST_DESTROYED");
        m34589g.putString("message", "The host was destroyed while the web view was presented.");
        createMap.putMap("error", m34589g);
        promise.resolve(createMap);
    }

    private final S61 takePending(String expectedInstanceId) {
        S61 s61;
        synchronized (this.pendingLock) {
            try {
                s61 = this.pendingPresentation;
                if (s61 != null && (expectedInstanceId == null || AbstractC10379bz0.m10859k(s61.f13647a, expectedInstanceId))) {
                    this.pendingPresentation = null;
                }
                s61 = null;
            } finally {
            }
        }
        return s61;
    }

    public static /* synthetic */ S61 takePending$default(NativeWebViewModule nativeWebViewModule, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return nativeWebViewModule.takePending(str);
    }

    @Override // com.app.gamebooster.turbomodule.NativeWebViewSpec
    public void closeWebView(String instanceId) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        Kr2.m4202a(instanceId, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, new T72(29));
    }

    public final void dispatchError$app_productionRelease(String instanceId, String url, int code, String description) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(description, "description");
        WritableMap createMap = Arguments.createMap();
        createMap.putString("instanceId", instanceId);
        createMap.putString("url", url);
        createMap.putInt(BackendInternalErrorDeserializer.CODE, code);
        createMap.putString("description", description);
        emitOnWebViewError(createMap);
    }

    public final void dispatchFailure$app_productionRelease(String instanceId, String errorCode, String errorMessage) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(errorCode, "errorCode");
        AbstractC10379bz0.m10865q(errorMessage, "errorMessage");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putString(BackendInternalErrorDeserializer.CODE, errorCode);
        createMap2.putString("message", errorMessage);
        createMap.putMap("error", createMap2);
        resolvePending(instanceId, createMap);
    }

    public final void dispatchMessage$app_productionRelease(String instanceId, String body) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(body, "body");
        WritableMap createMap = Arguments.createMap();
        createMap.putString("instanceId", instanceId);
        createMap.putString("body", body);
        emitOnWebViewMessage(createMap);
    }

    public final void dispatchNavigation$app_productionRelease(String instanceId, String url, boolean loading, boolean canGoBack) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(url, "url");
        WritableMap createMap = Arguments.createMap();
        createMap.putString("instanceId", instanceId);
        createMap.putString("url", url);
        createMap.putBoolean("loading", loading);
        createMap.putBoolean("canGoBack", canGoBack);
        emitOnWebViewNavigation(createMap);
    }

    public final void dispatchOutcome$app_productionRelease(String instanceId, String reason, String url, String matchedPattern, long durationMs) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(reason, "reason");
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(matchedPattern, "matchedPattern");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        dispatchOutcome$lambda$8(reason, url, matchedPattern, durationMs, createMap);
        resolvePending(instanceId, createMap);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        settleHostDestroyed();
        getReactApplicationContext().removeLifecycleEventListener(this.lifecycleEventListener);
        WeakReference weakReference = Nr2.f10493a;
        if ((weakReference != null ? (NativeWebViewModule) weakReference.get() : null) == this) {
            Nr2.f10493a = null;
        }
        super.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.facebook.react.bridge.Promise, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.facebook.react.bridge.Promise] */
    /* JADX WARN: Type inference failed for: r9v0, types: [t00] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // com.app.gamebooster.turbomodule.NativeWebViewSpec
    public void openWebView(ReadableMap options, Promise promise) {
        Object obj;
        Object m34972o;
        ?? r3;
        AbstractC10379bz0.m10865q(options, "options");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String string = options.getString("instanceId");
        String str = string == null ? "" : string;
        String string2 = options.getString("url");
        String str2 = string2 == null ? "" : string2;
        String string3 = options.getString("headersJson");
        if (string3 == null) {
            string3 = "";
        }
        int length = string3.length();
        Map map = C13157t00.f57499a;
        if (length != 0) {
            try {
                JSONObject jSONObject = new JSONObject(string3);
                Iterator<String> keys = jSONObject.keys();
                AbstractC10379bz0.m10864p(keys, "keys(...)");
                obj = AbstractC10949fW0.m29446s0(AbstractC13386uQ1.m34899p0(AbstractC13386uQ1.m34889f0(keys), new C0676K7(jSONObject, 1)));
            } catch (Throwable th) {
                obj = AbstractC13426uh0.m34972o(th);
            }
            if (!(obj instanceof C11411iI1)) {
                map = obj;
            }
            map = (Map) map;
        }
        String string4 = options.getString("backgroundColor");
        String str3 = string4 == null ? "" : string4;
        boolean z = options.getBoolean("showCloseButton");
        String string5 = options.getString("closeButtonPosition");
        if (string5 == null) {
            string5 = "";
        }
        boolean z2 = options.getBoolean("showLoadingIndicator");
        String string6 = options.getString("loadingIndicatorColor");
        if (string6 == null) {
            string6 = "";
        }
        boolean z3 = options.getBoolean("javaScriptEnabled");
        boolean z4 = options.getBoolean("domStorageEnabled");
        boolean z5 = options.getBoolean("cacheEnabled");
        boolean z6 = options.getBoolean("incognito");
        boolean z7 = options.getBoolean("sharedCookiesEnabled");
        boolean z8 = options.getBoolean("androidBackGoesBack");
        List m31345b = AbstractC11502is2.m31345b(options, "closeOnUrlPatterns");
        List m31345b2 = AbstractC11502is2.m31345b(options, "blockedUrlPatterns");
        List m31345b3 = AbstractC11502is2.m31345b(options, "externalUrlPatterns");
        List m31345b4 = AbstractC11502is2.m31345b(options, "singleLoadUrlPatterns");
        boolean z9 = options.getBoolean("clearHistoryAfterFirstNonSingleLoad");
        String string7 = options.getString("messageHandlerName");
        String str4 = str;
        String str5 = str2;
        C11665js2 c11665js2 = new C11665js2(str4, str5, map, str3, z, string5, z2, string6, z3, z4, z5, z6, z7, z8, m31345b, m31345b2, m31345b3, m31345b4, z9, string7 != null ? string7 : "", AbstractC11502is2.m31345b(options, "messageAllowedOrigins"), (long) options.getDouble("initialLoadTimeoutMs"));
        if (str5.length() == 0) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WEBVIEW_INVALID_URL");
            m34589g.putString("message", "The web view URL is empty.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return;
        }
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WEBVIEW_NO_ACTIVITY");
            m34589g2.putString("message", "Cannot open the web view because there is no current activity.");
            createMap2.putMap("error", m34589g2);
            promise.resolve(createMap2);
            return;
        }
        if (!reservePending(str4, promise)) {
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WEBVIEW_ALREADY_PRESENTED");
            m34589g3.putString("message", "A native web view is already presented.");
            createMap3.putMap("error", m34589g3);
            promise.resolve(createMap3);
            return;
        }
        try {
            int i = WebViewActivity.f26645o;
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(currentActivity, Dr2.m1665c(currentActivity, c11665js2));
            m34972o = Ti2.f14964a;
        } catch (Throwable th2) {
            m34972o = AbstractC13426uh0.m34972o(th2);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            AbstractC6925S.m30742A("NativeWebView", "Failed to present the web view", m31478a);
            S61 takePending = takePending(c11665js2.f50424a);
            if (takePending == null || (r3 = takePending.f13648b) == 0) {
                return;
            }
            String message = m31478a.getMessage();
            if (message == null) {
                message = "Failed to present the web view.";
            }
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g4 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "WEBVIEW_PRESENTATION_FAILED");
            m34589g4.putString("message", message);
            createMap4.putMap("error", m34589g4);
            r3.resolve(createMap4);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeWebViewSpec
    public void postMessageToWebView(String instanceId, String json) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(json, "json");
        Kr2.m4202a(instanceId, "postMessage", new C11823kr0(json, 1));
    }

    @Override // com.app.gamebooster.turbomodule.NativeWebViewSpec
    public void prewarmWebView() {
        if (prewarmed.compareAndSet(false, true)) {
            UiThreadUtil.runOnUiThread(new RunnableC12416oV0(this, 10));
        }
    }
}
