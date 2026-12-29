package com.adapty.models;

import com.adapty.utils.ImmutableList;
import com.adapty.utils.ImmutableMap;
import com.android.billingclient.api.BillingClient;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0005\"#$%&B\u0085\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0013\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0003H\u0016R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006'"}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile;", "", "profileId", "", "customerUserId", "accessLevels", "Lcom/adapty/utils/ImmutableMap;", "Lcom/adapty/models/AdaptyProfile$AccessLevel;", BillingClient.FeatureType.SUBSCRIPTIONS, "Lcom/adapty/models/AdaptyProfile$Subscription;", "nonSubscriptions", "Lcom/adapty/utils/ImmutableList;", "Lcom/adapty/models/AdaptyProfile$NonSubscription;", "customAttributes", "appliedAttributionSources", "Lcom/adapty/models/AdaptyAttributionSource;", "isTestUser", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ImmutableMap;Lcom/adapty/utils/ImmutableMap;Lcom/adapty/utils/ImmutableMap;Lcom/adapty/utils/ImmutableMap;Lcom/adapty/utils/ImmutableList;Z)V", "getAccessLevels", "()Lcom/adapty/utils/ImmutableMap;", "getAppliedAttributionSources", "()Lcom/adapty/utils/ImmutableList;", "getCustomAttributes", "getCustomerUserId", "()Ljava/lang/String;", "getNonSubscriptions", "getProfileId", "getSubscriptions", "equals", C5266r2.f37146d, "hashCode", "", "toString", "AccessLevel", "Date", "Gender", "NonSubscription", "Subscription", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyProfile {
    private final ImmutableMap<String, AccessLevel> accessLevels;
    private final ImmutableList<AdaptyAttributionSource> appliedAttributionSources;
    private final ImmutableMap<String, Object> customAttributes;
    private final String customerUserId;
    private final boolean isTestUser;
    private final ImmutableMap<String, ImmutableList<NonSubscription>> nonSubscriptions;
    private final String profileId;
    private final ImmutableMap<String, Subscription> subscriptions;

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0017J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010!R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010!R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010!R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!¨\u0006."}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile$AccessLevel;", "", "id", "", "isActive", "", "vendorProductId", "offerId", C5126m4.i.f35951X, "activatedAt", "startsAt", "renewedAt", "expiresAt", "isLifetime", "cancellationReason", "isRefund", "activeIntroductoryOfferType", "activePromotionalOfferType", "activePromotionalOfferId", "willRenew", "isInGracePeriod", "unsubscribedAt", "billingIssueDetectedAt", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getActivatedAt", "()Ljava/lang/String;", "getActiveIntroductoryOfferType", "getActivePromotionalOfferId", "getActivePromotionalOfferType", "getBillingIssueDetectedAt", "getCancellationReason", "getExpiresAt", "getId", "()Z", "getOfferId", "getRenewedAt", "getStartsAt", "getStore", "getUnsubscribedAt", "getVendorProductId", "getWillRenew", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class AccessLevel {
        private final String activatedAt;
        private final String activeIntroductoryOfferType;
        private final String activePromotionalOfferId;
        private final String activePromotionalOfferType;
        private final String billingIssueDetectedAt;
        private final String cancellationReason;
        private final String expiresAt;
        private final String id;
        private final boolean isActive;
        private final boolean isInGracePeriod;
        private final boolean isLifetime;
        private final boolean isRefund;
        private final String offerId;
        private final String renewedAt;
        private final String startsAt;
        private final String store;
        private final String unsubscribedAt;
        private final String vendorProductId;
        private final boolean willRenew;

        public AccessLevel(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z2, String str9, boolean z3, String str10, String str11, String str12, boolean z4, boolean z5, String str13, String str14) {
            AbstractC10379bz0.m10865q(str, "id");
            AbstractC10379bz0.m10865q(str2, "vendorProductId");
            AbstractC10379bz0.m10865q(str4, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(str5, "activatedAt");
            this.id = str;
            this.isActive = z;
            this.vendorProductId = str2;
            this.offerId = str3;
            this.store = str4;
            this.activatedAt = str5;
            this.startsAt = str6;
            this.renewedAt = str7;
            this.expiresAt = str8;
            this.isLifetime = z2;
            this.cancellationReason = str9;
            this.isRefund = z3;
            this.activeIntroductoryOfferType = str10;
            this.activePromotionalOfferType = str11;
            this.activePromotionalOfferId = str12;
            this.willRenew = z4;
            this.isInGracePeriod = z5;
            this.unsubscribedAt = str13;
            this.billingIssueDetectedAt = str14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!AccessLevel.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProfile.AccessLevel");
            AccessLevel accessLevel = (AccessLevel) other;
            return AbstractC10379bz0.m10859k(this.id, accessLevel.id) && this.isActive == accessLevel.isActive && AbstractC10379bz0.m10859k(this.vendorProductId, accessLevel.vendorProductId) && AbstractC10379bz0.m10859k(this.offerId, accessLevel.offerId) && AbstractC10379bz0.m10859k(this.store, accessLevel.store) && AbstractC10379bz0.m10859k(this.activatedAt, accessLevel.activatedAt) && AbstractC10379bz0.m10859k(this.startsAt, accessLevel.startsAt) && AbstractC10379bz0.m10859k(this.renewedAt, accessLevel.renewedAt) && AbstractC10379bz0.m10859k(this.expiresAt, accessLevel.expiresAt) && this.isLifetime == accessLevel.isLifetime && AbstractC10379bz0.m10859k(this.cancellationReason, accessLevel.cancellationReason) && this.isRefund == accessLevel.isRefund && AbstractC10379bz0.m10859k(this.activeIntroductoryOfferType, accessLevel.activeIntroductoryOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferType, accessLevel.activePromotionalOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferId, accessLevel.activePromotionalOfferId) && this.willRenew == accessLevel.willRenew && this.isInGracePeriod == accessLevel.isInGracePeriod && AbstractC10379bz0.m10859k(this.unsubscribedAt, accessLevel.unsubscribedAt) && AbstractC10379bz0.m10859k(this.billingIssueDetectedAt, accessLevel.billingIssueDetectedAt);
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

        public final String getId() {
            return this.id;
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

        public final boolean getWillRenew() {
            return this.willRenew;
        }

        public int hashCode() {
            int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34587e(this.id.hashCode() * 31, 31, this.isActive), 31, this.vendorProductId);
            String str = this.offerId;
            int m34585c2 = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((m34585c + (str != null ? str.hashCode() : 0)) * 31, 31, this.store), 31, this.activatedAt);
            String str2 = this.startsAt;
            int hashCode = (m34585c2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.renewedAt;
            int hashCode2 = (hashCode + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.expiresAt;
            int m34587e = AbstractC13186t92.m34587e((hashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.isLifetime);
            String str5 = this.cancellationReason;
            int m34587e2 = AbstractC13186t92.m34587e((m34587e + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.isRefund);
            String str6 = this.activeIntroductoryOfferType;
            int hashCode3 = (m34587e2 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.activePromotionalOfferType;
            int hashCode4 = (hashCode3 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.activePromotionalOfferId;
            int m34587e3 = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode4 + (str8 != null ? str8.hashCode() : 0)) * 31, 31, this.willRenew), 31, this.isInGracePeriod);
            String str9 = this.unsubscribedAt;
            int hashCode5 = (m34587e3 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.billingIssueDetectedAt;
            return hashCode5 + (str10 != null ? str10.hashCode() : 0);
        }

        /* renamed from: isActive, reason: from getter */
        public final boolean getIsActive() {
            return this.isActive;
        }

        /* renamed from: isInGracePeriod, reason: from getter */
        public final boolean getIsInGracePeriod() {
            return this.isInGracePeriod;
        }

        /* renamed from: isLifetime, reason: from getter */
        public final boolean getIsLifetime() {
            return this.isLifetime;
        }

        /* renamed from: isRefund, reason: from getter */
        public final boolean getIsRefund() {
            return this.isRefund;
        }

        public String toString() {
            String str = this.id;
            boolean z = this.isActive;
            String str2 = this.vendorProductId;
            String str3 = this.offerId;
            String str4 = this.store;
            String str5 = this.activatedAt;
            String str6 = this.startsAt;
            String str7 = this.renewedAt;
            String str8 = this.expiresAt;
            boolean z2 = this.isLifetime;
            String str9 = this.cancellationReason;
            boolean z3 = this.isRefund;
            String str10 = this.activeIntroductoryOfferType;
            String str11 = this.activePromotionalOfferType;
            String str12 = this.activePromotionalOfferId;
            boolean z4 = this.willRenew;
            boolean z5 = this.isInGracePeriod;
            String str13 = this.unsubscribedAt;
            String str14 = this.billingIssueDetectedAt;
            StringBuilder sb = new StringBuilder("AccessLevel(id=");
            sb.append(str);
            sb.append(", isActive=");
            sb.append(z);
            sb.append(", vendorProductId=");
            AbstractC8323vk.m35210u(sb, str2, ", offerId=", str3, ", store=");
            AbstractC8323vk.m35210u(sb, str4, ", activatedAt=", str5, ", startsAt=");
            AbstractC8323vk.m35210u(sb, str6, ", renewedAt=", str7, ", expiresAt=");
            sb.append(str8);
            sb.append(", isLifetime=");
            sb.append(z2);
            sb.append(", cancellationReason=");
            sb.append(str9);
            sb.append(", isRefund=");
            sb.append(z3);
            sb.append(", activeIntroductoryOfferType=");
            AbstractC8323vk.m35210u(sb, str10, ", activePromotionalOfferType=", str11, ", activePromotionalOfferId=");
            sb.append(str12);
            sb.append(", willRenew=");
            sb.append(z4);
            sb.append(", isInGracePeriod=");
            sb.append(z5);
            sb.append(", unsubscribedAt=");
            sb.append(str13);
            sb.append(", billingIssueDetectedAt=");
            return AbstractC0804Lz.m4595l(str14, ")", sb);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile$Date;", "", "year", "", "month", "date", "(III)V", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Date {
        private final int date;
        private final int month;
        private final int year;

        public Date(int i, int i2, int i3) {
            this.year = i;
            this.month = i2;
            this.date = i3;
        }

        public String toString() {
            return this.year + "-" + String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.month)}, 1)) + "-" + String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.date)}, 1));
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile$Gender;", "", "(Ljava/lang/String;I)V", "toString", "", "MALE", "FEMALE", "OTHER", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Gender {
        MALE,
        FEMALE,
        OTHER;

        @Override // java.lang.Enum
        public String toString() {
            return String.valueOf(Character.toLowerCase(name().charAt(0)));
        }
    }

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0013\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\rR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile$NonSubscription;", "", "purchaseId", "", "vendorProductId", "vendorTransactionId", C5126m4.i.f35951X, "purchasedAt", "isConsumable", "", "isSandbox", "isRefund", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "()Z", "getPurchaseId", "()Ljava/lang/String;", "getPurchasedAt", "getStore", "getVendorProductId", "getVendorTransactionId", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NonSubscription {
        private final boolean isConsumable;
        private final boolean isRefund;
        private final boolean isSandbox;
        private final String purchaseId;
        private final String purchasedAt;
        private final String store;
        private final String vendorProductId;
        private final String vendorTransactionId;

        public NonSubscription(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3) {
            AbstractC10379bz0.m10865q(str, "purchaseId");
            AbstractC10379bz0.m10865q(str2, "vendorProductId");
            AbstractC10379bz0.m10865q(str4, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(str5, "purchasedAt");
            this.purchaseId = str;
            this.vendorProductId = str2;
            this.vendorTransactionId = str3;
            this.store = str4;
            this.purchasedAt = str5;
            this.isConsumable = z;
            this.isSandbox = z2;
            this.isRefund = z3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!NonSubscription.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProfile.NonSubscription");
            NonSubscription nonSubscription = (NonSubscription) other;
            return AbstractC10379bz0.m10859k(this.purchaseId, nonSubscription.purchaseId) && AbstractC10379bz0.m10859k(this.vendorProductId, nonSubscription.vendorProductId) && AbstractC10379bz0.m10859k(this.vendorTransactionId, nonSubscription.vendorTransactionId) && AbstractC10379bz0.m10859k(this.store, nonSubscription.store) && AbstractC10379bz0.m10859k(this.purchasedAt, nonSubscription.purchasedAt) && this.isConsumable == nonSubscription.isConsumable && this.isSandbox == nonSubscription.isSandbox && this.isRefund == nonSubscription.isRefund;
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
            int m34585c = AbstractC13186t92.m34585c(this.purchaseId.hashCode() * 31, 31, this.vendorProductId);
            String str = this.vendorTransactionId;
            return Boolean.hashCode(this.isRefund) + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((m34585c + (str != null ? str.hashCode() : 0)) * 31, 31, this.store), 31, this.purchasedAt), 31, this.isConsumable), 31, this.isSandbox);
        }

        /* renamed from: isConsumable, reason: from getter */
        public final boolean getIsConsumable() {
            return this.isConsumable;
        }

        /* renamed from: isRefund, reason: from getter */
        public final boolean getIsRefund() {
            return this.isRefund;
        }

        /* renamed from: isSandbox, reason: from getter */
        public final boolean getIsSandbox() {
            return this.isSandbox;
        }

        public String toString() {
            String str = this.purchaseId;
            String str2 = this.vendorProductId;
            String str3 = this.vendorTransactionId;
            String str4 = this.store;
            String str5 = this.purchasedAt;
            boolean z = this.isConsumable;
            boolean z2 = this.isSandbox;
            boolean z3 = this.isRefund;
            StringBuilder m34593k = AbstractC13186t92.m34593k("NonSubscription(purchaseId='", str, "', vendorProductId='", str2, "', vendorTransactionId=");
            AbstractC8323vk.m35210u(m34593k, str3, ", store='", str4, "', purchasedAt=");
            m34593k.append(str5);
            m34593k.append(", isConsumable=");
            m34593k.append(z);
            m34593k.append(", isSandbox=");
            m34593k.append(z2);
            m34593k.append(", isRefund=");
            m34593k.append(z3);
            m34593k.append(")");
            return m34593k.toString();
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0019J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0005H\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"¨\u00061"}, m32050d2 = {"Lcom/adapty/models/AdaptyProfile$Subscription;", "", "isActive", "", "vendorProductId", "", "vendorTransactionId", "vendorOriginalTransactionId", "offerId", C5126m4.i.f35951X, "activatedAt", "renewedAt", "expiresAt", "startsAt", "isLifetime", "activeIntroductoryOfferType", "activePromotionalOfferType", "activePromotionalOfferId", "willRenew", "isInGracePeriod", "unsubscribedAt", "billingIssueDetectedAt", "isSandbox", "isRefund", "cancellationReason", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getActivatedAt", "()Ljava/lang/String;", "getActiveIntroductoryOfferType", "getActivePromotionalOfferId", "getActivePromotionalOfferType", "getBillingIssueDetectedAt", "getCancellationReason", "getExpiresAt", "()Z", "getOfferId", "getRenewedAt", "getStartsAt", "getStore", "getUnsubscribedAt", "getVendorOriginalTransactionId", "getVendorProductId", "getVendorTransactionId", "getWillRenew", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Subscription {
        private final String activatedAt;
        private final String activeIntroductoryOfferType;
        private final String activePromotionalOfferId;
        private final String activePromotionalOfferType;
        private final String billingIssueDetectedAt;
        private final String cancellationReason;
        private final String expiresAt;
        private final boolean isActive;
        private final boolean isInGracePeriod;
        private final boolean isLifetime;
        private final boolean isRefund;
        private final boolean isSandbox;
        private final String offerId;
        private final String renewedAt;
        private final String startsAt;
        private final String store;
        private final String unsubscribedAt;
        private final String vendorOriginalTransactionId;
        private final String vendorProductId;
        private final String vendorTransactionId;
        private final boolean willRenew;

        public Subscription(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2, String str10, String str11, String str12, boolean z3, boolean z4, String str13, String str14, boolean z5, boolean z6, String str15) {
            AbstractC10379bz0.m10865q(str, "vendorProductId");
            AbstractC10379bz0.m10865q(str5, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(str6, "activatedAt");
            this.isActive = z;
            this.vendorProductId = str;
            this.vendorTransactionId = str2;
            this.vendorOriginalTransactionId = str3;
            this.offerId = str4;
            this.store = str5;
            this.activatedAt = str6;
            this.renewedAt = str7;
            this.expiresAt = str8;
            this.startsAt = str9;
            this.isLifetime = z2;
            this.activeIntroductoryOfferType = str10;
            this.activePromotionalOfferType = str11;
            this.activePromotionalOfferId = str12;
            this.willRenew = z3;
            this.isInGracePeriod = z4;
            this.unsubscribedAt = str13;
            this.billingIssueDetectedAt = str14;
            this.isSandbox = z5;
            this.isRefund = z6;
            this.cancellationReason = str15;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Subscription.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProfile.Subscription");
            Subscription subscription = (Subscription) other;
            return this.isActive == subscription.isActive && AbstractC10379bz0.m10859k(this.vendorProductId, subscription.vendorProductId) && AbstractC10379bz0.m10859k(this.vendorTransactionId, subscription.vendorTransactionId) && AbstractC10379bz0.m10859k(this.vendorOriginalTransactionId, subscription.vendorOriginalTransactionId) && AbstractC10379bz0.m10859k(this.offerId, subscription.offerId) && AbstractC10379bz0.m10859k(this.store, subscription.store) && AbstractC10379bz0.m10859k(this.activatedAt, subscription.activatedAt) && AbstractC10379bz0.m10859k(this.renewedAt, subscription.renewedAt) && AbstractC10379bz0.m10859k(this.expiresAt, subscription.expiresAt) && AbstractC10379bz0.m10859k(this.startsAt, subscription.startsAt) && this.isLifetime == subscription.isLifetime && AbstractC10379bz0.m10859k(this.activeIntroductoryOfferType, subscription.activeIntroductoryOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferType, subscription.activePromotionalOfferType) && AbstractC10379bz0.m10859k(this.activePromotionalOfferId, subscription.activePromotionalOfferId) && this.willRenew == subscription.willRenew && this.isInGracePeriod == subscription.isInGracePeriod && AbstractC10379bz0.m10859k(this.unsubscribedAt, subscription.unsubscribedAt) && AbstractC10379bz0.m10859k(this.billingIssueDetectedAt, subscription.billingIssueDetectedAt) && this.isSandbox == subscription.isSandbox && this.isRefund == subscription.isRefund && AbstractC10379bz0.m10859k(this.cancellationReason, subscription.cancellationReason);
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

        public final boolean getWillRenew() {
            return this.willRenew;
        }

        public int hashCode() {
            int m34585c = AbstractC13186t92.m34585c(Boolean.hashCode(this.isActive) * 31, 31, this.vendorProductId);
            String str = this.vendorTransactionId;
            int hashCode = (m34585c + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.vendorOriginalTransactionId;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.offerId;
            int m34585c2 = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.store), 31, this.activatedAt);
            String str4 = this.renewedAt;
            int hashCode3 = (m34585c2 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.expiresAt;
            int hashCode4 = (hashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.startsAt;
            int m34587e = AbstractC13186t92.m34587e((hashCode4 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.isLifetime);
            String str7 = this.activeIntroductoryOfferType;
            int hashCode5 = (m34587e + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.activePromotionalOfferType;
            int hashCode6 = (hashCode5 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.activePromotionalOfferId;
            int m34587e2 = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode6 + (str9 != null ? str9.hashCode() : 0)) * 31, 31, this.willRenew), 31, this.isInGracePeriod);
            String str10 = this.unsubscribedAt;
            int hashCode7 = (m34587e2 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.billingIssueDetectedAt;
            int m34587e3 = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode7 + (str11 != null ? str11.hashCode() : 0)) * 31, 31, this.isSandbox), 31, this.isRefund);
            String str12 = this.cancellationReason;
            return m34587e3 + (str12 != null ? str12.hashCode() : 0);
        }

        /* renamed from: isActive, reason: from getter */
        public final boolean getIsActive() {
            return this.isActive;
        }

        /* renamed from: isInGracePeriod, reason: from getter */
        public final boolean getIsInGracePeriod() {
            return this.isInGracePeriod;
        }

        /* renamed from: isLifetime, reason: from getter */
        public final boolean getIsLifetime() {
            return this.isLifetime;
        }

        /* renamed from: isRefund, reason: from getter */
        public final boolean getIsRefund() {
            return this.isRefund;
        }

        /* renamed from: isSandbox, reason: from getter */
        public final boolean getIsSandbox() {
            return this.isSandbox;
        }

        public String toString() {
            boolean z = this.isActive;
            String str = this.vendorProductId;
            String str2 = this.vendorTransactionId;
            String str3 = this.vendorOriginalTransactionId;
            String str4 = this.offerId;
            String str5 = this.store;
            String str6 = this.activatedAt;
            String str7 = this.renewedAt;
            String str8 = this.expiresAt;
            String str9 = this.startsAt;
            boolean z2 = this.isLifetime;
            String str10 = this.activeIntroductoryOfferType;
            String str11 = this.activePromotionalOfferType;
            String str12 = this.activePromotionalOfferId;
            boolean z3 = this.willRenew;
            boolean z4 = this.isInGracePeriod;
            String str13 = this.unsubscribedAt;
            String str14 = this.billingIssueDetectedAt;
            boolean z5 = this.isSandbox;
            boolean z6 = this.isRefund;
            String str15 = this.cancellationReason;
            StringBuilder sb = new StringBuilder("Subscription(isActive=");
            sb.append(z);
            sb.append(", vendorProductId='");
            sb.append(str);
            sb.append("', vendorTransactionId=");
            AbstractC8323vk.m35210u(sb, str2, ", vendorOriginalTransactionId=", str3, ", offerId=");
            AbstractC8323vk.m35210u(sb, str4, ", store='", str5, "', activatedAt=");
            AbstractC8323vk.m35210u(sb, str6, ", renewedAt=", str7, ", expiresAt=");
            AbstractC8323vk.m35210u(sb, str8, ", startsAt=", str9, ", isLifetime=");
            sb.append(z2);
            sb.append(", activeIntroductoryOfferType=");
            sb.append(str10);
            sb.append(", activePromotionalOfferType=");
            AbstractC8323vk.m35210u(sb, str11, ", activePromotionalOfferId=", str12, ", willRenew=");
            sb.append(z3);
            sb.append(", isInGracePeriod=");
            sb.append(z4);
            sb.append(", unsubscribedAt=");
            AbstractC8323vk.m35210u(sb, str13, ", billingIssueDetectedAt=", str14, ", isSandbox=");
            sb.append(z5);
            sb.append(", isRefund=");
            sb.append(z6);
            sb.append(", cancellationReason=");
            return AbstractC0804Lz.m4595l(str15, ")", sb);
        }
    }

    public AdaptyProfile(String str, String str2, ImmutableMap<String, AccessLevel> immutableMap, ImmutableMap<String, Subscription> immutableMap2, ImmutableMap<String, ImmutableList<NonSubscription>> immutableMap3, ImmutableMap<String, Object> immutableMap4, ImmutableList<AdaptyAttributionSource> immutableList, boolean z) {
        AbstractC10379bz0.m10865q(str, "profileId");
        AbstractC10379bz0.m10865q(immutableMap, "accessLevels");
        AbstractC10379bz0.m10865q(immutableMap2, BillingClient.FeatureType.SUBSCRIPTIONS);
        AbstractC10379bz0.m10865q(immutableMap3, "nonSubscriptions");
        AbstractC10379bz0.m10865q(immutableMap4, "customAttributes");
        AbstractC10379bz0.m10865q(immutableList, "appliedAttributionSources");
        this.profileId = str;
        this.customerUserId = str2;
        this.accessLevels = immutableMap;
        this.subscriptions = immutableMap2;
        this.nonSubscriptions = immutableMap3;
        this.customAttributes = immutableMap4;
        this.appliedAttributionSources = immutableList;
        this.isTestUser = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyProfile.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProfile");
        AdaptyProfile adaptyProfile = (AdaptyProfile) other;
        return AbstractC10379bz0.m10859k(this.profileId, adaptyProfile.profileId) && AbstractC10379bz0.m10859k(this.customerUserId, adaptyProfile.customerUserId) && AbstractC10379bz0.m10859k(this.accessLevels, adaptyProfile.accessLevels) && AbstractC10379bz0.m10859k(this.subscriptions, adaptyProfile.subscriptions) && AbstractC10379bz0.m10859k(this.nonSubscriptions, adaptyProfile.nonSubscriptions) && AbstractC10379bz0.m10859k(this.customAttributes, adaptyProfile.customAttributes) && AbstractC10379bz0.m10859k(this.appliedAttributionSources, adaptyProfile.appliedAttributionSources);
    }

    public final ImmutableMap<String, AccessLevel> getAccessLevels() {
        return this.accessLevels;
    }

    public final ImmutableList<AdaptyAttributionSource> getAppliedAttributionSources() {
        return this.appliedAttributionSources;
    }

    public final ImmutableMap<String, Object> getCustomAttributes() {
        return this.customAttributes;
    }

    public final String getCustomerUserId() {
        return this.customerUserId;
    }

    public final ImmutableMap<String, ImmutableList<NonSubscription>> getNonSubscriptions() {
        return this.nonSubscriptions;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final ImmutableMap<String, Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public int hashCode() {
        int hashCode = this.profileId.hashCode() * 31;
        String str = this.customerUserId;
        return this.appliedAttributionSources.hashCode() + ((this.customAttributes.hashCode() + ((this.nonSubscriptions.hashCode() + ((this.subscriptions.hashCode() + ((this.accessLevels.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str = this.profileId;
        String str2 = this.customerUserId;
        ImmutableMap<String, AccessLevel> immutableMap = this.accessLevels;
        ImmutableMap<String, Subscription> immutableMap2 = this.subscriptions;
        ImmutableMap<String, ImmutableList<NonSubscription>> immutableMap3 = this.nonSubscriptions;
        ImmutableMap<String, Object> immutableMap4 = this.customAttributes;
        ImmutableList<AdaptyAttributionSource> immutableList = this.appliedAttributionSources;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyProfile(profileId=", str, ", customerUserId=", str2, ", accessLevels=");
        m34593k.append(immutableMap);
        m34593k.append(", subscriptions=");
        m34593k.append(immutableMap2);
        m34593k.append(", nonSubscriptions=");
        m34593k.append(immutableMap3);
        m34593k.append(", customAttributes=");
        m34593k.append(immutableMap4);
        m34593k.append(", appliedAttributionSources=");
        m34593k.append(immutableList);
        m34593k.append(")");
        return m34593k.toString();
    }
}
