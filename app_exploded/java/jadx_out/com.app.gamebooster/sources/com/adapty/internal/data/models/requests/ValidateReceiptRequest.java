package com.adapty.internal.data.models.requests;

import com.adapty.internal.data.models.requests.PurchasedProductDetails;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.JQ1;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", "", "data", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data;", "(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data;)V", "basePlanId", "", "getBasePlanId", "()Ljava/lang/String;", "offerId", "getOfferId", "variationId", "getVariationId", "vendorProductId", "getVendorProductId", "Companion", AnalyticsEventTypeAdapter.DATA, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ValidateReceiptRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("data")
    private final Data data;

    @Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006JB\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", "profileId", "", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "product", "Lcom/adapty/internal/domain/models/PurchaseableProduct;", "onboardingVariationId", InAppPurchaseMetaData.KEY_PRODUCT_ID, "variationId", "isSubscription", "", "productDetails", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "Lcom/android/billingclient/api/ProductDetails;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ValidateReceiptRequest create(String profileId, Purchase purchase, PurchaseableProduct product, String onboardingVariationId) {
            PurchasedProductDetails purchasedProductDetails;
            AbstractC10379bz0.m10865q(profileId, "profileId");
            AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
            AbstractC10379bz0.m10865q(product, "product");
            List<String> products = purchase.getProducts();
            AbstractC10379bz0.m10864p(products, "purchase.products");
            String str = (String) AbstractC8207tz.m34797S0(products);
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ProductDetails.SubscriptionOfferDetails currentOfferDetails = product.getCurrentOfferDetails();
            if (currentOfferDetails == null) {
                purchasedProductDetails = new PurchasedProductDetails(str2, new PurchasedProductDetails.OneTime(product.getPriceAmountMicros(), product.getCurrencyCode()), null);
            } else {
                String basePlanId = currentOfferDetails.getBasePlanId();
                AbstractC10379bz0.m10864p(basePlanId, "offerDetails.basePlanId");
                String offerId = currentOfferDetails.getOfferId();
                List<ProductDetails.PricingPhase> pricingPhaseList = currentOfferDetails.getPricingPhases().getPricingPhaseList();
                AbstractC10379bz0.m10864p(pricingPhaseList, "offerDetails.pricingPhases.pricingPhaseList");
                List<ProductDetails.PricingPhase> list = pricingPhaseList;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (ProductDetails.PricingPhase pricingPhase : list) {
                    long priceAmountMicros = pricingPhase.getPriceAmountMicros();
                    String priceCurrencyCode = pricingPhase.getPriceCurrencyCode();
                    AbstractC10379bz0.m10864p(priceCurrencyCode, "pricingPhase.priceCurrencyCode");
                    String billingPeriod = pricingPhase.getBillingPeriod();
                    AbstractC10379bz0.m10864p(billingPeriod, "pricingPhase.billingPeriod");
                    arrayList.add(new PurchasedProductDetails.Sub.PricingPhase(priceAmountMicros, priceCurrencyCode, billingPeriod, pricingPhase.getRecurrenceMode(), pricingPhase.getBillingCycleCount()));
                }
                purchasedProductDetails = new PurchasedProductDetails(str2, null, Uv2.m7483R(new PurchasedProductDetails.Sub(basePlanId, offerId, arrayList)));
            }
            return create(profileId, str2, product.getVariationId(), onboardingVariationId, product.getIsSubscription(), purchase, purchasedProductDetails);
        }

        private Companion() {
        }

        public final ValidateReceiptRequest create(String profileId, String variationId, String onboardingVariationId, Purchase purchase, ProductDetails product) {
            PurchasedProductDetails.OneTime oneTime;
            AbstractC10379bz0.m10865q(profileId, "profileId");
            AbstractC10379bz0.m10865q(variationId, "variationId");
            AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
            AbstractC10379bz0.m10865q(product, "product");
            String productId = product.getProductId();
            AbstractC10379bz0.m10864p(productId, "product.productId");
            boolean m10859k = AbstractC10379bz0.m10859k(product.getProductType(), "subs");
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = product.getOneTimePurchaseOfferDetails();
            ArrayList arrayList = null;
            if (oneTimePurchaseOfferDetails != null) {
                long priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros();
                String priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
                AbstractC10379bz0.m10864p(priceCurrencyCode, "offerDetails.priceCurrencyCode");
                oneTime = new PurchasedProductDetails.OneTime(priceAmountMicros, priceCurrencyCode);
            } else {
                oneTime = null;
            }
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = product.getSubscriptionOfferDetails();
            if (subscriptionOfferDetails != null) {
                List<ProductDetails.SubscriptionOfferDetails> list = subscriptionOfferDetails;
                int i = 10;
                arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) it.next();
                    String basePlanId = subscriptionOfferDetails2.getBasePlanId();
                    AbstractC10379bz0.m10864p(basePlanId, "offerDetails.basePlanId");
                    String offerId = subscriptionOfferDetails2.getOfferId();
                    List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails2.getPricingPhases().getPricingPhaseList();
                    AbstractC10379bz0.m10864p(pricingPhaseList, "offerDetails.pricingPhases.pricingPhaseList");
                    List<ProductDetails.PricingPhase> list2 = pricingPhaseList;
                    ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, i));
                    for (ProductDetails.PricingPhase pricingPhase : list2) {
                        long priceAmountMicros2 = pricingPhase.getPriceAmountMicros();
                        String priceCurrencyCode2 = pricingPhase.getPriceCurrencyCode();
                        Iterator it2 = it;
                        AbstractC10379bz0.m10864p(priceCurrencyCode2, "pricingPhase.priceCurrencyCode");
                        String billingPeriod = pricingPhase.getBillingPeriod();
                        AbstractC10379bz0.m10864p(billingPeriod, "pricingPhase.billingPeriod");
                        arrayList2.add(new PurchasedProductDetails.Sub.PricingPhase(priceAmountMicros2, priceCurrencyCode2, billingPeriod, pricingPhase.getRecurrenceMode(), pricingPhase.getBillingCycleCount()));
                        it = it2;
                    }
                    arrayList.add(new PurchasedProductDetails.Sub(basePlanId, offerId, arrayList2));
                    it = it;
                    i = 10;
                }
            }
            return create(profileId, productId, variationId, onboardingVariationId, m10859k, purchase, new PurchasedProductDetails(productId, oneTime, arrayList));
        }

        private final ValidateReceiptRequest create(String profileId, String productId, String variationId, String onboardingVariationId, boolean isSubscription, Purchase purchase, PurchasedProductDetails productDetails) {
            String purchaseToken = purchase.getPurchaseToken();
            AbstractC10379bz0.m10864p(purchaseToken, "purchase.purchaseToken");
            return new ValidateReceiptRequest(new Data(profileId, null, new Data.Attributes(profileId, productId, purchaseToken, isSubscription, variationId, onboardingVariationId, productDetails), 2, null));
        }
    }

    public ValidateReceiptRequest(Data data) {
        AbstractC10379bz0.m10865q(data, "data");
        this.data = data;
    }

    public final String getBasePlanId() {
        PurchasedProductDetails.Sub sub;
        List<PurchasedProductDetails.Sub> subscriptionOfferDetails = this.data.getAttributes().getProductDetails().getSubscriptionOfferDetails();
        if (subscriptionOfferDetails == null || (sub = (PurchasedProductDetails.Sub) AbstractC8207tz.m34797S0(subscriptionOfferDetails)) == null) {
            return null;
        }
        return sub.getBasePlanId();
    }

    public final String getOfferId() {
        PurchasedProductDetails.Sub sub;
        List<PurchasedProductDetails.Sub> subscriptionOfferDetails = this.data.getAttributes().getProductDetails().getSubscriptionOfferDetails();
        if (subscriptionOfferDetails == null || (sub = (PurchasedProductDetails.Sub) AbstractC8207tz.m34797S0(subscriptionOfferDetails)) == null) {
            return null;
        }
        return sub.getOfferId();
    }

    public final String getVariationId() {
        return this.data.getAttributes().getVariationId();
    }

    public final String getVendorProductId() {
        return this.data.getAttributes().getProductId();
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data;", "", "id", "", "type", "attributes", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data$Attributes;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data$Attributes;)V", "getAttributes", "()Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data$Attributes;", "getId", "()Ljava/lang/String;", "getType", "Attributes", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Data {

        @JQ1("attributes")
        private final Attributes attributes;

        @JQ1("id")
        private final String id;

        @JQ1("type")
        private final String type;

        @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Data$Attributes;", "", "profileId", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "purchaseToken", "isSubscription", "", "variationId", "onboardingVariationId", "productDetails", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;)V", "()Z", "getOnboardingVariationId", "()Ljava/lang/String;", "getProductDetails", "()Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "getProductId", "getProfileId", "getPurchaseToken", "getVariationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Attributes {

            @JQ1("is_subscription")
            private final boolean isSubscription;

            @JQ1("onboarding_variation_id")
            private final String onboardingVariationId;

            @JQ1("product_details")
            private final PurchasedProductDetails productDetails;

            @JQ1("product_id")
            private final String productId;

            @JQ1(AnalyticsEventTypeAdapter.PROFILE_ID)
            private final String profileId;

            @JQ1("purchase_token")
            private final String purchaseToken;

            @JQ1("variation_id")
            private final String variationId;

            public Attributes(String str, String str2, String str3, boolean z, String str4, String str5, PurchasedProductDetails purchasedProductDetails) {
                AbstractC10379bz0.m10865q(str, "profileId");
                AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                AbstractC10379bz0.m10865q(str3, "purchaseToken");
                AbstractC10379bz0.m10865q(str4, "variationId");
                AbstractC10379bz0.m10865q(purchasedProductDetails, "productDetails");
                this.profileId = str;
                this.productId = str2;
                this.purchaseToken = str3;
                this.isSubscription = z;
                this.variationId = str4;
                this.onboardingVariationId = str5;
                this.productDetails = purchasedProductDetails;
            }

            public final String getOnboardingVariationId() {
                return this.onboardingVariationId;
            }

            public final PurchasedProductDetails getProductDetails() {
                return this.productDetails;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getProfileId() {
                return this.profileId;
            }

            public final String getPurchaseToken() {
                return this.purchaseToken;
            }

            public final String getVariationId() {
                return this.variationId;
            }

            /* renamed from: isSubscription, reason: from getter */
            public final boolean getIsSubscription() {
                return this.isSubscription;
            }
        }

        public Data(String str, String str2, Attributes attributes) {
            AbstractC10379bz0.m10865q(str, "id");
            AbstractC10379bz0.m10865q(str2, "type");
            AbstractC10379bz0.m10865q(attributes, "attributes");
            this.id = str;
            this.type = str2;
            this.attributes = attributes;
        }

        public final Attributes getAttributes() {
            return this.attributes;
        }

        public final String getId() {
            return this.id;
        }

        public final String getType() {
            return this.type;
        }

        public /* synthetic */ Data(String str, String str2, Attributes attributes, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "google_receipt_validation_result" : str2, attributes);
        }
    }
}
