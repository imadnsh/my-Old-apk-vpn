package com.adapty.internal.data.models;

import com.adapty.internal.data.models.requests.PurchasedProductDetails;
import com.ironsource.C5266r2;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/models/RestoreProductInfo;", "", "isSubscription", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "purchaseToken", "productDetails", "Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/requests/PurchasedProductDetails;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProductId", "()Ljava/lang/String;", "getPurchaseToken", "equals", C5266r2.f37146d, "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RestoreProductInfo {

    @JQ1("is_subscription")
    private final Boolean isSubscription;

    @JQ1("product_details")
    private final PurchasedProductDetails productDetails;

    @JQ1("product_id")
    private final String productId;

    @JQ1("purchase_token")
    private final String purchaseToken;

    public RestoreProductInfo(Boolean bool, String str, String str2, PurchasedProductDetails purchasedProductDetails) {
        this.isSubscription = bool;
        this.productId = str;
        this.purchaseToken = str2;
        this.productDetails = purchasedProductDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!RestoreProductInfo.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.RestoreProductInfo");
        return AbstractC10379bz0.m10859k(this.purchaseToken, ((RestoreProductInfo) other).purchaseToken);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public int hashCode() {
        String str = this.purchaseToken;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* renamed from: isSubscription, reason: from getter */
    public final Boolean getIsSubscription() {
        return this.isSubscription;
    }
}
