package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C1261Sx;
import p000.C1325Tx;
import p000.C1399V7;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetClientInfo;", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "mediationRepository", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "omidManager", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "offerwallManager", "Lcom/unity3d/ads/core/data/datasource/FIdExistenceDataSource;", "fIdExistenceDataSource", "Lcom/unity3d/ads/core/data/datasource/AdQualityVersionDataSource;", "adQualityVersionDataSource", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;Lcom/unity3d/ads/core/data/manager/OmidManager;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/data/datasource/FIdExistenceDataSource;Lcom/unity3d/ads/core/data/datasource/AdQualityVersionDataSource;)V", "LTx;", "invoke", "(LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "Lcom/unity3d/ads/core/data/datasource/FIdExistenceDataSource;", "Lcom/unity3d/ads/core/data/datasource/AdQualityVersionDataSource;", "baseClientInfo$delegate", "Lkotlin/Lazy;", "getBaseClientInfo", "()LTx;", "baseClientInfo", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidGetClientInfo implements GetClientInfo {
    private final AdQualityVersionDataSource adQualityVersionDataSource;

    /* renamed from: baseClientInfo$delegate, reason: from kotlin metadata */
    private final Lazy baseClientInfo;
    private final FIdExistenceDataSource fIdExistenceDataSource;
    private final MediationRepository mediationRepository;
    private final OfferwallManager offerwallManager;
    private final OmidManager omidManager;
    private final SessionRepository sessionRepository;

    public AndroidGetClientInfo(SessionRepository sessionRepository, MediationRepository mediationRepository, OmidManager omidManager, OfferwallManager offerwallManager, FIdExistenceDataSource fIdExistenceDataSource, AdQualityVersionDataSource adQualityVersionDataSource) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(mediationRepository, "mediationRepository");
        AbstractC10379bz0.m10865q(omidManager, "omidManager");
        AbstractC10379bz0.m10865q(offerwallManager, "offerwallManager");
        AbstractC10379bz0.m10865q(fIdExistenceDataSource, "fIdExistenceDataSource");
        AbstractC10379bz0.m10865q(adQualityVersionDataSource, "adQualityVersionDataSource");
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
        this.omidManager = omidManager;
        this.offerwallManager = offerwallManager;
        this.fIdExistenceDataSource = fIdExistenceDataSource;
        this.adQualityVersionDataSource = adQualityVersionDataSource;
        this.baseClientInfo = AbstractC13019s81.m34078U(new C1399V7(this, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1325Tx baseClientInfo_delegate$lambda$2(AndroidGetClientInfo androidGetClientInfo) {
        C1261Sx m7180u = C1325Tx.m7180u();
        AbstractC10379bz0.m10864p(m7180u, "newBuilder(...)");
        m7180u.m6875o();
        m7180u.m6876p();
        m7180u.m6873m();
        String version = androidGetClientInfo.omidManager.getVersion();
        AbstractC10379bz0.m10865q(version, "value");
        m7180u.m6872l(version);
        m7180u.m6871k();
        m7180u.m6874n(MadeWithUnityDetector.isMadeWithUnity() ? "Unity" : "");
        m7180u.m6866f(androidGetClientInfo.fIdExistenceDataSource.invoke());
        String invoke = androidGetClientInfo.adQualityVersionDataSource.invoke();
        if (invoke != null) {
            m7180u.m6863c(invoke);
        }
        AbstractC3086e build = m7180u.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C1325Tx) build;
    }

    private final C1325Tx getBaseClientInfo() {
        return (C1325Tx) this.baseClientInfo.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.domain.GetClientInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1 r0 = (com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1 r0 = new com.unity3d.ads.core.domain.AndroidGetClientInfo$invoke$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r1 = r0.L$1
            Rx r1 = (p000.C1198Rx) r1
            java.lang.Object r0 = r0.L$0
            Rx r0 = (p000.C1198Rx) r0
            p000.AbstractC13426uh0.m34954S(r8)
            goto Lb7
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            p000.AbstractC13426uh0.m34954S(r8)
            Tx r8 = r7.getBaseClientInfo()
            Hf0 r8 = r8.m36801toBuilder()
            java.lang.String r2 = "toBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r8, r2)
            Sx r8 = (p000.C1261Sx) r8
            Rx r2 = new Rx
            r2.<init>(r8)
            com.unity3d.ads.core.data.repository.SessionRepository r4 = r7.sessionRepository
            java.lang.String r4 = r4.getGameId()
            if (r4 == 0) goto L5a
            r8.m6865e(r4)
        L5a:
            com.unity3d.ads.core.data.repository.SessionRepository r4 = r7.sessionRepository
            boolean r4 = r4.isTestModeEnabled()
            r8.m6877q(r4)
            com.unity3d.ads.core.data.repository.MediationRepository r4 = r7.mediationRepository
            te0 r4 = r4.getMediationProvider()
            java.lang.Object r4 = r4.invoke()
            Ux r4 = (p000.EnumC1388Ux) r4
            java.lang.String r5 = "value"
            p000.AbstractC10379bz0.m10865q(r4, r5)
            r8.m6868h(r4)
            com.unity3d.ads.core.data.repository.MediationRepository r4 = r7.mediationRepository
            java.lang.String r4 = r4.getName()
            if (r4 == 0) goto L90
            Ux r5 = r8.m6862b()
            Ux r6 = p000.EnumC1388Ux.MEDIATION_PROVIDER_CUSTOM
            if (r5 != r6) goto L90
            boolean r5 = p000.AbstractC13814x12.m35599K0(r4)
            if (r5 != 0) goto L90
            r8.m6864d(r4)
        L90:
            com.unity3d.ads.core.data.repository.MediationRepository r4 = r7.mediationRepository
            java.lang.String r4 = r4.getVersion()
            if (r4 == 0) goto L9b
            r8.m6869i(r4)
        L9b:
            com.unity3d.ads.core.data.repository.MediationRepository r4 = r7.mediationRepository
            java.lang.String r4 = r4.getAdapterVersion()
            if (r4 == 0) goto La6
            r8.m6867g(r4)
        La6:
            com.unity3d.ads.core.data.manager.OfferwallManager r8 = r7.offerwallManager
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r8.getVersion(r0)
            if (r8 != r1) goto Lb5
            return r1
        Lb5:
            r0 = r2
            r1 = r0
        Lb7:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto Lc3
            r1.getClass()
            Sx r1 = r1.f13540a
            r1.m6870j(r8)
        Lc3:
            Sx r8 = r0.f13540a
            com.google.protobuf.e r8 = r8.build()
            java.lang.String r0 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r8, r0)
            Tx r8 = (p000.C1325Tx) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidGetClientInfo.invoke(yF):java.lang.Object");
    }
}
