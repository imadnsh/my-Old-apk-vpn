package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.RecoverAdPlayer;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.C11537j41;
import p000.EnumC1281TG;
import p000.GV0;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC8489yF;
import p000.InterfaceC9248La2;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0004\b'\u0010(J,\u0010)\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b)\u0010*J1\u0010+\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096B¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;", "Lcom/unity3d/ads/core/domain/RecoverAdPlayer;", "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;", "getWebViewContainerUseCase", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "getWebViewBridge", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "getAdPlayer", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "getHandleInvocationsFromAdViewer", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lkotlin/Function0;", "LSG;", "createAdPlayerScope", "<init>", "(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/adplayer/AdPlayer;", "deadPlayer", "deadScope", "LTi2;", "restore", "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V", "LLa2;", "startTime", "newPlayer", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "newContainer", "adPlayerScope", "", "reason", "reasonDebug", "Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;", "cleanUpAndFail", "(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", "destroy", "(Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;", "failed", "(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lte0;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer implements RecoverAdPlayer {
    private final InterfaceC13254te0 createAdPlayerScope;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final GetWebViewContainerUseCase getWebViewContainerUseCase;
    private final Mutex mutex;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public AndroidRecoverAdPlayer(GetWebViewContainerUseCase getWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridgeUseCase, GetAdPlayer getAdPlayer, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(getWebViewContainerUseCase, "getWebViewContainerUseCase");
        AbstractC10379bz0.m10865q(getWebViewBridgeUseCase, "getWebViewBridge");
        AbstractC10379bz0.m10865q(getAdPlayer, "getAdPlayer");
        AbstractC10379bz0.m10865q(handleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "createAdPlayerScope");
        this.getWebViewContainerUseCase = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridgeUseCase;
        this.getAdPlayer = getAdPlayer;
        this.getHandleInvocationsFromAdViewer = handleInvocationsFromAdViewer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.createAdPlayerScope = interfaceC13254te0;
        this.mutex = new C11537j41();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cleanUpAndFail(com.unity3d.ads.core.data.model.AdObject r11, p000.InterfaceC9248La2 r12, com.unity3d.ads.adplayer.AdPlayer r13, com.unity3d.ads.adplayer.WebViewContainer r14, p000.InterfaceC1218SG r15, java.lang.String r16, java.lang.String r17, p000.InterfaceC8489yF r18) {
        /*
            r10 = this;
            r0 = r18
            boolean r2 = r0 instanceof com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$1
            if (r2 == 0) goto L16
            r2 = r0
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$1 r2 = (com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.label = r3
        L14:
            r6 = r2
            goto L1c
        L16:
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$1 r2 = new com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$1
            r2.<init>(r10, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.result
            TG r7 = p000.EnumC1281TG.f14601a
            int r2 = r6.label
            r8 = 1
            if (r2 == 0) goto L47
            if (r2 != r8) goto L3f
            java.lang.Object r2 = r6.L$3
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.L$1
            La2 r4 = (p000.InterfaceC9248La2) r4
            java.lang.Object r5 = r6.L$0
            com.unity3d.ads.core.data.model.AdObject r5 = (com.unity3d.ads.core.data.model.AdObject) r5
            p000.AbstractC13426uh0.m34954S(r0)
            r0 = r4
            r4 = r3
            r3 = r0
            r0 = r5
            goto L6f
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L47:
            p000.AbstractC13426uh0.m34954S(r0)
            r91 r9 = p000.C12859r91.f55981a
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$2 r0 = new com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$2
            r5 = 0
            r1 = r10
            r2 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r0
            r6.L$0 = r11
            r6.L$1 = r12
            r4 = r16
            r6.L$2 = r4
            r5 = r17
            r6.L$3 = r5
            r6.label = r8
            java.lang.Object r2 = p000.AbstractC13263th0.m34711c0(r9, r2, r6)
            if (r2 != r7) goto L6c
            return r7
        L6c:
            r0 = r11
            r3 = r12
            r2 = r5
        L6f:
            com.unity3d.ads.core.domain.RecoverAdPlayer$Result r0 = r10.failed(r0, r3, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.cleanUpAndFail(com.unity3d.ads.core.data.model.AdObject, La2, com.unity3d.ads.adplayer.AdPlayer, com.unity3d.ads.adplayer.WebViewContainer, SG, java.lang.String, java.lang.String, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object destroy(AdPlayer adPlayer, WebViewContainer webViewContainer, InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        Ti2 ti2 = Ti2.f14964a;
        if (adPlayer != null) {
            Object destroy = adPlayer.destroy(interfaceC8489yF);
            if (destroy == EnumC1281TG.f14601a) {
                return destroy;
            }
        } else {
            if (webViewContainer == null) {
                AbstractC1676ZI.m8932k(interfaceC1218SG, null);
                return ti2;
            }
            Object destroy2 = webViewContainer.destroy(interfaceC8489yF);
            if (destroy2 == EnumC1281TG.f14601a) {
                return destroy2;
            }
        }
        return ti2;
    }

    private final RecoverAdPlayer.Result failed(AdObject adObject, InterfaceC9248La2 startTime, String reason, String reasonDebug) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double valueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime));
        GV0 gv0 = new GV0();
        gv0.put("reason", reason);
        if (reasonDebug != null) {
            gv0.put("reason_debug", reasonDebug);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_ad_player_recovery_failure_time", valueOf, gv0.m2639b(), (Map) null, adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 232, (Object) null);
        return new RecoverAdPlayer.Result.Failed(reason);
    }

    private final void restore(AdObject adObject, AdPlayer deadPlayer, InterfaceC1218SG deadScope) {
        adObject.setAdPlayer(deadPlayer);
        adObject.setAdScope(deadScope);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.unity3d.ads.core.domain.RecoverAdPlayer
    public java.lang.Object invoke(com.unity3d.ads.core.data.model.AdObject r33, p000.InterfaceC8489yF r34) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.invoke(com.unity3d.ads.core.data.model.AdObject, yF):java.lang.Object");
    }
}
