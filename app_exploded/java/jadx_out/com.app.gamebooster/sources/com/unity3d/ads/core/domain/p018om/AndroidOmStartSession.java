package com.unity3d.ads.core.domain.p018om;

import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/om/AndroidOmStartSession;", "Lcom/unity3d/ads/core/domain/om/AndroidOmInteraction;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "openMeasurementRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lorg/json/JSONObject;", "options", "LTi2;", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;Lorg/json/JSONObject;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidOmStartSession extends AndroidOmInteraction {
    private final OpenMeasurementRepository openMeasurementRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidOmStartSession(OpenMeasurementRepository openMeasurementRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        AbstractC10379bz0.m10865q(openMeasurementRepository, "openMeasurementRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.openMeasurementRepository = openMeasurementRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.unity3d.ads.core.domain.p018om.OmInteraction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(com.unity3d.ads.core.data.model.AdObject r15, org.json.JSONObject r16, p000.InterfaceC8489yF r17) {
        /*
            r14 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.unity3d.ads.core.domain.p018om.AndroidOmStartSession$invoke$1
            if (r1 == 0) goto L15
            r1 = r0
            com.unity3d.ads.core.domain.om.AndroidOmStartSession$invoke$1 r1 = (com.unity3d.ads.core.domain.p018om.AndroidOmStartSession$invoke$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.unity3d.ads.core.domain.om.AndroidOmStartSession$invoke$1 r1 = new com.unity3d.ads.core.domain.om.AndroidOmStartSession$invoke$1
            r1.<init>(r14, r0)
        L1a:
            java.lang.Object r0 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L36
            if (r3 != r4) goto L2e
            java.lang.Object r15 = r1.L$0
            com.unity3d.ads.core.data.model.AdObject r15 = (com.unity3d.ads.core.data.model.AdObject) r15
            p000.AbstractC13426uh0.m34954S(r0)
        L2c:
            r8 = r15
            goto L54
        L2e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L36:
            p000.AbstractC13426uh0.m34954S(r0)
            com.unity3d.ads.core.data.repository.OpenMeasurementRepository r0 = r14.openMeasurementRepository
            us r3 = r15.getOpportunityId()
            android.webkit.WebView r5 = r14.getWebview(r15)
            r6 = r16
            com.unity3d.ads.core.data.model.OmidOptions r6 = r14.getOMidOptions(r6)
            r1.L$0 = r15
            r1.label = r4
            java.lang.Object r0 = r0.startSession(r3, r5, r6, r1)
            if (r0 != r2) goto L2c
            return r2
        L54:
            com.unity3d.ads.core.data.model.OMResult r0 = (com.unity3d.ads.core.data.model.OMResult) r0
            boolean r15 = r0 instanceof com.unity3d.ads.core.data.model.OMResult.Success
            if (r15 == 0) goto L6b
            com.unity3d.ads.core.domain.SendDiagnosticEvent r3 = r14.sendDiagnosticEvent
            r12 = 238(0xee, float:3.34E-43)
            r13 = 0
            java.lang.String r4 = "om_session_start_success"
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto La1
        L6b:
            boolean r15 = r0 instanceof com.unity3d.ads.core.data.model.OMResult.Failure
            if (r15 == 0) goto La4
            com.unity3d.ads.core.domain.SendDiagnosticEvent r3 = r14.sendDiagnosticEvent
            GV0 r15 = new GV0
            r15.<init>()
            com.unity3d.ads.core.data.model.OMResult$Failure r0 = (com.unity3d.ads.core.data.model.OMResult.Failure) r0
            java.lang.String r1 = r0.getReason()
            java.lang.String r2 = "reason"
            r15.put(r2, r1)
            java.lang.String r1 = r0.getReasonDebug()
            if (r1 == 0) goto L90
            java.lang.String r1 = "reason_debug"
            java.lang.String r0 = r0.getReasonDebug()
            r15.put(r1, r0)
        L90:
            GV0 r6 = r15.m2639b()
            r12 = 234(0xea, float:3.28E-43)
            r13 = 0
            java.lang.String r4 = "om_session_start_failure"
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        La1:
            Ti2 r15 = p000.Ti2.f14964a
            return r15
        La4:
            kotlin.NoWhenBranchMatchedException r15 = new kotlin.NoWhenBranchMatchedException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.p018om.AndroidOmStartSession.invoke(com.unity3d.ads.core.data.model.AdObject, org.json.JSONObject, yF):java.lang.Object");
    }
}
