package com.unity3d.ads.core.domain.events;

import com.ironsource.C5216o9;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJD\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0086B¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/GetOperativeEventRequest;", "", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "generateByteStringId", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "campaignRepository", "<init>", "(Lcom/unity3d/ads/core/domain/GetByteStringId;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;)V", "Ltg1;", "operativeEventType", "Lus;", "loadTrackingToken", "opportunityId", "additionalEventData", "", "playerServerId", "Le5;", C5216o9.f36907f, "Lsg1;", "invoke", "(Ltg1;Lus;Lus;Lus;Ljava/lang/String;Le5;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GetOperativeEventRequest {
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetByteStringId generateByteStringId;
    private final SessionRepository sessionRepository;

    public GetOperativeEventRequest(GetByteStringId getByteStringId, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CampaignRepository campaignRepository) {
        AbstractC10379bz0.m10865q(getByteStringId, "generateByteStringId");
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(campaignRepository, "campaignRepository");
        this.generateByteStringId = getByteStringId;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(p000.EnumC13261tg1 r7, p000.AbstractC8264us r8, p000.AbstractC8264us r9, p000.AbstractC8264us r10, java.lang.String r11, p000.EnumC6473e5 r12, p000.InterfaceC8489yF r13) {
        /*
            r6 = this;
            boolean r0 = r13 instanceof com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke$1
            if (r0 == 0) goto L13
            r0 = r13
            com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke$1 r0 = (com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke$1 r0 = new com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke$1
            r0.<init>(r6, r13)
        L18:
            java.lang.Object r13 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            java.lang.String r4 = "value"
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r7 = r0.L$3
            lg1 r7 = (p000.C11954lg1) r7
            java.lang.Object r8 = r0.L$2
            lg1 r8 = (p000.C11954lg1) r8
            java.lang.Object r9 = r0.L$1
            lg1 r9 = (p000.C11954lg1) r9
            java.lang.Object r10 = r0.L$0
            r12 = r10
            e5 r12 = (p000.EnumC6473e5) r12
            p000.AbstractC13426uh0.m34954S(r13)
            goto L9e
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            p000.AbstractC13426uh0.m34954S(r13)
            rg1 r13 = p000.C13098sg1.m34324p()
            java.lang.String r2 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r13, r2)
            lg1 r2 = new lg1
            r2.<init>(r13)
            com.unity3d.ads.core.domain.GetByteStringId r5 = r6.generateByteStringId
            us r5 = r5.invoke()
            p000.AbstractC10379bz0.m10865q(r5, r4)
            r13.m33878f(r5)
            p000.AbstractC10379bz0.m10865q(r7, r4)
            r13.m33879g(r7)
            p000.AbstractC10379bz0.m10865q(r9, r4)
            r13.m33880h(r9)
            p000.AbstractC10379bz0.m10865q(r8, r4)
            r13.m33884l(r8)
            p000.AbstractC10379bz0.m10865q(r10, r4)
            r13.m33875c(r10)
            if (r11 == 0) goto L7c
            r13.m33882j(r11)
        L7c:
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r7 = r6.deviceInfoRepository
            BY r7 = r7.dynamicDeviceInfoWithAccelerometer()
            p000.AbstractC10379bz0.m10865q(r7, r4)
            r13.m33877e(r7)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r7 = r6.deviceInfoRepository
            r0.L$0 = r12
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r13 = r7.staticDeviceInfo(r0)
            if (r13 != r1) goto L9b
            return r1
        L9b:
            r7 = r2
            r8 = r7
            r9 = r8
        L9e:
            A02 r13 = (p000.A02) r13
            r7.getClass()
            p000.AbstractC10379bz0.m10865q(r13, r4)
            rg1 r7 = r7.f51724a
            r7.m33883k(r13)
            com.unity3d.ads.core.data.repository.SessionRepository r7 = r6.sessionRepository
            kR1 r7 = r7.getSessionCounters()
            r8.getClass()
            rg1 r8 = r8.f51724a
            p000.AbstractC10379bz0.m10865q(r7, r4)
            r8.m33881i(r7)
            com.unity3d.ads.core.data.repository.CampaignRepository r7 = r6.campaignRepository
            bu r7 = r7.getCampaignState()
            p000.AbstractC10379bz0.m10865q(r7, r4)
            r8.m33876d(r7)
            if (r12 == 0) goto Lcd
            r8.m33874b(r12)
        Lcd:
            rg1 r7 = r9.f51724a
            com.google.protobuf.e r7 = r7.build()
            java.lang.String r8 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r7, r8)
            sg1 r7 = (p000.C13098sg1) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.GetOperativeEventRequest.invoke(tg1, us, us, us, java.lang.String, e5, yF):java.lang.Object");
    }
}
