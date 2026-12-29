package com.unity3d.ads.adplayer;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.C0952OG;
import p000.C12577pT1;
import p000.C13034sD1;
import p000.C13157t00;
import p000.C13972y00;
import p000.EnumC1281TG;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.Ti2;
import p000.U51;
import p000.Uv2;
import p000.W31;

@Metadata(m32049d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b#\u0010$J:\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00172\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001dH\u0096@¢\u0006\u0004\b'\u0010 J'\u0010*\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0017\u00102\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R8\u0010:\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c090807068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00150?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR4\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0D8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006M"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/CommonWebViewBridge;", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "LKG;", "dispatcher", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "LSG;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(LKG;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;)V", "Lcom/unity3d/ads/adplayer/HandlerType;", "handlerType", "Lorg/json/JSONArray;", "arguments", "LTi2;", "execute", "(Lcom/unity3d/ads/adplayer/HandlerType;Lorg/json/JSONArray;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/Invocation;", "invocation", "", "callbackId", "handleInvocationResult", "(Lcom/unity3d/ads/adplayer/Invocation;Ljava/lang/String;LyF;)Ljava/lang/Object;", "status", "", "", "params", "respond", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", "event", "sendEvent", "(Lcom/unity3d/ads/adplayer/model/WebViewEvent;LyF;)Ljava/lang/Object;", "className", "method", "request", "callbackStatus", "rawParameters", "handleCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "message", "handleInvocation", "(Ljava/lang/String;)V", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", "scope", "LSG;", "getScope", "()LSG;", "LW31;", "", "Lkotlin/Pair;", "LPA;", "callbacks", "LW31;", "LS31;", "_onInvocation", "LS31;", "LmT1;", "onInvocation", "LmT1;", "getOnInvocation", "()LmT1;", "", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/ExposedFunction;", "exposedFunctions", "Ljava/util/Map;", "getExposedFunctions", "()Ljava/util/Map;", "setExposedFunctions", "(Ljava/util/Map;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CommonWebViewBridge implements WebViewBridge {
    private final S31 _onInvocation;
    private final W31 callbacks;
    private Map<String, ? extends InterfaceC13254te0> exposedFunctions;
    private final Logger logger;
    private final InterfaceC12085mT1 onInvocation;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final WebViewContainer webViewContainer;

    public CommonWebViewBridge(AbstractC0685KG abstractC0685KG, WebViewContainer webViewContainer, InterfaceC1218SG interfaceC1218SG, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        AbstractC10379bz0.m10865q(webViewContainer, "webViewContainer");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "adPlayerScope");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.webViewContainer = webViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.scope = AbstractC1676ZI.m8913M(AbstractC1676ZI.m8913M(interfaceC1218SG, abstractC0685KG), new C0952OG("CommonWebViewBridge"));
        this.callbacks = AbstractC8978Ga2.m2690d(C13972y00.f60869a);
        C12577pT1 m7245d = U51.m7245d(0, 64, null, 5);
        this._onInvocation = m7245d;
        this.onInvocation = new C13034sD1(m7245d);
        this.exposedFunctions = C13157t00.f57499a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(HandlerType handlerType, JSONArray jSONArray, InterfaceC8489yF interfaceC8489yF) {
        Object evaluateJavascript = this.webViewContainer.evaluateJavascript(handlerType, jSONArray, interfaceC8489yF);
        return evaluateJavascript == EnumC1281TG.f14601a ? evaluateJavascript : Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|89|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01c0, code lost:
    
        if (respond(r3, "ERROR", new java.lang.Object[]{r4}, r5) == r6) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0050, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0051, code lost:
    
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0041, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c5, code lost:
    
        r0 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014c A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:30:0x0144, B:32:0x014c, B:47:0x0111, B:49:0x0115, B:52:0x0126, B:54:0x012a, B:57:0x016e, B:64:0x009d, B:66:0x00ad, B:69:0x00c2, B:71:0x00d2, B:73:0x00da, B:75:0x00e8, B:78:0x00fe, B:81:0x0180, B:82:0x019e), top: B:63:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:30:0x0144, B:32:0x014c, B:47:0x0111, B:49:0x0115, B:52:0x0126, B:54:0x012a, B:57:0x016e, B:64:0x009d, B:66:0x00ad, B:69:0x00c2, B:71:0x00d2, B:73:0x00da, B:75:0x00e8, B:78:0x00fe, B:81:0x0180, B:82:0x019e), top: B:63:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:30:0x0144, B:32:0x014c, B:47:0x0111, B:49:0x0115, B:52:0x0126, B:54:0x012a, B:57:0x016e, B:64:0x009d, B:66:0x00ad, B:69:0x00c2, B:71:0x00d2, B:73:0x00da, B:75:0x00e8, B:78:0x00fe, B:81:0x0180, B:82:0x019e), top: B:63:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleInvocationResult(com.unity3d.ads.adplayer.Invocation r22, java.lang.String r23, p000.InterfaceC8489yF r24) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.handleInvocationResult(com.unity3d.ads.adplayer.Invocation, java.lang.String, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respond(String str, String str2, Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(new JSONArray(objArr));
        Object execute = execute(HandlerType.CALLBACK, new JSONArray((Collection) Uv2.m7483R(jSONArray)), interfaceC8489yF);
        return execute == EnumC1281TG.f14601a ? execute : Ti2.f14964a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Map<String, InterfaceC13254te0> getExposedFunctions() {
        return this.exposedFunctions;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public InterfaceC12085mT1 getOnInvocation() {
        return this.onInvocation;
    }

    public final InterfaceC1218SG getScope() {
        return this.scope;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r5.equals("OK") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        ((p000.C1079QA) r4).m32623T(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
    
        if (r5.equals("success") == false) goto L35;
     */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleCallback(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r0 = "callbackId"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = "callbackStatus"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "rawParameters"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>(r6)
            java.lang.Object[] r6 = com.unity3d.ads.core.extensions.JSONArrayExtensionsKt.toTypedArray(r0)
            W31 r0 = r3.callbacks
            g02 r0 = (p000.C11037g02) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r0.next()
            r2 = r1
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.f51157a
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r4)
            if (r2 == 0) goto L26
            goto L3f
        L3e:
            r1 = 0
        L3f:
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 != 0) goto L45
            goto Lb5
        L45:
            java.lang.Object r4 = r1.f51158b
            PA r4 = (p000.InterfaceC1012PA) r4
            int r0 = r5.hashCode()
            r2 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
            if (r0 == r2) goto L91
            r2 = 2524(0x9dc, float:3.537E-42)
            if (r0 == r2) goto L88
            r2 = 66247144(0x3f2d9e8, float:1.42735105E-36)
            if (r0 == r2) goto L6a
            r2 = 96784904(0x5c4d208, float:1.8508905E-35)
            if (r0 == r2) goto L61
            goto L9f
        L61:
            java.lang.String r0 = "error"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L73
            goto L9f
        L6a:
            java.lang.String r0 = "ERROR"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L73
            goto L9f
        L73:
            java.lang.Exception r5 = new java.lang.Exception
            r0 = 0
            r6 = r6[r0]
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            p000.AbstractC10379bz0.m10863o(r6, r0)
            java.lang.String r6 = (java.lang.String) r6
            r5.<init>(r6)
            QA r4 = (p000.C1079QA) r4
            r4.m5931g0(r5)
            goto L9f
        L88:
            java.lang.String r0 = "OK"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L9a
            goto L9f
        L91:
            java.lang.String r0 = "success"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L9a
            goto L9f
        L9a:
            QA r4 = (p000.C1079QA) r4
            r4.m32623T(r6)
        L9f:
            W31 r4 = r3.callbacks
        La1:
            r5 = r4
            g02 r5 = (p000.C11037g02) r5
            java.lang.Object r6 = r5.getValue()
            r0 = r6
            java.util.Set r0 = (java.util.Set) r0
            java.util.LinkedHashSet r0 = p000.AbstractC11920lS1.m32218r0(r0, r1)
            boolean r5 = r5.m29680i(r6, r0)
            if (r5 == 0) goto La1
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.handleCallback(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleInvocation(String message) {
        AbstractC10379bz0.m10865q(message, "message");
        try {
            try {
                JSONArray jSONArray = new JSONArray(message);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 == null) {
                        throw new IllegalArgumentException(("Invalid invocation passed to CommonWebViewBridge: " + message).toString());
                    }
                    if (jSONArray2.length() != 4) {
                        throw new IllegalArgumentException(("Invocation must have 4 elements: " + jSONArray2).toString());
                    }
                    Object obj2 = jSONArray2.get(0);
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str == null) {
                        throw new IllegalArgumentException(("Invalid class name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj3 = jSONArray2.get(1);
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException(("Invalid method name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj4 = jSONArray2.get(2);
                    JSONArray jSONArray3 = obj4 instanceof JSONArray ? (JSONArray) obj4 : null;
                    if (jSONArray3 == null) {
                        throw new IllegalArgumentException(("Invalid parameters passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj5 = jSONArray2.get(3);
                    String str3 = obj5 instanceof String ? (String) obj5 : null;
                    if (str3 == null) {
                        throw new IllegalArgumentException(("Invalid callback id passed to CommonWebViewBridge: " + message).toString());
                    }
                    String str4 = str + FilenameUtils.EXTENSION_SEPARATOR + str2;
                    this.logger.debug("Unity Ads WebView calling for: " + str4 + '(' + jSONArray3 + ')');
                    AbstractC13263th0.m34687G(this.scope, null, null, new CommonWebViewBridge$handleInvocation$7(str4, jSONArray3, this, str3, null), 3);
                }
            } catch (JSONException e) {
                throw new IllegalArgumentException("Invalid JSON array passed to CommonWebViewBridge: ".concat(message), e);
            }
        } catch (Throwable th) {
            this.logger.error("Error handling invocation from webview (" + message + ')', th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = th.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, AbstractC10949fW0.m29437j0(new Pair("reason_debug", message2), new Pair("webview_invocation", message)), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
            throw new IllegalArgumentException("Invalid message passed to CommonWebViewBridge: ".concat(message), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object request(java.lang.String r11, java.lang.String r12, java.lang.Object[] r13, p000.InterfaceC8489yF r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.unity3d.ads.adplayer.CommonWebViewBridge$request$1
            if (r0 == 0) goto L13
            r0 = r14
            com.unity3d.ads.adplayer.CommonWebViewBridge$request$1 r0 = (com.unity3d.ads.adplayer.CommonWebViewBridge$request$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.CommonWebViewBridge$request$1 r0 = new com.unity3d.ads.adplayer.CommonWebViewBridge$request$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r14)
            return r14
        L2a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L32:
            java.lang.Object r11 = r0.L$0
            PA r11 = (p000.InterfaceC1012PA) r11
            p000.AbstractC13426uh0.m34954S(r14)
            goto L8c
        L3a:
            p000.AbstractC13426uh0.m34954S(r14)
            QA r14 = p000.C90.m1075a()
            int r2 = r14.hashCode()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            W31 r5 = r10.callbacks
        L4b:
            r6 = r5
            g02 r6 = (p000.C11037g02) r6
            java.lang.Object r7 = r6.getValue()
            r8 = r7
            java.util.Set r8 = (java.util.Set) r8
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r2, r14)
            java.util.LinkedHashSet r8 = p000.AbstractC11920lS1.m32221u0(r8, r9)
            boolean r6 = r6.m29680i(r7, r8)
            if (r6 == 0) goto L4b
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            r5.put(r11)
            r5.put(r12)
            r5.put(r2)
            int r11 = r13.length
            r12 = 0
        L74:
            if (r12 >= r11) goto L7e
            r2 = r13[r12]
            r5.put(r2)
            int r12 = r12 + 1
            goto L74
        L7e:
            com.unity3d.ads.adplayer.HandlerType r11 = com.unity3d.ads.adplayer.HandlerType.INVOCATION
            r0.L$0 = r14
            r0.label = r4
            java.lang.Object r11 = r10.execute(r11, r5, r0)
            if (r11 != r1) goto L8b
            goto L9b
        L8b:
            r11 = r14
        L8c:
            r12 = 0
            r0.L$0 = r12
            r0.label = r3
            QA r11 = (p000.C1079QA) r11
            java.lang.Object r11 = r11.m32633s(r0)
            TG r12 = p000.EnumC1281TG.f14601a
            if (r11 != r1) goto L9c
        L9b:
            return r1
        L9c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.request(java.lang.String, java.lang.String, java.lang.Object[], yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Object sendEvent(WebViewEvent webViewEvent, InterfaceC8489yF interfaceC8489yF) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(webViewEvent.getCategory());
        jSONArray.put(webViewEvent.getName());
        for (Object obj : webViewEvent.getParameters()) {
            jSONArray.put(obj);
        }
        Object execute = execute(HandlerType.EVENT, jSONArray, interfaceC8489yF);
        return execute == EnumC1281TG.f14601a ? execute : Ti2.f14964a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void setExposedFunctions(Map<String, ? extends InterfaceC13254te0> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.exposedFunctions = map;
    }
}
