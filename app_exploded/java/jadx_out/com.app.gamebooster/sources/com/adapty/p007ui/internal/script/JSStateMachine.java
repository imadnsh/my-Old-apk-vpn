package com.adapty.p007ui.internal.script;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC1676ZI;
import p000.C8224uF;
import p000.C90;
import p000.C9696Ti0;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1012PA;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 V2\u00020\u0001:\u0001VB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\fJ\u001b\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J7\u0010'\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b*\u0010!J!\u0010,\u001a\u00020\u00102\f\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0086@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b.\u0010!J#\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u00020\n2\u0006\u00100\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b3\u0010!J\u001b\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u0010!J\u001b\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b7\u0010!J1\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J1\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0004\b<\u0010;J1\u0010=\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0004\b=\u0010;J1\u0010>\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0004\b>\u0010;J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR*\u0010P\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006W"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSStateMachine;", "", "Landroid/content/Context;", "context", "Lcom/adapty/ui/internal/script/JSActionBridge;", "jsActionBridge", "LTi0;", "gson", "<init>", "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V", "LTi2;", "initialize", "(LyF;)Ljava/lang/Object;", "result", "", "operation", "", "reportJsErrorIfPresent", "(Ljava/lang/Object;Ljava/lang/String;)Z", "jsErrorMessage", "(Ljava/lang/Object;)Ljava/lang/String;", "setupBridgeFunctions", "", "cause", "reportWebViewFallback", "(Ljava/lang/Throwable;)V", "Lcom/adapty/ui/internal/script/ActionHandler;", "handler", "setActionHandler", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "reset", "script", "loadScript", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "", "Lcom/adapty/ui/internal/script/PathComponent;", "funcPath", "", "params", "executeAction", "(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;", "key", "getValue", "path", "hasFunction", "(Ljava/util/List;LyF;)Ljava/lang/Object;", "executeScript", "sdkEnvJson", "sdkProductsJson", "injectSDKGlobals", "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", "updateSDKProducts", "eventJson", "sendSDKEvent", "timerId", "invokeTimerCallback", "callbackId", C5115lf.f35640n, "invokeAlertCallback", "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;", "invokePurchaseCallback", "invokeRestoreCallback", "invokePermissionCallback", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "()V", "Landroid/content/Context;", "Lcom/adapty/ui/internal/script/JSActionBridge;", "LTi0;", "Lcom/adapty/ui/internal/script/JSEngine;", "jsEngine", "Lcom/adapty/ui/internal/script/JSEngine;", "LSG;", "scope", "LSG;", "LPA;", "initialized", "LPA;", "freshlyInitialized", "Z", "Lkotlin/Function0;", "onEngineStateLost", "Lte0;", "getOnEngineStateLost", "()Lte0;", "setOnEngineStateLost", "(Lte0;)V", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateMachine {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final AtomicBoolean webViewFallbackReported = new AtomicBoolean(false);
    private final Context context;
    private volatile boolean freshlyInitialized;
    private final C9696Ti0 gson;
    private final InterfaceC1012PA initialized;
    private final JSActionBridge jsActionBridge;
    private JSEngine jsEngine;
    private InterfaceC13254te0 onEngineStateLost;
    private final InterfaceC1218SG scope;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSStateMachine$1", m28806f = "JSStateMachine.kt", m28807l = {43}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.script.JSStateMachine$1 */
    public static final class C22211 extends P32 implements Function2 {
        int label;

        public C22211(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return JSStateMachine.this.new C22211(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22211) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                JSStateMachine jSStateMachine = JSStateMachine.this;
                this.label = 1;
                if (jSStateMachine.initialize(this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSStateMachine$Companion;", "", "()V", "webViewFallbackReported", "Ljava/util/concurrent/atomic/AtomicBoolean;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public JSStateMachine(Context context, JSActionBridge jSActionBridge, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(jSActionBridge, "jsActionBridge");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.context = context;
        this.jsActionBridge = jSActionBridge;
        this.gson = c9696Ti0;
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a);
        this.scope = m8923b;
        this.initialized = C90.m1075a();
        AbstractC13263th0.m34687G(m8923b, null, null, new C22211(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.adapty.ui.internal.script.JSEngineWebView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.adapty.ui.internal.script.JSEngineWebView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initialize(p000.InterfaceC8489yF r13) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.initialize(yF):java.lang.Object");
    }

    private final String jsErrorMessage(Object result) {
        Map map = result instanceof Map ? (Map) result : null;
        Object obj = map != null ? map.get(JSEngineKt.JS_ERROR_KEY) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean reportJsErrorIfPresent(Object result, String operation) {
        String jsErrorMessage = jsErrorMessage(result);
        if (jsErrorMessage == null) {
            return false;
        }
        UtilsKt.log(AdaptyLogLevel.ERROR, new JSStateMachine$reportJsErrorIfPresent$1(operation, jsErrorMessage));
        this.jsActionBridge.onJsError(jsErrorMessage);
        return true;
    }

    private final void reportWebViewFallback(Throwable cause) {
        if (webViewFallbackReported.compareAndSet(false, true)) {
            try {
                AnalyticsTracker.DefaultImpls.trackSystemEvent$default((AnalyticsTracker) Dependencies.INSTANCE.resolve("base", IF1.f6249a.mo3768b(AnalyticsTracker.class), null), AnalyticsEvent.InternalEventData.INSTANCE.create("webview_js_engine_fallback", AbstractC13814x12.m35625k1(200, cause.toString())), null, 2, null);
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(2:21|(1:23)))|11|12|13))|26|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$setupBridgeFunctions$2(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setupBridgeFunctions(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adapty.p007ui.internal.script.JSStateMachine$setupBridgeFunctions$1
            if (r0 == 0) goto L13
            r0 = r5
            com.adapty.ui.internal.script.JSStateMachine$setupBridgeFunctions$1 r0 = (com.adapty.p007ui.internal.script.JSStateMachine$setupBridgeFunctions$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateMachine$setupBridgeFunctions$1 r0 = new com.adapty.ui.internal.script.JSStateMachine$setupBridgeFunctions$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p000.AbstractC13426uh0.m34954S(r5)     // Catch: java.lang.Exception -> L27
            goto L4d
        L27:
            r5 = move-exception
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r5)
            java.lang.String r5 = "function log(message) {\n    const rpc = { method: 'logMessageFromJS', params: [message, 'DEBUG'] };\n    postToHost(rpc);\n}\n\n// SDK object - provides functions that call back to Kotlin\nvar SDK = {};\n\nSDK.openUrl = function(params) {\n    const rpc = { method: 'SDK.openUrl', params: params };\n    postToHost(rpc);\n};\n\nSDK.userCustomAction = function(params) {\n    const rpc = { method: 'SDK.userCustomAction', params: params };\n    postToHost(rpc);\n};\n\nvar __adapty_purchase_callbacks__ = {};\nvar __adapty_purchase_seq__ = 0;\nSDK.purchaseProduct = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === 'function') {\n        var cbId = '__purchase_' + (++__adapty_purchase_seq__);\n        __adapty_purchase_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: 'SDK.purchaseProduct', params: rpcParams };\n    postToHost(rpc);\n};\n\nSDK.webPurchaseProduct = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === 'function') {\n        var cbId = '__purchase_' + (++__adapty_purchase_seq__);\n        __adapty_purchase_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: 'SDK.webPurchaseProduct', params: rpcParams };\n    postToHost(rpc);\n};\n\nvar __adapty_restore_callbacks__ = {};\nvar __adapty_restore_seq__ = 0;\nSDK.restorePurchases = function(params) {\n    params = params || {};\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === 'function') {\n        var cbId = '__restore_' + (++__adapty_restore_seq__);\n        __adapty_restore_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: 'SDK.restorePurchases', params: rpcParams };\n    postToHost(rpc);\n};\nfunction __adapty_invoke_purchase_callback__(callbackId, response) {\n    var cb = __adapty_purchase_callbacks__[callbackId];\n    if (typeof cb === 'function') {\n        cb(response);\n        delete __adapty_purchase_callbacks__[callbackId];\n    }\n}\nfunction __adapty_invoke_restore_callback__(callbackId, response) {\n    var cb = __adapty_restore_callbacks__[callbackId];\n    if (typeof cb === 'function') {\n        cb(response);\n        delete __adapty_restore_callbacks__[callbackId];\n    }\n}\n\nSDK.closeAll = function(params) {\n    const rpc = { method: 'SDK.closeAll', params: params || {} };\n    postToHost(rpc);\n};\n\nSDK.onSelectProduct = function(params) {\n    const rpc = { method: 'SDK.onSelectProduct', params: params };\n    postToHost(rpc);\n};\n\nSDK.log = function(params) {\n    const rpc = { method: 'logMessageFromJS', params: [params.message, params.level || 'DEBUG'] };\n    postToHost(rpc);\n};\n\n// Screen functions\nSDK.openScreen = function(params) {\n    const rpc = { method: 'SDK.openScreen', params: params };\n    postToHost(rpc);\n}\n\nSDK.closeScreen = function(params) {\n    const rpc = { method: 'SDK.closeScreen', params: params || {} };\n    postToHost(rpc);\n}\n\nSDK.moveScroll = function(params) {\n    const rpc = { method: 'SDK.moveScroll', params: params };\n    postToHost(rpc);\n}\n\nSDK.changeFocus = function(params) {\n    const rpc = { method: 'SDK.changeFocus', params: params };\n    postToHost(rpc);\n}\n\nvar __adapty_timer_callbacks__ = {};\nSDK.setTimer = function(params) {\n    if (typeof params.callback === 'function') {\n        __adapty_timer_callbacks__[params.id] = params.callback;\n    }\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    const rpc = { method: 'SDK.setTimer', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_timer_callback__(timerId) {\n    var cb = __adapty_timer_callbacks__[timerId];\n    if (typeof cb === 'function') {\n        delete __adapty_timer_callbacks__[timerId];\n        cb({ timerId: timerId });\n    }\n}\n\n// SDK.sendAnalyticsEvent / SDK.sendEvents / SDK.showAppRate — fire-and-forget\nSDK.sendAnalyticsEvent = function(params) {\n    const rpc = { method: 'SDK.sendAnalyticsEvent', params: params || {} };\n    postToHost(rpc);\n}\nSDK.sendEvents = function(params) {\n    const rpc = { method: 'SDK.sendEvents', params: params || {} };\n    postToHost(rpc);\n}\nSDK.showAppRate = function(params) {\n    const rpc = { method: 'SDK.showAppRate', params: params || {} };\n    postToHost(rpc);\n}\n\n// SDK.showAlertDialog — callback receives { actionId: string|null }\nvar __adapty_alert_callbacks__ = {};\nvar __adapty_alert_seq__ = 0;\nSDK.showAlertDialog = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === 'function') {\n        var cbId = '__alert_' + (++__adapty_alert_seq__);\n        __adapty_alert_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: 'SDK.showAlertDialog', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_alert_callback__(callbackId, response) {\n    var cb = __adapty_alert_callbacks__[callbackId];\n    if (typeof cb === 'function') {\n        cb(response);\n        delete __adapty_alert_callbacks__[callbackId];\n    }\n}\n\n// SDK.showRequestPermission — callback receives { permission, customArgs?, result, detailResult? }\nvar __adapty_perm_callbacks__ = {};\nvar __adapty_perm_seq__ = 0;\nSDK.showRequestPermission = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== 'callback') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === 'function') {\n        var cbId = '__perm_' + (++__adapty_perm_seq__);\n        __adapty_perm_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: 'SDK.showRequestPermission', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_permission_callback__(callbackId, response) {\n    var cb = __adapty_perm_callbacks__[callbackId];\n    if (typeof cb === 'function') {\n        cb(response);\n        delete __adapty_perm_callbacks__[callbackId];\n    }\n}\n\n// Restore-replay gate: while a saved flow state is being restored,\n// the initial script is re-run only to re-create its functions and\n// classes — its top-level SDK side effects (openScreen, setTimer, ...)\n// must not fire. Gating inside the SDK functions (rather than dropping\n// RPCs on the Kotlin side) keeps the window race-free: the flag flips\n// in the same JS execution sequence as the script replay.\nvar __adapty_suppress_actions__ = false;\n(function() {\n    var gated = ['openUrl','userCustomAction','purchaseProduct','webPurchaseProduct',\n                 'restorePurchases','closeAll','onSelectProduct','openScreen','closeScreen',\n                 'moveScroll','changeFocus','setTimer','sendAnalyticsEvent','sendEvents',\n                 'showAppRate','showAlertDialog','showRequestPermission'];\n    for (var i = 0; i < gated.length; i++) {\n        (function(name) {\n            var real = SDK[name];\n            SDK[name] = function(params) {\n                if (__adapty_suppress_actions__) return;\n                return real(params);\n            };\n        })(gated[i]);\n    }\n})();\n\n// Snapshot global keys before user script loads so refreshStateCache\n// can distinguish user-defined variables from browser/engine built-ins.\nvar __adapty_baseline_keys__ = {};\n(function() {\n    var g = (typeof globalThis !== 'undefined') ? globalThis : this;\n    var names = Object.getOwnPropertyNames(g);\n    for (var i = 0; i < names.length; i++) __adapty_baseline_keys__[names[i]] = 1;\n    __adapty_baseline_keys__['__adapty_baseline_keys__'] = 1;\n})();"
            com.adapty.ui.internal.script.JSEngine r2 = r4.jsEngine     // Catch: java.lang.Exception -> L27
            if (r2 == 0) goto L4d
            r0.label = r3     // Catch: java.lang.Exception -> L27
            java.lang.Object r5 = r2.loadScript(r5, r0)     // Catch: java.lang.Exception -> L27
            if (r5 != r1) goto L4d
            return r1
        L43:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$setupBridgeFunctions$2 r1 = new com.adapty.ui.internal.script.JSStateMachine$setupBridgeFunctions$2
            r1.<init>(r5)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
        L4d:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.setupBridgeFunctions(yF):java.lang.Object");
    }

    public final void close() {
        JSEngine jSEngine = this.jsEngine;
        if (jSEngine instanceof JSEngineAndroidx) {
            ((JSEngineAndroidx) jSEngine).close();
        } else if (jSEngine instanceof JSEngineWebView) {
            ((JSEngineWebView) jSEngine).close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeAction(java.util.List<com.adapty.p007ui.internal.script.PathComponent> r15, java.util.Map<java.lang.String, ? extends java.lang.Object> r16, p000.InterfaceC8489yF r17) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.executeAction(java.util.List, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062 A[Catch: Exception -> 0x002f, TRY_ENTER, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:13:0x006f, B:25:0x0062), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeScript(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateMachine$executeScript$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateMachine$executeScript$1 r0 = (com.adapty.p007ui.internal.script.JSStateMachine$executeScript$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateMachine$executeScript$1 r0 = new com.adapty.ui.internal.script.JSStateMachine$executeScript$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r7 = (com.adapty.p007ui.internal.script.JSStateMachine) r7
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f
            goto L6f
        L2f:
            r7 = move-exception
            goto L79
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r2 = (com.adapty.p007ui.internal.script.JSStateMachine) r2
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r7
            r7 = r2
            goto L5d
        L47:
            p000.AbstractC13426uh0.m34954S(r8)
            PA r8 = r6.initialized
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r0)
            if (r8 != r1) goto L5b
            goto L6e
        L5b:
            r8 = r7
            r7 = r6
        L5d:
            com.adapty.ui.internal.script.JSEngine r2 = r7.jsEngine
            if (r2 != 0) goto L62
            return r5
        L62:
            r0.L$0 = r7     // Catch: java.lang.Exception -> L2f
            r0.L$1 = r5     // Catch: java.lang.Exception -> L2f
            r0.label = r3     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = r2.execute(r8, r0)     // Catch: java.lang.Exception -> L2f
            if (r8 != r1) goto L6f
        L6e:
            return r1
        L6f:
            java.lang.String r0 = "executeScript"
            boolean r7 = r7.reportJsErrorIfPresent(r8, r0)     // Catch: java.lang.Exception -> L2f
            if (r7 == 0) goto L78
            return r5
        L78:
            return r8
        L79:
            com.adapty.utils.AdaptyLogLevel r8 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$executeScript$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$executeScript$2
            r0.<init>(r7)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r8, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.executeScript(java.lang.String, yF):java.lang.Object");
    }

    public final InterfaceC13254te0 getOnEngineStateLost() {
        return this.onEngineStateLost;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[Catch: Exception -> 0x002f, CancellationException -> 0x0031, TRY_ENTER, TryCatch #2 {CancellationException -> 0x0031, Exception -> 0x002f, blocks: (B:12:0x002b, B:13:0x0071, B:25:0x0064), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getValue(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSStateMachine$getValue$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSStateMachine$getValue$1 r0 = (com.adapty.p007ui.internal.script.JSStateMachine$getValue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateMachine$getValue$1 r0 = new com.adapty.ui.internal.script.JSStateMachine$getValue$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r7 = (com.adapty.p007ui.internal.script.JSStateMachine) r7
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            goto L71
        L2f:
            r7 = move-exception
            goto L7b
        L31:
            r7 = move-exception
            goto L86
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r2 = (com.adapty.p007ui.internal.script.JSStateMachine) r2
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r7
            r7 = r2
            goto L5f
        L49:
            p000.AbstractC13426uh0.m34954S(r8)
            PA r8 = r6.initialized
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r0)
            if (r8 != r1) goto L5d
            goto L70
        L5d:
            r8 = r7
            r7 = r6
        L5f:
            com.adapty.ui.internal.script.JSEngine r2 = r7.jsEngine
            if (r2 != 0) goto L64
            return r5
        L64:
            r0.L$0 = r7     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.L$1 = r5     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.label = r3     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            java.lang.Object r8 = r2.execute(r8, r0)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            if (r8 != r1) goto L71
        L70:
            return r1
        L71:
            java.lang.String r0 = "getValue"
            boolean r7 = r7.reportJsErrorIfPresent(r8, r0)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            if (r7 == 0) goto L7a
            return r5
        L7a:
            return r8
        L7b:
            com.adapty.utils.AdaptyLogLevel r8 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$getValue$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$getValue$2
            r0.<init>(r7)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r8, r0)
            return r5
        L86:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.getValue(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(4:11|12|13|(2:15|16)(4:18|(1:24)|22|23))(2:25|26))(1:27))(3:36|(1:38)|34)|28|(2:30|31)(3:32|(3:35|13|(0)(0))|34)))|42|6|7|(0)(0)|28|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0035, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$hasFunction$3(r14, r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a3 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:12:0x0031, B:13:0x007d, B:15:0x00a3, B:18:0x00a6, B:20:0x00ae, B:32:0x0069), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:12:0x0031, B:13:0x007d, B:15:0x00a3, B:18:0x00a6, B:20:0x00ae, B:32:0x0069), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[Catch: Exception -> 0x0035, TRY_ENTER, TryCatch #0 {Exception -> 0x0035, blocks: (B:12:0x0031, B:13:0x007d, B:15:0x00a3, B:18:0x00a6, B:20:0x00ae, B:32:0x0069), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hasFunction(java.util.List<com.adapty.p007ui.internal.script.PathComponent> r14, p000.InterfaceC8489yF r15) {
        /*
            r13 = this;
            java.lang.String r0 = "hasFunction '"
            boolean r1 = r15 instanceof com.adapty.p007ui.internal.script.JSStateMachine$hasFunction$1
            if (r1 == 0) goto L15
            r1 = r15
            com.adapty.ui.internal.script.JSStateMachine$hasFunction$1 r1 = (com.adapty.p007ui.internal.script.JSStateMachine$hasFunction$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.adapty.ui.internal.script.JSStateMachine$hasFunction$1 r1 = new com.adapty.ui.internal.script.JSStateMachine$hasFunction$1
            r1.<init>(r13, r15)
        L1a:
            java.lang.Object r15 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L4d
            if (r3 == r6) goto L41
            if (r3 != r5) goto L39
            java.lang.Object r14 = r1.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r1 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r1 = (com.adapty.p007ui.internal.script.JSStateMachine) r1
            p000.AbstractC13426uh0.m34954S(r15)     // Catch: java.lang.Exception -> L35
            goto L7d
        L35:
            r0 = move-exception
            r15 = r0
            goto Lb8
        L39:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L41:
            java.lang.Object r14 = r1.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r15)
            goto L62
        L4d:
            p000.AbstractC13426uh0.m34954S(r15)
            PA r15 = r13.initialized
            r1.L$0 = r13
            r1.L$1 = r14
            r1.label = r6
            QA r15 = (p000.C1079QA) r15
            java.lang.Object r15 = r15.m32633s(r1)
            if (r15 != r2) goto L61
            goto L7b
        L61:
            r3 = r13
        L62:
            com.adapty.ui.internal.script.JSEngine r15 = r3.jsEngine
            if (r15 != 0) goto L69
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        L69:
            com.adapty.ui.internal.script.JSPathUtils r7 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE     // Catch: java.lang.Exception -> L35
            java.lang.String r7 = r7.generateHasFunctionScript(r14)     // Catch: java.lang.Exception -> L35
            r1.L$0 = r3     // Catch: java.lang.Exception -> L35
            r1.L$1 = r14     // Catch: java.lang.Exception -> L35
            r1.label = r5     // Catch: java.lang.Exception -> L35
            java.lang.Object r15 = r15.execute(r7, r1)     // Catch: java.lang.Exception -> L35
            if (r15 != r2) goto L7c
        L7b:
            return r2
        L7c:
            r1 = r3
        L7d:
            r7 = r14
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Exception -> L35
            java.lang.String r8 = "."
            com.adapty.ui.internal.script.JSStateMachine$hasFunction$2 r11 = com.adapty.p007ui.internal.script.JSStateMachine$hasFunction$2.INSTANCE     // Catch: java.lang.Exception -> L35
            r12 = 30
            r9 = 0
            r10 = 0
            java.lang.String r2 = p000.AbstractC8207tz.m34802X0(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L35
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L35
            r3.<init>(r0)     // Catch: java.lang.Exception -> L35
            r3.append(r2)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "'"
            r3.append(r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L35
            boolean r0 = r1.reportJsErrorIfPresent(r15, r0)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto La6
            java.lang.Boolean r14 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L35
            return r14
        La6:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L35
            boolean r0 = p000.AbstractC10379bz0.m10859k(r15, r0)     // Catch: java.lang.Exception -> L35
            if (r0 != 0) goto Lb6
            java.lang.String r0 = "true"
            boolean r14 = p000.AbstractC10379bz0.m10859k(r15, r0)     // Catch: java.lang.Exception -> L35
            if (r14 == 0) goto Lc2
        Lb6:
            r4 = r6
            goto Lc2
        Lb8:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$hasFunction$3 r1 = new com.adapty.ui.internal.script.JSStateMachine$hasFunction$3
            r1.<init>(r14, r15)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
        Lc2:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r4)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.hasFunction(java.util.List, yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:16|17))(1:18))(3:25|(1:27)|24)|19|(1:21)(1:22)))|30|6|7|(0)(0)|19|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
    
        if (r10.loadScript(r8, r1) == r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$injectSDKGlobals$2(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: Exception -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:11:0x002a, B:22:0x0065), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object injectSDKGlobals(java.lang.String r8, java.lang.String r9, p000.InterfaceC8489yF r10) {
        /*
            r7 = this;
            java.lang.String r0 = "\n                var __sdkEnv__ = "
            boolean r1 = r10 instanceof com.adapty.p007ui.internal.script.JSStateMachine$injectSDKGlobals$1
            if (r1 == 0) goto L15
            r1 = r10
            com.adapty.ui.internal.script.JSStateMachine$injectSDKGlobals$1 r1 = (com.adapty.p007ui.internal.script.JSStateMachine$injectSDKGlobals$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.adapty.ui.internal.script.JSStateMachine$injectSDKGlobals$1 r1 = new com.adapty.ui.internal.script.JSStateMachine$injectSDKGlobals$1
            r1.<init>(r7, r10)
        L1a:
            java.lang.Object r10 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            Ti2 r4 = p000.Ti2.f14964a
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L49
            if (r3 == r6) goto L38
            if (r3 != r5) goto L30
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Exception -> L2e
            goto L9c
        L2e:
            r8 = move-exception
            goto L92
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r1.L$2
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r1.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r10)
            goto L60
        L49:
            p000.AbstractC13426uh0.m34954S(r10)
            PA r10 = r7.initialized
            r1.L$0 = r7
            r1.L$1 = r8
            r1.L$2 = r9
            r1.label = r6
            QA r10 = (p000.C1079QA) r10
            java.lang.Object r10 = r10.m32633s(r1)
            if (r10 != r2) goto L5f
            goto L91
        L5f:
            r3 = r7
        L60:
            com.adapty.ui.internal.script.JSEngine r10 = r3.jsEngine
            if (r10 != 0) goto L65
            return r4
        L65:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2e
            r3.<init>(r0)     // Catch: java.lang.Exception -> L2e
            r3.append(r8)     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = "; Object.freeze(__sdkEnv__);\n                Object.defineProperty(globalThis, 'SDKEnv', { value: __sdkEnv__, writable: false, configurable: false, enumerable: false });\n                var __sdkProducts__ = "
            r3.append(r8)     // Catch: java.lang.Exception -> L2e
            r3.append(r9)     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = "; Object.freeze(__sdkProducts__);\n                Object.defineProperty(globalThis, 'SDKProducts', { value: __sdkProducts__, writable: false, configurable: true, enumerable: false });\n            "
            r3.append(r8)     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = p000.AbstractC13977y12.m35973e0(r8)     // Catch: java.lang.Exception -> L2e
            r9 = 0
            r1.L$0 = r9     // Catch: java.lang.Exception -> L2e
            r1.L$1 = r9     // Catch: java.lang.Exception -> L2e
            r1.L$2 = r9     // Catch: java.lang.Exception -> L2e
            r1.label = r5     // Catch: java.lang.Exception -> L2e
            java.lang.Object r8 = r10.loadScript(r8, r1)     // Catch: java.lang.Exception -> L2e
            if (r8 != r2) goto L9c
        L91:
            return r2
        L92:
            com.adapty.utils.AdaptyLogLevel r9 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$injectSDKGlobals$2 r10 = new com.adapty.ui.internal.script.JSStateMachine$injectSDKGlobals$2
            r10.<init>(r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r9, r10)
        L9c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.injectSDKGlobals(java.lang.String, java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        if (r13 == r3) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[Catch: Exception -> 0x0039, TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:12:0x0034, B:13:0x00b3, B:23:0x0074), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeAlertCallback(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            java.lang.String r0 = "alert callback '"
            java.lang.String r1 = "__adapty_invoke_alert_callback__(\""
            boolean r2 = r13 instanceof com.adapty.p007ui.internal.script.JSStateMachine$invokeAlertCallback$1
            if (r2 == 0) goto L17
            r2 = r13
            com.adapty.ui.internal.script.JSStateMachine$invokeAlertCallback$1 r2 = (com.adapty.p007ui.internal.script.JSStateMachine$invokeAlertCallback$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.adapty.ui.internal.script.JSStateMachine$invokeAlertCallback$1 r2 = new com.adapty.ui.internal.script.JSStateMachine$invokeAlertCallback$1
            r2.<init>(r10, r13)
        L1c:
            java.lang.Object r13 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L57
            if (r4 == r7) goto L44
            if (r4 != r6) goto L3c
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r12 = (com.adapty.p007ui.internal.script.JSStateMachine) r12
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Exception -> L39
            goto Lb3
        L39:
            r12 = move-exception
            goto Lc8
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            java.lang.Object r11 = r2.L$2
            r12 = r11
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r4 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r4 = (com.adapty.p007ui.internal.script.JSStateMachine) r4
            p000.AbstractC13426uh0.m34954S(r13)
            r13 = r12
            r12 = r4
            goto L6f
        L57:
            p000.AbstractC13426uh0.m34954S(r13)
            PA r13 = r10.initialized
            r2.L$0 = r10
            r2.L$1 = r11
            r2.L$2 = r12
            r2.label = r7
            QA r13 = (p000.C1079QA) r13
            java.lang.Object r13 = r13.m32633s(r2)
            if (r13 != r3) goto L6d
            goto Lb2
        L6d:
            r13 = r12
            r12 = r10
        L6f:
            com.adapty.ui.internal.script.JSEngine r4 = r12.jsEngine
            if (r4 != 0) goto L74
            return r5
        L74:
            java.lang.String r7 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r7 = p000.E12.m1732s0(r11, r7, r8)     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = "\""
            java.lang.String r9 = "\\\""
            java.lang.String r7 = p000.E12.m1732s0(r7, r8, r9)     // Catch: java.lang.Exception -> L39
            Ti0 r8 = r12.gson     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.m7080j(r13)     // Catch: java.lang.Exception -> L39
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r8.<init>(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r7)     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "\", "
            r8.append(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = ")"
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.toString()     // Catch: java.lang.Exception -> L39
            r2.L$0 = r12     // Catch: java.lang.Exception -> L39
            r2.L$1 = r11     // Catch: java.lang.Exception -> L39
            r1 = 0
            r2.L$2 = r1     // Catch: java.lang.Exception -> L39
            r2.label = r6     // Catch: java.lang.Exception -> L39
            java.lang.Object r13 = r4.execute(r13, r2)     // Catch: java.lang.Exception -> L39
            if (r13 != r3) goto Lb3
        Lb2:
            return r3
        Lb3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r1.<init>(r0)     // Catch: java.lang.Exception -> L39
            r1.append(r11)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "'"
            r1.append(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L39
            r12.reportJsErrorIfPresent(r13, r0)     // Catch: java.lang.Exception -> L39
            return r5
        Lc8:
            com.adapty.utils.AdaptyLogLevel r13 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$invokeAlertCallback$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$invokeAlertCallback$2
            r0.<init>(r11, r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r13, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.invokeAlertCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        if (r13 == r3) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[Catch: Exception -> 0x0039, TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:12:0x0034, B:13:0x00b3, B:23:0x0074), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokePermissionCallback(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            java.lang.String r0 = "permission callback '"
            java.lang.String r1 = "__adapty_invoke_permission_callback__(\""
            boolean r2 = r13 instanceof com.adapty.p007ui.internal.script.JSStateMachine$invokePermissionCallback$1
            if (r2 == 0) goto L17
            r2 = r13
            com.adapty.ui.internal.script.JSStateMachine$invokePermissionCallback$1 r2 = (com.adapty.p007ui.internal.script.JSStateMachine$invokePermissionCallback$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.adapty.ui.internal.script.JSStateMachine$invokePermissionCallback$1 r2 = new com.adapty.ui.internal.script.JSStateMachine$invokePermissionCallback$1
            r2.<init>(r10, r13)
        L1c:
            java.lang.Object r13 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L57
            if (r4 == r7) goto L44
            if (r4 != r6) goto L3c
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r12 = (com.adapty.p007ui.internal.script.JSStateMachine) r12
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Exception -> L39
            goto Lb3
        L39:
            r12 = move-exception
            goto Lc8
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            java.lang.Object r11 = r2.L$2
            r12 = r11
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r4 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r4 = (com.adapty.p007ui.internal.script.JSStateMachine) r4
            p000.AbstractC13426uh0.m34954S(r13)
            r13 = r12
            r12 = r4
            goto L6f
        L57:
            p000.AbstractC13426uh0.m34954S(r13)
            PA r13 = r10.initialized
            r2.L$0 = r10
            r2.L$1 = r11
            r2.L$2 = r12
            r2.label = r7
            QA r13 = (p000.C1079QA) r13
            java.lang.Object r13 = r13.m32633s(r2)
            if (r13 != r3) goto L6d
            goto Lb2
        L6d:
            r13 = r12
            r12 = r10
        L6f:
            com.adapty.ui.internal.script.JSEngine r4 = r12.jsEngine
            if (r4 != 0) goto L74
            return r5
        L74:
            java.lang.String r7 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r7 = p000.E12.m1732s0(r11, r7, r8)     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = "\""
            java.lang.String r9 = "\\\""
            java.lang.String r7 = p000.E12.m1732s0(r7, r8, r9)     // Catch: java.lang.Exception -> L39
            Ti0 r8 = r12.gson     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.m7080j(r13)     // Catch: java.lang.Exception -> L39
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r8.<init>(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r7)     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "\", "
            r8.append(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = ")"
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.toString()     // Catch: java.lang.Exception -> L39
            r2.L$0 = r12     // Catch: java.lang.Exception -> L39
            r2.L$1 = r11     // Catch: java.lang.Exception -> L39
            r1 = 0
            r2.L$2 = r1     // Catch: java.lang.Exception -> L39
            r2.label = r6     // Catch: java.lang.Exception -> L39
            java.lang.Object r13 = r4.execute(r13, r2)     // Catch: java.lang.Exception -> L39
            if (r13 != r3) goto Lb3
        Lb2:
            return r3
        Lb3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r1.<init>(r0)     // Catch: java.lang.Exception -> L39
            r1.append(r11)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "'"
            r1.append(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L39
            r12.reportJsErrorIfPresent(r13, r0)     // Catch: java.lang.Exception -> L39
            return r5
        Lc8:
            com.adapty.utils.AdaptyLogLevel r13 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$invokePermissionCallback$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$invokePermissionCallback$2
            r0.<init>(r11, r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r13, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.invokePermissionCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        if (r13 == r3) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[Catch: Exception -> 0x0039, TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:12:0x0034, B:13:0x00b3, B:23:0x0074), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokePurchaseCallback(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            java.lang.String r0 = "purchase callback '"
            java.lang.String r1 = "__adapty_invoke_purchase_callback__(\""
            boolean r2 = r13 instanceof com.adapty.p007ui.internal.script.JSStateMachine$invokePurchaseCallback$1
            if (r2 == 0) goto L17
            r2 = r13
            com.adapty.ui.internal.script.JSStateMachine$invokePurchaseCallback$1 r2 = (com.adapty.p007ui.internal.script.JSStateMachine$invokePurchaseCallback$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.adapty.ui.internal.script.JSStateMachine$invokePurchaseCallback$1 r2 = new com.adapty.ui.internal.script.JSStateMachine$invokePurchaseCallback$1
            r2.<init>(r10, r13)
        L1c:
            java.lang.Object r13 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L57
            if (r4 == r7) goto L44
            if (r4 != r6) goto L3c
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r12 = (com.adapty.p007ui.internal.script.JSStateMachine) r12
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Exception -> L39
            goto Lb3
        L39:
            r12 = move-exception
            goto Lc8
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            java.lang.Object r11 = r2.L$2
            r12 = r11
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r4 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r4 = (com.adapty.p007ui.internal.script.JSStateMachine) r4
            p000.AbstractC13426uh0.m34954S(r13)
            r13 = r12
            r12 = r4
            goto L6f
        L57:
            p000.AbstractC13426uh0.m34954S(r13)
            PA r13 = r10.initialized
            r2.L$0 = r10
            r2.L$1 = r11
            r2.L$2 = r12
            r2.label = r7
            QA r13 = (p000.C1079QA) r13
            java.lang.Object r13 = r13.m32633s(r2)
            if (r13 != r3) goto L6d
            goto Lb2
        L6d:
            r13 = r12
            r12 = r10
        L6f:
            com.adapty.ui.internal.script.JSEngine r4 = r12.jsEngine
            if (r4 != 0) goto L74
            return r5
        L74:
            java.lang.String r7 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r7 = p000.E12.m1732s0(r11, r7, r8)     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = "\""
            java.lang.String r9 = "\\\""
            java.lang.String r7 = p000.E12.m1732s0(r7, r8, r9)     // Catch: java.lang.Exception -> L39
            Ti0 r8 = r12.gson     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.m7080j(r13)     // Catch: java.lang.Exception -> L39
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r8.<init>(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r7)     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "\", "
            r8.append(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = ")"
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.toString()     // Catch: java.lang.Exception -> L39
            r2.L$0 = r12     // Catch: java.lang.Exception -> L39
            r2.L$1 = r11     // Catch: java.lang.Exception -> L39
            r1 = 0
            r2.L$2 = r1     // Catch: java.lang.Exception -> L39
            r2.label = r6     // Catch: java.lang.Exception -> L39
            java.lang.Object r13 = r4.execute(r13, r2)     // Catch: java.lang.Exception -> L39
            if (r13 != r3) goto Lb3
        Lb2:
            return r3
        Lb3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r1.<init>(r0)     // Catch: java.lang.Exception -> L39
            r1.append(r11)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "'"
            r1.append(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L39
            r12.reportJsErrorIfPresent(r13, r0)     // Catch: java.lang.Exception -> L39
            return r5
        Lc8:
            com.adapty.utils.AdaptyLogLevel r13 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$invokePurchaseCallback$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$invokePurchaseCallback$2
            r0.<init>(r11, r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r13, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.invokePurchaseCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        if (r13 == r3) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[Catch: Exception -> 0x0039, TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:12:0x0034, B:13:0x00b3, B:23:0x0074), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeRestoreCallback(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            java.lang.String r0 = "restore callback '"
            java.lang.String r1 = "__adapty_invoke_restore_callback__(\""
            boolean r2 = r13 instanceof com.adapty.p007ui.internal.script.JSStateMachine$invokeRestoreCallback$1
            if (r2 == 0) goto L17
            r2 = r13
            com.adapty.ui.internal.script.JSStateMachine$invokeRestoreCallback$1 r2 = (com.adapty.p007ui.internal.script.JSStateMachine$invokeRestoreCallback$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.adapty.ui.internal.script.JSStateMachine$invokeRestoreCallback$1 r2 = new com.adapty.ui.internal.script.JSStateMachine$invokeRestoreCallback$1
            r2.<init>(r10, r13)
        L1c:
            java.lang.Object r13 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L57
            if (r4 == r7) goto L44
            if (r4 != r6) goto L3c
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r12 = (com.adapty.p007ui.internal.script.JSStateMachine) r12
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Exception -> L39
            goto Lb3
        L39:
            r12 = move-exception
            goto Lc8
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            java.lang.Object r11 = r2.L$2
            r12 = r11
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r4 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r4 = (com.adapty.p007ui.internal.script.JSStateMachine) r4
            p000.AbstractC13426uh0.m34954S(r13)
            r13 = r12
            r12 = r4
            goto L6f
        L57:
            p000.AbstractC13426uh0.m34954S(r13)
            PA r13 = r10.initialized
            r2.L$0 = r10
            r2.L$1 = r11
            r2.L$2 = r12
            r2.label = r7
            QA r13 = (p000.C1079QA) r13
            java.lang.Object r13 = r13.m32633s(r2)
            if (r13 != r3) goto L6d
            goto Lb2
        L6d:
            r13 = r12
            r12 = r10
        L6f:
            com.adapty.ui.internal.script.JSEngine r4 = r12.jsEngine
            if (r4 != 0) goto L74
            return r5
        L74:
            java.lang.String r7 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r7 = p000.E12.m1732s0(r11, r7, r8)     // Catch: java.lang.Exception -> L39
            java.lang.String r8 = "\""
            java.lang.String r9 = "\\\""
            java.lang.String r7 = p000.E12.m1732s0(r7, r8, r9)     // Catch: java.lang.Exception -> L39
            Ti0 r8 = r12.gson     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.m7080j(r13)     // Catch: java.lang.Exception -> L39
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r8.<init>(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r7)     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "\", "
            r8.append(r1)     // Catch: java.lang.Exception -> L39
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = ")"
            r8.append(r13)     // Catch: java.lang.Exception -> L39
            java.lang.String r13 = r8.toString()     // Catch: java.lang.Exception -> L39
            r2.L$0 = r12     // Catch: java.lang.Exception -> L39
            r2.L$1 = r11     // Catch: java.lang.Exception -> L39
            r1 = 0
            r2.L$2 = r1     // Catch: java.lang.Exception -> L39
            r2.label = r6     // Catch: java.lang.Exception -> L39
            java.lang.Object r13 = r4.execute(r13, r2)     // Catch: java.lang.Exception -> L39
            if (r13 != r3) goto Lb3
        Lb2:
            return r3
        Lb3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L39
            r1.<init>(r0)     // Catch: java.lang.Exception -> L39
            r1.append(r11)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "'"
            r1.append(r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L39
            r12.reportJsErrorIfPresent(r13, r0)     // Catch: java.lang.Exception -> L39
            return r5
        Lc8:
            com.adapty.utils.AdaptyLogLevel r13 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$invokeRestoreCallback$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$invokeRestoreCallback$2
            r0.<init>(r11, r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r13, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.invokeRestoreCallback(java.lang.String, java.util.Map, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[Catch: Exception -> 0x0038, TRY_ENTER, TryCatch #0 {Exception -> 0x0038, blocks: (B:12:0x0034, B:13:0x0098, B:23:0x0069), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeTimerCallback(java.lang.String r11, p000.InterfaceC8489yF r12) {
        /*
            r10 = this;
            java.lang.String r0 = "timer callback '"
            java.lang.String r1 = "__adapty_invoke_timer_callback__(\""
            boolean r2 = r12 instanceof com.adapty.p007ui.internal.script.JSStateMachine$invokeTimerCallback$1
            if (r2 == 0) goto L17
            r2 = r12
            com.adapty.ui.internal.script.JSStateMachine$invokeTimerCallback$1 r2 = (com.adapty.p007ui.internal.script.JSStateMachine$invokeTimerCallback$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.adapty.ui.internal.script.JSStateMachine$invokeTimerCallback$1 r2 = new com.adapty.ui.internal.script.JSStateMachine$invokeTimerCallback$1
            r2.<init>(r10, r12)
        L1c:
            java.lang.Object r12 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L4f
            if (r4 == r7) goto L43
            if (r4 != r6) goto L3b
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r1 = (com.adapty.p007ui.internal.script.JSStateMachine) r1
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Exception -> L38
            goto L98
        L38:
            r12 = move-exception
            goto Lad
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            java.lang.Object r11 = r2.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r4 = r2.L$0
            com.adapty.ui.internal.script.JSStateMachine r4 = (com.adapty.p007ui.internal.script.JSStateMachine) r4
            p000.AbstractC13426uh0.m34954S(r12)
            goto L64
        L4f:
            p000.AbstractC13426uh0.m34954S(r12)
            PA r12 = r10.initialized
            r2.L$0 = r10
            r2.L$1 = r11
            r2.label = r7
            QA r12 = (p000.C1079QA) r12
            java.lang.Object r12 = r12.m32633s(r2)
            if (r12 != r3) goto L63
            goto L96
        L63:
            r4 = r10
        L64:
            com.adapty.ui.internal.script.JSEngine r12 = r4.jsEngine
            if (r12 != 0) goto L69
            return r5
        L69:
            java.lang.String r7 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r7 = p000.E12.m1732s0(r11, r7, r8)     // Catch: java.lang.Exception -> L38
            java.lang.String r8 = "\""
            java.lang.String r9 = "\\\""
            java.lang.String r7 = p000.E12.m1732s0(r7, r8, r9)     // Catch: java.lang.Exception -> L38
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L38
            r8.<init>(r1)     // Catch: java.lang.Exception -> L38
            r8.append(r7)     // Catch: java.lang.Exception -> L38
            java.lang.String r1 = "\")"
            r8.append(r1)     // Catch: java.lang.Exception -> L38
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Exception -> L38
            r2.L$0 = r4     // Catch: java.lang.Exception -> L38
            r2.L$1 = r11     // Catch: java.lang.Exception -> L38
            r2.label = r6     // Catch: java.lang.Exception -> L38
            java.lang.Object r12 = r12.execute(r1, r2)     // Catch: java.lang.Exception -> L38
            if (r12 != r3) goto L97
        L96:
            return r3
        L97:
            r1 = r4
        L98:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L38
            r2.<init>(r0)     // Catch: java.lang.Exception -> L38
            r2.append(r11)     // Catch: java.lang.Exception -> L38
            java.lang.String r0 = "'"
            r2.append(r0)     // Catch: java.lang.Exception -> L38
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L38
            r1.reportJsErrorIfPresent(r12, r0)     // Catch: java.lang.Exception -> L38
            return r5
        Lad:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$invokeTimerCallback$2 r1 = new com.adapty.ui.internal.script.JSStateMachine$invokeTimerCallback$2
            r1.<init>(r11, r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.invokeTimerCallback(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|(1:(1:(5:11|12|13|14|15)(2:18|19))(1:20))(3:27|(1:29)|26)|21|22|(1:24)|13|14|15))|37|6|7|(0)(0)|21|22|(0)|13|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r6 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$loadScript$2(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (com.adapty.p007ui.internal.script.JSEngineAndroidxKt.isSandboxDead(r7) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r6 = r6.jsActionBridge;
        r0 = r7.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        r0 = r7.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
    
        r6.onJsError(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:12:0x002a, B:22:0x005f, B:24:0x0063), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadScript(java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSStateMachine$loadScript$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSStateMachine$loadScript$1 r0 = (com.adapty.p007ui.internal.script.JSStateMachine$loadScript$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSStateMachine$loadScript$1 r0 = new com.adapty.ui.internal.script.JSStateMachine$loadScript$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r6 = (com.adapty.p007ui.internal.script.JSStateMachine) r6
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Exception -> L2e
            goto L90
        L2e:
            r7 = move-exception
            goto L71
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSStateMachine r2 = (com.adapty.p007ui.internal.script.JSStateMachine) r2
            p000.AbstractC13426uh0.m34954S(r7)
            r7 = r6
            r6 = r2
            goto L5c
        L46:
            p000.AbstractC13426uh0.m34954S(r7)
            PA r7 = r5.initialized
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            QA r7 = (p000.C1079QA) r7
            java.lang.Object r7 = r7.m32633s(r0)
            if (r7 != r1) goto L5a
            goto L70
        L5a:
            r7 = r6
            r6 = r5
        L5c:
            r2 = 0
            r6.freshlyInitialized = r2
            com.adapty.ui.internal.script.JSEngine r2 = r6.jsEngine     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L90
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2e
            r4 = 0
            r0.L$1 = r4     // Catch: java.lang.Exception -> L2e
            r0.label = r3     // Catch: java.lang.Exception -> L2e
            java.lang.Object r6 = r2.loadScript(r7, r0)     // Catch: java.lang.Exception -> L2e
            if (r6 != r1) goto L90
        L70:
            return r1
        L71:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$loadScript$2 r1 = new com.adapty.ui.internal.script.JSStateMachine$loadScript$2
            r1.<init>(r7)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
            boolean r0 = com.adapty.p007ui.internal.script.JSEngineAndroidxKt.isSandboxDead(r7)
            if (r0 != 0) goto L90
            com.adapty.ui.internal.script.JSActionBridge r6 = r6.jsActionBridge
            java.lang.String r0 = r7.getMessage()
            if (r0 != 0) goto L8d
            java.lang.String r0 = r7.toString()
        L8d:
            r6.onJsError(r0)
        L90:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.loadScript(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(1:(2:12|13)(2:15|16))(4:17|18|19|(1:21)(1:13)))(1:22))(3:32|(1:34)|21)|23|(2:25|26)(4:27|(2:29|(2:31|21))|19|(0)(0))))|37|6|7|(0)(0)|23|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$reset$2(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[Catch: Exception -> 0x002f, TRY_ENTER, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:18:0x003d, B:19:0x0078, B:27:0x0069, B:29:0x006d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object reset(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            Ti2 r0 = p000.Ti2.f14964a
            boolean r1 = r8 instanceof com.adapty.p007ui.internal.script.JSStateMachine$reset$1
            if (r1 == 0) goto L15
            r1 = r8
            com.adapty.ui.internal.script.JSStateMachine$reset$1 r1 = (com.adapty.p007ui.internal.script.JSStateMachine$reset$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.adapty.ui.internal.script.JSStateMachine$reset$1 r1 = new com.adapty.ui.internal.script.JSStateMachine$reset$1
            r1.<init>(r7, r8)
        L1a:
            java.lang.Object r8 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L49
            if (r3 == r6) goto L41
            if (r3 == r5) goto L39
            if (r3 != r4) goto L31
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f
            goto L8e
        L2f:
            r8 = move-exception
            goto L84
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f
            goto L78
        L41:
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r8)
            goto L61
        L49:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSActionBridge r8 = r7.jsActionBridge
            r8.reset()
            PA r8 = r7.initialized
            r1.L$0 = r7
            r1.label = r6
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r1)
            if (r8 != r2) goto L60
            goto L83
        L60:
            r3 = r7
        L61:
            boolean r8 = r3.freshlyInitialized
            if (r8 == 0) goto L69
            r8 = 0
            r3.freshlyInitialized = r8
            return r0
        L69:
            com.adapty.ui.internal.script.JSEngine r8 = r3.jsEngine     // Catch: java.lang.Exception -> L2f
            if (r8 == 0) goto L78
            r1.L$0 = r3     // Catch: java.lang.Exception -> L2f
            r1.label = r5     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = r8.reset(r1)     // Catch: java.lang.Exception -> L2f
            if (r8 != r2) goto L78
            goto L83
        L78:
            r8 = 0
            r1.L$0 = r8     // Catch: java.lang.Exception -> L2f
            r1.label = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = r3.setupBridgeFunctions(r1)     // Catch: java.lang.Exception -> L2f
            if (r8 != r2) goto L8e
        L83:
            return r2
        L84:
            com.adapty.utils.AdaptyLogLevel r1 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$reset$2 r2 = new com.adapty.ui.internal.script.JSStateMachine$reset$2
            r2.<init>(r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r1, r2)
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.reset(yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|(1:15)(2:18|(1:22))|16)(2:23|24))(1:25))(3:33|(1:35)|31)|26|(1:28)(3:29|(4:32|13|(0)(0)|16)|31)))|38|6|7|(0)(0)|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0036, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b6, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$sendSDKEvent$4(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:13:0x008a, B:15:0x0090, B:18:0x009b, B:20:0x00a3, B:22:0x00ab, B:29:0x0067), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009b A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:13:0x008a, B:15:0x0090, B:18:0x009b, B:20:0x00a3, B:22:0x00ab, B:29:0x0067), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067 A[Catch: Exception -> 0x0036, TRY_ENTER, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:13:0x008a, B:15:0x0090, B:18:0x009b, B:20:0x00a3, B:22:0x00ab, B:29:0x0067), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendSDKEvent(java.lang.String r8, p000.InterfaceC8489yF r9) {
        /*
            r7 = this;
            java.lang.String r0 = "\n                if (typeof handleSDKEvent === 'function') { handleSDKEvent("
            boolean r1 = r9 instanceof com.adapty.p007ui.internal.script.JSStateMachine$sendSDKEvent$1
            if (r1 == 0) goto L15
            r1 = r9
            com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$1 r1 = (com.adapty.p007ui.internal.script.JSStateMachine$sendSDKEvent$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$1 r1 = new com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$1
            r1.<init>(r7, r9)
        L1a:
            java.lang.Object r9 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            Ti2 r4 = p000.Ti2.f14964a
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L4d
            if (r3 == r6) goto L41
            if (r3 != r5) goto L39
            java.lang.Object r8 = r1.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r0 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r0 = (com.adapty.p007ui.internal.script.JSStateMachine) r0
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Exception -> L36
            goto L8a
        L36:
            r8 = move-exception
            goto Lb6
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            java.lang.Object r8 = r1.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r9)
            goto L62
        L4d:
            p000.AbstractC13426uh0.m34954S(r9)
            PA r9 = r7.initialized
            r1.L$0 = r7
            r1.L$1 = r8
            r1.label = r6
            QA r9 = (p000.C1079QA) r9
            java.lang.Object r9 = r9.m32633s(r1)
            if (r9 != r2) goto L61
            goto L88
        L61:
            r3 = r7
        L62:
            com.adapty.ui.internal.script.JSEngine r9 = r3.jsEngine
            if (r9 != 0) goto L67
            return r4
        L67:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36
            r6.<init>(r0)     // Catch: java.lang.Exception -> L36
            r6.append(r8)     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = "); true; } else { false; }\n            "
            r6.append(r0)     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = p000.AbstractC13977y12.m35973e0(r0)     // Catch: java.lang.Exception -> L36
            r1.L$0 = r3     // Catch: java.lang.Exception -> L36
            r1.L$1 = r8     // Catch: java.lang.Exception -> L36
            r1.label = r5     // Catch: java.lang.Exception -> L36
            java.lang.Object r9 = r9.execute(r0, r1)     // Catch: java.lang.Exception -> L36
            if (r9 != r2) goto L89
        L88:
            return r2
        L89:
            r0 = r3
        L8a:
            java.lang.String r0 = r0.jsErrorMessage(r9)     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L9b
            com.adapty.utils.AdaptyLogLevel r8 = com.adapty.utils.AdaptyLogLevel.ERROR     // Catch: java.lang.Exception -> L36
            com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$2 r9 = new com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$2     // Catch: java.lang.Exception -> L36
            r9.<init>(r0)     // Catch: java.lang.Exception -> L36
            com.adapty.p007ui.internal.utils.UtilsKt.log(r8, r9)     // Catch: java.lang.Exception -> L36
            goto Lc0
        L9b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L36
            boolean r0 = p000.AbstractC10379bz0.m10859k(r9, r0)     // Catch: java.lang.Exception -> L36
            if (r0 != 0) goto Lc0
            java.lang.String r0 = "true"
            boolean r9 = p000.AbstractC10379bz0.m10859k(r9, r0)     // Catch: java.lang.Exception -> L36
            if (r9 != 0) goto Lc0
            com.adapty.utils.AdaptyLogLevel r9 = com.adapty.utils.AdaptyLogLevel.VERBOSE     // Catch: java.lang.Exception -> L36
            com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$3 r0 = new com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$3     // Catch: java.lang.Exception -> L36
            r0.<init>(r8)     // Catch: java.lang.Exception -> L36
            com.adapty.p007ui.internal.utils.UtilsKt.log(r9, r0)     // Catch: java.lang.Exception -> L36
            goto Lc0
        Lb6:
            com.adapty.utils.AdaptyLogLevel r9 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$4 r0 = new com.adapty.ui.internal.script.JSStateMachine$sendSDKEvent$4
            r0.<init>(r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r9, r0)
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.sendSDKEvent(java.lang.String, yF):java.lang.Object");
    }

    public final void setActionHandler(ActionHandler handler) {
        this.jsActionBridge.setActionHandler(handler);
    }

    public final void setOnEngineStateLost(InterfaceC13254te0 interfaceC13254te0) {
        this.onEngineStateLost = interfaceC13254te0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:16|17))(1:18))(3:25|(1:27)|24)|19|(1:21)(1:22)))|30|6|7|(0)(0)|19|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r9.loadScript(r8, r1) == r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSStateMachine$updateSDKProducts$2(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[Catch: Exception -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:11:0x002a, B:22:0x005e), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSDKProducts(java.lang.String r8, p000.InterfaceC8489yF r9) {
        /*
            r7 = this;
            java.lang.String r0 = "\n                var __sdkProducts__ = "
            boolean r1 = r9 instanceof com.adapty.p007ui.internal.script.JSStateMachine$updateSDKProducts$1
            if (r1 == 0) goto L15
            r1 = r9
            com.adapty.ui.internal.script.JSStateMachine$updateSDKProducts$1 r1 = (com.adapty.p007ui.internal.script.JSStateMachine$updateSDKProducts$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.adapty.ui.internal.script.JSStateMachine$updateSDKProducts$1 r1 = new com.adapty.ui.internal.script.JSStateMachine$updateSDKProducts$1
            r1.<init>(r7, r9)
        L1a:
            java.lang.Object r9 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            Ti2 r4 = p000.Ti2.f14964a
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L44
            if (r3 == r6) goto L38
            if (r3 != r5) goto L30
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Exception -> L2e
            goto L8b
        L2e:
            r8 = move-exception
            goto L81
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r1.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r1.L$0
            com.adapty.ui.internal.script.JSStateMachine r3 = (com.adapty.p007ui.internal.script.JSStateMachine) r3
            p000.AbstractC13426uh0.m34954S(r9)
            goto L59
        L44:
            p000.AbstractC13426uh0.m34954S(r9)
            PA r9 = r7.initialized
            r1.L$0 = r7
            r1.L$1 = r8
            r1.label = r6
            QA r9 = (p000.C1079QA) r9
            java.lang.Object r9 = r9.m32633s(r1)
            if (r9 != r2) goto L58
            goto L80
        L58:
            r3 = r7
        L59:
            com.adapty.ui.internal.script.JSEngine r9 = r3.jsEngine
            if (r9 != 0) goto L5e
            return r4
        L5e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2e
            r3.<init>(r0)     // Catch: java.lang.Exception -> L2e
            r3.append(r8)     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = "; Object.freeze(__sdkProducts__);\n                Object.defineProperty(globalThis, 'SDKProducts', { value: __sdkProducts__, writable: false, configurable: true, enumerable: false });\n            "
            r3.append(r8)     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Exception -> L2e
            java.lang.String r8 = p000.AbstractC13977y12.m35973e0(r8)     // Catch: java.lang.Exception -> L2e
            r0 = 0
            r1.L$0 = r0     // Catch: java.lang.Exception -> L2e
            r1.L$1 = r0     // Catch: java.lang.Exception -> L2e
            r1.label = r5     // Catch: java.lang.Exception -> L2e
            java.lang.Object r8 = r9.loadScript(r8, r1)     // Catch: java.lang.Exception -> L2e
            if (r8 != r2) goto L8b
        L80:
            return r2
        L81:
            com.adapty.utils.AdaptyLogLevel r9 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSStateMachine$updateSDKProducts$2 r0 = new com.adapty.ui.internal.script.JSStateMachine$updateSDKProducts$2
            r0.<init>(r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r9, r0)
        L8b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSStateMachine.updateSDKProducts(java.lang.String, yF):java.lang.Object");
    }
}
