package com.unity3d.ads.core.domain;

import com.ironsource.C5115lf;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C7507k0;
import p000.C8145t5;
import p000.EnumC7472jT;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJF\u0010\"\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00180\u001fH\u0086B¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)¨\u0006*"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/LoadAdViewer;", "", "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;", "getWebViewContainer", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "getWebViewBridge", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "getAdPlayer", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "getHandleInvocationsFromAdViewer", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "createContainer", "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "", "webViewUrl", "container", "LTi2;", "loadUrl", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;", "Lt5;", C5115lf.f35640n, "LjT;", "adType", "Lkotlin/Function1;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "onCreated", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LoadAdViewer {
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final GetWebViewContainerUseCase getWebViewContainer;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public LoadAdViewer(GetWebViewContainerUseCase getWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridgeUseCase, GetAdPlayer getAdPlayer, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, DeviceInfoRepository deviceInfoRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        AbstractC10379bz0.m10865q(getWebViewContainerUseCase, "getWebViewContainer");
        AbstractC10379bz0.m10865q(getWebViewBridgeUseCase, "getWebViewBridge");
        AbstractC10379bz0.m10865q(getAdPlayer, "getAdPlayer");
        AbstractC10379bz0.m10865q(handleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getWebViewContainer = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridgeUseCase;
        this.getAdPlayer = getAdPlayer;
        this.getHandleInvocationsFromAdViewer = handleInvocationsFromAdViewer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createContainer(com.unity3d.ads.core.data.model.AdObject r13, p000.InterfaceC8489yF r14) {
        /*
            r12 = this;
            boolean r2 = r14 instanceof com.unity3d.ads.core.domain.LoadAdViewer$createContainer$1
            if (r2 == 0) goto L13
            r2 = r14
            com.unity3d.ads.core.domain.LoadAdViewer$createContainer$1 r2 = (com.unity3d.ads.core.domain.LoadAdViewer$createContainer$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L13
            int r3 = r3 - r4
            r2.label = r3
            goto L18
        L13:
            com.unity3d.ads.core.domain.LoadAdViewer$createContainer$1 r2 = new com.unity3d.ads.core.domain.LoadAdViewer$createContainer$1
            r2.<init>(r12, r14)
        L18:
            java.lang.Object r0 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L31
            long r3 = r2.J$0
            java.lang.Object r1 = r2.L$0
            com.unity3d.ads.core.data.model.AdObject r1 = (com.unity3d.ads.core.data.model.AdObject) r1
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Throwable -> L2d java.util.concurrent.CancellationException -> L2f
            goto L57
        L2d:
            r0 = move-exception
            goto L5c
        L2f:
            r0 = move-exception
            goto L8d
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            p000.AbstractC13426uh0.m34954S(r0)
            long r6 = p000.P11.m5486a()
            com.unity3d.ads.core.domain.GetWebViewContainerUseCase r0 = access$getGetWebViewContainer$p(r12)     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            SG r4 = r13.getAdScope()     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            r2.L$0 = r13     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            r2.J$0 = r6     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            r2.label = r5     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            java.lang.Object r0 = r0.invoke(r4, r13, r2)     // Catch: java.util.concurrent.CancellationException -> L2f java.lang.Throwable -> L59
            if (r0 != r3) goto L55
            return r3
        L55:
            r1 = r13
            r3 = r6
        L57:
            r6 = r1
            goto L61
        L59:
            r0 = move-exception
            r1 = r13
            r3 = r6
        L5c:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
            goto L57
        L61:
            long r1 = p000.C8765Cb2.m1258b(r3)
            com.unity3d.ads.core.domain.SendDiagnosticEvent r3 = r12.sendDiagnosticEvent
            boolean r4 = r0 instanceof p000.C11411iI1
            if (r4 != 0) goto L6e
            qT r4 = p000.EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_SUCCESS_TIME
            goto L70
        L6e:
            qT r4 = p000.EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_FAILURE_TIME
        L70:
            dY r5 = p000.EnumC6439dY.f43421d
            double r1 = p000.C1691ZX.m9004j(r1, r5)
            r5 = r3
            java.lang.Double r3 = new java.lang.Double
            r3.<init>(r1)
            r10 = 236(0xec, float:3.31E-43)
            r11 = 0
            r2 = r4
            r4 = 0
            r1 = r5
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            p000.AbstractC13426uh0.m34954S(r0)
            return r0
        L8d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LoadAdViewer.createContainer(com.unity3d.ads.core.data.model.AdObject, yF):java.lang.Object");
    }

    public static /* synthetic */ Object invoke$default(LoadAdViewer loadAdViewer, AdObject adObject, C8145t5 c8145t5, String str, EnumC7472jT enumC7472jT, Function1 function1, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
        if ((i & 16) != 0) {
            function1 = new C7507k0(adObject, 29);
        }
        return loadAdViewer.invoke(adObject, c8145t5, str, enumC7472jT, function1, interfaceC8489yF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invoke$lambda$0(AdObject adObject, AdPlayer adPlayer) {
        AbstractC10379bz0.m10865q(adPlayer, "it");
        adObject.setAdPlayer(adPlayer);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadUrl(com.unity3d.ads.core.data.model.AdObject r18, java.lang.String r19, com.unity3d.ads.adplayer.WebViewContainer r20, p000.InterfaceC8489yF r21) {
        /*
            r17 = this;
            r1 = r17
            r0 = r21
            boolean r2 = r0 instanceof com.unity3d.ads.core.domain.LoadAdViewer$loadUrl$1
            if (r2 == 0) goto L17
            r2 = r0
            com.unity3d.ads.core.domain.LoadAdViewer$loadUrl$1 r2 = (com.unity3d.ads.core.domain.LoadAdViewer$loadUrl$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.unity3d.ads.core.domain.LoadAdViewer$loadUrl$1 r2 = new com.unity3d.ads.core.domain.LoadAdViewer$loadUrl$1
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 1
            if (r4 == 0) goto L41
            if (r4 != r6) goto L39
            long r3 = r2.J$0
            java.lang.Object r2 = r2.L$0
            com.unity3d.ads.core.data.model.AdObject r2 = (com.unity3d.ads.core.data.model.AdObject) r2
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L37
            goto L5d
        L33:
            r0 = move-exception
            r7 = r3
            r4 = r2
            goto L61
        L37:
            r0 = move-exception
            goto L93
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L41:
            p000.AbstractC13426uh0.m34954S(r0)
            long r7 = p000.P11.m5486a()
            r4 = r18
            r2.L$0 = r4     // Catch: java.util.concurrent.CancellationException -> L37 java.lang.Throwable -> L60
            r2.J$0 = r7     // Catch: java.util.concurrent.CancellationException -> L37 java.lang.Throwable -> L60
            r2.label = r6     // Catch: java.util.concurrent.CancellationException -> L37 java.lang.Throwable -> L60
            r0 = r19
            r6 = r20
            java.lang.Object r0 = r6.loadUrl(r0, r2)     // Catch: java.util.concurrent.CancellationException -> L37 java.lang.Throwable -> L60
            if (r0 != r3) goto L5b
            return r3
        L5b:
            r2 = r4
            r3 = r7
        L5d:
            r11 = r2
            r0 = r5
            goto L67
        L60:
            r0 = move-exception
        L61:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
            r11 = r4
            r3 = r7
        L67:
            long r2 = p000.C8765Cb2.m1258b(r3)
            com.unity3d.ads.core.domain.SendDiagnosticEvent r6 = r1.sendDiagnosticEvent
            boolean r4 = r0 instanceof p000.C11411iI1
            if (r4 != 0) goto L75
            qT r4 = p000.EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME
        L73:
            r7 = r4
            goto L78
        L75:
            qT r4 = p000.EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME
            goto L73
        L78:
            dY r4 = p000.EnumC6439dY.f43421d
            double r2 = p000.C1691ZX.m9004j(r2, r4)
            java.lang.Double r8 = new java.lang.Double
            r8.<init>(r2)
            r15 = 236(0xec, float:3.31E-43)
            r16 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            p000.AbstractC13426uh0.m34954S(r0)
            return r5
        L93:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LoadAdViewer.loadUrl(com.unity3d.ads.core.data.model.AdObject, java.lang.String, com.unity3d.ads.adplayer.WebViewContainer, yF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|8))|90|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01ff, code lost:
    
        if (r2 != r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x005d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.unity3d.ads.core.domain.LoadAdViewer] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [YE1] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(com.unity3d.ads.core.data.model.AdObject r31, p000.C8145t5 r32, java.lang.String r33, p000.EnumC7472jT r34, kotlin.jvm.functions.Function1 r35, p000.InterfaceC8489yF r36) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LoadAdViewer.invoke(com.unity3d.ads.core.data.model.AdObject, t5, java.lang.String, jT, kotlin.jvm.functions.Function1, yF):java.lang.Object");
    }
}
