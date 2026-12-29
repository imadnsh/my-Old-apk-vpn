package com.unity3d.ads.core.domain.events;

import com.ironsource.C5216o9;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.EnumC1281TG;
import p000.EnumC13261tg1;
import p000.EnumC6473e5;
import p000.EnumC7472jT;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086B¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "", "Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;", "operativeEventRepository", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventRequest;", "operativeEventRequest", "<init>", "(Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;Lcom/unity3d/ads/core/domain/events/GetOperativeEventRequest;)V", "Ltg1;", "operativeEventType", "Lus;", "opportunityId", HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, "additionalEventData", "", "playerServerId", "Le5;", C5216o9.f36907f, "LTi2;", "invoke", "(Ltg1;Lus;Lus;Lus;Ljava/lang/String;Le5;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "(Ltg1;Lcom/unity3d/ads/core/data/model/AdObject;Lus;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventRequest;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class GetOperativeEventApi {
    private final OperativeEventRepository operativeEventRepository;
    private final GetOperativeEventRequest operativeEventRequest;

    public GetOperativeEventApi(OperativeEventRepository operativeEventRepository, GetOperativeEventRequest getOperativeEventRequest) {
        AbstractC10379bz0.m10865q(operativeEventRepository, "operativeEventRepository");
        AbstractC10379bz0.m10865q(getOperativeEventRequest, "operativeEventRequest");
        this.operativeEventRepository = operativeEventRepository;
        this.operativeEventRequest = getOperativeEventRequest;
    }

    public static /* synthetic */ Object invoke$default(GetOperativeEventApi getOperativeEventApi, EnumC13261tg1 enumC13261tg1, AbstractC8264us abstractC8264us, AbstractC8264us abstractC8264us2, AbstractC8264us abstractC8264us3, String str, EnumC6473e5 enumC6473e5, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            enumC6473e5 = null;
        }
        return getOperativeEventApi.invoke(enumC13261tg1, abstractC8264us, abstractC8264us2, abstractC8264us3, str, enumC6473e5, interfaceC8489yF);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(p000.EnumC13261tg1 r11, p000.AbstractC8264us r12, p000.AbstractC8264us r13, p000.AbstractC8264us r14, java.lang.String r15, p000.EnumC6473e5 r16, p000.InterfaceC8489yF r17) {
        /*
            r10 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.unity3d.ads.core.domain.events.GetOperativeEventApi$invoke$1
            if (r1 == 0) goto L16
            r1 = r0
            com.unity3d.ads.core.domain.events.GetOperativeEventApi$invoke$1 r1 = (com.unity3d.ads.core.domain.events.GetOperativeEventApi$invoke$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            com.unity3d.ads.core.domain.events.GetOperativeEventApi$invoke$1 r1 = new com.unity3d.ads.core.domain.events.GetOperativeEventApi$invoke$1
            r1.<init>(r10, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r9.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            p000.AbstractC13426uh0.m34954S(r0)
            goto L48
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            p000.AbstractC13426uh0.m34954S(r0)
            com.unity3d.ads.core.domain.events.GetOperativeEventRequest r2 = r10.operativeEventRequest
            r9.label = r3
            r3 = r11
            r5 = r12
            r4 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            java.lang.Object r0 = r2.invoke(r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r1) goto L48
            return r1
        L48:
            sg1 r0 = (p000.C13098sg1) r0
            com.unity3d.ads.core.data.repository.OperativeEventRepository r11 = r10.operativeEventRepository
            r11.addOperativeEvent(r0)
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.GetOperativeEventApi.invoke(tg1, us, us, us, java.lang.String, e5, yF):java.lang.Object");
    }

    public final Object invoke(EnumC13261tg1 enumC13261tg1, AdObject adObject, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        Object invoke = invoke(enumC13261tg1, adObject.getOpportunityId(), adObject.getTrackingToken(), abstractC8264us, adObject.getPlayerServerId(), (adObject.getAdType() == EnumC7472jT.DIAGNOSTIC_AD_TYPE_BANNER ? this : null) != null ? EnumC6473e5.AD_FORMAT_BANNER : null, interfaceC8489yF);
        return invoke == EnumC1281TG.f14601a ? invoke : Ti2.f14964a;
    }
}
