package com.adapty.models;

import com.adapty.internal.domain.models.BackendProduct;
import com.android.billingclient.api.ProductDetails;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002-.Bs\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006/"}, m32050d2 = {"Lcom/adapty/models/AdaptyPaywallProduct;", "", "vendorProductId", "", "localizedTitle", "localizedDescription", "paywallName", "paywallABTestName", "variationId", "accessLevelId", C5126m4.i.f35977m, "price", "Lcom/adapty/models/AdaptyPaywallProduct$Price;", "subscriptionDetails", "Lcom/adapty/models/AdaptyProductSubscriptionDetails;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "webPurchaseUrl", "payloadData", "Lcom/adapty/models/AdaptyPaywallProduct$Payload;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPaywallProduct$Price;Lcom/adapty/models/AdaptyProductSubscriptionDetails;Lcom/android/billingclient/api/ProductDetails;Ljava/lang/String;Lcom/adapty/models/AdaptyPaywallProduct$Payload;)V", "getAccessLevelId", "()Ljava/lang/String;", "getLocalizedDescription", "getLocalizedTitle", "getPayloadData$adapty_release", "()Lcom/adapty/models/AdaptyPaywallProduct$Payload;", "getPaywallABTestName", "getPaywallName", "getPrice", "()Lcom/adapty/models/AdaptyPaywallProduct$Price;", "getProductDetails", "()Lcom/android/billingclient/api/ProductDetails;", "getProductType", "getSubscriptionDetails", "()Lcom/adapty/models/AdaptyProductSubscriptionDetails;", "getVariationId", "getVendorProductId", "getWebPurchaseUrl$adapty_release", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Payload", "Price", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyPaywallProduct {
    private final String accessLevelId;
    private final String localizedDescription;
    private final String localizedTitle;
    private final Payload payloadData;
    private final String paywallABTestName;
    private final String paywallName;
    private final Price price;
    private final ProductDetails productDetails;
    private final String productType;
    private final AdaptyProductSubscriptionDetails subscriptionDetails;
    private final String variationId;
    private final String vendorProductId;
    private final String webPurchaseUrl;

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001BC\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/models/AdaptyPaywallProduct$Payload;", "", "priceAmountMicros", "", "currencyCode", "", "type", "subscriptionData", "Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;", "paywallProductIndex", "", "adaptyProductId", "flowProductId", "(JLjava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;ILjava/lang/String;Ljava/lang/String;)V", "getAdaptyProductId", "()Ljava/lang/String;", "getCurrencyCode", "getFlowProductId", "getPaywallProductIndex", "()I", "getPriceAmountMicros", "()J", "getSubscriptionData", "()Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;", "getType", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Payload {
        private final String adaptyProductId;
        private final String currencyCode;
        private final String flowProductId;
        private final int paywallProductIndex;
        private final long priceAmountMicros;
        private final BackendProduct.SubscriptionData subscriptionData;
        private final String type;

        public Payload(long j, String str, String str2, BackendProduct.SubscriptionData subscriptionData, int i, String str3, String str4) {
            AbstractC10379bz0.m10865q(str, "currencyCode");
            AbstractC10379bz0.m10865q(str2, "type");
            AbstractC10379bz0.m10865q(str3, "adaptyProductId");
            this.priceAmountMicros = j;
            this.currencyCode = str;
            this.type = str2;
            this.subscriptionData = subscriptionData;
            this.paywallProductIndex = i;
            this.adaptyProductId = str3;
            this.flowProductId = str4;
        }

        public final String getAdaptyProductId() {
            return this.adaptyProductId;
        }

        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        public final String getFlowProductId() {
            return this.flowProductId;
        }

        public final int getPaywallProductIndex() {
            return this.paywallProductIndex;
        }

        public final long getPriceAmountMicros() {
            return this.priceAmountMicros;
        }

        public final BackendProduct.SubscriptionData getSubscriptionData() {
            return this.subscriptionData;
        }

        public final String getType() {
            return this.type;
        }
    }

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/models/AdaptyPaywallProduct$Price;", "", "amount", "Ljava/math/BigDecimal;", "localizedString", "", "currencyCode", "currencySymbol", "(Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/math/BigDecimal;", "getCurrencyCode", "()Ljava/lang/String;", "getCurrencySymbol", "getLocalizedString", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Price {
        private final BigDecimal amount;
        private final String currencyCode;
        private final String currencySymbol;
        private final String localizedString;

        public Price(BigDecimal bigDecimal, String str, String str2, String str3) {
            AbstractC10379bz0.m10865q(bigDecimal, "amount");
            AbstractC10379bz0.m10865q(str, "localizedString");
            AbstractC10379bz0.m10865q(str2, "currencyCode");
            AbstractC10379bz0.m10865q(str3, "currencySymbol");
            this.amount = bigDecimal;
            this.localizedString = str;
            this.currencyCode = str2;
            this.currencySymbol = str3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Price.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyPaywallProduct.Price");
            Price price = (Price) other;
            return AbstractC10379bz0.m10859k(this.amount, price.amount) && AbstractC10379bz0.m10859k(this.localizedString, price.localizedString) && AbstractC10379bz0.m10859k(this.currencyCode, price.currencyCode) && AbstractC10379bz0.m10859k(this.currencySymbol, price.currencySymbol);
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        public final String getCurrencySymbol() {
            return this.currencySymbol;
        }

        public final String getLocalizedString() {
            return this.localizedString;
        }

        public int hashCode() {
            return this.currencySymbol.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.amount.hashCode() * 31, 31, this.localizedString), 31, this.currencyCode);
        }

        public String toString() {
            BigDecimal bigDecimal = this.amount;
            String str = this.localizedString;
            String str2 = this.currencyCode;
            String str3 = this.currencySymbol;
            StringBuilder sb = new StringBuilder("Price(amount=");
            sb.append(bigDecimal);
            sb.append(", localizedString=");
            sb.append(str);
            sb.append(", currencyCode=");
            return AbstractC8432xM.m35722h(sb, str2, ", currencySymbol=", str3, ")");
        }
    }

    public AdaptyPaywallProduct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Price price, AdaptyProductSubscriptionDetails adaptyProductSubscriptionDetails, ProductDetails productDetails, String str9, Payload payload) {
        AbstractC10379bz0.m10865q(str, "vendorProductId");
        AbstractC10379bz0.m10865q(str2, "localizedTitle");
        AbstractC10379bz0.m10865q(str3, "localizedDescription");
        AbstractC10379bz0.m10865q(str4, "paywallName");
        AbstractC10379bz0.m10865q(str5, "paywallABTestName");
        AbstractC10379bz0.m10865q(str6, "variationId");
        AbstractC10379bz0.m10865q(str7, "accessLevelId");
        AbstractC10379bz0.m10865q(str8, C5126m4.i.f35977m);
        AbstractC10379bz0.m10865q(price, "price");
        AbstractC10379bz0.m10865q(productDetails, "productDetails");
        AbstractC10379bz0.m10865q(payload, "payloadData");
        this.vendorProductId = str;
        this.localizedTitle = str2;
        this.localizedDescription = str3;
        this.paywallName = str4;
        this.paywallABTestName = str5;
        this.variationId = str6;
        this.accessLevelId = str7;
        this.productType = str8;
        this.price = price;
        this.subscriptionDetails = adaptyProductSubscriptionDetails;
        this.productDetails = productDetails;
        this.webPurchaseUrl = str9;
        this.payloadData = payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyPaywallProduct.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyPaywallProduct");
        AdaptyPaywallProduct adaptyPaywallProduct = (AdaptyPaywallProduct) other;
        return AbstractC10379bz0.m10859k(this.vendorProductId, adaptyPaywallProduct.vendorProductId) && AbstractC10379bz0.m10859k(this.localizedTitle, adaptyPaywallProduct.localizedTitle) && AbstractC10379bz0.m10859k(this.localizedDescription, adaptyPaywallProduct.localizedDescription) && AbstractC10379bz0.m10859k(this.paywallName, adaptyPaywallProduct.paywallName) && AbstractC10379bz0.m10859k(this.paywallABTestName, adaptyPaywallProduct.paywallABTestName) && AbstractC10379bz0.m10859k(this.variationId, adaptyPaywallProduct.variationId) && AbstractC10379bz0.m10859k(this.accessLevelId, adaptyPaywallProduct.accessLevelId) && AbstractC10379bz0.m10859k(this.productType, adaptyPaywallProduct.productType) && AbstractC10379bz0.m10859k(this.price, adaptyPaywallProduct.price) && AbstractC10379bz0.m10859k(this.subscriptionDetails, adaptyPaywallProduct.subscriptionDetails) && AbstractC10379bz0.m10859k(this.productDetails, adaptyPaywallProduct.productDetails);
    }

    public final String getAccessLevelId() {
        return this.accessLevelId;
    }

    public final String getLocalizedDescription() {
        return this.localizedDescription;
    }

    public final String getLocalizedTitle() {
        return this.localizedTitle;
    }

    /* renamed from: getPayloadData$adapty_release, reason: from getter */
    public final /* synthetic */ Payload getPayloadData() {
        return this.payloadData;
    }

    public final String getPaywallABTestName() {
        return this.paywallABTestName;
    }

    public final String getPaywallName() {
        return this.paywallName;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final ProductDetails getProductDetails() {
        return this.productDetails;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final AdaptyProductSubscriptionDetails getSubscriptionDetails() {
        return this.subscriptionDetails;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public final String getVendorProductId() {
        return this.vendorProductId;
    }

    /* renamed from: getWebPurchaseUrl$adapty_release, reason: from getter */
    public final /* synthetic */ String getWebPurchaseUrl() {
        return this.webPurchaseUrl;
    }

    public int hashCode() {
        int hashCode = (this.price.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.vendorProductId.hashCode() * 31, 31, this.localizedTitle), 31, this.localizedDescription), 31, this.paywallName), 31, this.paywallABTestName), 31, this.variationId), 31, this.accessLevelId), 31, this.productType)) * 31;
        AdaptyProductSubscriptionDetails adaptyProductSubscriptionDetails = this.subscriptionDetails;
        return this.productDetails.hashCode() + ((hashCode + (adaptyProductSubscriptionDetails != null ? adaptyProductSubscriptionDetails.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.vendorProductId;
        String str2 = this.localizedTitle;
        String str3 = this.localizedDescription;
        String str4 = this.paywallName;
        String str5 = this.paywallABTestName;
        String str6 = this.variationId;
        String str7 = this.accessLevelId;
        Price price = this.price;
        AdaptyProductSubscriptionDetails adaptyProductSubscriptionDetails = this.subscriptionDetails;
        ProductDetails productDetails = this.productDetails;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyPaywallProduct(vendorProductId=", str, ", localizedTitle=", str2, ", localizedDescription=");
        AbstractC8323vk.m35210u(m34593k, str3, ", paywallName=", str4, ", paywallABTestName=");
        AbstractC8323vk.m35210u(m34593k, str5, ", variationId=", str6, ", accessLevelId=");
        m34593k.append(str7);
        m34593k.append(", price=");
        m34593k.append(price);
        m34593k.append(", subscriptionDetails=");
        m34593k.append(adaptyProductSubscriptionDetails);
        m34593k.append(", productDetails=");
        m34593k.append(productDetails);
        m34593k.append(")");
        return m34593k.toString();
    }
}
