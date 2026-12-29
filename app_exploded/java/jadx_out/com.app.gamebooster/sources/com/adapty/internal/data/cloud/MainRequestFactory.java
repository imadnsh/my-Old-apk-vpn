package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.ResponseCacheKeyProvider;
import com.adapty.internal.data.cache.ResponseCacheKeys;
import com.adapty.internal.data.cloud.Request;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.AttributionData;
import com.adapty.internal.data.models.CrossPlacementInfo;
import com.adapty.internal.data.models.InstallationMeta;
import com.adapty.internal.data.models.RestoreProductInfo;
import com.adapty.internal.data.models.requests.CreateOrUpdateProfileRequest;
import com.adapty.internal.data.models.requests.RestoreReceiptRequest;
import com.adapty.internal.data.models.requests.SendEventRequest;
import com.adapty.internal.data.models.requests.SetIntegrationIdRequest;
import com.adapty.internal.data.models.requests.SetVariationIdRequest;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.PayloadProvider;
import com.adapty.models.AdaptyConfig;
import com.adapty.models.AdaptyProfileParameters;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.AbstractC8539yz;
import p000.C13972y00;
import p000.C9696Ti0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0082\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u00020\u001a*\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J+\u0010,\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u001c2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120.¢\u0006\u0004\b0\u00101J)\u00104\u001a\u00020\u001c2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b4\u00105J\u001f\u0010:\u001a\u00020\u001c2\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J-\u0010@\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u001b\u0010E\u001a\u00020\u001c2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u001c¢\u0006\u0004\bG\u0010&J%\u0010K\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u0012¢\u0006\u0004\bK\u0010LJ-\u0010M\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u0012¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012¢\u0006\u0004\bQ\u0010PJ\u001d\u0010T\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u0012¢\u0006\u0004\bT\u0010PJ\u0015\u0010W\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012¢\u0006\u0004\bY\u0010PJ\u0017\u0010[\u001a\u00020\u001c2\b\u0010Z\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b[\u0010\\J\u001b\u0010_\u001a\u00020\u001c2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020]0B¢\u0006\u0004\b_\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010eR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010fR\u0014\u0010g\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010j\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010hR\u0014\u0010k\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010hR\u0014\u0010l\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bl\u0010hR\u0014\u0010m\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010hR\u0014\u0010n\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bn\u0010hR\u0014\u0010o\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010hR\u0014\u0010r\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q¨\u0006s"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/MainRequestFactory;", "", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;", "responseCacheKeyProvider", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "metaInfoRetriever", "Lcom/adapty/internal/utils/PayloadProvider;", "payloadProvider", "Lcom/adapty/internal/data/cloud/NetConfigManager;", "netConfigManager", "LTi0;", "gson", "Lcom/adapty/models/AdaptyConfig;", "adaptyConfig", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/internal/utils/PayloadProvider;Lcom/adapty/internal/data/cloud/NetConfigManager;LTi0;Lcom/adapty/models/AdaptyConfig;)V", "", "profileId", "getEndpointForProfileRequests", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adapty/internal/data/cloud/Request$Method;", "method", "Lkotlin/Function1;", "Lcom/adapty/internal/data/cloud/Request$Builder;", "LTi2;", "action", "Lcom/adapty/internal/data/cloud/Request;", "buildRequest", "(Lcom/adapty/internal/data/cloud/Request$Method;Lkotlin/jvm/functions/Function1;)Lcom/adapty/internal/data/cloud/Request;", "addDefaultHeaders", "(Lcom/adapty/internal/data/cloud/Request$Builder;)V", "Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "keys", "addResponseCacheKeys", "(Lcom/adapty/internal/data/cloud/Request$Builder;Lcom/adapty/internal/data/cache/ResponseCacheKeys;)V", "getProfileRequest", "()Lcom/adapty/internal/data/cloud/Request;", "Lcom/adapty/models/AdaptyProfileParameters;", "params", "Lcom/adapty/internal/data/models/InstallationMeta;", "installationMeta", "ipv4Address", "updateProfileRequest", "(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "", "keyValues", "setIntegrationIdentifiersRequest", "(Ljava/util/Map;)Lcom/adapty/internal/data/cloud/Request;", "Lcom/adapty/internal/domain/models/IdentityParams;", "identityParams", "createProfileRequest", "(Lcom/adapty/internal/domain/models/IdentityParams;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/models/AdaptyProfileParameters;)Lcom/adapty/internal/data/cloud/Request;", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", "validateData", "Lcom/android/billingclient/api/Purchase;", FirebaseAnalytics.Event.PURCHASE, "validatePurchaseRequest", "(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/cloud/Request;", "transactionId", "variationId", "Lcom/android/billingclient/api/ProductDetails;", "product", "reportTransactionWithVariationRequest", "(Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/ProductDetails;)Lcom/adapty/internal/data/cloud/Request;", "", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "purchases", "restorePurchasesRequest", "(Ljava/util/List;)Lcom/adapty/internal/data/cloud/Request;", "getProductsRequest", "id", "locale", "segmentId", "getOnboardingVariationsRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "getOnboardingByVariationIdRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "getFlowVariationsRequest", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "getFlowByVariationIdRequest", "flowId", "viewConfigurationId", "getFlowViewConfigurationRequest", "Lcom/adapty/internal/data/models/AttributionData;", "attributionData", "updateAttributionRequest", "(Lcom/adapty/internal/data/models/AttributionData;)Lcom/adapty/internal/data/cloud/Request;", "setVariationIdRequest", "replacementProfileId", "getCrossPlacementInfoRequest", "(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;", "Lcom/adapty/internal/data/models/AnalyticsEvent;", "events", "sendAnalyticsEventsRequest", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "Lcom/adapty/internal/utils/PayloadProvider;", "Lcom/adapty/internal/data/cloud/NetConfigManager;", "LTi0;", "Lcom/adapty/models/AdaptyConfig;", "sdkPrefix", "Ljava/lang/String;", "inappsPrefix", "profilesPrefix", "integrationPrefix", "attributionPrefix", "purchasePrefix", "eventsPrefix", "endpointPatternForProfileRequests", "getApiKeyPrefix", "()Ljava/lang/String;", "apiKeyPrefix", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MainRequestFactory {
    private final AdaptyConfig adaptyConfig;
    private final String attributionPrefix;
    private final CacheRepository cacheRepository;
    private final String endpointPatternForProfileRequests;
    private final String eventsPrefix;
    private final C9696Ti0 gson;
    private final String inappsPrefix;
    private final String integrationPrefix;
    private final MetaInfoRetriever metaInfoRetriever;
    private final NetConfigManager netConfigManager;
    private final PayloadProvider payloadProvider;
    private final String profilesPrefix;
    private final String purchasePrefix;
    private final ResponseCacheKeyProvider responseCacheKeyProvider;
    private final String sdkPrefix;

    public MainRequestFactory(CacheRepository cacheRepository, ResponseCacheKeyProvider responseCacheKeyProvider, MetaInfoRetriever metaInfoRetriever, PayloadProvider payloadProvider, NetConfigManager netConfigManager, C9696Ti0 c9696Ti0, AdaptyConfig adaptyConfig) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(responseCacheKeyProvider, "responseCacheKeyProvider");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(payloadProvider, "payloadProvider");
        AbstractC10379bz0.m10865q(netConfigManager, "netConfigManager");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        AbstractC10379bz0.m10865q(adaptyConfig, "adaptyConfig");
        this.cacheRepository = cacheRepository;
        this.responseCacheKeyProvider = responseCacheKeyProvider;
        this.metaInfoRetriever = metaInfoRetriever;
        this.payloadProvider = payloadProvider;
        this.netConfigManager = netConfigManager;
        this.gson = c9696Ti0;
        this.adaptyConfig = adaptyConfig;
        this.sdkPrefix = "/sdk";
        this.inappsPrefix = AbstractC0804Lz.m4593j("/sdk", "/in-apps");
        String m4593j = AbstractC0804Lz.m4593j("/sdk", "/analytics/profiles");
        this.profilesPrefix = m4593j;
        this.integrationPrefix = AbstractC0804Lz.m4593j("/sdk", "/integration");
        this.attributionPrefix = AbstractC0804Lz.m4593j("/sdk", "/attribution");
        this.purchasePrefix = AbstractC0804Lz.m4593j("/sdk", "/purchase");
        this.eventsPrefix = AbstractC0804Lz.m4593j("/sdk", "/events");
        this.endpointPatternForProfileRequests = AbstractC0804Lz.m4593j(m4593j, "/profileId/");
    }

    private final void addDefaultHeaders(Request.Builder builder) {
        Request.Header[] headerArr = {new Request.Header("Accept-Encoding", "gzip"), new Request.Header("adapty-sdk-profile-id", this.cacheRepository.getProfileId()), new Request.Header("adapty-sdk-platform", C5126m4.f35738d), new Request.Header("adapty-sdk-version", "4.0.2"), new Request.Header("adapty-sdk-session", this.cacheRepository.getSessionId()), new Request.Header("adapty-sdk-device-id", this.metaInfoRetriever.getInstallationMetaId()), new Request.Header("adapty-sdk-observer-mode-enabled", String.valueOf(this.adaptyConfig.getObserverMode())), new Request.Header("adapty-sdk-android-billing-new", "true"), new Request.Header("adapty-sdk-store", this.metaInfoRetriever.getStore()), new Request.Header("Authorization", AbstractC8323vk.m35202m("Api-Key ", this.adaptyConfig.getApiKey())), new Request.Header("adapty-app-version", (String) this.metaInfoRetriever.getAppBuildAndVersion().f51158b)};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < 11; i++) {
            Request.Header header = headerArr[i];
            if (header != null) {
                linkedHashSet.add(header);
            }
        }
        Pair<String, String> crossplatformNameAndVersion = this.metaInfoRetriever.getCrossplatformNameAndVersion();
        Set m32280R0 = crossplatformNameAndVersion != null ? AbstractC7626li.m32280R0(new Request.Header[]{new Request.Header("adapty-sdk-crossplatform-name", (String) crossplatformNameAndVersion.f51157a), new Request.Header("adapty-sdk-crossplatform-version", (String) crossplatformNameAndVersion.f51158b)}) : null;
        AbstractC8539yz.m36252x0(linkedHashSet, builder.getHeaders());
        if (m32280R0 != null) {
            AbstractC8539yz.m36252x0(m32280R0, builder.getHeaders());
        }
    }

    private final void addResponseCacheKeys(Request.Builder builder, ResponseCacheKeys responseCacheKeys) {
        builder.setResponseCacheKeys(responseCacheKeys);
        Set<Request.Header> headers = builder.getHeaders();
        String string$adapty_release = this.cacheRepository.getString$adapty_release(responseCacheKeys.getResponseHashKey());
        Request.Header header = string$adapty_release != null ? new Request.Header("adapty-sdk-previous-response-hash", string$adapty_release) : null;
        AbstractC8539yz.m36252x0(header != null ? AbstractC13019s81.m34095f0(header) : C13972y00.f60869a, headers);
    }

    private final Request buildRequest(Request.Method method, Function1 action) {
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        action.invoke(builder);
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    private final String getApiKeyPrefix() {
        return this.adaptyConfig.getApiKeyPrefix();
    }

    private final String getEndpointForProfileRequests(String profileId) {
        return AbstractC13186t92.m34592j(this.profilesPrefix, "/", profileId, "/");
    }

    public final Request createProfileRequest(IdentityParams identityParams, InstallationMeta installationMeta, AdaptyProfileParameters params) {
        AbstractC10379bz0.m10865q(installationMeta, "installationMeta");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        builder.setBody(this.gson.m7080j(CreateOrUpdateProfileRequest.INSTANCE.create(profileId, installationMeta, identityParams, params)));
        builder.setEndPoint(getEndpointForProfileRequests(profileId));
        builder.setEndpointTemplate(this.endpointPatternForProfileRequests);
        AnalyticsEvent.BackendAPIRequestData.CreateProfile.Companion companion = AnalyticsEvent.BackendAPIRequestData.CreateProfile.INSTANCE;
        String customerUserId = identityParams != null ? identityParams.getCustomerUserId() : null;
        builder.setSystemLog(companion.create(!(customerUserId == null || customerUserId.length() == 0)));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getCrossPlacementInfoRequest(String replacementProfileId) {
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        String str = this.inappsPrefix + "/profile/cross-placement-info/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        if (replacementProfileId != null) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("adapty-sdk-profile-id", replacementProfileId)), builder.getHeaders());
        }
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetCrossPlacementInfo.INSTANCE.create());
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getFlowByVariationIdRequest(String id, String variationId) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        String profileId = this.cacheRepository.getProfileId();
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        String builderVersion = this.metaInfoRetriever.getBuilderVersion();
        String payloadHashForFlowRequest = this.payloadProvider.getPayloadHashForFlowRequest(builderVersion);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/variations/", id);
        AbstractC8323vk.m35210u(m35725k, "/", payloadHashForFlowRequest, "/", variationId);
        m35725k.append("/");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/flow/variations/id/payloadHash/variationId/");
        Set<Request.Header> headers = builder.getHeaders();
        Request.Header header = new Request.Header("adapty-builder-version", builderVersion);
        String builderSchemaVersion = this.metaInfoRetriever.getBuilderSchemaVersion();
        AbstractC8539yz.m36252x0(AbstractC7626li.m32302u0(new Request.Header[]{header, builderSchemaVersion != null ? new Request.Header("adapty-builder-schema-version", builderSchemaVersion) : null}), headers);
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFlow.INSTANCE.create(getApiKeyPrefix(), id, variationId));
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getFlowVariationsRequest(String id, String segmentId) {
        String disableCacheQueryParamOrEmpty;
        Map<String, String> placementWithVariationMap;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        String profileId = this.cacheRepository.getProfileId();
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        String builderVersion = this.metaInfoRetriever.getBuilderVersion();
        CrossPlacementInfo crossPlacementInfo = this.cacheRepository.getCrossPlacementInfo();
        boolean isEmpty = (crossPlacementInfo == null || (placementWithVariationMap = crossPlacementInfo.getPlacementWithVariationMap()) == null) ? false : placementWithVariationMap.isEmpty();
        String payloadHashForFlowVariationsRequest = this.payloadProvider.getPayloadHashForFlowVariationsRequest(segmentId, builderVersion, isEmpty);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        builder.setEndPoint(AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/variations/", id), "/", payloadHashForFlowVariationsRequest, "/", disableCacheQueryParamOrEmpty));
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/flow/variations/id/payloadHash/");
        Set<Request.Header> headers = builder.getHeaders();
        Request.Header header = new Request.Header("adapty-builder-version", builderVersion);
        String builderSchemaVersion = this.metaInfoRetriever.getBuilderSchemaVersion();
        AbstractC8539yz.m36252x0(AbstractC7626li.m32302u0(new Request.Header[]{header, builderSchemaVersion != null ? new Request.Header("adapty-builder-schema-version", builderSchemaVersion) : null, new Request.Header("adapty-profile-segment-hash", segmentId), new Request.Header("adapty-cross-placement-eligibility", String.valueOf(isEmpty))}), headers);
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFlowVariations.INSTANCE.create(getApiKeyPrefix(), id, segmentId, payloadHashForFlowVariationsRequest));
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getFlowViewConfigurationRequest(String flowId, String viewConfigurationId) {
        String disableCacheQueryParamOrEmpty;
        AbstractC10379bz0.m10865q(flowId, "flowId");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        String builderVersion = this.metaInfoRetriever.getBuilderVersion();
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        builder.setEndPoint(AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/flow/", flowId), "/version/", viewConfigurationId, "/config/", disableCacheQueryParamOrEmpty));
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/flow/flowId/version/viewConfigurationId/config/");
        Set<Request.Header> headers = builder.getHeaders();
        Request.Header header = new Request.Header("adapty-builder-version", builderVersion);
        String builderSchemaVersion = this.metaInfoRetriever.getBuilderSchemaVersion();
        AbstractC8539yz.m36252x0(AbstractC7626li.m32302u0(new Request.Header[]{header, builderSchemaVersion != null ? new Request.Header("adapty-builder-schema-version", builderSchemaVersion) : null}), headers);
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetFlowBuilder.INSTANCE.create(flowId, viewConfigurationId));
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getOnboardingByVariationIdRequest(String id, String locale, String segmentId, String variationId) {
        String disableCacheQueryParamOrEmpty;
        Map<String, String> placementWithVariationMap;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        String profileId = this.cacheRepository.getProfileId();
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        CrossPlacementInfo crossPlacementInfo = this.cacheRepository.getCrossPlacementInfo();
        String payloadHashForOnboardingRequest = this.payloadProvider.getPayloadHashForOnboardingRequest(locale, segmentId, (crossPlacementInfo == null || (placementWithVariationMap = crossPlacementInfo.getPlacementWithVariationMap()) == null) ? false : placementWithVariationMap.isEmpty());
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/onboarding/variations/", id);
        AbstractC8323vk.m35210u(m35725k, "/", payloadHashForOnboardingRequest, "/", variationId);
        m35725k.append("/");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/onboarding/variations/id/payloadHash/variationId/");
        AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("adapty-paywall-locale", locale)), builder.getHeaders());
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetOnboarding.INSTANCE.create(getApiKeyPrefix(), id, locale, variationId));
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getOnboardingVariationsRequest(String id, String locale, String segmentId) {
        String disableCacheQueryParamOrEmpty;
        Map<String, String> placementWithVariationMap;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        String profileId = this.cacheRepository.getProfileId();
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        CrossPlacementInfo crossPlacementInfo = this.cacheRepository.getCrossPlacementInfo();
        boolean isEmpty = (crossPlacementInfo == null || (placementWithVariationMap = crossPlacementInfo.getPlacementWithVariationMap()) == null) ? false : placementWithVariationMap.isEmpty();
        String payloadHashForOnboardingRequest = this.payloadProvider.getPayloadHashForOnboardingRequest(locale, segmentId, isEmpty);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        builder.setEndPoint(AbstractC8432xM.m35722h(AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/onboarding/variations/", id), "/", payloadHashForOnboardingRequest, "/", disableCacheQueryParamOrEmpty));
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/onboarding/variations/id/payloadHash/");
        AbstractC8539yz.m36252x0(AbstractC7626li.m32302u0(new Request.Header[]{new Request.Header("adapty-profile-segment-hash", segmentId), new Request.Header("adapty-cross-placement-eligibility", String.valueOf(isEmpty)), new Request.Header("adapty-onboarding-locale", locale)}), builder.getHeaders());
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetOnboardingVariations.INSTANCE.create(getApiKeyPrefix(), id, locale, segmentId, payloadHashForOnboardingRequest));
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getProductsRequest() {
        String disableCacheQueryParamOrEmpty;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        String str = this.inappsPrefix;
        String apiKeyPrefix = getApiKeyPrefix();
        String store = this.metaInfoRetriever.getStore();
        disableCacheQueryParamOrEmpty = RequestKt.getDisableCacheQueryParamOrEmpty(this.cacheRepository);
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, "/", apiKeyPrefix, "/products/", store);
        m35725k.append("/");
        m35725k.append(disableCacheQueryParamOrEmpty);
        builder.setEndPoint(m35725k.toString());
        builder.setEndpointTemplate(this.inappsPrefix + "/" + getApiKeyPrefix() + "/products/store/");
        addResponseCacheKeys(builder, this.responseCacheKeyProvider.forGetProducts());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetProducts.INSTANCE.create());
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request getProfileRequest() {
        String profileId = this.cacheRepository.getProfileId();
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), Request.Method.GET);
        builder.setEndPoint(getEndpointForProfileRequests(profileId));
        builder.setEndpointTemplate(this.endpointPatternForProfileRequests);
        addResponseCacheKeys(builder, this.responseCacheKeyProvider.forGetProfile());
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.GetProfile.INSTANCE.create());
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request reportTransactionWithVariationRequest(String transactionId, String variationId, Purchase purchase, ProductDetails product) {
        AbstractC10379bz0.m10865q(transactionId, "transactionId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        AbstractC10379bz0.m10865q(product, "product");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        String str = this.purchasePrefix + "/play-store/token/v2/validate/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        builder.setBody(this.gson.m7080j(ValidateReceiptRequest.INSTANCE.create(profileId, variationId, this.cacheRepository.getOnboardingVariationId(), purchase, product)));
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.ReportTransaction.INSTANCE.create(transactionId, variationId));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request restorePurchasesRequest(List<RestoreProductInfo> purchases) {
        AbstractC10379bz0.m10865q(purchases, "purchases");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        builder.setBody(this.gson.m7080j(RestoreReceiptRequest.INSTANCE.create(profileId, purchases)));
        String str = this.purchasePrefix + "/play-store/token/v2/restore/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        Request.CurrentDataWhenSent.Companion companion = Request.CurrentDataWhenSent.INSTANCE;
        String customerUserId = this.cacheRepository.getCustomerUserId();
        if (customerUserId == null || AbstractC13814x12.m35599K0(customerUserId)) {
            customerUserId = null;
        }
        builder.setCurrentDataWhenSent(companion.create(profileId, customerUserId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.Restore.INSTANCE.create(purchases));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request sendAnalyticsEventsRequest(List<AnalyticsEvent> events) {
        AbstractC10379bz0.m10865q(events, "events");
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        String str = this.eventsPrefix + "/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        builder.setBody(this.gson.m7080j(SendEventRequest.INSTANCE.create(events)));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request setIntegrationIdentifiersRequest(Map<String, String> keyValues) {
        AbstractC10379bz0.m10865q(keyValues, "keyValues");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        builder.setBody(this.gson.m7080j(SetIntegrationIdRequest.INSTANCE.create(profileId, keyValues)));
        String str = this.integrationPrefix + "/profile/set/integration-identifiers/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", C3597R5.f29669M)), builder.getHeaders());
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.SetIntegrationId.INSTANCE.create(keyValues));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request setVariationIdRequest(String transactionId, String variationId) {
        AbstractC10379bz0.m10865q(transactionId, "transactionId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        String str = this.purchasePrefix + "/transaction/variation-id/set/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        builder.setBody(this.gson.m7080j(SetVariationIdRequest.INSTANCE.create(transactionId, variationId)));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.SetVariationId.INSTANCE.create(transactionId, variationId));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request updateAttributionRequest(AttributionData attributionData) {
        AbstractC10379bz0.m10865q(attributionData, "attributionData");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        String str = this.attributionPrefix + "/profile/set/data/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        builder.setBody(this.gson.m7080j(attributionData));
        AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", C3597R5.f29669M)), builder.getHeaders());
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.SetAttribution.INSTANCE.create(attributionData));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request updateProfileRequest(AdaptyProfileParameters params, InstallationMeta installationMeta, String ipv4Address) {
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.PATCH;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        builder.setBody(this.gson.m7080j(CreateOrUpdateProfileRequest.INSTANCE.create(profileId, installationMeta, params, ipv4Address)));
        builder.setEndPoint(getEndpointForProfileRequests(profileId));
        builder.setEndpointTemplate(this.endpointPatternForProfileRequests);
        addResponseCacheKeys(builder, this.responseCacheKeyProvider.forGetProfile());
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.UpdateProfile.INSTANCE.create());
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }

    public final Request validatePurchaseRequest(ValidateReceiptRequest validateData, Purchase purchase) {
        AbstractC10379bz0.m10865q(validateData, "validateData");
        String profileId = this.cacheRepository.getProfileId();
        Request.Method method = Request.Method.POST;
        Request.Builder builder = new Request.Builder(this.netConfigManager.getBaseUrl(), method);
        String str = this.purchasePrefix + "/play-store/token/v2/validate/";
        builder.setEndpointTemplate(str);
        builder.setEndPoint(str);
        builder.setBody(this.gson.m7080j(validateData));
        builder.setCurrentDataWhenSent(Request.CurrentDataWhenSent.INSTANCE.create(profileId));
        builder.setSystemLog(AnalyticsEvent.BackendAPIRequestData.Validate.INSTANCE.create(validateData, purchase));
        if (method != Request.Method.GET) {
            AbstractC8539yz.m36252x0(Uv2.m7483R(new Request.Header("Content-type", "application/vnd.api+json")), builder.getHeaders());
        }
        addDefaultHeaders(builder);
        return builder.build();
    }
}
