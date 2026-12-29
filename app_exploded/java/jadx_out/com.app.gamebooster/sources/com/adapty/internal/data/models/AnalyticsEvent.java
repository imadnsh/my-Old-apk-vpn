package com.adapty.internal.data.models;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.data.models.PurchaseResult;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.adapty.utils.TransactionInfo;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C3415H2;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13186t92;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C12994s00;
import p000.E12;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u0000 %2\u00020\u0001:\t#$%&'()*+BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010 \u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000e¨\u0006,"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent;", "", "eventId", "", C5126m4.i.f35978m0, "profileId", "sessionId", "deviceId", "createdAt", "platform", C5266r2.f37146d, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCreatedAt", "()Ljava/lang/String;", "getDeviceId", "getEventId", "getEventName", "isSystemLog", "", "()Z", MediationMetaData.KEY_ORDINAL, "", "getOrdinal", "()J", "setOrdinal", "(J)V", "getOther", "()Ljava/util/Map;", "getPlatform", "getProfileId", "getSessionId", "equals", "hashCode", "", "BackendAPIRequestData", "BackendAPIResponseData", "Companion", "CustomData", "GoogleAPIRequestData", "GoogleAPIResponseData", "InternalEventData", "SDKMethodRequestData", "SDKMethodResponseData", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnalyticsEvent {
    public static final String CUSTOM_DATA = "custom_data";
    public static final int RETAIN_LIMIT = 500;
    public static final int SEND_LIMIT = 500;
    public static final String SYSTEM_LOG = "system_log";
    private final String createdAt;
    private final String deviceId;
    private final String eventId;
    private final String eventName;
    private long ordinal;
    private final Map<String, Object> other;
    private final String platform;
    private final String profileId;
    private final String sessionId;

    @Metadata(m32049d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001: \u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001 %&'()*+,-./0123456789:;<=>?@ABCD¨\u0006E"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "methodName", "", "(Ljava/lang/String;)V", "CreateProfile", "GetCrossPlacementInfo", "GetFallbackFlow", "GetFallbackFlowBuilder", "GetFallbackFlowVariations", "GetFallbackOnboarding", "GetFallbackOnboardingVariations", "GetFallbackPaywall", "GetFallbackPaywallBuilder", "GetFallbackPaywallVariations", "GetFlow", "GetFlowBuilder", "GetFlowVariations", "GetNetConfig", "GetOnboarding", "GetOnboardingVariations", "GetPaywall", "GetPaywallBuilder", "GetPaywallVariations", "GetProducts", "GetProfile", "GetUntargetedFlowVariations", "GetUntargetedOnboardingVariations", "GetUntargetedPaywallVariations", "RegisterInstall", "ReportTransaction", "Restore", "SetAttribution", "SetIntegrationId", "SetVariationId", "UpdateProfile", "Validate", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class BackendAPIRequestData extends CustomData {

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "hasCustomerUserId", "", "methodName", "", "(ZLjava/lang/String;)V", "getHasCustomerUserId", "()Z", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class CreateProfile extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final boolean hasCustomerUserId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile;", "hasCustomerUserId", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final CreateProfile create(boolean hasCustomerUserId) {
                    return new CreateProfile(hasCustomerUserId, "create_profile", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ CreateProfile(boolean z, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, str);
            }

            public final boolean getHasCustomerUserId() {
                return this.hasCustomerUserId;
            }

            private CreateProfile(boolean z, String str) {
                super(str, null);
                this.hasCustomerUserId = z;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetCrossPlacementInfo extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetCrossPlacementInfo create() {
                    return new GetCrossPlacementInfo("get_cross_placement_state", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetCrossPlacementInfo(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private GetCrossPlacementInfo(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackFlow extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow;", "apiPrefix", "", "placementId", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackFlow create(String apiPrefix, String placementId, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetFallbackFlow(apiPrefix, placementId, variationId, "get_fallback_flow", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackFlow(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetFallbackFlow(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.variationId = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "flowId", "", "viewConfigurationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlowId", "()Ljava/lang/String;", "getViewConfigurationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackFlowBuilder extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String flowId;
            private final String viewConfigurationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder;", "flowId", "", "viewConfigurationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackFlowBuilder create(String flowId, String viewConfigurationId) {
                    AbstractC10379bz0.m10865q(flowId, "flowId");
                    AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
                    return new GetFallbackFlowBuilder(flowId, viewConfigurationId, "get_fallback_flow_builder", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackFlowBuilder(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getFlowId() {
                return this.flowId;
            }

            public final String getViewConfigurationId() {
                return this.viewConfigurationId;
            }

            private GetFallbackFlowBuilder(String str, String str2, String str3) {
                super(str3, null);
                this.flowId = str;
                this.viewConfigurationId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackFlowVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations;", "apiPrefix", "", "placementId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackFlowVariations create(String apiPrefix, String placementId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    return new GetFallbackFlowVariations(apiPrefix, placementId, "get_fallback_flow_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackFlowVariations(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetFallbackFlowVariations(String str, String str2, String str3) {
                super(str3, null);
                this.apiPrefix = str;
                this.placementId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackOnboarding extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackOnboarding create(String apiPrefix, String placementId, String languageCode, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetFallbackOnboarding(apiPrefix, placementId, languageCode, variationId, "get_fallback_onboarding", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackOnboarding(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetFallbackOnboarding(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
                this.variationId = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackOnboardingVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackOnboardingVariations create(String apiPrefix, String placementId, String languageCode) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    return new GetFallbackOnboardingVariations(apiPrefix, placementId, languageCode, "get_fallback_onboarding_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackOnboardingVariations(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetFallbackOnboardingVariations(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackPaywall extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackPaywall create(String apiPrefix, String placementId, String languageCode, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetFallbackPaywall(apiPrefix, placementId, languageCode, variationId, "get_fallback_paywall", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackPaywall(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetFallbackPaywall(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
                this.variationId = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "paywallInstanceId", "builderVersion", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getBuilderVersion", "getLanguageCode", "getPaywallInstanceId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackPaywallBuilder extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String builderVersion;
            private final String languageCode;
            private final String paywallInstanceId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder;", "apiPrefix", "", "paywallInstanceId", "builderVersion", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackPaywallBuilder create(String apiPrefix, String paywallInstanceId, String builderVersion, String languageCode) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(paywallInstanceId, "paywallInstanceId");
                    AbstractC10379bz0.m10865q(builderVersion, "builderVersion");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    return new GetFallbackPaywallBuilder(apiPrefix, paywallInstanceId, builderVersion, languageCode, "get_fallback_paywall_builder", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackPaywallBuilder(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getBuilderVersion() {
                return this.builderVersion;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPaywallInstanceId() {
                return this.paywallInstanceId;
            }

            private GetFallbackPaywallBuilder(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.paywallInstanceId = str2;
                this.builderVersion = str3;
                this.languageCode = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFallbackPaywallVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFallbackPaywallVariations create(String apiPrefix, String placementId, String languageCode) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    return new GetFallbackPaywallVariations(apiPrefix, placementId, languageCode, "get_fallback_paywall_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFallbackPaywallVariations(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetFallbackPaywallVariations(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFlow extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow;", "apiPrefix", "", "placementId", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFlow create(String apiPrefix, String placementId, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetFlow(apiPrefix, placementId, variationId, AdaptyCallHandler.GET_FLOW, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFlow(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetFlow(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.variationId = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "flowId", "", "viewConfigurationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlowId", "()Ljava/lang/String;", "getViewConfigurationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFlowBuilder extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String flowId;
            private final String viewConfigurationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder;", "flowId", "", "viewConfigurationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFlowBuilder create(String flowId, String viewConfigurationId) {
                    AbstractC10379bz0.m10865q(flowId, "flowId");
                    AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
                    return new GetFlowBuilder(flowId, viewConfigurationId, "get_flow_builder", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFlowBuilder(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getFlowId() {
                return this.flowId;
            }

            public final String getViewConfigurationId() {
                return this.viewConfigurationId;
            }

            private GetFlowBuilder(String str, String str2, String str3) {
                super(str3, null);
                this.flowId = str;
                this.viewConfigurationId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "segmentId", "md5", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getMd5", "getPlacementId", "getSegmentId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFlowVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String md5;
            private final String placementId;
            private final String segmentId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations;", "apiPrefix", "", "placementId", "segmentId", "md5", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFlowVariations create(String apiPrefix, String placementId, String segmentId, String md5) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(segmentId, "segmentId");
                    AbstractC10379bz0.m10865q(md5, "md5");
                    return new GetFlowVariations(apiPrefix, placementId, segmentId, md5, "get_flow_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFlowVariations(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getMd5() {
                return this.md5;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getSegmentId() {
                return this.segmentId;
            }

            private GetFlowVariations(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.segmentId = str3;
                this.md5 = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetNetConfig extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetNetConfig create() {
                    return new GetNetConfig("get_net_config", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetNetConfig(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private GetNetConfig(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "locale", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLocale", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetOnboarding extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String locale;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding;", "apiPrefix", "", "placementId", "locale", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetOnboarding create(String apiPrefix, String placementId, String locale, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(locale, "locale");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetOnboarding(apiPrefix, placementId, locale, variationId, AdaptyCallHandler.GET_ONBOARDING, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetOnboarding(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetOnboarding(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.locale = str3;
                this.variationId = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "locale", "segmentId", "md5", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLocale", "getMd5", "getPlacementId", "getSegmentId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetOnboardingVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String locale;
            private final String md5;
            private final String placementId;
            private final String segmentId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations;", "apiPrefix", "", "placementId", "locale", "segmentId", "md5", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetOnboardingVariations create(String apiPrefix, String placementId, String locale, String segmentId, String md5) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(locale, "locale");
                    AbstractC10379bz0.m10865q(segmentId, "segmentId");
                    AbstractC10379bz0.m10865q(md5, "md5");
                    return new GetOnboardingVariations(apiPrefix, placementId, locale, segmentId, md5, "get_onboarding_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetOnboardingVariations(String str, String str2, String str3, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5, str6);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getMd5() {
                return this.md5;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getSegmentId() {
                return this.segmentId;
            }

            private GetOnboardingVariations(String str, String str2, String str3, String str4, String str5, String str6) {
                super(str6, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.locale = str3;
                this.segmentId = str4;
                this.md5 = str5;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "locale", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLocale", "getPlacementId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetPaywall extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String locale;
            private final String placementId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall;", "apiPrefix", "", "placementId", "locale", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetPaywall create(String apiPrefix, String placementId, String locale, String variationId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(locale, "locale");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetPaywall(apiPrefix, placementId, locale, variationId, "get_paywall", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetPaywall(String str, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetPaywall(String str, String str2, String str3, String str4, String str5) {
                super(str5, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.locale = str3;
                this.variationId = str4;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "variationId", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getVariationId", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetPaywallBuilder extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder;", "variationId", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetPaywallBuilder create(String variationId) {
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new GetPaywallBuilder(variationId, "get_paywall_builder", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetPaywallBuilder(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private GetPaywallBuilder(String str, String str2) {
                super(str2, null);
                this.variationId = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "locale", "segmentId", "md5", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLocale", "getMd5", "getPlacementId", "getSegmentId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetPaywallVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String locale;
            private final String md5;
            private final String placementId;
            private final String segmentId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations;", "apiPrefix", "", "placementId", "locale", "segmentId", "md5", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetPaywallVariations create(String apiPrefix, String placementId, String locale, String segmentId, String md5) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(locale, "locale");
                    AbstractC10379bz0.m10865q(segmentId, "segmentId");
                    AbstractC10379bz0.m10865q(md5, "md5");
                    return new GetPaywallVariations(apiPrefix, placementId, locale, segmentId, md5, "get_paywall_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetPaywallVariations(String str, String str2, String str3, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5, str6);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getMd5() {
                return this.md5;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            public final String getSegmentId() {
                return this.segmentId;
            }

            private GetPaywallVariations(String str, String str2, String str3, String str4, String str5, String str6) {
                super(str6, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.locale = str3;
                this.segmentId = str4;
                this.md5 = str5;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetProducts extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetProducts create() {
                    return new GetProducts("get_products", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetProducts(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private GetProducts(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetProfile extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetProfile create() {
                    return new GetProfile(AdaptyCallHandler.GET_PROFILE, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetProfile(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private GetProfile(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetUntargetedFlowVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations;", "apiPrefix", "", "placementId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetUntargetedFlowVariations create(String apiPrefix, String placementId) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    return new GetUntargetedFlowVariations(apiPrefix, placementId, "get_untargeted_flow_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetUntargetedFlowVariations(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetUntargetedFlowVariations(String str, String str2, String str3) {
                super(str3, null);
                this.apiPrefix = str;
                this.placementId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetUntargetedOnboardingVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetUntargetedOnboardingVariations create(String apiPrefix, String placementId, String languageCode) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    return new GetUntargetedOnboardingVariations(apiPrefix, placementId, languageCode, "get_untargeted_onboarding_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetUntargetedOnboardingVariations(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetUntargetedOnboardingVariations(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiPrefix", "()Ljava/lang/String;", "getLanguageCode", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetUntargetedPaywallVariations extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String apiPrefix;
            private final String languageCode;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations;", "apiPrefix", "", "placementId", RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetUntargetedPaywallVariations create(String apiPrefix, String placementId, String languageCode) {
                    AbstractC10379bz0.m10865q(apiPrefix, "apiPrefix");
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(languageCode, RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE);
                    return new GetUntargetedPaywallVariations(apiPrefix, placementId, languageCode, "get_untargeted_paywall_variations", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetUntargetedPaywallVariations(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getApiPrefix() {
                return this.apiPrefix;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetUntargetedPaywallVariations(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.apiPrefix = str;
                this.placementId = str2;
                this.languageCode = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB#\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "retryAttempt", "", "maxRetries", "methodName", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getMaxRetries", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRetryAttempt", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class RegisterInstall extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Long maxRetries;
            private final Long retryAttempt;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall;", "retryAttempt", "", "maxRetries", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final RegisterInstall create(long retryAttempt, long maxRetries) {
                    Long valueOf = Long.valueOf(retryAttempt);
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    if (retryAttempt <= 0) {
                        valueOf = null;
                    }
                    Long valueOf2 = Long.valueOf(maxRetries);
                    if (retryAttempt <= 0) {
                        valueOf2 = null;
                    }
                    return new RegisterInstall(valueOf, valueOf2, "register_install", defaultConstructorMarker);
                }

                private Companion() {
                }
            }

            public /* synthetic */ RegisterInstall(Long l, Long l2, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(l, l2, str);
            }

            public final Long getMaxRetries() {
                return this.maxRetries;
            }

            public final Long getRetryAttempt() {
                return this.retryAttempt;
            }

            private RegisterInstall(Long l, Long l2, String str) {
                super(str, null);
                this.retryAttempt = l;
                this.maxRetries = l2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "transaction", "", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransaction", "()Ljava/lang/String;", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ReportTransaction extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String transaction;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction;", "transactionId", "", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final ReportTransaction create(String transactionId, String variationId) {
                    AbstractC10379bz0.m10865q(transactionId, "transactionId");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new ReportTransaction(transactionId, variationId, AdaptyCallHandler.REPORT_TRANSACTION, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ ReportTransaction(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getTransaction() {
                return this.transaction;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private ReportTransaction(String str, String str2, String str3) {
                super(str3, null);
                this.transaction = str;
                this.variationId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u001d\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "productIds", "", "", "methodName", "(Ljava/util/List;Ljava/lang/String;)V", "getProductIds", "()Ljava/util/List;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Restore extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final List<String> productIds;

            @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore;", "purchases", "", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Restore create(List<RestoreProductInfo> purchases) {
                    AbstractC10379bz0.m10865q(purchases, "purchases");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = purchases.iterator();
                    while (it.hasNext()) {
                        String productId = ((RestoreProductInfo) it.next()).getProductId();
                        if (productId != null) {
                            arrayList.add(productId);
                        }
                    }
                    return new Restore(arrayList, AdaptyCallHandler.RESTORE_PURCHASES, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Restore(List list, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str);
            }

            public final List<String> getProductIds() {
                return this.productIds;
            }

            private Restore(List<String> list, String str) {
                super(str, null);
                this.productIds = list;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "source", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class SetAttribution extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String source;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution;", "attributionData", "Lcom/adapty/internal/data/models/AttributionData;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final SetAttribution create(AttributionData attributionData) {
                    AbstractC10379bz0.m10865q(attributionData, "attributionData");
                    return new SetAttribution(attributionData.getSource(), "set_attribution", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ SetAttribution(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getSource() {
                return this.source;
            }

            private SetAttribution(String str, String str2) {
                super(str2, null);
                this.source = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB#\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "data", "", "", "methodName", "(Ljava/util/Map;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class SetIntegrationId extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, String> data;

            @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId;", "data", "", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final SetIntegrationId create(Map<String, String> data) {
                    AbstractC10379bz0.m10865q(data, "data");
                    return new SetIntegrationId(data, "set_integration_identifier", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ SetIntegrationId(Map map, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(map, str);
            }

            public final Map<String, String> getData() {
                return this.data;
            }

            private SetIntegrationId(Map<String, String> map, String str) {
                super(str, null);
                this.data = map;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "transaction", "", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransaction", "()Ljava/lang/String;", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class SetVariationId extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String transaction;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId;", "transactionId", "", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final SetVariationId create(String transactionId, String variationId) {
                    AbstractC10379bz0.m10865q(transactionId, "transactionId");
                    AbstractC10379bz0.m10865q(variationId, "variationId");
                    return new SetVariationId(transactionId, variationId, "set_variation_id", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ SetVariationId(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getTransaction() {
                return this.transaction;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private SetVariationId(String str, String str2, String str3) {
                super(str3, null);
                this.transaction = str;
                this.variationId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class UpdateProfile extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final UpdateProfile create() {
                    return new UpdateProfile(AdaptyCallHandler.UPDATE_PROFILE, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ UpdateProfile(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private UpdateProfile(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "basePlanId", "offerId", "transactionId", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBasePlanId", "()Ljava/lang/String;", "getOfferId", "getProductId", "getTransactionId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Validate extends BackendAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String basePlanId;
            private final String offerId;
            private final String productId;
            private final String transactionId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate;", "validateData", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Validate create(ValidateReceiptRequest validateData, Purchase purchase) {
                    AbstractC10379bz0.m10865q(validateData, "validateData");
                    return new Validate(validateData.getVendorProductId(), validateData.getBasePlanId(), validateData.getOfferId(), purchase != null ? purchase.getOrderId() : null, validateData.getVariationId(), "validate_transaction", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Validate(String str, String str2, String str3, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5, str6);
            }

            public final String getBasePlanId() {
                return this.basePlanId;
            }

            public final String getOfferId() {
                return this.offerId;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getTransactionId() {
                return this.transactionId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private Validate(String str, String str2, String str3, String str4, String str5, String str6) {
                super(str6, null);
                this.productId = str;
                this.basePlanId = str2;
                this.offerId = str3;
                this.transactionId = str4;
                this.variationId = str5;
            }
        }

        public /* synthetic */ BackendAPIRequestData(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private BackendAPIRequestData(String str) {
            super(AbstractC8323vk.m35202m(CustomData.API_REQUEST_PREFIX, str), null, 0 == true ? 1 : 0);
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013BI\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIResponseData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "apiRequestId", "", C5126m4.i.f35978m0, "flowId", "headers", "", "success", "", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;)V", "getApiRequestId", "()Ljava/lang/String;", "getError", "getHeaders", "()Ljava/util/Map;", "getSuccess", "()Z", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class BackendAPIResponseData extends CustomData {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String apiRequestId;
        private final String error;
        private final Map<String, String> headers;
        private final boolean success;

        @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ6\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\bJD\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIResponseData$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIResponseData;", "apiRequestId", "", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "error", "", "headers", "", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ BackendAPIResponseData create$default(Companion companion, String str, Map map, BackendAPIRequestData backendAPIRequestData, Throwable th, int i, Object obj) {
                if ((i & 8) != 0) {
                    th = null;
                }
                return companion.create(str, map, backendAPIRequestData, th);
            }

            public final BackendAPIResponseData create(String apiRequestId, Map<String, ? extends List<String>> headers, BackendAPIRequestData paired) {
                AbstractC10379bz0.m10865q(apiRequestId, "apiRequestId");
                AbstractC10379bz0.m10865q(paired, "paired");
                return create(apiRequestId, headers, paired, null);
            }

            private Companion() {
            }

            public final BackendAPIResponseData create(String apiRequestId, BackendAPIRequestData paired, Throwable error) {
                AbstractC10379bz0.m10865q(apiRequestId, "apiRequestId");
                AbstractC10379bz0.m10865q(paired, "paired");
                AbstractC10379bz0.m10865q(error, "error");
                return create(apiRequestId, null, paired, error);
            }

            private final BackendAPIResponseData create(String apiRequestId, Map<String, ? extends List<String>> headers, BackendAPIRequestData paired, Throwable error) {
                String message;
                String str;
                String m1732s0 = E12.m1732s0(paired.getEventName(), CustomData.API_REQUEST_PREFIX, CustomData.API_RESPONSE_PREFIX);
                String sdkFlowId = paired.getSdkFlowId();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (headers != null) {
                    for (Map.Entry<String, ? extends List<String>> entry : headers.entrySet()) {
                        String key = entry.getKey();
                        List<String> value = entry.getValue();
                        if (key != null) {
                            if (!E12.m1724k0(key, "Cache-Status", true)) {
                                key = null;
                            }
                            if (key != null && value != null && (str = (String) AbstractC8207tz.m34797S0(value)) != null) {
                                linkedHashMap.put(key, str);
                            }
                        }
                    }
                }
                return new BackendAPIResponseData(apiRequestId, m1732s0, sdkFlowId, !linkedHashMap.isEmpty() ? linkedHashMap : null, error == null, (error == null || (message = error.getMessage()) == null) ? error != null ? error.getLocalizedMessage() : null : message, null);
            }
        }

        public /* synthetic */ BackendAPIResponseData(String str, String str2, String str3, Map map, boolean z, String str4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, map, z, str4);
        }

        public final String getApiRequestId() {
            return this.apiRequestId;
        }

        public final String getError() {
            return this.error;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        private BackendAPIResponseData(String str, String str2, String str3, Map<String, String> map, boolean z, String str4) {
            super(str2, str3, null);
            this.apiRequestId = str;
            this.headers = map;
            this.success = z;
            this.error = str4;
        }
    }

    @Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR(\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "", "", C5126m4.i.f35978m0, "flowId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "LTi2;", "resetFlowId", "()V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "<set-?>", "sdkFlowId", "getSdkFlowId", "Companion", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIResponseData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodResponseData;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class CustomData {
        public static final String API_REQUEST_PREFIX = "api_request_";
        public static final String API_RESPONSE_PREFIX = "api_response_";
        public static final String GOOGLE_REQUEST_PREFIX = "google_request_";
        public static final String GOOGLE_RESPONSE_PREFIX = "google_response_";
        public static final String INTERNAL_PREFIX = "internal_";
        public static final String SDK_REQUEST_PREFIX = "sdk_request_";
        public static final String SDK_RESPONSE_PREFIX = "sdk_response_";
        private final String eventName;
        private String sdkFlowId;

        public /* synthetic */ CustomData(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final String getSdkFlowId() {
            return this.sdkFlowId;
        }

        public final void resetFlowId() {
            this.sdkFlowId = UUID.randomUUID().toString();
        }

        private CustomData(String str, String str2) {
            this.eventName = str;
            this.sdkFlowId = str2;
        }
    }

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "methodName", "", "(Ljava/lang/String;)V", "AcknowledgePurchase", "ConsumePurchase", "MakePurchase", "QueryActivePurchases", "QueryProductDetails", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$ConsumePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryActivePurchases;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryProductDetails;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class GoogleAPIRequestData extends CustomData {

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class AcknowledgePurchase extends GoogleAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String productId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final AcknowledgePurchase create(Purchase purchase) {
                    AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
                    List<String> products = purchase.getProducts();
                    AbstractC10379bz0.m10864p(products, "purchase.products");
                    String str = (String) AbstractC8207tz.m34797S0(products);
                    if (str == null) {
                        str = "";
                    }
                    return new AcknowledgePurchase(str, "acknowledge_purchase", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ AcknowledgePurchase(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getProductId() {
                return this.productId;
            }

            private AcknowledgePurchase(String str, String str2) {
                super(str2, null);
                this.productId = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$ConsumePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ConsumePurchase extends GoogleAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String productId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$ConsumePurchase$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$ConsumePurchase;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final ConsumePurchase create(Purchase purchase) {
                    AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
                    List<String> products = purchase.getProducts();
                    AbstractC10379bz0.m10864p(products, "purchase.products");
                    String str = (String) AbstractC8207tz.m34797S0(products);
                    if (str == null) {
                        str = "";
                    }
                    return new ConsumePurchase(str, "consume_purchase", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ ConsumePurchase(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getProductId() {
                return this.productId;
            }

            private ConsumePurchase(String str, String str2) {
                super(str2, null);
                this.productId = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", C5126m4.i.f35977m, "basePlanId", "offerId", "oldSubVendorProductId", "replacementMode", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBasePlanId", "()Ljava/lang/String;", "getOfferId", "getOldSubVendorProductId", "getProductId", "getProductType", "getReplacementMode", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class MakePurchase extends GoogleAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String basePlanId;
            private final String offerId;
            private final String oldSubVendorProductId;
            private final String productId;
            private final String productType;
            private final String replacementMode;

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;", "purchaseableProduct", "Lcom/adapty/internal/domain/models/PurchaseableProduct;", "subscriptionUpdateParams", "Lcom/adapty/models/AdaptySubscriptionUpdateParameters;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final MakePurchase create(PurchaseableProduct purchaseableProduct, AdaptySubscriptionUpdateParameters subscriptionUpdateParams) {
                    AdaptySubscriptionUpdateParameters.ReplacementMode replacementMode;
                    AbstractC10379bz0.m10865q(purchaseableProduct, "purchaseableProduct");
                    String vendorProductId = purchaseableProduct.getVendorProductId();
                    String type = purchaseableProduct.getType();
                    ProductDetails.SubscriptionOfferDetails currentOfferDetails = purchaseableProduct.getCurrentOfferDetails();
                    String str = null;
                    String basePlanId = currentOfferDetails != null ? currentOfferDetails.getBasePlanId() : null;
                    ProductDetails.SubscriptionOfferDetails currentOfferDetails2 = purchaseableProduct.getCurrentOfferDetails();
                    String offerId = currentOfferDetails2 != null ? currentOfferDetails2.getOfferId() : null;
                    String oldSubVendorProductId = subscriptionUpdateParams != null ? subscriptionUpdateParams.getOldSubVendorProductId() : null;
                    if (subscriptionUpdateParams != null && (replacementMode = subscriptionUpdateParams.getReplacementMode()) != null) {
                        str = replacementMode.name();
                    }
                    return new MakePurchase(vendorProductId, type, basePlanId, offerId, oldSubVendorProductId, str, AdaptyCallHandler.MAKE_PURCHASE, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ MakePurchase(String str, String str2, String str3, String str4, String str5, String str6, String str7, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, str5, str6, str7);
            }

            public final String getBasePlanId() {
                return this.basePlanId;
            }

            public final String getOfferId() {
                return this.offerId;
            }

            public final String getOldSubVendorProductId() {
                return this.oldSubVendorProductId;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getProductType() {
                return this.productType;
            }

            public final String getReplacementMode() {
                return this.replacementMode;
            }

            private MakePurchase(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                super(str7, null);
                this.productId = str;
                this.productType = str2;
                this.basePlanId = str3;
                this.offerId = str4;
                this.oldSubVendorProductId = str5;
                this.replacementMode = str6;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryActivePurchases;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "googleProductType", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getGoogleProductType", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class QueryActivePurchases extends GoogleAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String googleProductType;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryActivePurchases$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryActivePurchases;", "googleProductType", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final QueryActivePurchases create(String googleProductType) {
                    AbstractC10379bz0.m10865q(googleProductType, "googleProductType");
                    return new QueryActivePurchases(googleProductType, "query_active_purchases", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ QueryActivePurchases(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getGoogleProductType() {
                return this.googleProductType;
            }

            private QueryActivePurchases(String str, String str2) {
                super(str2, null);
                this.googleProductType = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \f2\u00020\u0001:\u0001\fB%\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryProductDetails;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "productIds", "", "", "googleProductType", "methodName", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGoogleProductType", "()Ljava/lang/String;", "getProductIds", "()Ljava/util/List;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class QueryProductDetails extends GoogleAPIRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String googleProductType;
            private final List<String> productIds;

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryProductDetails$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryProductDetails;", "productIds", "", "", "googleProductType", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final QueryProductDetails create(List<String> productIds, String googleProductType) {
                    AbstractC10379bz0.m10865q(productIds, "productIds");
                    AbstractC10379bz0.m10865q(googleProductType, "googleProductType");
                    return new QueryProductDetails(productIds, googleProductType, "query_product_details", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ QueryProductDetails(List list, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, str2);
            }

            public final String getGoogleProductType() {
                return this.googleProductType;
            }

            public final List<String> getProductIds() {
                return this.productIds;
            }

            private QueryProductDetails(List<String> list, String str, String str2) {
                super(str2, null);
                this.productIds = list;
                this.googleProductType = str;
            }
        }

        public /* synthetic */ GoogleAPIRequestData(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private GoogleAPIRequestData(String str) {
            super(AbstractC8323vk.m35202m(CustomData.GOOGLE_REQUEST_PREFIX, str), UUID.randomUUID().toString(), null);
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", C5126m4.i.f35978m0, "", "flowId", "success", "", "error", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getError", "()Ljava/lang/String;", "getSuccess", "()Z", "Basic", "Companion", "MakePurchase", "QueryActivePurchases", "QueryProductDetails", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryActivePurchases;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryProductDetails;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class GoogleAPIResponseData extends CustomData {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String error;
        private final boolean success;

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", C5126m4.i.f35978m0, "", "flowId", "success", "", "error", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Basic extends GoogleAPIResponseData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "error", "Lcom/adapty/errors/AdaptyError;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Basic create(GoogleAPIRequestData paired, AdaptyError error) {
                    AbstractC10379bz0.m10865q(paired, "paired");
                    return new Basic(E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), error == null, error != null ? error.getMessage() : null, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Basic(String str, String str2, boolean z, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, z, str3);
            }

            private Basic(String str, String str2, boolean z, String str3) {
                super(str, str2, z, str3, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;", "error", "Lcom/adapty/errors/AdaptyError;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ Basic create$default(Companion companion, GoogleAPIRequestData googleAPIRequestData, AdaptyError adaptyError, int i, Object obj) {
                if ((i & 2) != 0) {
                    adaptyError = null;
                }
                return companion.create(googleAPIRequestData, adaptyError);
            }

            public final Basic create(GoogleAPIRequestData paired, AdaptyError error) {
                AbstractC10379bz0.m10865q(paired, "paired");
                return Basic.INSTANCE.create(paired, error);
            }

            private Companion() {
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", "state", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, C5126m4.i.f35978m0, "flowId", "success", "", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getState", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class MakePurchase extends GoogleAPIResponseData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String productId;
            private final String state;

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$MakePurchase$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$MakePurchase;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;", "purchaseResult", "Lcom/adapty/internal/data/models/PurchaseResult;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final MakePurchase create(GoogleAPIRequestData.MakePurchase paired, PurchaseResult purchaseResult) {
                    String str;
                    String str2;
                    boolean z;
                    String str3;
                    AbstractC10379bz0.m10865q(paired, "paired");
                    AbstractC10379bz0.m10865q(purchaseResult, "purchaseResult");
                    if (purchaseResult instanceof PurchaseResult.Canceled) {
                        str = "canceled";
                        z = true;
                        str3 = null;
                        str2 = null;
                    } else if (purchaseResult instanceof PurchaseResult.Success) {
                        PurchaseResult.Success success = (PurchaseResult.Success) purchaseResult;
                        String name = success.getState().name();
                        Locale locale = Locale.ENGLISH;
                        String m35723i = AbstractC8432xM.m35723i(locale, "ENGLISH", name, locale, "this as java.lang.String).toLowerCase(locale)");
                        str3 = success.getProductId();
                        str = m35723i;
                        z = true;
                        str2 = null;
                    } else {
                        if (!(purchaseResult instanceof PurchaseResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        AdaptyError error = ((PurchaseResult.Error) purchaseResult).getError();
                        String message = error.getMessage();
                        if (message == null || message.length() == 0) {
                            message = null;
                        }
                        if (message == null) {
                            Throwable originalError = error.getOriginalError();
                            message = originalError != null ? originalError.getLocalizedMessage() : null;
                        }
                        str = "failed";
                        str2 = message;
                        z = false;
                        str3 = null;
                    }
                    return new MakePurchase(str, str3, E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), z, str2, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ MakePurchase(String str, String str2, String str3, String str4, boolean z, String str5, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, z, str5);
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getState() {
                return this.state;
            }

            private MakePurchase(String str, String str2, String str3, String str4, boolean z, String str5) {
                super(str3, str4, z, str5, null);
                this.state = str;
                this.productId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB;\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryActivePurchases;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", "productIds", "", "", C5126m4.i.f35978m0, "flowId", "success", "", "error", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getProductIds", "()Ljava/util/List;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class QueryActivePurchases extends GoogleAPIResponseData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final List<String> productIds;

            @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\u0003\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryActivePurchases$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryActivePurchases;", "error", "Lcom/adapty/errors/AdaptyError;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryActivePurchases;", "purchaseList", "", "Lcom/android/billingclient/api/Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final QueryActivePurchases create(AdaptyError error, GoogleAPIRequestData.QueryActivePurchases paired) {
                    AbstractC10379bz0.m10865q(error, "error");
                    AbstractC10379bz0.m10865q(paired, "paired");
                    return new QueryActivePurchases(null, E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), false, error.getMessage(), null);
                }

                private Companion() {
                }

                public final QueryActivePurchases create(List<? extends Purchase> purchaseList, GoogleAPIRequestData.QueryActivePurchases paired) {
                    AbstractC10379bz0.m10865q(paired, "paired");
                    if (purchaseList == null) {
                        purchaseList = C12994s00.f56619a;
                    }
                    List<? extends Purchase> list = purchaseList;
                    ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        List<String> products = ((Purchase) it.next()).getProducts();
                        AbstractC10379bz0.m10864p(products, "it.products");
                        String str = (String) AbstractC8207tz.m34797S0(products);
                        if (str == null) {
                            str = "";
                        }
                        arrayList.add(str);
                    }
                    return new QueryActivePurchases(arrayList, E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), true, null, null);
                }
            }

            public /* synthetic */ QueryActivePurchases(List list, String str, String str2, boolean z, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, str2, z, str3);
            }

            public final List<String> getProductIds() {
                return this.productIds;
            }

            private QueryActivePurchases(List<String> list, String str, String str2, boolean z, String str3) {
                super(str, str2, z, str3, null);
                this.productIds = list;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB;\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryProductDetails;", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;", "productIds", "", "", C5126m4.i.f35978m0, "flowId", "success", "", "error", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getProductIds", "()Ljava/util/List;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class QueryProductDetails extends GoogleAPIResponseData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final List<String> productIds;

            @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\u0003\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryProductDetails$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$QueryProductDetails;", "error", "Lcom/adapty/errors/AdaptyError;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$QueryProductDetails;", "productList", "", "Lcom/android/billingclient/api/ProductDetails;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final QueryProductDetails create(AdaptyError error, GoogleAPIRequestData.QueryProductDetails paired) {
                    AbstractC10379bz0.m10865q(error, "error");
                    AbstractC10379bz0.m10865q(paired, "paired");
                    return new QueryProductDetails(null, E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), false, error.getMessage(), null);
                }

                private Companion() {
                }

                public final QueryProductDetails create(List<ProductDetails> productList, GoogleAPIRequestData.QueryProductDetails paired) {
                    AbstractC10379bz0.m10865q(paired, "paired");
                    if (productList == null) {
                        productList = C12994s00.f56619a;
                    }
                    List<ProductDetails> list = productList;
                    ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String productId = ((ProductDetails) it.next()).getProductId();
                        AbstractC10379bz0.m10864p(productId, "it.productId");
                        arrayList.add(productId);
                    }
                    return new QueryProductDetails(arrayList, E12.m1732s0(paired.getEventName(), CustomData.GOOGLE_REQUEST_PREFIX, CustomData.GOOGLE_RESPONSE_PREFIX), paired.getSdkFlowId(), true, null, null);
                }
            }

            public /* synthetic */ QueryProductDetails(List list, String str, String str2, boolean z, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, str2, z, str3);
            }

            public final List<String> getProductIds() {
                return this.productIds;
            }

            private QueryProductDetails(List<String> list, String str, String str2, boolean z, String str3) {
                super(str, str2, z, str3, null);
                this.productIds = list;
            }
        }

        public /* synthetic */ GoogleAPIResponseData(String str, String str2, boolean z, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, str3);
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        private GoogleAPIResponseData(String str, String str2, boolean z, String str3) {
            super(str, str2, null);
            this.success = z;
            this.error = str3;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", C5126m4.i.f35978m0, "", "error", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class InternalEventData extends CustomData {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String error;

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;", C5126m4.i.f35978m0, "", "error", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ InternalEventData create$default(Companion companion, String str, String str2, int i, Object obj) {
                if ((i & 2) != 0) {
                    str2 = null;
                }
                return companion.create(str, str2);
            }

            public final InternalEventData create(String eventName, String error) {
                AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
                return new InternalEventData(eventName, error, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ InternalEventData(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        public final String getError() {
            return this.error;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private InternalEventData(String str, String str2) {
            super(AbstractC8323vk.m35202m(CustomData.INTERNAL_PREFIX, str), null, 0 == true ? 1 : 0);
            this.error = str2;
        }
    }

    @Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\r\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001\f\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "methodName", "", "(Ljava/lang/String;)V", "Activate", "Basic", "Companion", "GetFlow", "GetOnboarding", "GetPaywall", "GetPaywallProducts", "GetUntargetedOnboarding", "GetUntargetedPaywall", "MakePurchase", "ReportTransaction", "SetIntegrationId", "UpdateAttribution", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Activate;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywallProducts;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$ReportTransaction;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$SetIntegrationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$UpdateAttribution;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class SDKMethodRequestData extends CustomData {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Activate;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "observerMode", "", "ipAddressCollectionDisabled", "hasCustomerUserId", "methodName", "", "(ZZZLjava/lang/String;)V", "getHasCustomerUserId", "()Z", "getIpAddressCollectionDisabled", "getObserverMode", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Activate extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final boolean hasCustomerUserId;
            private final boolean ipAddressCollectionDisabled;
            private final boolean observerMode;

            @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Activate$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Activate;", "observerMode", "", "ipAddressCollectionDisabled", "hasCustomerUserId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Activate create(boolean observerMode, boolean ipAddressCollectionDisabled, boolean hasCustomerUserId) {
                    return new Activate(observerMode, ipAddressCollectionDisabled, hasCustomerUserId, "activate", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Activate(boolean z, boolean z2, boolean z3, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, z2, z3, str);
            }

            public final boolean getHasCustomerUserId() {
                return this.hasCustomerUserId;
            }

            public final boolean getIpAddressCollectionDisabled() {
                return this.ipAddressCollectionDisabled;
            }

            public final boolean getObserverMode() {
                return this.observerMode;
            }

            private Activate(boolean z, boolean z2, boolean z3, String str) {
                super(str, null);
                this.observerMode = z;
                this.ipAddressCollectionDisabled = z2;
                this.hasCustomerUserId = z3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "methodName", "", "(Ljava/lang/String;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Basic extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;", "methodName", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Basic create(String methodName) {
                    AbstractC10379bz0.m10865q(methodName, "methodName");
                    return new Basic(methodName, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Basic(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            private Basic(String str) {
                super(str, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;", "methodName", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Basic create(String methodName) {
                AbstractC10379bz0.m10865q(methodName, "methodName");
                return Basic.INSTANCE.create(methodName);
            }

            private Companion() {
            }
        }

        @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetFlow;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "fetchPolicy", "", "", C3415H2.f28559t, "", "methodName", "(Ljava/lang/String;Ljava/util/Map;DLjava/lang/String;)V", "getFetchPolicy", "()Ljava/util/Map;", "getLoadTimeout", "()D", "getPlacementId", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetFlow extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> fetchPolicy;
            private final double loadTimeout;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetFlow$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetFlow;", "placementId", "", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "loadTimeoutMillis", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetFlow create(String placementId, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeoutMillis) {
                    Map m29437j0;
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
                    if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "reload_revalidating_cache_data");
                    } else if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "return_cache_data_else_load");
                    } else {
                        if (!(fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "return_cache_data_else_load"), new Pair("max_age", Double.valueOf(((AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad) fetchPolicy).getMaxAgeMillis() / 1000.0d)));
                    }
                    return new GetFlow(placementId, m29437j0, loadTimeoutMillis / 1000.0d, AdaptyCallHandler.GET_FLOW, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetFlow(String str, Map map, double d, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, map, d, str2);
            }

            public final Map<String, Object> getFetchPolicy() {
                return this.fetchPolicy;
            }

            public final double getLoadTimeout() {
                return this.loadTimeout;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetFlow(String str, Map<String, ? extends Object> map, double d, String str2) {
                super(str2, null);
                this.placementId = str;
                this.fetchPolicy = map;
                this.loadTimeout = d;
            }
        }

        @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "locale", "fetchPolicy", "", "", C3415H2.f28559t, "", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;DLjava/lang/String;)V", "getFetchPolicy", "()Ljava/util/Map;", "getLoadTimeout", "()D", "getLocale", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetOnboarding extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> fetchPolicy;
            private final double loadTimeout;
            private final String locale;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetOnboarding$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetOnboarding;", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "loadTimeoutMillis", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetOnboarding create(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeoutMillis) {
                    Map m29437j0;
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
                    if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "reload_revalidating_cache_data");
                    } else if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "return_cache_data_else_load");
                    } else {
                        if (!(fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "return_cache_data_else_load"), new Pair("max_age", Double.valueOf(((AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad) fetchPolicy).getMaxAgeMillis() / 1000.0d)));
                    }
                    return new GetOnboarding(placementId, locale, m29437j0, loadTimeoutMillis / 1000.0d, AdaptyCallHandler.GET_ONBOARDING, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetOnboarding(String str, String str2, Map map, double d, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, map, d, str3);
            }

            public final Map<String, Object> getFetchPolicy() {
                return this.fetchPolicy;
            }

            public final double getLoadTimeout() {
                return this.loadTimeout;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetOnboarding(String str, String str2, Map<String, ? extends Object> map, double d, String str3) {
                super(str3, null);
                this.placementId = str;
                this.locale = str2;
                this.fetchPolicy = map;
                this.loadTimeout = d;
            }
        }

        @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "locale", "fetchPolicy", "", "", C3415H2.f28559t, "", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;DLjava/lang/String;)V", "getFetchPolicy", "()Ljava/util/Map;", "getLoadTimeout", "()D", "getLocale", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetPaywall extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> fetchPolicy;
            private final double loadTimeout;
            private final String locale;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywall$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywall;", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "loadTimeoutMillis", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetPaywall create(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeoutMillis) {
                    Map m29437j0;
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
                    if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "reload_revalidating_cache_data");
                    } else if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "return_cache_data_else_load");
                    } else {
                        if (!(fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "return_cache_data_else_load"), new Pair("max_age", Double.valueOf(((AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad) fetchPolicy).getMaxAgeMillis() / 1000.0d)));
                    }
                    return new GetPaywall(placementId, locale, m29437j0, loadTimeoutMillis / 1000.0d, "get_paywall", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetPaywall(String str, String str2, Map map, double d, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, map, d, str3);
            }

            public final Map<String, Object> getFetchPolicy() {
                return this.fetchPolicy;
            }

            public final double getLoadTimeout() {
                return this.loadTimeout;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetPaywall(String str, String str2, Map<String, ? extends Object> map, double d, String str3) {
                super(str3, null);
                this.placementId = str;
                this.locale = str2;
                this.fetchPolicy = map;
                this.loadTimeout = d;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywallProducts;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlacementId", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetPaywallProducts extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywallProducts$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetPaywallProducts;", "placementId", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetPaywallProducts create(String placementId) {
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    return new GetPaywallProducts(placementId, AdaptyCallHandler.GET_PAYWALL_PRODUCTS, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetPaywallProducts(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetPaywallProducts(String str, String str2) {
                super(str2, null);
                this.placementId = str;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedOnboarding;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "locale", "fetchPolicy", "", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getFetchPolicy", "()Ljava/util/Map;", "getLocale", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetUntargetedOnboarding extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> fetchPolicy;
            private final String locale;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedOnboarding$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedOnboarding;", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetUntargetedOnboarding create(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy) {
                    Map m29437j0;
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
                    if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "reload_revalidating_cache_data");
                    } else if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "return_cache_data_else_load");
                    } else {
                        if (!(fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "return_cache_data_else_load"), new Pair("max_age", Double.valueOf(((AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad) fetchPolicy).getMaxAgeMillis() / 1000.0d)));
                    }
                    return new GetUntargetedOnboarding(placementId, locale, m29437j0, "get_untargeted_onboarding", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetUntargetedOnboarding(String str, String str2, Map map, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, map, str3);
            }

            public final Map<String, Object> getFetchPolicy() {
                return this.fetchPolicy;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetUntargetedOnboarding(String str, String str2, Map<String, ? extends Object> map, String str3) {
                super(str3, null);
                this.placementId = str;
                this.locale = str2;
                this.fetchPolicy = map;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedPaywall;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "placementId", "", "locale", "fetchPolicy", "", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getFetchPolicy", "()Ljava/util/Map;", "getLocale", "()Ljava/lang/String;", "getPlacementId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class GetUntargetedPaywall extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, Object> fetchPolicy;
            private final String locale;
            private final String placementId;

            @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedPaywall$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$GetUntargetedPaywall;", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final GetUntargetedPaywall create(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy) {
                    Map m29437j0;
                    AbstractC10379bz0.m10865q(placementId, "placementId");
                    AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
                    if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "reload_revalidating_cache_data");
                    } else if (fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad) {
                        m29437j0 = AbstractC0804Lz.m4599p("type", "return_cache_data_else_load");
                    } else {
                        if (!(fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "return_cache_data_else_load"), new Pair("max_age", Double.valueOf(((AdaptyPlacementFetchPolicy.ReturnCacheDataIfNotExpiredElseLoad) fetchPolicy).getMaxAgeMillis() / 1000.0d)));
                    }
                    return new GetUntargetedPaywall(placementId, locale, m29437j0, "get_untargeted_paywall", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ GetUntargetedPaywall(String str, String str2, Map map, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, map, str3);
            }

            public final Map<String, Object> getFetchPolicy() {
                return this.fetchPolicy;
            }

            public final String getLocale() {
                return this.locale;
            }

            public final String getPlacementId() {
                return this.placementId;
            }

            private GetUntargetedPaywall(String str, String str2, Map<String, ? extends Object> map, String str3) {
                super(str3, null);
                this.placementId = str;
                this.locale = str2;
                this.fetchPolicy = map;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$MakePurchase;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "paywallName", "", "variationId", InAppPurchaseMetaData.KEY_PRODUCT_ID, "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaywallName", "()Ljava/lang/String;", "getProductId", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class MakePurchase extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String paywallName;
            private final String productId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$MakePurchase$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$MakePurchase;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final MakePurchase create(AdaptyPaywallProduct product) {
                    AbstractC10379bz0.m10865q(product, "product");
                    return new MakePurchase(product.getPaywallName(), product.getVariationId(), product.getVendorProductId(), AdaptyCallHandler.MAKE_PURCHASE, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ MakePurchase(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4);
            }

            public final String getPaywallName() {
                return this.paywallName;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private MakePurchase(String str, String str2, String str3, String str4) {
                super(str4, null);
                this.paywallName = str;
                this.variationId = str2;
                this.productId = str3;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$ReportTransaction;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "transactionId", "", "variationId", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransactionId", "()Ljava/lang/String;", "getVariationId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ReportTransaction extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String transactionId;
            private final String variationId;

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$ReportTransaction$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$ReportTransaction;", "transactionInfo", "Lcom/adapty/utils/TransactionInfo;", "variationId", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final ReportTransaction create(TransactionInfo transactionInfo, String variationId) {
                    String orderId;
                    AbstractC10379bz0.m10865q(transactionInfo, "transactionInfo");
                    if (transactionInfo instanceof TransactionInfo.C2348Id) {
                        orderId = ((TransactionInfo.C2348Id) transactionInfo).getTransactionId();
                    } else {
                        if (!(transactionInfo instanceof TransactionInfo.Purchase)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        orderId = ((TransactionInfo.Purchase) transactionInfo).getPurchase().getOrderId();
                        if (orderId == null) {
                            orderId = "";
                        }
                    }
                    return new ReportTransaction(orderId, variationId, AdaptyCallHandler.REPORT_TRANSACTION, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ ReportTransaction(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3);
            }

            public final String getTransactionId() {
                return this.transactionId;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            private ReportTransaction(String str, String str2, String str3) {
                super(str3, null);
                this.transactionId = str;
                this.variationId = str2;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB#\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$SetIntegrationId;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "data", "", "", "methodName", "(Ljava/util/Map;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class SetIntegrationId extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Map<String, String> data;

            @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$SetIntegrationId$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$SetIntegrationId;", "data", "", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final SetIntegrationId create(Map<String, String> data) {
                    AbstractC10379bz0.m10865q(data, "data");
                    return new SetIntegrationId(data, "set_integration_identifier", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ SetIntegrationId(Map map, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(map, str);
            }

            public final Map<String, String> getData() {
                return this.data;
            }

            private SetIntegrationId(Map<String, String> map, String str) {
                super(str, null);
                this.data = map;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$UpdateAttribution;", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "source", "", "methodName", "(Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class UpdateAttribution extends SDKMethodRequestData {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String source;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$UpdateAttribution$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$UpdateAttribution;", "source", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final UpdateAttribution create(String source) {
                    AbstractC10379bz0.m10865q(source, "source");
                    return new UpdateAttribution(source, "update_attribution", null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ UpdateAttribution(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2);
            }

            public final String getSource() {
                return this.source;
            }

            private UpdateAttribution(String str, String str2) {
                super(str2, null);
                this.source = str;
            }
        }

        public /* synthetic */ SDKMethodRequestData(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private SDKMethodRequestData(String str) {
            super(AbstractC8323vk.m35202m(CustomData.SDK_REQUEST_PREFIX, str), UUID.randomUUID().toString(), null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0001\rB+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodResponseData;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", C5126m4.i.f35978m0, "", "flowId", "success", "", "error", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getError", "()Ljava/lang/String;", "getSuccess", "()Z", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SDKMethodResponseData extends CustomData {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String error;
        private final boolean success;

        @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodResponseData$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodResponseData;", "paired", "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;", "error", "Lcom/adapty/errors/AdaptyError;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ SDKMethodResponseData create$default(Companion companion, SDKMethodRequestData sDKMethodRequestData, AdaptyError adaptyError, int i, Object obj) {
                if ((i & 2) != 0) {
                    adaptyError = null;
                }
                return companion.create(sDKMethodRequestData, adaptyError);
            }

            public final SDKMethodResponseData create(SDKMethodRequestData paired, AdaptyError error) {
                String localizedMessage;
                AbstractC10379bz0.m10865q(paired, "paired");
                String m1732s0 = E12.m1732s0(paired.getEventName(), CustomData.SDK_REQUEST_PREFIX, CustomData.SDK_RESPONSE_PREFIX);
                String sdkFlowId = paired.getSdkFlowId();
                boolean z = error == null;
                if (error == null || (localizedMessage = error.getMessage()) == null) {
                    localizedMessage = error != null ? error.getLocalizedMessage() : null;
                }
                return new SDKMethodResponseData(m1732s0, sdkFlowId, z, localizedMessage, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ SDKMethodResponseData(String str, String str2, boolean z, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, str3);
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        private SDKMethodResponseData(String str, String str2, boolean z, String str3) {
            super(str, str2, null);
            this.success = z;
            this.error = str3;
        }
    }

    public AnalyticsEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, ? extends Object> map) {
        AbstractC10379bz0.m10865q(str, "eventId");
        AbstractC10379bz0.m10865q(str2, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(str3, "profileId");
        AbstractC10379bz0.m10865q(str4, "sessionId");
        AbstractC10379bz0.m10865q(str5, "deviceId");
        AbstractC10379bz0.m10865q(str6, "createdAt");
        AbstractC10379bz0.m10865q(str7, "platform");
        AbstractC10379bz0.m10865q(map, C5266r2.f37146d);
        this.eventId = str;
        this.eventName = str2;
        this.profileId = str3;
        this.sessionId = str4;
        this.deviceId = str5;
        this.createdAt = str6;
        this.platform = str7;
        this.other = map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AnalyticsEvent.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.AnalyticsEvent");
        AnalyticsEvent analyticsEvent = (AnalyticsEvent) other;
        return AbstractC10379bz0.m10859k(this.eventId, analyticsEvent.eventId) && AbstractC10379bz0.m10859k(this.eventName, analyticsEvent.eventName) && AbstractC10379bz0.m10859k(this.profileId, analyticsEvent.profileId) && AbstractC10379bz0.m10859k(this.sessionId, analyticsEvent.sessionId) && AbstractC10379bz0.m10859k(this.deviceId, analyticsEvent.deviceId) && AbstractC10379bz0.m10859k(this.createdAt, analyticsEvent.createdAt) && AbstractC10379bz0.m10859k(this.platform, analyticsEvent.platform) && other.equals(analyticsEvent.other) && this.ordinal == analyticsEvent.ordinal;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final long getOrdinal() {
        return this.ordinal;
    }

    public final Map<String, Object> getOther() {
        return this.other;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return Long.hashCode(this.ordinal) + AbstractC0804Lz.m4588e(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.eventId.hashCode() * 31, 31, this.eventName), 31, this.profileId), 31, this.sessionId), 31, this.deviceId), 31, this.createdAt), 31, this.platform), 31, this.other);
    }

    public final boolean isSystemLog() {
        return AbstractC10379bz0.m10859k(this.eventName, SYSTEM_LOG);
    }

    public final void setOrdinal(long j) {
        this.ordinal = j;
    }
}
