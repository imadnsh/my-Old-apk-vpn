package com.adapty.internal.data.models;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyProfileTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.extractors.NetConfigExtractor;
import com.adapty.internal.data.serialization.extractors.ProductPALMappingsExtractor;
import com.android.billingclient.api.BillingClient;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0003+,-B\u0085\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u0001`\r\u0012&\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\r\u0012<\u0010\u0010\u001a8\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u000bj \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013\u0018\u0001`\r\u0012&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\r\u0012\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0013¢\u0006\u0002\u0010\u0016J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010)\u001a\u00020*H\u0016R6\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u0001`\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR6\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u0006\u0010\u001eRL\u0010\u0010\u001a8\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u000bj \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013\u0018\u0001`\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR6\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%¨\u0006."}, m32050d2 = {"Lcom/adapty/internal/data/models/ProfileDto;", "", "profileId", "", "customerUserId", "segmentId", "isTestUser", "", "timestamp", "", "accessLevels", "Ljava/util/HashMap;", "Lcom/adapty/internal/data/models/ProfileDto$AccessLevelDto;", "Lkotlin/collections/HashMap;", BillingClient.FeatureType.SUBSCRIPTIONS, "Lcom/adapty/internal/data/models/ProfileDto$SubscriptionDto;", "nonSubscriptions", "Ljava/util/ArrayList;", "Lcom/adapty/internal/data/models/ProfileDto$NonSubscriptionDto;", "Lkotlin/collections/ArrayList;", "customAttributes", "appliedAttributionSources", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/ArrayList;)V", "getAccessLevels", "()Ljava/util/HashMap;", "getAppliedAttributionSources", "()Ljava/util/ArrayList;", "getCustomAttributes", "getCustomerUserId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNonSubscriptions", "getProfileId", "getSegmentId", "getSubscriptions", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "equals", C5266r2.f37146d, "hashCode", "", "AccessLevelDto", "NonSubscriptionDto", "SubscriptionDto", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ProfileDto {

    @JQ1("paid_access_levels")
    private final HashMap<String, AccessLevelDto> accessLevels;

    @JQ1(AdaptyProfileTypeAdapterFactory.APPLIED_ATTRIBUTION_SOURCES)
    private final ArrayList<String> appliedAttributionSources;

    @JQ1("custom_attributes")
    private final HashMap<String, Object> customAttributes;

    @JQ1("customer_user_id")
    private final String customerUserId;

    @JQ1("is_test_user")
    private final Boolean isTestUser;

    @JQ1("non_subscriptions")
    private final HashMap<String, ArrayList<NonSubscriptionDto>> nonSubscriptions;

    @JQ1(AnalyticsEventTypeAdapter.PROFILE_ID)
    private final String profileId;

    @JQ1(AdaptyProfileTypeAdapterFactory.SEGMENT_HASH)
    private final String segmentId;

    @JQ1(BillingClient.FeatureType.SUBSCRIPTIONS)
    private final HashMap<String, SubscriptionDto> subscriptions;

    @JQ1("timestamp")
    private final Long timestamp;

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0016J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u0002\u0010\u001fR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u0013\u0010\u001fR\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\f\u0010\u001fR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u000e\u0010\u001fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001f¨\u0006,"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProfileDto$AccessLevelDto;", "", "isActive", "", "vendorProductId", "", "offerId", C5126m4.i.f35951X, "activatedAt", "startsAt", "renewedAt", "expiresAt", "isLifetime", "cancellationReason", "isRefund", "activeIntroductoryOfferType", "activePromotionalOfferType", "activePromotionalOfferId", "willRenew", "isInGracePeriod", "unsubscribedAt", "billingIssueDetectedAt", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getActivatedAt", "()Ljava/lang/String;", "getActiveIntroductoryOfferType", "getActivePromotionalOfferId", "getActivePromotionalOfferType", "getBillingIssueDetectedAt", "getCancellationReason", "getExpiresAt", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOfferId", "getRenewedAt", "getStartsAt", "getStore", "getUnsubscribedAt", "getVendorProductId", "getWillRenew", "equals", C5266r2.f37146d, "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class AccessLevelDto {

        @JQ1("activated_at")
        private final String activatedAt;

        @JQ1("active_introductory_offer_type")
        private final String activeIntroductoryOfferType;

        @JQ1("active_promotional_offer_id")
        private final String activePromotionalOfferId;

        @JQ1("active_promotional_offer_type")
        private final String activePromotionalOfferType;

        @JQ1("billing_issue_detected_at")
        private final String billingIssueDetectedAt;

        @JQ1("cancellation_reason")
        private final String cancellationReason;

        @JQ1(NetConfigExtractor.expiresAtKey)
        private final String expiresAt;

        @JQ1("is_active")
        private final Boolean isActive;

        @JQ1("is_in_grace_period")
        private final Boolean isInGracePeriod;

        @JQ1("is_lifetime")
        private final Boolean isLifetime;

        @JQ1("is_refund")
        private final Boolean isRefund;

        @JQ1(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID)
        private final String offerId;

        @JQ1("renewed_at")
        private final String renewedAt;

        @JQ1("starts_at")
        private final String startsAt;

        @JQ1(C5126m4.i.f35951X)
        private final String store;

        @JQ1("unsubscribed_at")
        private final String unsubscribedAt;

        @JQ1(ProductPALMappingsExtractor.vendorProductIdKey)
        private final String vendorProductId;

        @JQ1("will_renew")
        private final Boolean willRenew;

        public AccessLevelDto(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool2, String str8, Boolean bool3, String str9, String str10, String str11, Boolean bool4, Boolean bool5, String str12, String str13) {
            this.isActive = bool;
            this.vendorProductId = str;
            this.offerId = str2;
            this.store = str3;
            this.activatedAt = str4;
            this.startsAt = str5;
            this.renewedAt = str6;
            this.expiresAt = str7;
            this.isLifetime = bool2;
            this.cancellationReason = str8;
            this.isRefund = bool3;
            this.activeIntroductoryOfferType = str9;
            this.activePromotionalOfferType = str10;
            this.activePromotionalOfferId = str11;
            this.willRenew = bool4;
            this.isInGracePeriod = bool5;
            this.unsubscribedAt = str12;
            this.billingIssueDetectedAt = str13;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!AccessLevelDto.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.ProfileDto.AccessLevelDto");
            AccessLevelDto accessLevelDto = (AccessLevelDto) other;
            return AbstractC10379bz0.m10859k(this.isActive, accessLevelDto.isActive) && AbstractC10379bz0.m10859k(this.vendorProductId, accessLevelDto.vendorProductId) && AbstractC10379bz0.m10859k(this.offerId, accessLevelDto.offerId) && AbstractC10379bz0.m10859k(this.store, accessLevelDto.store) && AbstractC10379bz0.m10859k(this.activatedAt, accessLevelDto.activatedAt) && AbstractC10379bz0.m10859k(this.startsAt, accessLevelDto.startsAt) && AbstractC10379bz0.m10859k(this.renewedAt, accessLevelDto.renewedAt) && AbstractC10379bz0.m10859k(this.expiresAt, accessLevelDto.expiresAt) && AbstractC10379bz0.m10859k(this.isLifetime, accessLevelDto.isLifetime) && AbstractC10379bz0.m10859k(this.cancellationReason, accessLevelDto.cancellationReason) && AbstractC10379bz0.m10859k(this.isRefund, accessLevelDto.isRefund) && AbstractC10379bz0.m10859k(this.activeIntroductoryOfferType, accessLevelDto.activeIntroductoryOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferType, accessLevelDto.activePromotionalOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferId, accessLevelDto.activePromotionalOfferId) && AbstractC10379bz0.m10859k(this.willRenew, accessLevelDto.willRenew) && AbstractC10379bz0.m10859k(this.isInGracePeriod, accessLevelDto.isInGracePeriod) && AbstractC10379bz0.m10859k(this.unsubscribedAt, accessLevelDto.unsubscribedAt) && AbstractC10379bz0.m10859k(this.billingIssueDetectedAt, accessLevelDto.billingIssueDetectedAt);
        }

        public final String getActivatedAt() {
            return this.activatedAt;
        }

        public final String getActiveIntroductoryOfferType() {
            return this.activeIntroductoryOfferType;
        }

        public final String getActivePromotionalOfferId() {
            return this.activePromotionalOfferId;
        }

        public final String getActivePromotionalOfferType() {
            return this.activePromotionalOfferType;
        }

        public final String getBillingIssueDetectedAt() {
            return this.billingIssueDetectedAt;
        }

        public final String getCancellationReason() {
            return this.cancellationReason;
        }

        public final String getExpiresAt() {
            return this.expiresAt;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final String getRenewedAt() {
            return this.renewedAt;
        }

        public final String getStartsAt() {
            return this.startsAt;
        }

        public final String getStore() {
            return this.store;
        }

        public final String getUnsubscribedAt() {
            return this.unsubscribedAt;
        }

        public final String getVendorProductId() {
            return this.vendorProductId;
        }

        public final Boolean getWillRenew() {
            return this.willRenew;
        }

        public int hashCode() {
            Boolean bool = this.isActive;
            int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
            String str = this.vendorProductId;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.offerId;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.store;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.activatedAt;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.startsAt;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.renewedAt;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.expiresAt;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            Boolean bool2 = this.isLifetime;
            int hashCode9 = (hashCode8 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            String str8 = this.cancellationReason;
            int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
            Boolean bool3 = this.isRefund;
            int hashCode11 = (hashCode10 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            String str9 = this.activeIntroductoryOfferType;
            int hashCode12 = (hashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.activePromotionalOfferType;
            int hashCode13 = (hashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.activePromotionalOfferId;
            int hashCode14 = (hashCode13 + (str11 != null ? str11.hashCode() : 0)) * 31;
            Boolean bool4 = this.willRenew;
            int hashCode15 = (hashCode14 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
            Boolean bool5 = this.isInGracePeriod;
            int hashCode16 = (hashCode15 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
            String str12 = this.unsubscribedAt;
            int hashCode17 = (hashCode16 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.billingIssueDetectedAt;
            return hashCode17 + (str13 != null ? str13.hashCode() : 0);
        }

        /* renamed from: isActive, reason: from getter */
        public final Boolean getIsActive() {
            return this.isActive;
        }

        /* renamed from: isInGracePeriod, reason: from getter */
        public final Boolean getIsInGracePeriod() {
            return this.isInGracePeriod;
        }

        /* renamed from: isLifetime, reason: from getter */
        public final Boolean getIsLifetime() {
            return this.isLifetime;
        }

        /* renamed from: isRefund, reason: from getter */
        public final Boolean getIsRefund() {
            return this.isRefund;
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\b\u0010\rR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProfileDto$NonSubscriptionDto;", "", "purchaseId", "", "vendorProductId", "vendorTransactionId", C5126m4.i.f35951X, "purchasedAt", "isConsumable", "", "isSandbox", "isRefund", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPurchaseId", "()Ljava/lang/String;", "getPurchasedAt", "getStore", "getVendorProductId", "getVendorTransactionId", "equals", C5266r2.f37146d, "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NonSubscriptionDto {

        @JQ1(AdaptyFlowPaywallTypeAdapterFactory.IS_CONSUMABLE)
        private final Boolean isConsumable;

        @JQ1("is_refund")
        private final Boolean isRefund;

        @JQ1("is_sandbox")
        private final Boolean isSandbox;

        @JQ1("purchase_id")
        private final String purchaseId;

        @JQ1("purchased_at")
        private final String purchasedAt;

        @JQ1(C5126m4.i.f35951X)
        private final String store;

        @JQ1(ProductPALMappingsExtractor.vendorProductIdKey)
        private final String vendorProductId;

        @JQ1("vendor_transaction_id")
        private final String vendorTransactionId;

        public NonSubscriptionDto(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3) {
            this.purchaseId = str;
            this.vendorProductId = str2;
            this.vendorTransactionId = str3;
            this.store = str4;
            this.purchasedAt = str5;
            this.isConsumable = bool;
            this.isSandbox = bool2;
            this.isRefund = bool3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!NonSubscriptionDto.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.ProfileDto.NonSubscriptionDto");
            NonSubscriptionDto nonSubscriptionDto = (NonSubscriptionDto) other;
            return AbstractC10379bz0.m10859k(this.purchaseId, nonSubscriptionDto.purchaseId) && AbstractC10379bz0.m10859k(this.vendorProductId, nonSubscriptionDto.vendorProductId) && AbstractC10379bz0.m10859k(this.vendorTransactionId, nonSubscriptionDto.vendorTransactionId) && AbstractC10379bz0.m10859k(this.store, nonSubscriptionDto.store) && AbstractC10379bz0.m10859k(this.purchasedAt, nonSubscriptionDto.purchasedAt) && AbstractC10379bz0.m10859k(this.isConsumable, nonSubscriptionDto.isConsumable) && AbstractC10379bz0.m10859k(this.isSandbox, nonSubscriptionDto.isSandbox) && AbstractC10379bz0.m10859k(this.isRefund, nonSubscriptionDto.isRefund);
        }

        public final String getPurchaseId() {
            return this.purchaseId;
        }

        public final String getPurchasedAt() {
            return this.purchasedAt;
        }

        public final String getStore() {
            return this.store;
        }

        public final String getVendorProductId() {
            return this.vendorProductId;
        }

        public final String getVendorTransactionId() {
            return this.vendorTransactionId;
        }

        public int hashCode() {
            String str = this.purchaseId;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.vendorProductId;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.vendorTransactionId;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.store;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.purchasedAt;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            Boolean bool = this.isConsumable;
            int hashCode6 = (hashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
            Boolean bool2 = this.isSandbox;
            int hashCode7 = (hashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            Boolean bool3 = this.isRefund;
            return hashCode7 + (bool3 != null ? bool3.hashCode() : 0);
        }

        /* renamed from: isConsumable, reason: from getter */
        public final Boolean getIsConsumable() {
            return this.isConsumable;
        }

        /* renamed from: isRefund, reason: from getter */
        public final Boolean getIsRefund() {
            return this.isRefund;
        }

        /* renamed from: isSandbox, reason: from getter */
        public final Boolean getIsSandbox() {
            return this.isSandbox;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B×\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0019J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010/\u001a\u000200H\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u0002\u0010\"R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u0013\u0010\"R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u000e\u0010\"R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u0017\u0010\"R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\u0016\u0010\"R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b,\u0010\"¨\u00061"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProfileDto$SubscriptionDto;", "", "isActive", "", "vendorProductId", "", "vendorTransactionId", "vendorOriginalTransactionId", "offerId", C5126m4.i.f35951X, "activatedAt", "renewedAt", "expiresAt", "startsAt", "isLifetime", "activeIntroductoryOfferType", "activePromotionalOfferType", "activePromotionalOfferId", "willRenew", "isInGracePeriod", "unsubscribedAt", "billingIssueDetectedAt", "isSandbox", "isRefund", "cancellationReason", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getActivatedAt", "()Ljava/lang/String;", "getActiveIntroductoryOfferType", "getActivePromotionalOfferId", "getActivePromotionalOfferType", "getBillingIssueDetectedAt", "getCancellationReason", "getExpiresAt", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOfferId", "getRenewedAt", "getStartsAt", "getStore", "getUnsubscribedAt", "getVendorOriginalTransactionId", "getVendorProductId", "getVendorTransactionId", "getWillRenew", "equals", C5266r2.f37146d, "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SubscriptionDto {

        @JQ1("activated_at")
        private final String activatedAt;

        @JQ1("active_introductory_offer_type")
        private final String activeIntroductoryOfferType;

        @JQ1("active_promotional_offer_id")
        private final String activePromotionalOfferId;

        @JQ1("active_promotional_offer_type")
        private final String activePromotionalOfferType;

        @JQ1("billing_issue_detected_at")
        private final String billingIssueDetectedAt;

        @JQ1("cancellation_reason")
        private final String cancellationReason;

        @JQ1(NetConfigExtractor.expiresAtKey)
        private final String expiresAt;

        @JQ1("is_active")
        private final Boolean isActive;

        @JQ1("is_in_grace_period")
        private final Boolean isInGracePeriod;

        @JQ1("is_lifetime")
        private final Boolean isLifetime;

        @JQ1("is_refund")
        private final Boolean isRefund;

        @JQ1("is_sandbox")
        private final Boolean isSandbox;

        @JQ1(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID)
        private final String offerId;

        @JQ1("renewed_at")
        private final String renewedAt;

        @JQ1("starts_at")
        private final String startsAt;

        @JQ1(C5126m4.i.f35951X)
        private final String store;

        @JQ1("unsubscribed_at")
        private final String unsubscribedAt;

        @JQ1("vendor_original_transaction_id")
        private final String vendorOriginalTransactionId;

        @JQ1(ProductPALMappingsExtractor.vendorProductIdKey)
        private final String vendorProductId;

        @JQ1("vendor_transaction_id")
        private final String vendorTransactionId;

        @JQ1("will_renew")
        private final Boolean willRenew;

        public SubscriptionDto(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool2, String str10, String str11, String str12, Boolean bool3, Boolean bool4, String str13, String str14, Boolean bool5, Boolean bool6, String str15) {
            this.isActive = bool;
            this.vendorProductId = str;
            this.vendorTransactionId = str2;
            this.vendorOriginalTransactionId = str3;
            this.offerId = str4;
            this.store = str5;
            this.activatedAt = str6;
            this.renewedAt = str7;
            this.expiresAt = str8;
            this.startsAt = str9;
            this.isLifetime = bool2;
            this.activeIntroductoryOfferType = str10;
            this.activePromotionalOfferType = str11;
            this.activePromotionalOfferId = str12;
            this.willRenew = bool3;
            this.isInGracePeriod = bool4;
            this.unsubscribedAt = str13;
            this.billingIssueDetectedAt = str14;
            this.isSandbox = bool5;
            this.isRefund = bool6;
            this.cancellationReason = str15;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!SubscriptionDto.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.ProfileDto.SubscriptionDto");
            SubscriptionDto subscriptionDto = (SubscriptionDto) other;
            return AbstractC10379bz0.m10859k(this.isActive, subscriptionDto.isActive) && AbstractC10379bz0.m10859k(this.vendorProductId, subscriptionDto.vendorProductId) && AbstractC10379bz0.m10859k(this.vendorTransactionId, subscriptionDto.vendorTransactionId) && AbstractC10379bz0.m10859k(this.vendorOriginalTransactionId, subscriptionDto.vendorOriginalTransactionId) && AbstractC10379bz0.m10859k(this.offerId, subscriptionDto.offerId) && AbstractC10379bz0.m10859k(this.store, subscriptionDto.store) && AbstractC10379bz0.m10859k(this.activatedAt, subscriptionDto.activatedAt) && AbstractC10379bz0.m10859k(this.renewedAt, subscriptionDto.renewedAt) && AbstractC10379bz0.m10859k(this.expiresAt, subscriptionDto.expiresAt) && AbstractC10379bz0.m10859k(this.startsAt, subscriptionDto.startsAt) && AbstractC10379bz0.m10859k(this.isLifetime, subscriptionDto.isLifetime) && AbstractC10379bz0.m10859k(this.activeIntroductoryOfferType, subscriptionDto.activeIntroductoryOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferType, subscriptionDto.activePromotionalOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferId, subscriptionDto.activePromotionalOfferId) && AbstractC10379bz0.m10859k(this.willRenew, subscriptionDto.willRenew) && AbstractC10379bz0.m10859k(this.isInGracePeriod, subscriptionDto.isInGracePeriod) && AbstractC10379bz0.m10859k(this.unsubscribedAt, subscriptionDto.unsubscribedAt) && AbstractC10379bz0.m10859k(this.billingIssueDetectedAt, subscriptionDto.billingIssueDetectedAt) && AbstractC10379bz0.m10859k(this.isSandbox, subscriptionDto.isSandbox) && AbstractC10379bz0.m10859k(this.isRefund, subscriptionDto.isRefund) && AbstractC10379bz0.m10859k(this.cancellationReason, subscriptionDto.cancellationReason);
        }

        public final String getActivatedAt() {
            return this.activatedAt;
        }

        public final String getActiveIntroductoryOfferType() {
            return this.activeIntroductoryOfferType;
        }

        public final String getActivePromotionalOfferId() {
            return this.activePromotionalOfferId;
        }

        public final String getActivePromotionalOfferType() {
            return this.activePromotionalOfferType;
        }

        public final String getBillingIssueDetectedAt() {
            return this.billingIssueDetectedAt;
        }

        public final String getCancellationReason() {
            return this.cancellationReason;
        }

        public final String getExpiresAt() {
            return this.expiresAt;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final String getRenewedAt() {
            return this.renewedAt;
        }

        public final String getStartsAt() {
            return this.startsAt;
        }

        public final String getStore() {
            return this.store;
        }

        public final String getUnsubscribedAt() {
            return this.unsubscribedAt;
        }

        public final String getVendorOriginalTransactionId() {
            return this.vendorOriginalTransactionId;
        }

        public final String getVendorProductId() {
            return this.vendorProductId;
        }

        public final String getVendorTransactionId() {
            return this.vendorTransactionId;
        }

        public final Boolean getWillRenew() {
            return this.willRenew;
        }

        public int hashCode() {
            Boolean bool = this.isActive;
            int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
            String str = this.vendorProductId;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.vendorTransactionId;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.vendorOriginalTransactionId;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.offerId;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.store;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.activatedAt;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.renewedAt;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.expiresAt;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.startsAt;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            Boolean bool2 = this.isLifetime;
            int hashCode11 = (hashCode10 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            String str10 = this.activeIntroductoryOfferType;
            int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.activePromotionalOfferType;
            int hashCode13 = (hashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.activePromotionalOfferId;
            int hashCode14 = (hashCode13 + (str12 != null ? str12.hashCode() : 0)) * 31;
            Boolean bool3 = this.willRenew;
            int hashCode15 = (hashCode14 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            Boolean bool4 = this.isInGracePeriod;
            int hashCode16 = (hashCode15 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
            String str13 = this.unsubscribedAt;
            int hashCode17 = (hashCode16 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.billingIssueDetectedAt;
            int hashCode18 = (hashCode17 + (str14 != null ? str14.hashCode() : 0)) * 31;
            Boolean bool5 = this.isSandbox;
            int hashCode19 = (hashCode18 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
            Boolean bool6 = this.isRefund;
            int hashCode20 = (hashCode19 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
            String str15 = this.cancellationReason;
            return hashCode20 + (str15 != null ? str15.hashCode() : 0);
        }

        /* renamed from: isActive, reason: from getter */
        public final Boolean getIsActive() {
            return this.isActive;
        }

        /* renamed from: isInGracePeriod, reason: from getter */
        public final Boolean getIsInGracePeriod() {
            return this.isInGracePeriod;
        }

        /* renamed from: isLifetime, reason: from getter */
        public final Boolean getIsLifetime() {
            return this.isLifetime;
        }

        /* renamed from: isRefund, reason: from getter */
        public final Boolean getIsRefund() {
            return this.isRefund;
        }

        /* renamed from: isSandbox, reason: from getter */
        public final Boolean getIsSandbox() {
            return this.isSandbox;
        }
    }

    public ProfileDto(String str, String str2, String str3, Boolean bool, Long l, HashMap<String, AccessLevelDto> hashMap, HashMap<String, SubscriptionDto> hashMap2, HashMap<String, ArrayList<NonSubscriptionDto>> hashMap3, HashMap<String, Object> hashMap4, ArrayList<String> arrayList) {
        AbstractC10379bz0.m10865q(str, "profileId");
        AbstractC10379bz0.m10865q(str3, "segmentId");
        this.profileId = str;
        this.customerUserId = str2;
        this.segmentId = str3;
        this.isTestUser = bool;
        this.timestamp = l;
        this.accessLevels = hashMap;
        this.subscriptions = hashMap2;
        this.nonSubscriptions = hashMap3;
        this.customAttributes = hashMap4;
        this.appliedAttributionSources = arrayList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ProfileDto.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.ProfileDto");
        ProfileDto profileDto = (ProfileDto) other;
        return AbstractC10379bz0.m10859k(this.profileId, profileDto.profileId) && AbstractC10379bz0.m10859k(this.customerUserId, profileDto.customerUserId) && AbstractC10379bz0.m10859k(this.segmentId, profileDto.segmentId) && AbstractC10379bz0.m10859k(this.isTestUser, profileDto.isTestUser) && AbstractC10379bz0.m10859k(this.accessLevels, profileDto.accessLevels) && AbstractC10379bz0.m10859k(this.subscriptions, profileDto.subscriptions) && AbstractC10379bz0.m10859k(this.nonSubscriptions, profileDto.nonSubscriptions) && AbstractC10379bz0.m10859k(this.customAttributes, profileDto.customAttributes) && AbstractC10379bz0.m10859k(this.appliedAttributionSources, profileDto.appliedAttributionSources);
    }

    public final HashMap<String, AccessLevelDto> getAccessLevels() {
        return this.accessLevels;
    }

    public final ArrayList<String> getAppliedAttributionSources() {
        return this.appliedAttributionSources;
    }

    public final HashMap<String, Object> getCustomAttributes() {
        return this.customAttributes;
    }

    public final String getCustomerUserId() {
        return this.customerUserId;
    }

    public final HashMap<String, ArrayList<NonSubscriptionDto>> getNonSubscriptions() {
        return this.nonSubscriptions;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getSegmentId() {
        return this.segmentId;
    }

    public final HashMap<String, SubscriptionDto> getSubscriptions() {
        return this.subscriptions;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode = this.profileId.hashCode() * 31;
        String str = this.customerUserId;
        int m34585c = AbstractC13186t92.m34585c((hashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.segmentId);
        Boolean bool = this.isTestUser;
        int hashCode2 = (m34585c + (bool != null ? bool.hashCode() : 0)) * 31;
        HashMap<String, AccessLevelDto> hashMap = this.accessLevels;
        int hashCode3 = (hashCode2 + (hashMap != null ? hashMap.hashCode() : 0)) * 31;
        HashMap<String, SubscriptionDto> hashMap2 = this.subscriptions;
        int hashCode4 = (hashCode3 + (hashMap2 != null ? hashMap2.hashCode() : 0)) * 31;
        HashMap<String, ArrayList<NonSubscriptionDto>> hashMap3 = this.nonSubscriptions;
        int hashCode5 = (hashCode4 + (hashMap3 != null ? hashMap3.hashCode() : 0)) * 31;
        HashMap<String, Object> hashMap4 = this.customAttributes;
        int hashCode6 = (hashCode5 + (hashMap4 != null ? hashMap4.hashCode() : 0)) * 31;
        ArrayList<String> arrayList = this.appliedAttributionSources;
        return hashCode6 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    /* renamed from: isTestUser, reason: from getter */
    public final Boolean getIsTestUser() {
        return this.isTestUser;
    }
}
