package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.Request;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.InstallRegistrationData;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyConfig;
import com.ironsource.C3597R5;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.AbstractC8539yz;
import p000.C9696Ti0;

@Metadata(m32049d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b'\u0010!J\u001d\u0010*\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f¢\u0006\u0004\b*\u0010!J\u001d\u0010+\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b+\u0010!J\u0015\u0010,\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b,\u0010&J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u00104\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u00109\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/AuxRequestFactory;", "", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "metaInfoRetriever", "LTi0;", "gson", "Lcom/adapty/models/AdaptyConfig;", "adaptyConfig", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/MetaInfoRetriever;LTi0;Lcom/adapty/models/AdaptyConfig;)V", "", "baseUrl", "Lcom/adapty/internal/data/cloud/Request$Method;", "method", "Lkotlin/Function1;", "Lcom/adapty/internal/data/cloud/Request$Builder;", "LTi2;", "action", "Lcom/adapty/internal/data/cloud/Request;", "buildRequest", "(Ljava/lang/String;Lcom/adapty/internal/data/cloud/Request$Method;Lkotlin/jvm/functions/Function1;)Lcom/adapty/internal/data/cloud/Request;", "Lcom/adapty/internal/data/models/InstallRegistrationData;", "installRegistrationData", "", "retryAttempt", "maxRetries", "registerInstallRequest", "(Lcom/adapty/internal/data/models/InstallRegistrationData;JJ)Lcom/adapty/internal/data/cloud/Request;", "id", "locale", "getOnboardingVariationsFallbackRequest", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "variationId", "getOnboardingByVariationIdFallbackRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "getFlowVariationsFallbackRequest", "(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "getFlowByVariationIdFallbackRequest", "flowId", "viewConfigurationId", "getFlowViewConfigurationFallbackRequest", "getOnboardingVariationsUntargetedRequest", "getFlowVariationsUntargetedRequest", "fetchNetConfigRequest", "()Lcom/adapty/internal/data/cloud/Request;", "getIPv4Request", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "LTi0;", "Lcom/adapty/models/AdaptyConfig;", "sdkPrefix", "Ljava/lang/String;", "inappsPrefix", "getApiKeyPrefix", "()Ljava/lang/String;", "apiKeyPrefix", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "getServerCluster", "()Lcom/adapty/models/AdaptyConfig$ServerCluster;", "serverCluster", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AuxRequestFactory {
    private final AdaptyConfig adaptyConfig;
    private final CacheRepository cacheRepository;
    private final C9696Ti0 gson;
    private final String inappsPrefix;
    private final MetaInfoRetriever metaInfoRetriever;
    private final String sdkPrefix;

    public AuxRequestFactory(CacheRepository cacheRepository, MetaInfoRetriever metaInfoRetriever, C9696Ti0 c9696Ti0, AdaptyConfig adaptyConfig) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        AbstractC10379bz0.m10865q(adaptyConfig, "adaptyConfig");
        this.cacheRepository = cacheRepository;
        this.metaInfoRetriever = metaInfoRetriever;
        this.gson = c9696Ti0;
        this.adaptyConfig = adaptyConfig;
        this.sdkPrefix = "/sdk";
        this.inappsPrefix = AbstractC0804Lz.m4593j("/sdk", "/in-apps");
    }

    private final Request buildRequest(String baseUrl, Request.Method method, Function1 action) {
        Request.Builder builder = new Request.Builder(baseUrl, method);
        action.invoke(builder);
        return builder.build();
    }

    private final String getApiKeyPrefix() {
        return this.adaptyConfig.getApiKeyPrefix();
    }

    private final AdaptyConfig.ServerCluster getServerCluster() {
        return this.adaptyConfig.getServerCluster();
    }

    public final Request fetchNetConfigRequest() {
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        builder.setEndPoint(this.sdkPrefix + "/company/" + this.adaptyConfig.getApiKeyPrefix() + "/app/net-config.json");
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetNetConfig.INSTANCE.create());
        return builder.build();
    }

    public final Request getFlowByVariationIdFallbackRequest(String id, String variationId) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        String store = this.metaInfoRetriever.getStore();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/variations/", id);
        AbstractC8323vk.m35210u(m35725k, "/", variationId, "/", store);
        m35725k.append("/fallback.json");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFallbackFlow.INSTANCE.create(getApiKeyPrefix(), id, variationId));
        return builder.build();
    }

    public final Request getFlowVariationsFallbackRequest(String id) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(id, "id");
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        String store = this.metaInfoRetriever.getStore();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        builder.setEndPoint(AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/variations/", id), "/", store, "/fallback.json", disableCacheQueryParamOrEmpty));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFallbackFlowVariations.INSTANCE.create(getApiKeyPrefix(), id));
        return builder.build();
    }

    public final Request getFlowVariationsUntargetedRequest(String id) {
        AbstractC10379bz0.m10865q(id, "id");
        Request.Builder builder = new Request.Builder(getServerCluster().getConfigsCdnBaseUrl(), Request.Method.GET);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        String store = this.metaInfoRetriever.getStore();
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/variations/", id);
        m35725k.append("/");
        m35725k.append(store);
        m35725k.append("/fallback.json");
        builder.setEndPoint(m35725k.toString());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetUntargetedFlowVariations.INSTANCE.create(getApiKeyPrefix(), id));
        return builder.build();
    }

    public final Request getFlowViewConfigurationFallbackRequest(String flowId, String viewConfigurationId) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(flowId, "flowId");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        String builderVersion = this.metaInfoRetriever.getBuilderVersion();
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/", flowId);
        AbstractC8323vk.m35210u(m35725k, "/version/", viewConfigurationId, "/", builderVersion);
        m35725k.append("/config.json");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFallbackFlowBuilder.INSTANCE.create(flowId, viewConfigurationId));
        return builder.build();
    }

    public final Request getIPv4Request() {
        return new Request.Builder("https://api.ipify.org?format=json", Request.Method.GET).build();
    }

    public final Request getOnboardingByVariationIdFallbackRequest(String id, String locale, String variationId) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        String extractLanguageCode = UtilsKt.extractLanguageCode(locale);
        if (extractLanguageCode == null) {
            extractLanguageCode = UtilsKt.DEFAULT_PLACEMENT_LOCALE;
        }
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/onboarding/variations/", id);
        AbstractC8323vk.m35210u(m35725k, "/", variationId, "/", extractLanguageCode);
        m35725k.append("/fallback.json");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFallbackOnboarding.INSTANCE.create(getApiKeyPrefix(), id, extractLanguageCode, variationId));
        return builder.build();
    }

    public final Request getOnboardingVariationsFallbackRequest(String id, String locale) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        Request.Builder builder = new Request.Builder(getServerCluster().getFallbackBaseUrl(), Request.Method.GET);
        String extractLanguageCode = UtilsKt.extractLanguageCode(locale);
        if (extractLanguageCode == null) {
            extractLanguageCode = UtilsKt.DEFAULT_PLACEMENT_LOCALE;
        }
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        builder.setEndPoint(AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/onboarding/variations/", id), "/", extractLanguageCode, "/fallback.json", disableCacheQueryParamOrEmpty));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFallbackOnboardingVariations.INSTANCE.create(getApiKeyPrefix(), id, extractLanguageCode));
        return builder.build();
    }

    public final Request getOnboardingVariationsUntargetedRequest(String id, String locale) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        Request.Builder builder = new Request.Builder(getServerCluster().getConfigsCdnBaseUrl(), Request.Method.GET);
        String extractLanguageCode = UtilsKt.extractLanguageCode(locale);
        if (extractLanguageCode == null) {
            extractLanguageCode = UtilsKt.DEFAULT_PLACEMENT_LOCALE;
        }
        StringBuilder m35725k = AbstractC8432xM.m35725k(this.inappsPrefix, "/", getApiKeyPrefix(), "/onboarding/variations/", id);
        m35725k.append("/");
        m35725k.append(extractLanguageCode);
        m35725k.append("/fallback.json");
        builder.setEndPoint(m35725k.toString());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetUntargetedOnboardingVariations.INSTANCE.create(getApiKeyPrefix(), id, extractLanguageCode));
        return builder.build();
    }

    public final Request registerInstallRequest(InstallRegistrationData installRegistrationData, long retryAttempt, long maxRetries) {
        AbstractC10379bz0.m10865q(installRegistrationData, "installRegistrationData");
        Request.Builder builder = new Request.Builder(getServerCluster().getUaBaseUrl(), Request.Method.POST);
        builder.setBody(this.gson.m7080j(installRegistrationData));
        builder.setEndpointTemplate("/attribution/install");
        builder.setEndPoint("/attribution/install");
        AbstractC8539yz.m36252x0(AbstractC7626li.m32302u0(new Request.Header[]{new Request.Header("Content-type", C3597R5.f29669M), new Request.Header("adapty-sdk-profile-id", this.cacheRepository.getProfileId()), new Request.Header("adapty-sdk-device-id", this.metaInfoRetriever.getInstallationMetaId()), new Request.Header("adapty-sdk-version", "4.0.2"), new Request.Header("adapty-app-version", (String) this.metaInfoRetriever.getAppBuildAndVersion().f51158b), new Request.Header("Authorization", AbstractC8323vk.m35202m("Api-Key ", this.adaptyConfig.getApiKey()))}), builder.getHeaders());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.RegisterInstall.INSTANCE.create(retryAttempt, maxRetries));
        return builder.build();
    }
}
