package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.ironsource.C5115lf;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adquality.InitializeAdQuality;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.domain.events.MaxAdRevenueObserver;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13814x12;
import p000.AbstractC9042Hf0;
import p000.C10888f51;
import p000.C11051g51;
import p000.C11512iw0;
import p000.C11703k51;
import p000.C12945rj2;
import p000.InterfaceC11844ky0;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;
import p000.L10;
import p000.M10;
import p000.Ti2;
import p000.Z41;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0096B¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*¨\u00061"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;", "Lcom/unity3d/ads/core/data/manager/TransactionEventManager;", "transactionEventManager", "Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;", "adRevenueObserver", "Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;", "maxAdRevenueObserver", "Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;", "lifecycleEventObserver", "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;", "triggerInitializationCompletedRequest", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "LSG;", "sdkScope", "Lcom/unity3d/ads/core/domain/HandleDebugSettings;", "handleDebugSettings", "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;", "getSafeguardedInitializationPolicy", "Lg51;", "defaultNativeConfiguration", "Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;", "initializeAdQuality", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "deliverModuleConfigs", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "coherenceLibraryManager", "coherenceScope", "<init>", "(Lcom/unity3d/ads/core/data/manager/TransactionEventManager;Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;Lcom/unity3d/ads/core/data/repository/SessionRepository;LSG;Lcom/unity3d/ads/core/domain/HandleDebugSettings;Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;Lg51;Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;LSG;)V", "Lrj2;", C5115lf.f35640n, "LTi2;", "invoke", "(Lrj2;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/manager/TransactionEventManager;", "Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;", "Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;", "Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;", "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "LSG;", "Lcom/unity3d/ads/core/domain/HandleDebugSettings;", "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;", "Lg51;", "Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidHandleGatewayInitializationResponse implements HandleGatewayInitializationResponse {
    private final AdRevenueObserver adRevenueObserver;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final InterfaceC1218SG coherenceScope;
    private final C11051g51 defaultNativeConfiguration;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy;
    private final HandleDebugSettings handleDebugSettings;
    private final InitializeAdQuality initializeAdQuality;
    private final LifecycleEventObserver lifecycleEventObserver;
    private final MaxAdRevenueObserver maxAdRevenueObserver;
    private final InterfaceC1218SG sdkScope;
    private final SessionRepository sessionRepository;
    private final TransactionEventManager transactionEventManager;
    private final TriggerInitializationCompletedRequest triggerInitializationCompletedRequest;

    public AndroidHandleGatewayInitializationResponse(TransactionEventManager transactionEventManager, AdRevenueObserver adRevenueObserver, MaxAdRevenueObserver maxAdRevenueObserver, LifecycleEventObserver lifecycleEventObserver, TriggerInitializationCompletedRequest triggerInitializationCompletedRequest, SessionRepository sessionRepository, InterfaceC1218SG interfaceC1218SG, HandleDebugSettings handleDebugSettings, GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy, C11051g51 c11051g51, InitializeAdQuality initializeAdQuality, DeliverModuleConfigs deliverModuleConfigs, CoherenceLibraryManager coherenceLibraryManager, InterfaceC1218SG interfaceC1218SG2) {
        AbstractC10379bz0.m10865q(transactionEventManager, "transactionEventManager");
        AbstractC10379bz0.m10865q(adRevenueObserver, "adRevenueObserver");
        AbstractC10379bz0.m10865q(maxAdRevenueObserver, "maxAdRevenueObserver");
        AbstractC10379bz0.m10865q(lifecycleEventObserver, "lifecycleEventObserver");
        AbstractC10379bz0.m10865q(triggerInitializationCompletedRequest, "triggerInitializationCompletedRequest");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "sdkScope");
        AbstractC10379bz0.m10865q(handleDebugSettings, "handleDebugSettings");
        AbstractC10379bz0.m10865q(getSafeguardedInitializationPolicy, "getSafeguardedInitializationPolicy");
        AbstractC10379bz0.m10865q(c11051g51, "defaultNativeConfiguration");
        AbstractC10379bz0.m10865q(initializeAdQuality, "initializeAdQuality");
        AbstractC10379bz0.m10865q(deliverModuleConfigs, "deliverModuleConfigs");
        AbstractC10379bz0.m10865q(coherenceLibraryManager, "coherenceLibraryManager");
        AbstractC10379bz0.m10865q(interfaceC1218SG2, "coherenceScope");
        this.transactionEventManager = transactionEventManager;
        this.adRevenueObserver = adRevenueObserver;
        this.maxAdRevenueObserver = maxAdRevenueObserver;
        this.lifecycleEventObserver = lifecycleEventObserver;
        this.triggerInitializationCompletedRequest = triggerInitializationCompletedRequest;
        this.sessionRepository = sessionRepository;
        this.sdkScope = interfaceC1218SG;
        this.handleDebugSettings = handleDebugSettings;
        this.getSafeguardedInitializationPolicy = getSafeguardedInitializationPolicy;
        this.defaultNativeConfiguration = c11051g51;
        this.initializeAdQuality = initializeAdQuality;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.coherenceLibraryManager = coherenceLibraryManager;
        this.coherenceScope = interfaceC1218SG2;
    }

    @Override // com.unity3d.ads.core.domain.HandleGatewayInitializationResponse
    public Object invoke(C12945rj2 c12945rj2, InterfaceC8489yF interfaceC8489yF) {
        String m31353k;
        if (c12945rj2.m33951k() && c12945rj2.m33948h().m33679l() && c12945rj2.m33948h().m33677j().m31354l()) {
            String initErrorMsg = UnityAdsErrorKt.getInitErrorMsg(c12945rj2.m33948h().m33677j().m31348f().m4234g(), this.sessionRepository.getGameId());
            if (initErrorMsg == null) {
                initErrorMsg = c12945rj2.m33948h().m33677j().m31348f().m4235h();
            }
            String str = initErrorMsg;
            AbstractC10379bz0.m10862n(str);
            IllegalStateException illegalStateException = new IllegalStateException(c12945rj2.m33948h().m33677j().m31348f().m4235h());
            String m4235h = c12945rj2.m33948h().m33677j().m31348f().m4235h();
            M10 m4234g = c12945rj2.m33948h().m33677j().m31348f().m4234g();
            L10 m31348f = c12945rj2.m33948h().m33677j().m31348f();
            AbstractC10379bz0.m10864p(m31348f, "getError(...)");
            throw new GatewayException(str, illegalStateException, "gateway_initialization", m4235h, m4234g, ErrorExtensionsKt.getErrorTokenOrNull(m31348f));
        }
        if (c12945rj2.m33949i()) {
            String initErrorMsg2 = UnityAdsErrorKt.getInitErrorMsg(c12945rj2.m33946f().m4234g(), this.sessionRepository.getGameId());
            if (initErrorMsg2 == null) {
                initErrorMsg2 = c12945rj2.m33946f().m4235h();
            }
            String str2 = initErrorMsg2;
            AbstractC10379bz0.m10862n(str2);
            IllegalStateException illegalStateException2 = new IllegalStateException(c12945rj2.m33946f().m4235h());
            String m4235h2 = c12945rj2.m33946f().m4235h();
            M10 m4234g2 = c12945rj2.m33946f().m4234g();
            L10 m33946f = c12945rj2.m33946f();
            AbstractC10379bz0.m10864p(m33946f, "getError(...)");
            throw new InitializationException(str2, illegalStateException2, "gateway_initialization", m4235h2, m4234g2, ErrorExtensionsKt.getErrorTokenOrNull(m33946f));
        }
        if (!c12945rj2.m33951k() || !c12945rj2.m33948h().m33679l()) {
            throw new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_PARSING_ERROR, null, "gateway", "No payload", M10.PUBLIC_ERROR_CODE_INIT_PROTO, null, 34, null);
        }
        C11512iw0 m33677j = c12945rj2.m33948h().m33677j();
        SessionRepository sessionRepository = this.sessionRepository;
        C11051g51 m31350h = m33677j.m31350h();
        AbstractC10379bz0.m10864p(m31350h, "getNativeConfiguration(...)");
        AbstractC9042Hf0 m36801toBuilder = m31350h.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
        C10888f51 c10888f51 = (C10888f51) m36801toBuilder;
        GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy = this.getSafeguardedInitializationPolicy;
        C11703k51 m29294b = c10888f51.m29294b();
        AbstractC10379bz0.m10864p(m29294b, "getInitPolicy(...)");
        C11703k51 invoke = getSafeguardedInitializationPolicy.invoke(m29294b);
        AbstractC10379bz0.m10865q(invoke, "value");
        c10888f51.m29300h(invoke);
        c10888f51.m29301i(c10888f51.m29295c() == 0 ? this.defaultNativeConfiguration.m29709C() : c10888f51.m29295c());
        AbstractC3086e build = c10888f51.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        sessionRepository.setNativeConfiguration((C11051g51) build);
        if (m33677j.m31355m() && (m31353k = m33677j.m31353k()) != null && m31353k.length() != 0) {
            SessionRepository sessionRepository2 = this.sessionRepository;
            String m31353k2 = m33677j.m31353k();
            AbstractC10379bz0.m10864p(m31353k2, "getUniversalRequestUrl(...)");
            sessionRepository2.setGatewayUrl(m31353k2);
        }
        InterfaceC11844ky0 m31351i = m33677j.m31351i();
        if (m31351i != null) {
            this.sessionRepository.setRequestUrlOverrides(m31351i);
        }
        if (m33677j.m31352j()) {
            AbstractC13263th0.m34687G(this.sdkScope, null, null, new AndroidHandleGatewayInitializationResponse$invoke$4(this, null), 3);
        }
        if (m33677j.m31350h().m29730x()) {
            this.transactionEventManager.invoke();
        }
        if (m33677j.m31350h().m29732z().m28705h()) {
            this.adRevenueObserver.invoke();
        }
        this.maxAdRevenueObserver.invoke();
        if (m33677j.m31350h().m29732z().m28706i()) {
            this.lifecycleEventObserver.invoke();
        }
        if (m33677j.m31350h().m29732z().m28708l()) {
            AbstractC13263th0.m34687G(this.coherenceScope, null, null, new AndroidHandleGatewayInitializationResponse$invoke$5(this, m33677j, null), 3);
        }
        if (m33677j.m31350h().m29718L()) {
            HandleDebugSettings handleDebugSettings = this.handleDebugSettings;
            Z41 m29727t = m33677j.m31350h().m29727t();
            AbstractC10379bz0.m10864p(m29727t, "getDebugSettings(...)");
            handleDebugSettings.invoke(m29727t);
        }
        String m29708B = m33677j.m31350h().m29708B();
        if (m33677j.m31350h().m29719M()) {
            AbstractC10379bz0.m10862n(m29708B);
            if (!AbstractC13814x12.m35599K0(m29708B)) {
                this.initializeAdQuality.invoke(m29708B, this.sessionRepository.getSessionToken());
                this.deliverModuleConfigs.invoke(m33677j);
                return Ti2.f14964a;
            }
        }
        if (m33677j.m31350h().m29732z().m28697B()) {
            this.initializeAdQuality.invokeWithGameId(this.sessionRepository.getSessionToken());
        }
        this.deliverModuleConfigs.invoke(m33677j);
        return Ti2.f14964a;
    }
}
