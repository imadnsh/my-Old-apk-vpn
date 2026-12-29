package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13814x12;
import p000.AbstractC8264us;
import p000.EnumC7472jT;
import p000.EnumC7960qT;

@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0083\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!Jv\u0010\"\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\"\u0010#Jv\u0010\"\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\"\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006*"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidSendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "getDiagnosticEventRequest", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "mediationRepository", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "mediationProviderParser", "<init>", "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;Lcom/unity3d/ads/core/data/repository/MediationRepository;Lcom/unity3d/ads/core/domain/MediationProviderParser;)V", "LqT;", "event", "", "customEventName", "", "value", "", "tags", "", "intTags", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "tokenNumber", "Lus;", "errorToken", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "LTi2;", "sendEvent", "(LqT;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;)V", "invoke", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;)V", "(LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;)V", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidSendDiagnosticEvent implements SendDiagnosticEvent {
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private final LifecycleDataSource lifecycleDataSource;
    private final MediationProviderParser mediationProviderParser;
    private final MediationRepository mediationRepository;

    public AndroidSendDiagnosticEvent(DiagnosticEventRepository diagnosticEventRepository, GetDiagnosticEventRequest getDiagnosticEventRequest, LifecycleDataSource lifecycleDataSource, MediationRepository mediationRepository, MediationProviderParser mediationProviderParser) {
        AbstractC10379bz0.m10865q(diagnosticEventRepository, "diagnosticEventRepository");
        AbstractC10379bz0.m10865q(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        AbstractC10379bz0.m10865q(mediationRepository, "mediationRepository");
        AbstractC10379bz0.m10865q(mediationProviderParser, "mediationProviderParser");
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.lifecycleDataSource = lifecycleDataSource;
        this.mediationRepository = mediationRepository;
        this.mediationProviderParser = mediationProviderParser;
    }

    private final void sendEvent(EnumC7960qT event, String customEventName, Double value, Map<String, String> tags, Map<String, Integer> intTags, AdObject adObject, Integer tokenNumber, AbstractC8264us errorToken, MediationInfo mediationInfo) {
        String name;
        String version;
        String adapterVersion;
        UnityAdsLoadOptions loadOptions;
        LoadConfigurationInternal loadConfigurationInternal;
        Boolean valueOf = adObject != null ? Boolean.valueOf(adObject.isHeaderBidding()) : null;
        AbstractC8264us opportunityId = adObject != null ? adObject.getOpportunityId() : null;
        String placementId = adObject != null ? adObject.getPlacementId() : null;
        EnumC7472jT adType = adObject != null ? adObject.getAdType() : null;
        LinkedHashMap m29450w0 = tags != null ? AbstractC10949fW0.m29450w0(tags) : new LinkedHashMap();
        if (adObject != null && adObject.isOfferwallAd()) {
            m29450w0.put("offerwall", "true");
        }
        if ((adObject != null ? adObject.getAdPlayer() : null) instanceof DeferredAdPlayer) {
            m29450w0.put("webviewless", "true");
        }
        if (adObject != null && adObject.getIsRecovered()) {
            m29450w0.put("recover", "true");
        }
        m29450w0.put("app_active", String.valueOf(this.lifecycleDataSource.appIsForeground()));
        MediationInfo mediationInfo2 = mediationInfo == null ? (adObject == null || (loadOptions = adObject.getLoadOptions()) == null || (loadConfigurationInternal = loadOptions.loadConfiguration) == null) ? null : loadConfigurationInternal.getMediationInfo() : mediationInfo;
        if (mediationInfo2 == null || (name = mediationInfo2.getName()) == null) {
            name = this.mediationRepository.getName();
        }
        if (name != null) {
            if (AbstractC13814x12.m35599K0(name)) {
                name = null;
            }
            if (name != null) {
            }
        }
        if (mediationInfo2 == null || (version = mediationInfo2.getVersion()) == null) {
            version = this.mediationRepository.getVersion();
        }
        if (version != null) {
            if (AbstractC13814x12.m35599K0(version)) {
                version = null;
            }
            if (version != null) {
            }
        }
        if (mediationInfo2 == null || (adapterVersion = mediationInfo2.getAdapterVersion()) == null) {
            adapterVersion = this.mediationRepository.getAdapterVersion();
        }
        if (adapterVersion != null) {
            String str = AbstractC13814x12.m35599K0(adapterVersion) ? null : adapterVersion;
            if (str != null) {
                m29450w0.put("mediation_adapter_version", str);
            }
        }
        this.diagnosticEventRepository.addDiagnosticEvent(this.getDiagnosticEventRequest.invoke(event, customEventName, m29450w0, intTags, value, valueOf, opportunityId, placementId, adType, tokenNumber, errorToken));
    }

    public static /* synthetic */ void sendEvent$default(AndroidSendDiagnosticEvent androidSendDiagnosticEvent, EnumC7960qT enumC7960qT, String str, Double d, Map map, Map map2, AdObject adObject, Integer num, AbstractC8264us abstractC8264us, MediationInfo mediationInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 256) != 0) {
            mediationInfo = null;
        }
        androidSendDiagnosticEvent.sendEvent(enumC7960qT, str, d, map, map2, adObject, num, abstractC8264us, mediationInfo);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(String event, Double value, Map<String, String> tags, Map<String, Integer> intTags, AdObject adObject, Integer tokenNumber, AbstractC8264us errorToken, MediationInfo mediationInfo) {
        AbstractC10379bz0.m10865q(event, "event");
        sendEvent(EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_CUSTOM, event, value, tags, intTags, adObject, tokenNumber, errorToken, mediationInfo);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(EnumC7960qT event, Double value, Map<String, String> tags, Map<String, Integer> intTags, AdObject adObject, Integer tokenNumber, AbstractC8264us errorToken, MediationInfo mediationInfo) {
        AbstractC10379bz0.m10865q(event, "event");
        sendEvent$default(this, event, null, value, tags, intTags, adObject, tokenNumber, errorToken, mediationInfo, 2, null);
    }
}
