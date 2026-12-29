package com.adapty.internal.data.cloud;

import com.android.billingclient.api.UnfetchedProduct;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "", "product", "Lcom/android/billingclient/api/UnfetchedProduct;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BillingClientExtKt$toLogString$1 extends EI0 implements Function1 {
    public static final BillingClientExtKt$toLogString$1 INSTANCE = new BillingClientExtKt$toLogString$1();

    public BillingClientExtKt$toLogString$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(UnfetchedProduct unfetchedProduct) {
        AbstractC10379bz0.m10865q(unfetchedProduct, "product");
        int statusCode = unfetchedProduct.getStatusCode();
        return AbstractC8323vk.m35212w(unfetchedProduct.getProductId(), ": ", statusCode != 2 ? statusCode != 3 ? statusCode != 4 ? GD0.m2526h(unfetchedProduct.getStatusCode(), "UNKNOWN (", ")") : "NO_ELIGIBLE_OFFER" : "PRODUCT_NOT_FOUND" : "INVALID_PRODUCT_ID_FORMAT");
    }
}
