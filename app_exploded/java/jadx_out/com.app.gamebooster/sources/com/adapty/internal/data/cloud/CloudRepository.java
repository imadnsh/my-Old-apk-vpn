package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.data.models.AttributionData;
import com.adapty.internal.data.models.C2116IP;
import com.adapty.internal.data.models.CrossPlacementInfo;
import com.adapty.internal.data.models.InstallRegistrationData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.data.models.InstallationMeta;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.RestoreProductInfo;
import com.adapty.internal.data.models.ValidationResult;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.models.Variations;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.VariationType;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyProfileParameters;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J+\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J3\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b'\u0010\u0018J+\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b(\u0010&J/\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010+0\n2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J/\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010+0\n2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b.\u0010-J/\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J%\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\n2\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b<\u0010=J!\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>¢\u0006\u0004\bA\u0010BJ7\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJ\u001b\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ!\u0010L\u001a\u00020K2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100+¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\u00020K2\u0006\u0010N\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\n2\b\u0010Q\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bS\u0010TJ3\u0010W\u001a\b\u0012\u0004\u0012\u00020;0\n2\u0006\u0010N\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\n¢\u0006\u0004\bZ\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010]¨\u0006^"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/CloudRepository;", "", "Lcom/adapty/internal/data/cloud/HttpClient;", "httpClient", "Lcom/adapty/internal/data/cloud/MainRequestFactory;", "mainRequestFactory", "Lcom/adapty/internal/data/cloud/AuxRequestFactory;", "auxRequestFactory", "<init>", "(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/AuxRequestFactory;)V", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ProfileDto;", "getProfile", "()Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ProductPALMappings;", "getProducts", "", "id", "locale", "segmentId", "Lcom/adapty/internal/domain/VariationType;", "variationType", "Lcom/adapty/internal/data/models/Variations;", "getVariations", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;", "variationId", "Lcom/adapty/internal/data/models/Variation;", "getVariationById", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/InstallRegistrationData;", "installRegistrationData", "", "retryAttempt", "maxRetries", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "registerInstall", "(Lcom/adapty/internal/data/models/InstallRegistrationData;JJ)Lcom/adapty/internal/data/cloud/Response;", "getVariationsFallback", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;", "getVariationByIdFallback", "getVariationsUntargeted", "flowId", "viewConfigurationId", "", "getFlowViewConfiguration", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;", "getFlowViewConfigurationFallback", "Lcom/adapty/internal/domain/models/IdentityParams;", "identityParams", "Lcom/adapty/internal/data/models/InstallationMeta;", "installationMeta", "Lcom/adapty/models/AdaptyProfileParameters;", "params", "createProfile", "(Lcom/adapty/internal/domain/models/IdentityParams;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/models/AdaptyProfileParameters;)Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", "validateData", "Lcom/android/billingclient/api/Purchase;", FirebaseAnalytics.Event.PURCHASE, "Lcom/adapty/internal/data/models/ValidationResult;", "validatePurchase", "(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/cloud/Response;", "", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "purchases", "restorePurchases", "(Ljava/util/List;)Lcom/adapty/internal/data/cloud/Response;", "ipv4Address", "updateProfile", "(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/AttributionData;", "attributionData", "updateAttribution", "(Lcom/adapty/internal/data/models/AttributionData;)Lcom/adapty/internal/data/cloud/Response;", "keyValues", "LTi2;", "setIntegrationIdentifiers", "(Ljava/util/Map;)V", "transactionId", "setVariationId", "(Ljava/lang/String;Ljava/lang/String;)V", "replacementProfileId", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "getCrossPlacementInfo", "(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;", "Lcom/android/billingclient/api/ProductDetails;", "product", "reportTransactionWithVariation", "(Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/ProductDetails;)Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/IP;", "getIPv4Request", "Lcom/adapty/internal/data/cloud/HttpClient;", "Lcom/adapty/internal/data/cloud/MainRequestFactory;", "Lcom/adapty/internal/data/cloud/AuxRequestFactory;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CloudRepository {
    private final AuxRequestFactory auxRequestFactory;
    private final HttpClient httpClient;
    private final MainRequestFactory mainRequestFactory;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VariationType.values().length];
            try {
                iArr[VariationType.Onboarding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VariationType.Flow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CloudRepository(HttpClient httpClient, MainRequestFactory mainRequestFactory, AuxRequestFactory auxRequestFactory) {
        AbstractC10379bz0.m10865q(httpClient, "httpClient");
        AbstractC10379bz0.m10865q(mainRequestFactory, "mainRequestFactory");
        AbstractC10379bz0.m10865q(auxRequestFactory, "auxRequestFactory");
        this.httpClient = httpClient;
        this.mainRequestFactory = mainRequestFactory;
        this.auxRequestFactory = auxRequestFactory;
    }

    public static /* synthetic */ Response updateProfile$default(CloudRepository cloudRepository, AdaptyProfileParameters adaptyProfileParameters, InstallationMeta installationMeta, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            adaptyProfileParameters = null;
        }
        if ((i & 2) != 0) {
            installationMeta = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return cloudRepository.updateProfile(adaptyProfileParameters, installationMeta, str);
    }

    public final Response<ProfileDto> createProfile(IdentityParams identityParams, InstallationMeta installationMeta, AdaptyProfileParameters params) {
        AbstractC10379bz0.m10865q(installationMeta, "installationMeta");
        return this.httpClient.newCall(this.mainRequestFactory.createProfileRequest(identityParams, installationMeta, params), ProfileDto.class);
    }

    public final Response<CrossPlacementInfo> getCrossPlacementInfo(String replacementProfileId) {
        return this.httpClient.newCall(this.mainRequestFactory.getCrossPlacementInfoRequest(replacementProfileId), CrossPlacementInfo.class);
    }

    public final Response<Map<String, Object>> getFlowViewConfiguration(String flowId, String viewConfigurationId) {
        AbstractC10379bz0.m10865q(flowId, "flowId");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        HttpClient httpClient = this.httpClient;
        Request flowViewConfigurationRequest = this.mainRequestFactory.getFlowViewConfigurationRequest(flowId, viewConfigurationId);
        Type type = new Rg2<Map<String, ? extends Object>>() { // from class: com.adapty.internal.data.cloud.CloudRepository$getFlowViewConfiguration$1
        }.getType();
        AbstractC10379bz0.m10864p(type, "object : TypeToken<Map<String, Any>>() {}.type");
        return httpClient.newCall(flowViewConfigurationRequest, type);
    }

    public final Response<Map<String, Object>> getFlowViewConfigurationFallback(String flowId, String viewConfigurationId) {
        AbstractC10379bz0.m10865q(flowId, "flowId");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        HttpClient httpClient = this.httpClient;
        Request flowViewConfigurationFallbackRequest = this.auxRequestFactory.getFlowViewConfigurationFallbackRequest(flowId, viewConfigurationId);
        Type type = new Rg2<Map<String, ? extends Object>>() { // from class: com.adapty.internal.data.cloud.CloudRepository$getFlowViewConfigurationFallback$1
        }.getType();
        AbstractC10379bz0.m10864p(type, "object : TypeToken<Map<String, Any>>() {}.type");
        return httpClient.newCall(flowViewConfigurationFallbackRequest, type);
    }

    public final Response<C2116IP> getIPv4Request() {
        return this.httpClient.newCall(this.auxRequestFactory.getIPv4Request(), C2116IP.class);
    }

    public final Response<ProductPALMappings> getProducts() {
        HttpClient httpClient = this.httpClient;
        Request productsRequest = this.mainRequestFactory.getProductsRequest();
        Type type = new Rg2<ProductPALMappings>() { // from class: com.adapty.internal.data.cloud.CloudRepository$getProducts$1
        }.getType();
        AbstractC10379bz0.m10864p(type, "object : TypeToken<ProductPALMappings>() {}.type");
        return httpClient.newCall(productsRequest, type);
    }

    public final Response<ProfileDto> getProfile() {
        return this.httpClient.newCall(this.mainRequestFactory.getProfileRequest(), ProfileDto.class);
    }

    public final Response<Variation> getVariationById(String id, String locale, String segmentId, String variationId, VariationType variationType) {
        Request onboardingByVariationIdRequest;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        AbstractC10379bz0.m10865q(variationType, "variationType");
        HttpClient httpClient = this.httpClient;
        int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
        if (i == 1) {
            onboardingByVariationIdRequest = this.mainRequestFactory.getOnboardingByVariationIdRequest(id, locale, segmentId, variationId);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            onboardingByVariationIdRequest = this.mainRequestFactory.getFlowByVariationIdRequest(id, variationId);
        }
        return httpClient.newCall(onboardingByVariationIdRequest, Variation.class);
    }

    public final Response<Variation> getVariationByIdFallback(String id, String locale, String variationId, VariationType variationType) {
        Request onboardingByVariationIdFallbackRequest;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        AbstractC10379bz0.m10865q(variationType, "variationType");
        try {
            HttpClient httpClient = this.httpClient;
            int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
            if (i == 1) {
                onboardingByVariationIdFallbackRequest = this.auxRequestFactory.getOnboardingByVariationIdFallbackRequest(id, locale, variationId);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                onboardingByVariationIdFallbackRequest = this.auxRequestFactory.getFlowByVariationIdFallbackRequest(id, variationId);
            }
            return httpClient.newCall(onboardingByVariationIdFallbackRequest, Variation.class);
        } catch (Response.Error e) {
            if (e.getAdaptyErrorCode() != AdaptyErrorCode.BAD_REQUEST || locale.equals(UtilsKt.DEFAULT_PLACEMENT_LOCALE)) {
                throw e;
            }
            return getVariationByIdFallback(id, UtilsKt.DEFAULT_PLACEMENT_LOCALE, variationId, variationType);
        }
    }

    public final Response<Variations> getVariations(String id, String locale, String segmentId, VariationType variationType) {
        Request onboardingVariationsRequest;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        AbstractC10379bz0.m10865q(variationType, "variationType");
        HttpClient httpClient = this.httpClient;
        int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
        if (i == 1) {
            onboardingVariationsRequest = this.mainRequestFactory.getOnboardingVariationsRequest(id, locale, segmentId);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            onboardingVariationsRequest = this.mainRequestFactory.getFlowVariationsRequest(id, segmentId);
        }
        return httpClient.newCall(onboardingVariationsRequest, Variations.class);
    }

    public final Response<Variations> getVariationsFallback(String id, String locale, VariationType variationType) {
        Request onboardingVariationsFallbackRequest;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(variationType, "variationType");
        try {
            HttpClient httpClient = this.httpClient;
            int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
            if (i == 1) {
                onboardingVariationsFallbackRequest = this.auxRequestFactory.getOnboardingVariationsFallbackRequest(id, locale);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                onboardingVariationsFallbackRequest = this.auxRequestFactory.getFlowVariationsFallbackRequest(id);
            }
            return httpClient.newCall(onboardingVariationsFallbackRequest, Variations.class);
        } catch (Response.Error e) {
            if (e.getAdaptyErrorCode() != AdaptyErrorCode.BAD_REQUEST || locale.equals(UtilsKt.DEFAULT_PLACEMENT_LOCALE)) {
                throw e;
            }
            return getVariationsFallback(id, UtilsKt.DEFAULT_PLACEMENT_LOCALE, variationType);
        }
    }

    public final Response<Variations> getVariationsUntargeted(String id, String locale, VariationType variationType) {
        Request onboardingVariationsUntargetedRequest;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(variationType, "variationType");
        try {
            HttpClient httpClient = this.httpClient;
            int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
            if (i == 1) {
                onboardingVariationsUntargetedRequest = this.auxRequestFactory.getOnboardingVariationsUntargetedRequest(id, locale);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                onboardingVariationsUntargetedRequest = this.auxRequestFactory.getFlowVariationsUntargetedRequest(id);
            }
            return httpClient.newCall(onboardingVariationsUntargetedRequest, Variations.class);
        } catch (Response.Error e) {
            if (e.getAdaptyErrorCode() != AdaptyErrorCode.BAD_REQUEST || locale.equals(UtilsKt.DEFAULT_PLACEMENT_LOCALE)) {
                throw e;
            }
            return getVariationsUntargeted(id, UtilsKt.DEFAULT_PLACEMENT_LOCALE, variationType);
        }
    }

    public final Response<InstallRegistrationResponseData> registerInstall(InstallRegistrationData installRegistrationData, long retryAttempt, long maxRetries) {
        AbstractC10379bz0.m10865q(installRegistrationData, "installRegistrationData");
        return this.httpClient.newCall(this.auxRequestFactory.registerInstallRequest(installRegistrationData, retryAttempt, maxRetries), InstallRegistrationResponseData.class);
    }

    public final Response<ValidationResult> reportTransactionWithVariation(String transactionId, String variationId, Purchase purchase, ProductDetails product) {
        AbstractC10379bz0.m10865q(transactionId, "transactionId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        AbstractC10379bz0.m10865q(product, "product");
        Request reportTransactionWithVariationRequest = this.mainRequestFactory.reportTransactionWithVariationRequest(transactionId, variationId, purchase, product);
        Response<ValidationResult> newCall = this.httpClient.newCall(reportTransactionWithVariationRequest, ValidationResult.class);
        ValidationResult.SideError sideError = (ValidationResult.SideError) AbstractC8207tz.m34797S0(newCall.getData().getErrors());
        if (sideError == null) {
            return newCall;
        }
        String message = sideError.getMessage();
        if (message == null) {
            message = "";
        }
        throw new Response.Error(null, message, AdaptyErrorCode.BAD_REQUEST, null, reportTransactionWithVariationRequest, 9, null);
    }

    public final Response<ProfileDto> restorePurchases(List<RestoreProductInfo> purchases) {
        AbstractC10379bz0.m10865q(purchases, "purchases");
        return this.httpClient.newCall(this.mainRequestFactory.restorePurchasesRequest(purchases), ProfileDto.class);
    }

    public final void setIntegrationIdentifiers(Map<String, String> keyValues) {
        AbstractC10379bz0.m10865q(keyValues, "keyValues");
        this.httpClient.newCall(this.mainRequestFactory.setIntegrationIdentifiersRequest(keyValues), Object.class);
    }

    public final void setVariationId(String transactionId, String variationId) {
        AbstractC10379bz0.m10865q(transactionId, "transactionId");
        AbstractC10379bz0.m10865q(variationId, "variationId");
        this.httpClient.newCall(this.mainRequestFactory.setVariationIdRequest(transactionId, variationId), Object.class);
    }

    public final Response<ProfileDto> updateAttribution(AttributionData attributionData) {
        AbstractC10379bz0.m10865q(attributionData, "attributionData");
        return this.httpClient.newCall(this.mainRequestFactory.updateAttributionRequest(attributionData), ProfileDto.class);
    }

    public final Response<ProfileDto> updateProfile(AdaptyProfileParameters params, InstallationMeta installationMeta, String ipv4Address) {
        return this.httpClient.newCall(this.mainRequestFactory.updateProfileRequest(params, installationMeta, ipv4Address), ProfileDto.class);
    }

    public final Response<ValidationResult> validatePurchase(ValidateReceiptRequest validateData, Purchase purchase) {
        AbstractC10379bz0.m10865q(validateData, "validateData");
        Request validatePurchaseRequest = this.mainRequestFactory.validatePurchaseRequest(validateData, purchase);
        Response<ValidationResult> newCall = this.httpClient.newCall(validatePurchaseRequest, ValidationResult.class);
        ValidationResult.SideError sideError = (ValidationResult.SideError) AbstractC8207tz.m34797S0(newCall.getData().getErrors());
        if (sideError == null) {
            return newCall;
        }
        String message = sideError.getMessage();
        if (message == null) {
            message = "";
        }
        throw new Response.Error(null, message, AdaptyErrorCode.BAD_REQUEST, null, validatePurchaseRequest, 9, null);
    }
}
