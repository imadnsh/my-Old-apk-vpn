package com.adapty.internal.data.cloud;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.UnfetchedProduct;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "productDetailsList", "", "Lcom/android/billingclient/api/ProductDetails;", "unfetchedProductList", "Lcom/android/billingclient/api/UnfetchedProduct;", "(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;Ljava/util/List;)V", "getBillingResult", "()Lcom/android/billingclient/api/BillingResult;", "getProductDetailsList", "()Ljava/util/List;", "getUnfetchedProductList", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class ProductDetailsResult {
    private final BillingResult billingResult;
    private final List<ProductDetails> productDetailsList;
    private final List<UnfetchedProduct> unfetchedProductList;

    public ProductDetailsResult(BillingResult billingResult, List<ProductDetails> list, List<UnfetchedProduct> list2) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        AbstractC10379bz0.m10865q(list, "productDetailsList");
        AbstractC10379bz0.m10865q(list2, "unfetchedProductList");
        this.billingResult = billingResult;
        this.productDetailsList = list;
        this.unfetchedProductList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailsResult copy$default(ProductDetailsResult productDetailsResult, BillingResult billingResult, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            billingResult = productDetailsResult.billingResult;
        }
        if ((i & 2) != 0) {
            list = productDetailsResult.productDetailsList;
        }
        if ((i & 4) != 0) {
            list2 = productDetailsResult.unfetchedProductList;
        }
        return productDetailsResult.copy(billingResult, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final BillingResult getBillingResult() {
        return this.billingResult;
    }

    public final List<ProductDetails> component2() {
        return this.productDetailsList;
    }

    public final List<UnfetchedProduct> component3() {
        return this.unfetchedProductList;
    }

    public final ProductDetailsResult copy(BillingResult billingResult, List<ProductDetails> productDetailsList, List<UnfetchedProduct> unfetchedProductList) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        AbstractC10379bz0.m10865q(productDetailsList, "productDetailsList");
        AbstractC10379bz0.m10865q(unfetchedProductList, "unfetchedProductList");
        return new ProductDetailsResult(billingResult, productDetailsList, unfetchedProductList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailsResult)) {
            return false;
        }
        ProductDetailsResult productDetailsResult = (ProductDetailsResult) other;
        return AbstractC10379bz0.m10859k(this.billingResult, productDetailsResult.billingResult) && AbstractC10379bz0.m10859k(this.productDetailsList, productDetailsResult.productDetailsList) && AbstractC10379bz0.m10859k(this.unfetchedProductList, productDetailsResult.unfetchedProductList);
    }

    public final BillingResult getBillingResult() {
        return this.billingResult;
    }

    public final List<ProductDetails> getProductDetailsList() {
        return this.productDetailsList;
    }

    public final List<UnfetchedProduct> getUnfetchedProductList() {
        return this.unfetchedProductList;
    }

    public int hashCode() {
        return this.unfetchedProductList.hashCode() + AbstractC13186t92.m34586d(this.billingResult.hashCode() * 31, 31, this.productDetailsList);
    }

    public String toString() {
        return "ProductDetailsResult(billingResult=" + this.billingResult + ", productDetailsList=" + this.productDetailsList + ", unfetchedProductList=" + this.unfetchedProductList + ")";
    }
}
