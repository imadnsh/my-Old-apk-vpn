package com.adapty.internal.data.models.requests;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.android.billingclient.api.ProductDetails;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010\u0011\u0012B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "oneTimePurchaseOfferDetails", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$OneTime;", "subscriptionOfferDetails", "", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$Sub;", "(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$OneTime;Ljava/util/List;)V", "getOneTimePurchaseOfferDetails", "()Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$OneTime;", "getProductId", "()Ljava/lang/String;", "getSubscriptionOfferDetails", "()Ljava/util/List;", "Companion", "OneTime", "Sub", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PurchasedProductDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("one_time_purchase_offer_details")
    private final OneTime oneTimePurchaseOfferDetails;

    @JQ1("product_id")
    private final String productId;

    @JQ1("subscription_offer_details")
    private final List<Sub> subscriptionOfferDetails;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PurchasedProductDetails create(ProductDetails productDetails) {
            OneTime oneTime;
            AbstractC10379bz0.m10865q(productDetails, "productDetails");
            String productId = productDetails.getProductId();
            AbstractC10379bz0.m10864p(productId, "productDetails.productId");
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            ArrayList arrayList = null;
            if (oneTimePurchaseOfferDetails != null) {
                long priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros();
                String priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
                AbstractC10379bz0.m10864p(priceCurrencyCode, "oneTime.priceCurrencyCode");
                oneTime = new OneTime(priceAmountMicros, priceCurrencyCode);
            } else {
                oneTime = null;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
            if (subscriptionOfferDetails != null) {
                List<ProductDetails.SubscriptionOfferDetails> list = subscriptionOfferDetails;
                arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 : list) {
                    String basePlanId = subscriptionOfferDetails2.getBasePlanId();
                    AbstractC10379bz0.m10864p(basePlanId, "sub.basePlanId");
                    String offerId = subscriptionOfferDetails2.getOfferId();
                    List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails2.getPricingPhases().getPricingPhaseList();
                    AbstractC10379bz0.m10864p(pricingPhaseList, "sub.pricingPhases.pricingPhaseList");
                    List<ProductDetails.PricingPhase> list2 = pricingPhaseList;
                    ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                    for (ProductDetails.PricingPhase pricingPhase : list2) {
                        long priceAmountMicros2 = pricingPhase.getPriceAmountMicros();
                        String priceCurrencyCode2 = pricingPhase.getPriceCurrencyCode();
                        AbstractC10379bz0.m10864p(priceCurrencyCode2, "pricingPhase.priceCurrencyCode");
                        String billingPeriod = pricingPhase.getBillingPeriod();
                        AbstractC10379bz0.m10864p(billingPeriod, "pricingPhase.billingPeriod");
                        arrayList2.add(new Sub.PricingPhase(priceAmountMicros2, priceCurrencyCode2, billingPeriod, pricingPhase.getRecurrenceMode(), pricingPhase.getBillingCycleCount()));
                    }
                    arrayList.add(new Sub(basePlanId, offerId, arrayList2));
                }
            }
            return new PurchasedProductDetails(productId, oneTime, arrayList);
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$OneTime;", "", "priceAmountMicros", "", "currencyCode", "", "(JLjava/lang/String;)V", "getCurrencyCode", "()Ljava/lang/String;", "getPriceAmountMicros", "()J", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class OneTime {

        @JQ1("price_currency_code")
        private final String currencyCode;

        @JQ1("price_amount_micros")
        private final long priceAmountMicros;

        public OneTime(long j, String str) {
            AbstractC10379bz0.m10865q(str, "currencyCode");
            this.priceAmountMicros = j;
            this.currencyCode = str;
        }

        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        public final long getPriceAmountMicros() {
            return this.priceAmountMicros;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$Sub;", "", "basePlanId", "", "offerId", "pricingPhases", "", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$Sub$PricingPhase;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBasePlanId", "()Ljava/lang/String;", "getOfferId", "getPricingPhases", "()Ljava/util/List;", "PricingPhase", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Sub {

        @JQ1(AdaptyFlowPaywallTypeAdapterFactory.BASE_PLAN_ID)
        private final String basePlanId;

        @JQ1(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID)
        private final String offerId;

        @JQ1("pricing_phases")
        private final List<PricingPhase> pricingPhases;

        @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nR\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/PurchasedProductDetails$Sub$PricingPhase;", "", "priceAmountMicros", "", "currencyCode", "", "billingPeriod", "recurrenceMode", "", "billingCycleCount", "(JLjava/lang/String;Ljava/lang/String;II)V", "getBillingCycleCount", "()I", "getBillingPeriod", "()Ljava/lang/String;", "getCurrencyCode", "getPriceAmountMicros", "()J", "getRecurrenceMode", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class PricingPhase {

            @JQ1("billing_cycle_count")
            private final int billingCycleCount;

            @JQ1("billing_period")
            private final String billingPeriod;

            @JQ1("price_currency_code")
            private final String currencyCode;

            @JQ1("price_amount_micros")
            private final long priceAmountMicros;

            @JQ1("recurrence_mode")
            private final int recurrenceMode;

            public PricingPhase(long j, String str, String str2, int i, int i2) {
                AbstractC10379bz0.m10865q(str, "currencyCode");
                AbstractC10379bz0.m10865q(str2, "billingPeriod");
                this.priceAmountMicros = j;
                this.currencyCode = str;
                this.billingPeriod = str2;
                this.recurrenceMode = i;
                this.billingCycleCount = i2;
            }

            public final int getBillingCycleCount() {
                return this.billingCycleCount;
            }

            public final String getBillingPeriod() {
                return this.billingPeriod;
            }

            public final String getCurrencyCode() {
                return this.currencyCode;
            }

            public final long getPriceAmountMicros() {
                return this.priceAmountMicros;
            }

            public final int getRecurrenceMode() {
                return this.recurrenceMode;
            }
        }

        public Sub(String str, String str2, List<PricingPhase> list) {
            AbstractC10379bz0.m10865q(str, "basePlanId");
            AbstractC10379bz0.m10865q(list, "pricingPhases");
            this.basePlanId = str;
            this.offerId = str2;
            this.pricingPhases = list;
        }

        public final String getBasePlanId() {
            return this.basePlanId;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final List<PricingPhase> getPricingPhases() {
            return this.pricingPhases;
        }
    }

    public PurchasedProductDetails(String str, OneTime oneTime, List<Sub> list) {
        AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.productId = str;
        this.oneTimePurchaseOfferDetails = oneTime;
        this.subscriptionOfferDetails = list;
    }

    public final OneTime getOneTimePurchaseOfferDetails() {
        return this.oneTimePurchaseOfferDetails;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<Sub> getSubscriptionOfferDetails() {
        return this.subscriptionOfferDetails;
    }
}
