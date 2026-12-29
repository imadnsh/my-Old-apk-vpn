package com.adapty.p007ui.internal.script;

import android.content.Context;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0624JU;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC11925lV0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C10112aL1;
import p000.C1079QA;
import p000.C90;
import p000.C9696Ti0;
import p000.EnumC1281TG;
import p000.InterfaceC1012PA;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010J#\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0010J\u0013\u0010\u001b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\fJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\fJ\u0013\u0010\"\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u001b\u0010$\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R=\u00106\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n05\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u0001048\u0006@\u0006X\u0086\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSEngineWebView;", "Lcom/adapty/ui/internal/script/JSEngine;", "Landroid/content/Context;", "context", "Lcom/adapty/ui/internal/script/JSActionBridge;", "jsActionBridge", "LTi0;", "gson", "<init>", "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V", "LTi2;", "initialize", "(LyF;)Ljava/lang/Object;", "", "script", "loadScript", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "jsExpr", "", "execute", "name", "value", "put", "(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;", "", "has", "get", "reset", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "()V", "com/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1", "createWebViewClient", "()Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;", "reinitialize", "awaitPageLoaded", "startPollLoop", "evaluateJavascriptSuspend", "raw", "stripJsResult", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/adapty/ui/internal/script/JSActionBridge;", "LTi0;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "LZA0;", "pollJob", "LZA0;", "LSG;", "bgScope", "LSG;", "Lkotlin/Function1;", "LyF;", "onRendererGone", "Lkotlin/jvm/functions/Function1;", "getOnRendererGone", "()Lkotlin/jvm/functions/Function1;", "setOnRendererGone", "(Lkotlin/jvm/functions/Function1;)V", "LPA;", "pageLoaded", "LPA;", "setupScript", "Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineWebView implements JSEngine {
    private final InterfaceC1218SG bgScope;
    private final Context context;
    private final C9696Ti0 gson;
    private final JSActionBridge jsActionBridge;
    private Function1 onRendererGone;
    private volatile InterfaceC1012PA pageLoaded;
    private ZA0 pollJob;
    private final String setupScript;
    private WebView webView;

    public JSEngineWebView(Context context, JSActionBridge jSActionBridge, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(jSActionBridge, "jsActionBridge");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.context = context;
        this.jsActionBridge = jSActionBridge;
        this.gson = c9696Ti0;
        this.bgScope = AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a.plus(AbstractC1609YI.m8520b()));
        this.pageLoaded = C90.m1075a();
        this.setupScript = "// Make sure these are global bindings (use var)\nvar __adaptyScriptOk = true;\nvar __adaptyLastScriptError = null;\nwindow.addEventListener('error', function (e) {\n  window.__adaptyLastScriptError = (e && e.message) ? e.message : 'unknown error';\n});\nvar __rpcQueue = [];\nfunction postToHost(rpc) {\n  try {\n    var msg = (typeof rpc === 'string') ? rpc : JSON.stringify(rpc);\n    __rpcQueue.push(msg);\n  } catch (e) {\n    __rpcQueue.push(JSON.stringify({ method: \"logMessageFromJS\", params: [\"postToHost error: \" + e.toString(), \"ERROR\"] }));\n  }\n}\nfunction __dequeueRpc() {\n  if (__rpcQueue.length > 0) {\n    var m = __rpcQueue.shift();\n    return m;\n  }\n  return null;\n}\n\nvar _pendingPromises = {};\nvar _promiseIdCounter = 0;\n\nfunction _resolveJsPromise(promiseId, result, error) {\n  var p = _pendingPromises[promiseId];\n  if (!p) return;\n  try {\n    if (error) p.reject(new Error(error));\n    else p.resolve(result);\n  } catch(e) {\n    postToHost({ method: \"logMessageFromJS\", params: [\"_resolveJsPromise error: \" + e.toString(), \"ERROR\"] });\n  }\n  delete _pendingPromises[promiseId];\n}\n\nfunction logMessageFromJS(message, level) {\n  postToHost({ method: 'logMessageFromJS', params: [message, level] });\n}\n";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitPageLoaded(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$awaitPageLoaded$1
            if (r0 == 0) goto L13
            r0 = r5
            com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$awaitPageLoaded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L43
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$2 r5 = new com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$2
            r2 = 0
            r5.<init>(r4, r2)
            r0.label = r3
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r5 = p000.C90.m1100m0(r2, r5, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            Ti2 r5 = (p000.Ti2) r5
            if (r5 != 0) goto L4e
            com.adapty.utils.AdaptyLogLevel r5 = com.adapty.utils.AdaptyLogLevel.WARN
            com.adapty.ui.internal.script.JSEngineWebView$awaitPageLoaded$3 r0 = com.adapty.p007ui.internal.script.JSEngineWebView$awaitPageLoaded$3.INSTANCE
            com.adapty.p007ui.internal.utils.UtilsKt.log(r5, r0)
        L4e:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.awaitPageLoaded(yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.adapty.ui.internal.script.JSEngineWebView$createWebViewClient$1] */
    public final JSEngineWebView$createWebViewClient$1 createWebViewClient() {
        return new WebViewClient() { // from class: com.adapty.ui.internal.script.JSEngineWebView$createWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                InterfaceC1012PA interfaceC1012PA;
                interfaceC1012PA = JSEngineWebView.this.pageLoaded;
                ((C1079QA) interfaceC1012PA).m32623T(Ti2.f14964a);
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                WebView webView;
                InterfaceC1218SG interfaceC1218SG;
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(detail, "detail");
                UtilsKt.log(AdaptyLogLevel.WARN, new JSEngineWebView$createWebViewClient$1$onRenderProcessGone$1(detail.didCrash()));
                webView = JSEngineWebView.this.webView;
                if (view != webView) {
                    return true;
                }
                JSEngineWebView.this.webView = null;
                view.destroy();
                interfaceC1218SG = JSEngineWebView.this.bgScope;
                AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new JSEngineWebView$createWebViewClient$1$onRenderProcessGone$2(JSEngineWebView.this, null), 3);
                return true;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object evaluateJavascriptSuspend(String str, InterfaceC8489yF interfaceC8489yF) {
        Ti2 ti2;
        final C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
        try {
            WebView webView = this.webView;
            if (webView != null) {
                webView.evaluateJavascript(str, new ValueCallback() { // from class: com.adapty.ui.internal.script.JSEngineWebView$evaluateJavascriptSuspend$2$1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str2) {
                        if (str2 == null) {
                            InterfaceC8489yF.this.resumeWith("null");
                        } else {
                            InterfaceC8489yF.this.resumeWith(str2);
                        }
                    }
                });
                ti2 = Ti2.f14964a;
            } else {
                ti2 = null;
            }
            if (ti2 == null) {
                c10112aL1.resumeWith(AbstractC13426uh0.m34972o(new IllegalStateException("WebView is null")));
            }
        } catch (Exception e) {
            c10112aL1.resumeWith(AbstractC13426uh0.m34972o(e));
        }
        Object m9239b = c10112aL1.m9239b();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m9239b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        if (r7.invoke(r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r2.initialize(r0) != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (p000.AbstractC13426uh0.m34968k(r7, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object reinitialize(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$reinitialize$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSEngineWebView$reinitialize$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$reinitialize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$reinitialize$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$reinitialize$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p000.AbstractC13426uh0.m34954S(r7)
            goto L73
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r7)
            goto L63
        L3d:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r7)
            goto L58
        L45:
            p000.AbstractC13426uh0.m34954S(r7)
            ZA0 r7 = r6.pollJob
            if (r7 == 0) goto L57
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = p000.AbstractC13426uh0.m34968k(r7, r0)
            if (r7 != r1) goto L57
            goto L72
        L57:
            r2 = r6
        L58:
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r2.initialize(r0)
            if (r7 != r1) goto L63
            goto L72
        L63:
            kotlin.jvm.functions.Function1 r7 = r2.onRendererGone
            if (r7 == 0) goto L73
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            com.adapty.utils.AdaptyLogLevel r7 = com.adapty.utils.AdaptyLogLevel.INFO
            com.adapty.ui.internal.script.JSEngineWebView$reinitialize$2 r0 = com.adapty.p007ui.internal.script.JSEngineWebView$reinitialize$2.INSTANCE
            com.adapty.p007ui.internal.utils.UtilsKt.log(r7, r0)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.reinitialize(yF):java.lang.Object");
    }

    private final void startPollLoop() {
        ZA0 za0 = this.pollJob;
        if (za0 != null) {
            za0.mo8854c(null);
        }
        this.pollJob = AbstractC13263th0.m34687G(this.bgScope, null, null, new JSEngineWebView$startPollLoop$1(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String stripJsResult(String raw) {
        if (raw == null) {
            return "null";
        }
        if (raw.length() >= 2) {
            if (raw.length() == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (raw.charAt(0) == '\"' && AbstractC13814x12.m35600L0(raw) == '\"') {
                try {
                    Object m7074d = this.gson.m7074d(raw, String.class);
                    AbstractC10379bz0.m10864p(m7074d, "{\n                gson.f…class.java)\n            }");
                    return (String) m7074d;
                } catch (Exception e) {
                    UtilsKt.log(AdaptyLogLevel.WARN, new JSEngineWebView$stripJsResult$1(e));
                    return raw;
                }
            }
        }
        return raw;
    }

    public final void close() {
        ZA0 za0 = this.pollJob;
        if (za0 != null) {
            za0.mo8854c(null);
        }
        AbstractC1676ZI.m8932k(this.bgScope, null);
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        AbstractC13263th0.m34699T(AbstractC11925lV0.f51611a, new JSEngineWebView$close$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$execute$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSEngineWebView$execute$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$execute$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$execute$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r0 = (com.adapty.p007ui.internal.script.JSEngineWebView) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            goto L73
        L30:
            r8 = move-exception
            goto L92
        L32:
            r7 = move-exception
            goto L9d
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            p000.AbstractC13426uh0.m34954S(r8)
            Ti0 r8 = r6.gson
            java.lang.String r8 = r8.m7080j(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "\n            (function() {\n              function safeStringify(v) {\n                try { return JSON.stringify(v) ?? \"null\"; }\n                catch(e) { return JSON.stringify({ \"__adapty_js_error__\": e.toString() }); }\n              }\n              try {\n                const result = (0, eval)("
            r2.<init>(r5)
            r2.append(r8)
            java.lang.String r8 = ");\n                return safeStringify(result);\n              } catch (e) {\n                return safeStringify({ \"__adapty_js_error__\": e.toString() });\n              }\n            })();\n        "
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            java.lang.String r8 = p000.AbstractC13977y12.m35973e0(r8)
            AP r2 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            qj0 r2 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            com.adapty.ui.internal.script.JSEngineWebView$execute$raw$1 r5 = new com.adapty.ui.internal.script.JSEngineWebView$execute$raw$1     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r5.<init>(r6, r8, r4)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.L$0 = r6     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.L$1 = r7     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.label = r3     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r2, r5, r0)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r8 != r1) goto L72
            return r1
        L72:
            r0 = r6
        L73:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.String r8 = r0.stripJsResult(r8)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.String r1 = "null"
            boolean r1 = p000.AbstractC10379bz0.m10859k(r8, r1)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r1 != 0) goto L91
            int r1 = r8.length()     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r1 != 0) goto L88
            goto L91
        L88:
            Ti0 r0 = r0.gson     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Object r7 = r0.m7074d(r8, r1)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            return r7
        L91:
            return r4
        L92:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineWebView$execute$2 r1 = new com.adapty.ui.internal.script.JSEngineWebView$execute$2
            r1.<init>(r7, r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
            return r4
        L9d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.execute(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$get$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSEngineWebView$get$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$get$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$get$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r0 = (com.adapty.p007ui.internal.script.JSEngineWebView) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            goto L60
        L30:
            r8 = move-exception
            goto L7f
        L32:
            r7 = move-exception
            goto L8a
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSPathUtils r8 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE
            java.util.List r2 = r8.parsePath(r7)
            java.lang.String r8 = r8.generateGetJsonScript(r2)
            AP r2 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            qj0 r2 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            com.adapty.ui.internal.script.JSEngineWebView$get$raw$1 r5 = new com.adapty.ui.internal.script.JSEngineWebView$get$raw$1     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r5.<init>(r6, r8, r4)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.L$0 = r6     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.L$1 = r7     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            r0.label = r3     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r2, r5, r0)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r8 != r1) goto L5f
            return r1
        L5f:
            r0 = r6
        L60:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.String r8 = r0.stripJsResult(r8)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.String r1 = "null"
            boolean r1 = p000.AbstractC10379bz0.m10859k(r8, r1)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r1 != 0) goto L7e
            int r1 = r8.length()     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            if (r1 != 0) goto L75
            goto L7e
        L75:
            Ti0 r0 = r0.gson     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Object r7 = r0.m7074d(r8, r1)     // Catch: java.lang.Exception -> L30 java.util.concurrent.CancellationException -> L32
            return r7
        L7e:
            return r4
        L7f:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineWebView$get$2 r1 = new com.adapty.ui.internal.script.JSEngineWebView$get$2
            r1.<init>(r7, r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
            return r4
        L8a:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.get(java.lang.String, yF):java.lang.Object");
    }

    public final Function1 getOnRendererGone() {
        return this.onRendererGone;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22)(1:23))|12|13|14))|28|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        com.adapty.p007ui.internal.utils.UtilsKt.log(com.adapty.utils.AdaptyLogLevel.ERROR, new com.adapty.p007ui.internal.script.JSEngineWebView$has$2(r7, r8));
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object has(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$has$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSEngineWebView$has$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$has$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$has$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$has$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r0 = (com.adapty.p007ui.internal.script.JSEngineWebView) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            goto L60
        L2f:
            r8 = move-exception
            goto L6d
        L31:
            r7 = move-exception
            goto L7d
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSPathUtils r8 = com.adapty.p007ui.internal.script.JSPathUtils.INSTANCE
            java.util.List r2 = r8.parsePath(r7)
            java.lang.String r8 = r8.generateHasScript(r2)
            AP r2 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            qj0 r2 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            com.adapty.ui.internal.script.JSEngineWebView$has$raw$1 r4 = new com.adapty.ui.internal.script.JSEngineWebView$has$raw$1     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r5 = 0
            r4.<init>(r6, r8, r5)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.L$1 = r7     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.label = r3     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            if (r8 != r1) goto L5f
            return r1
        L5f:
            r0 = r6
        L60:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            java.lang.String r8 = r0.stripJsResult(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            java.lang.String r0 = "true"
            boolean r7 = p000.AbstractC10379bz0.m10859k(r8, r0)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            goto L78
        L6d:
            com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineWebView$has$2 r1 = new com.adapty.ui.internal.script.JSEngineWebView$has$2
            r1.<init>(r7, r8)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
            r7 = 0
        L78:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L7d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.has(java.lang.String, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r2.awaitPageLoaded(r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    @android.annotation.SuppressLint({"SetJavaScriptEnabled"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object initialize(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$initialize$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSEngineWebView$initialize$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$initialize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$initialize$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$initialize$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4a
            if (r2 == r6) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r0 = (com.adapty.p007ui.internal.script.JSEngineWebView) r0
            p000.AbstractC13426uh0.m34954S(r8)
            goto L82
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3a:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r8)
            goto L6d
        L42:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r8)
            goto L62
        L4a:
            p000.AbstractC13426uh0.m34954S(r8)
            AP r8 = p000.AbstractC0624JU.f7176a
            qj0 r8 = p000.AbstractC11925lV0.f51611a
            com.adapty.ui.internal.script.JSEngineWebView$initialize$2 r2 = new com.adapty.ui.internal.script.JSEngineWebView$initialize$2
            r2.<init>(r7, r3)
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r8, r2, r0)
            if (r8 != r1) goto L61
            goto L80
        L61:
            r2 = r7
        L62:
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r8 = r2.awaitPageLoaded(r0)
            if (r8 != r1) goto L6d
            goto L80
        L6d:
            AP r8 = p000.AbstractC0624JU.f7176a
            qj0 r8 = p000.AbstractC11925lV0.f51611a
            com.adapty.ui.internal.script.JSEngineWebView$initialize$3 r5 = new com.adapty.ui.internal.script.JSEngineWebView$initialize$3
            r5.<init>(r2, r3)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r8, r5, r0)
            if (r8 != r1) goto L81
        L80:
            return r1
        L81:
            r0 = r2
        L82:
            r0.startPollLoop()
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.initialize(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadScript(java.lang.String r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$loadScript$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSEngineWebView$loadScript$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$loadScript$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$loadScript$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$loadScript$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r6 = (com.adapty.p007ui.internal.script.JSEngineWebView) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L69
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r7)
            Ti0 r7 = r5.gson
            java.lang.String r6 = r7.m7080j(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "\n            window.__adaptyScriptOk = false;\n            window.__adaptyLastScriptError = null;\n            (function(src) {\n              var s = document.createElement('script');\n              s.textContent = src + \"\\n;window.__adaptyScriptOk = true;\";\n              (document.head || document.documentElement).appendChild(s);\n              s.remove();\n            })("
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r6 = ");\n            window.__adaptyScriptOk ? null : String(window.__adaptyLastScriptError || \"unknown top-level script error\");\n        "
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r6 = p000.AbstractC13977y12.m35973e0(r6)
            AP r7 = p000.AbstractC0624JU.f7176a
            qj0 r7 = p000.AbstractC11925lV0.f51611a
            com.adapty.ui.internal.script.JSEngineWebView$loadScript$result$1 r2 = new com.adapty.ui.internal.script.JSEngineWebView$loadScript$result$1
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r7, r2, r0)
            if (r7 != r1) goto L68
            return r1
        L68:
            r6 = r5
        L69:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r6 = r6.stripJsResult(r7)
            java.lang.String r7 = "null"
            boolean r7 = p000.AbstractC10379bz0.m10859k(r6, r7)
            if (r7 != 0) goto L84
            int r7 = r6.length()
            if (r7 > 0) goto L7e
            goto L84
        L7e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r6)
            throw r7
        L84:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.loadScript(java.lang.String, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.script.JSEngine
    public Object put(String str, Object obj, InterfaceC8489yF interfaceC8489yF) {
        String m7080j;
        if (obj instanceof Number ? true : obj instanceof Boolean) {
            m7080j = obj.toString();
        } else {
            if (!(obj instanceof String ? true : obj instanceof Map ? true : obj instanceof List)) {
                UtilsKt.log(AdaptyLogLevel.WARN, new JSEngineWebView$put$scriptValue$1(obj));
                return Ti2.f14964a;
            }
            m7080j = this.gson.m7080j(obj);
        }
        JSPathUtils jSPathUtils = JSPathUtils.INSTANCE;
        List<PathComponent> parsePath = jSPathUtils.parsePath(str);
        AbstractC10379bz0.m10864p(m7080j, "scriptValue");
        String generateSetValueScript = jSPathUtils.generateSetValueScript(parsePath, m7080j);
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC13263th0.m34711c0(AbstractC11925lV0.f51611a, new JSEngineWebView$put$2(this, generateSetValueScript, str, null), interfaceC8489yF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        if (r2.awaitPageLoaded(r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r4, r8, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
    
        if (p000.AbstractC13426uh0.m34968k(r11, r0) == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reset(p000.InterfaceC8489yF r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.adapty.p007ui.internal.script.JSEngineWebView$reset$1
            if (r0 == 0) goto L13
            r0 = r11
            com.adapty.ui.internal.script.JSEngineWebView$reset$1 r0 = (com.adapty.p007ui.internal.script.JSEngineWebView$reset$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineWebView$reset$1 r0 = new com.adapty.ui.internal.script.JSEngineWebView$reset$1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r2 == 0) goto L5e
            if (r2 == r8) goto L56
            if (r2 == r7) goto L4e
            if (r2 == r6) goto L46
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            p000.AbstractC13426uh0.m34954S(r11)
            return r3
        L36:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3e:
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r0 = (com.adapty.p007ui.internal.script.JSEngineWebView) r0
            p000.AbstractC13426uh0.m34954S(r11)
            goto La9
        L46:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r11)
            goto L94
        L4e:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r11)
            goto L89
        L56:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineWebView r2 = (com.adapty.p007ui.internal.script.JSEngineWebView) r2
            p000.AbstractC13426uh0.m34954S(r11)
            goto L71
        L5e:
            p000.AbstractC13426uh0.m34954S(r11)
            ZA0 r11 = r10.pollJob
            if (r11 == 0) goto L70
            r0.L$0 = r10
            r0.label = r8
            java.lang.Object r11 = p000.AbstractC13426uh0.m34968k(r11, r0)
            if (r11 != r1) goto L70
            goto Lb7
        L70:
            r2 = r10
        L71:
            android.webkit.WebView r11 = r2.webView
            if (r11 == 0) goto Lad
            AP r4 = p000.AbstractC0624JU.f7176a
            qj0 r4 = p000.AbstractC11925lV0.f51611a
            com.adapty.ui.internal.script.JSEngineWebView$reset$2 r8 = new com.adapty.ui.internal.script.JSEngineWebView$reset$2
            r8.<init>(r2, r11, r9)
            r0.L$0 = r2
            r0.label = r7
            java.lang.Object r11 = p000.AbstractC13263th0.m34711c0(r4, r8, r0)
            if (r11 != r1) goto L89
            goto Lb7
        L89:
            r0.L$0 = r2
            r0.label = r6
            java.lang.Object r11 = r2.awaitPageLoaded(r0)
            if (r11 != r1) goto L94
            goto Lb7
        L94:
            AP r11 = p000.AbstractC0624JU.f7176a
            qj0 r11 = p000.AbstractC11925lV0.f51611a
            com.adapty.ui.internal.script.JSEngineWebView$reset$3 r4 = new com.adapty.ui.internal.script.JSEngineWebView$reset$3
            r4.<init>(r2, r9)
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r11 = p000.AbstractC13263th0.m34711c0(r11, r4, r0)
            if (r11 != r1) goto La8
            goto Lb7
        La8:
            r0 = r2
        La9:
            r0.startPollLoop()
            return r3
        Lad:
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r11 = r2.initialize(r0)
            if (r11 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView.reset(yF):java.lang.Object");
    }

    public final void setOnRendererGone(Function1 function1) {
        this.onRendererGone = function1;
    }
}
