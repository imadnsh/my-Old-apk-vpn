package com.adapty.internal.data.models;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyPaywallProductTypeAdapterFactory;
import com.adapty.internal.data.serialization.extractors.ProductPALMappingsExtractor;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProductDto;", "", "id", "", "vendorProductId", "paywallProductIndex", "", "accessLevelId", C5126m4.i.f35977m, "basePlanId", "offerId", "timestamp", "", "flowProductId", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getAccessLevelId", "()Ljava/lang/String;", "getBasePlanId", "getFlowProductId", "getId", "getOfferId", "getPaywallProductIndex", "()I", "getProductType", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVendorProductId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ProductDto {

    @JQ1(ProductPALMappingsExtractor.accessLevelIdKey)
    private final String accessLevelId;

    @JQ1(AdaptyFlowPaywallTypeAdapterFactory.BASE_PLAN_ID)
    private final String basePlanId;

    @JQ1(AdaptyPaywallProductTypeAdapterFactory.FLOW_PRODUCT_ID)
    private final String flowProductId;

    @JQ1(AdaptyPaywallProductTypeAdapterFactory.ADAPTY_PRODUCT_ID)
    private final String id;

    @JQ1(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID)
    private final String offerId;

    @JQ1(AdaptyPaywallProductTypeAdapterFactory.PAYWALL_PRODUCT_INDEX)
    private final int paywallProductIndex;

    @JQ1(ProductPALMappingsExtractor.productTypeKey)
    private final String productType;

    @JQ1("timestamp")
    private final Long timestamp;

    @JQ1(ProductPALMappingsExtractor.vendorProductIdKey)
    private final String vendorProductId;

    public ProductDto(String str, String str2, int i, String str3, String str4, String str5, String str6, Long l, String str7) {
        AbstractC10379bz0.m10865q(str3, "accessLevelId");
        AbstractC10379bz0.m10865q(str4, C5126m4.i.f35977m);
        this.id = str;
        this.vendorProductId = str2;
        this.paywallProductIndex = i;
        this.accessLevelId = str3;
        this.productType = str4;
        this.basePlanId = str5;
        this.offerId = str6;
        this.timestamp = l;
        this.flowProductId = str7;
    }

    public final String getAccessLevelId() {
        return this.accessLevelId;
    }

    public final String getBasePlanId() {
        return this.basePlanId;
    }

    public final String getFlowProductId() {
        return this.flowProductId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final int getPaywallProductIndex() {
        return this.paywallProductIndex;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final String getVendorProductId() {
        return this.vendorProductId;
    }
}
