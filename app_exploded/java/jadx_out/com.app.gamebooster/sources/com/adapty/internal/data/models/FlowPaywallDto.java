package com.adapty.internal.data.models;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/FlowPaywallDto;", "", "name", "", "variationId", "id", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Ljava/util/ArrayList;", "Lcom/adapty/internal/data/models/ProductDto;", "Lkotlin/collections/ArrayList;", "webPurchaseUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getProducts", "()Ljava/util/ArrayList;", "getVariationId", "getWebPurchaseUrl", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FlowPaywallDto {

    @JQ1("paywall_id")
    private final String id;

    @JQ1("paywall_name")
    private final String name;

    @JQ1(AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS)
    private final ArrayList<ProductDto> products;

    @JQ1("variation_id")
    private final String variationId;

    @JQ1("web_purchase_url")
    private final String webPurchaseUrl;

    public FlowPaywallDto(String str, String str2, String str3, ArrayList<ProductDto> arrayList, String str4) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(str3, "id");
        AbstractC10379bz0.m10865q(arrayList, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        this.name = str;
        this.variationId = str2;
        this.id = str3;
        this.products = arrayList;
        this.webPurchaseUrl = str4;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<ProductDto> getProducts() {
        return this.products;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public final String getWebPurchaseUrl() {
        return this.webPurchaseUrl;
    }
}
