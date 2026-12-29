package com.unity3d.ads.core.domain;

import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.HeaderBiddingTokenType;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.C9050Hj0;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J,\u0010/\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b/\u00100J\u0013\u00103\u001a\u000202*\u000201H\u0002¢\u0006\u0004\b3\u00104J\"\u00109\u001a\u0002082\u0006\u00105\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u000106H\u0096B¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010AR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010HR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010JR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010KR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010L¨\u0006M"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/BuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "generateId", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getTimestamps", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "getLimitedSessionToken", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "getInitializationData", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "awaitInitialization", "Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "getTokenTimeout", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "tcfRepository", "Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "testDataInfo", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "offerwallManager", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "mediationInfoConverter", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "warmNonInitSignals", "LSG;", "deviceInfoScope", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "coherenceLibraryManager", "<init>", "(Lcom/unity3d/ads/core/domain/GetByteStringId;Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;Lcom/unity3d/ads/core/domain/GetInitializationData;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/domain/AwaitInitialization;Lcom/unity3d/ads/core/domain/GetTokenTimeout;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/repository/TcfRepository;Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/domain/MediationInfoConverter;Lcom/unity3d/ads/core/domain/WarmNonInitSignals;LSG;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;)V", "LLa2;", "startTime", "", "tokenTimeoutMs", "Lkotlin/Pair;", "Lus;", "Lcom/unity3d/ads/core/data/model/SessionTokenWait;", "awaitSessionToken", "(LLa2;ILyF;)Ljava/lang/Object;", "LHj0;", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "tokenType", "(LHj0;)Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "tokenNumber", "Lcom/unity3d/ads/TokenConfiguration;", "tokenConfiguration", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;", "invoke", "(ILcom/unity3d/ads/TokenConfiguration;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "LSG;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {
    private final AwaitInitialization awaitInitialization;
    private final CampaignRepository campaignRepository;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final DeviceInfoRepository deviceInfoRepository;
    private final InterfaceC1218SG deviceInfoScope;
    private final GetByteStringId generateId;
    private final GetClientInfo getClientInfo;
    private final GetInitializationData getInitializationData;
    private final GetInitializationState getInitializationState;
    private final GetLimitedSessionToken getLimitedSessionToken;
    private final GetSharedDataTimestamps getTimestamps;
    private final GetTokenTimeout getTokenTimeout;
    private final MediationInfoConverter mediationInfoConverter;
    private final OfferwallManager offerwallManager;
    private final SessionRepository sessionRepository;
    private final TcfRepository tcfRepository;
    private final AndroidTestDataInfo testDataInfo;
    private final WarmNonInitSignals warmNonInitSignals;

    public AndroidBuildHeaderBiddingToken(GetByteStringId getByteStringId, GetClientInfo getClientInfo, GetSharedDataTimestamps getSharedDataTimestamps, GetLimitedSessionToken getLimitedSessionToken, GetInitializationData getInitializationData, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, GetTokenTimeout getTokenTimeout, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CampaignRepository campaignRepository, TcfRepository tcfRepository, AndroidTestDataInfo androidTestDataInfo, OfferwallManager offerwallManager, MediationInfoConverter mediationInfoConverter, WarmNonInitSignals warmNonInitSignals, InterfaceC1218SG interfaceC1218SG, CoherenceLibraryManager coherenceLibraryManager) {
        AbstractC10379bz0.m10865q(getByteStringId, "generateId");
        AbstractC10379bz0.m10865q(getClientInfo, "getClientInfo");
        AbstractC10379bz0.m10865q(getSharedDataTimestamps, "getTimestamps");
        AbstractC10379bz0.m10865q(getLimitedSessionToken, "getLimitedSessionToken");
        AbstractC10379bz0.m10865q(getInitializationData, "getInitializationData");
        AbstractC10379bz0.m10865q(getInitializationState, "getInitializationState");
        AbstractC10379bz0.m10865q(awaitInitialization, "awaitInitialization");
        AbstractC10379bz0.m10865q(getTokenTimeout, "getTokenTimeout");
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(campaignRepository, "campaignRepository");
        AbstractC10379bz0.m10865q(tcfRepository, "tcfRepository");
        AbstractC10379bz0.m10865q(androidTestDataInfo, "testDataInfo");
        AbstractC10379bz0.m10865q(offerwallManager, "offerwallManager");
        AbstractC10379bz0.m10865q(mediationInfoConverter, "mediationInfoConverter");
        AbstractC10379bz0.m10865q(warmNonInitSignals, "warmNonInitSignals");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "deviceInfoScope");
        AbstractC10379bz0.m10865q(coherenceLibraryManager, "coherenceLibraryManager");
        this.generateId = getByteStringId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getSharedDataTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.getTokenTimeout = getTokenTimeout;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
        this.testDataInfo = androidTestDataInfo;
        this.offerwallManager = offerwallManager;
        this.mediationInfoConverter = mediationInfoConverter;
        this.warmNonInitSignals = warmNonInitSignals;
        this.deviceInfoScope = interfaceC1218SG;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitSessionToken(p000.InterfaceC9248La2 r8, int r9, p000.InterfaceC8489yF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$awaitSessionToken$1
            if (r0 == 0) goto L13
            r0 = r10
            com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$awaitSessionToken$1 r0 = (com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$awaitSessionToken$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$awaitSessionToken$1 r0 = new com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$awaitSessionToken$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r10)
            goto L76
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            p000.AbstractC13426uh0.m34954S(r10)
            com.unity3d.ads.core.data.repository.SessionRepository r10 = r7.sessionRepository
            us r10 = r10.getSessionToken()
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L46
            com.unity3d.ads.core.data.model.SessionTokenWait r8 = com.unity3d.ads.core.data.model.SessionTokenWait.STORED
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r10, r8)
            return r9
        L46:
            com.unity3d.ads.core.data.model.InitializationState r2 = com.unity3d.ads.core.data.model.InitializationState.NOT_INITIALIZED
            com.unity3d.ads.core.data.model.InitializationState r4 = com.unity3d.ads.core.data.model.InitializationState.INITIALIZING
            com.unity3d.ads.core.data.model.InitializationState[] r2 = new com.unity3d.ads.core.data.model.InitializationState[]{r2, r4}
            com.unity3d.ads.core.domain.GetInitializationState r4 = r7.getInitializationState
            r5 = 0
            r6 = 0
            com.unity3d.ads.core.data.model.InitializationState r4 = com.unity3d.ads.core.domain.GetInitializationState.DefaultImpls.invoke$default(r4, r5, r3, r6)
            boolean r2 = p000.AbstractC7626li.m32285d0(r2, r4)
            if (r2 != 0) goto L64
            com.unity3d.ads.core.data.model.SessionTokenWait r8 = com.unity3d.ads.core.data.model.SessionTokenWait.INIT_FINISHED
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r10, r8)
            return r9
        L64:
            com.unity3d.ads.core.domain.AwaitInitialization r10 = r7.awaitInitialization
            double r4 = (double) r9
            double r8 = com.unity3d.ads.core.extensions.TimeExtensionsKt.elapsedMillis(r8)
            double r4 = r4 - r8
            long r8 = (long) r4
            r0.label = r3
            java.lang.Object r10 = r10.invoke(r8, r0)
            if (r10 != r1) goto L76
            return r1
        L76:
            com.unity3d.ads.core.data.model.InitializationState r10 = (com.unity3d.ads.core.data.model.InitializationState) r10
            com.unity3d.ads.core.data.repository.SessionRepository r8 = r7.sessionRepository
            us r8 = r8.getSessionToken()
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L87
            com.unity3d.ads.core.data.model.SessionTokenWait r9 = com.unity3d.ads.core.data.model.SessionTokenWait.ARRIVED
            goto L8e
        L87:
            if (r10 == 0) goto L8c
            com.unity3d.ads.core.data.model.SessionTokenWait r9 = com.unity3d.ads.core.data.model.SessionTokenWait.INIT_FINISHED
            goto L8e
        L8c:
            com.unity3d.ads.core.data.model.SessionTokenWait r9 = com.unity3d.ads.core.data.model.SessionTokenWait.DEADLINE
        L8e:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken.awaitSessionToken(La2, int, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeaderBiddingTokenType tokenType(C9050Hj0 c9050Hj0) {
        return c9050Hj0.m3304E() ? HeaderBiddingTokenType.INIT : c9050Hj0.m3305F() ? HeaderBiddingTokenType.LIMITED : HeaderBiddingTokenType.FULL;
    }

    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    public Object invoke(int i, TokenConfiguration tokenConfiguration, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC1676ZI.m8934m(new AndroidBuildHeaderBiddingToken$invoke$2(this, tokenConfiguration, i, null), interfaceC8489yF);
    }
}
