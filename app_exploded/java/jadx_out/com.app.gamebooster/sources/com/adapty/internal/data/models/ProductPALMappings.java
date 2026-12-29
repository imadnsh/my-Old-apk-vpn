package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.extractors.ProductPALMappingsExtractor;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProductPALMappings;", "", "items", "", "", "Lcom/adapty/internal/data/models/ProductPALMappings$Item;", "(Ljava/util/Map;)V", "getItems", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Item", "ItemExtended", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class ProductPALMappings {

    @JQ1("items")
    private final Map<String, Item> items;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProductPALMappings$Item;", "", "accessLevelId", "", C5126m4.i.f35977m, "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessLevelId", "()Ljava/lang/String;", "getProductType", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Item {

        @JQ1(ProductPALMappingsExtractor.accessLevelIdKey)
        private final String accessLevelId;

        @JQ1(ProductPALMappingsExtractor.productTypeKey)
        private final String productType;

        public Item(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "accessLevelId");
            AbstractC10379bz0.m10865q(str2, C5126m4.i.f35977m);
            this.accessLevelId = str;
            this.productType = str2;
        }

        public final String getAccessLevelId() {
            return this.accessLevelId;
        }

        public final String getProductType() {
            return this.productType;
        }
    }

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;", "", "vendorProductId", "", "basePlanId", "offerId", "accessLevelId", C5126m4.i.f35977m, FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "endTimestamp", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;J)V", "getAccessLevelId", "()Ljava/lang/String;", "getBasePlanId", "getEndTimestamp", "()J", "isLifetime", "", "()Z", "getOfferId", "getProductType", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "transactionId", "getTransactionId", "getVendorProductId", "willRenew", "getWillRenew", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ItemExtended {
        private final String accessLevelId;
        private final String basePlanId;
        private final long endTimestamp;
        private final String offerId;
        private final String productType;
        private final Purchase purchase;
        private final String vendorProductId;

        public ItemExtended(String str, String str2, String str3, String str4, String str5, Purchase purchase, long j) {
            AbstractC10379bz0.m10865q(str, "vendorProductId");
            AbstractC10379bz0.m10865q(str4, "accessLevelId");
            AbstractC10379bz0.m10865q(str5, C5126m4.i.f35977m);
            AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
            this.vendorProductId = str;
            this.basePlanId = str2;
            this.offerId = str3;
            this.accessLevelId = str4;
            this.productType = str5;
            this.purchase = purchase;
            this.endTimestamp = j;
        }

        public final String getAccessLevelId() {
            return this.accessLevelId;
        }

        public final String getBasePlanId() {
            return this.basePlanId;
        }

        public final long getEndTimestamp() {
            return this.endTimestamp;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final String getProductType() {
            return this.productType;
        }

        public final Purchase getPurchase() {
            return this.purchase;
        }

        public final String getTransactionId() {
            return this.purchase.getOrderId();
        }

        public final String getVendorProductId() {
            return this.vendorProductId;
        }

        public final boolean getWillRenew() {
            return this.purchase.isAutoRenewing();
        }

        public final boolean isLifetime() {
            return this.endTimestamp == Long.MAX_VALUE;
        }
    }

    public ProductPALMappings(Map<String, Item> map) {
        AbstractC10379bz0.m10865q(map, "items");
        this.items = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductPALMappings copy$default(ProductPALMappings productPALMappings, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = productPALMappings.items;
        }
        return productPALMappings.copy(map);
    }

    public final Map<String, Item> component1() {
        return this.items;
    }

    public final ProductPALMappings copy(Map<String, Item> items) {
        AbstractC10379bz0.m10865q(items, "items");
        return new ProductPALMappings(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductPALMappings) && AbstractC10379bz0.m10859k(this.items, ((ProductPALMappings) other).items);
    }

    public final Map<String, Item> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "ProductPALMappings(items=" + this.items + ")";
    }
}
