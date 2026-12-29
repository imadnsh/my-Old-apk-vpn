package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetLimitedSessionToken;", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "mediationRepository", "<init>", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;)V", "Lhj2;", "invoke", "(LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidGetLimitedSessionToken implements GetLimitedSessionToken {
    private final DeviceInfoRepository deviceInfoRepository;
    private final MediationRepository mediationRepository;
    private final SessionRepository sessionRepository;

    public AndroidGetLimitedSessionToken(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, MediationRepository mediationRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(mediationRepository, "mediationRepository");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.unity3d.ads.core.domain.GetLimitedSessionToken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1 r0 = (com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1 r0 = new com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            java.lang.String r4 = "value"
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.L$2
            lO0 r1 = (p000.C11911lO0) r1
            java.lang.Object r2 = r0.L$1
            lO0 r2 = (p000.C11911lO0) r2
            java.lang.Object r0 = r0.L$0
            lO0 r0 = (p000.C11911lO0) r0
            p000.AbstractC13426uh0.m34954S(r7)
            goto L91
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3d:
            p000.AbstractC13426uh0.m34954S(r7)
            gj2 r7 = p000.C11312hj2.m30114r()
            java.lang.String r2 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r7, r2)
            lO0 r2 = new lO0
            r2.<init>(r7)
            com.unity3d.ads.core.data.repository.SessionRepository r5 = r6.sessionRepository
            us r5 = r5.getSessionId()
            p000.AbstractC10379bz0.m10865q(r5, r4)
            r7.m29827n(r5)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r5 = r6.deviceInfoRepository
            java.lang.String r5 = r5.getManufacturer()
            p000.AbstractC10379bz0.m10865q(r5, r4)
            r7.m29817d(r5)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r5 = r6.deviceInfoRepository
            java.lang.String r5 = r5.getModel()
            p000.AbstractC10379bz0.m10865q(r5, r4)
            r7.m29818e(r5)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r5 = r6.deviceInfoRepository
            java.lang.String r5 = r5.getOsVersion()
            p000.AbstractC10379bz0.m10865q(r5, r4)
            r7.m29823j(r5)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r7 = r6.deviceInfoRepository
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r7 = r7.getIdfi(r0)
            if (r7 != r1) goto L8f
            return r1
        L8f:
            r0 = r2
            r1 = r0
        L91:
            java.lang.String r7 = (java.lang.String) r7
            r1.getClass()
            p000.AbstractC10379bz0.m10865q(r7, r4)
            gj2 r1 = r1.f51536a
            r1.m29820g(r7)
            gj2 r7 = r2.f51536a
            r7.m29825l()
            r7.m29826m()
            com.unity3d.ads.core.data.repository.SessionRepository r1 = r6.sessionRepository
            java.lang.String r1 = r1.getGameId()
            if (r1 == 0) goto Lb1
            r7.m29819f(r1)
        Lb1:
            r7.m29824k()
            com.unity3d.ads.core.data.repository.MediationRepository r1 = r6.mediationRepository
            te0 r1 = r1.getMediationProvider()
            java.lang.Object r1 = r1.invoke()
            Ux r1 = (p000.EnumC1388Ux) r1
            p000.AbstractC10379bz0.m10865q(r1, r4)
            r7.m29821h(r1)
            com.unity3d.ads.core.data.repository.MediationRepository r1 = r6.mediationRepository
            java.lang.String r1 = r1.getName()
            if (r1 == 0) goto Ld9
            Ux r2 = r7.m29815b()
            Ux r3 = p000.EnumC1388Ux.MEDIATION_PROVIDER_CUSTOM
            if (r2 != r3) goto Ld9
            r7.m29816c(r1)
        Ld9:
            com.unity3d.ads.core.data.repository.MediationRepository r1 = r6.mediationRepository
            java.lang.String r1 = r1.getVersion()
            if (r1 == 0) goto Le4
            r7.m29822i(r1)
        Le4:
            gj2 r7 = r0.f51536a
            com.google.protobuf.e r7 = r7.build()
            java.lang.String r0 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r7, r0)
            hj2 r7 = (p000.C11312hj2) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken.invoke(yF):java.lang.Object");
    }
}
