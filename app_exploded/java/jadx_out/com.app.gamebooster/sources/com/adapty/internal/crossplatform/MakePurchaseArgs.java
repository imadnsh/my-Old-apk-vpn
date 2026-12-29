package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseParameters;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/MakePurchaseArgs;", "", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "parameters", "Lcom/adapty/models/AdaptyPurchaseParameters;", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)V", "getParameters", "()Lcom/adapty/models/AdaptyPurchaseParameters;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MakePurchaseArgs {
    private final AdaptyPurchaseParameters parameters;
    private final AdaptyPaywallProduct product;

    public MakePurchaseArgs(AdaptyPaywallProduct adaptyPaywallProduct, AdaptyPurchaseParameters adaptyPurchaseParameters) {
        AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
        this.product = adaptyPaywallProduct;
        this.parameters = adaptyPurchaseParameters;
    }

    public final AdaptyPurchaseParameters getParameters() {
        return this.parameters;
    }

    public final AdaptyPaywallProduct getProduct() {
        return this.product;
    }
}
