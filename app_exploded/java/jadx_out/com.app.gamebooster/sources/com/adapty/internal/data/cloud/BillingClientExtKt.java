package com.adapty.internal.data.cloud;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.UnfetchedProduct;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5126m4;
import com.unity3d.services.store.gpbl.bridges.billingclient.p021v8.BillingClientBridge;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u0012*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0011H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u0016*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0015H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u001a*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0019H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m32050d2 = {"", "Lcom/android/billingclient/api/UnfetchedProduct;", "", "toLogString", "(Ljava/util/List;)Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Llu;", "value", "LTi2;", "safeResume", "(Llu;Ljava/lang/Object;)V", "Lcom/android/billingclient/api/BillingClient;", "Lcom/android/billingclient/api/QueryProductDetailsParams;", "params", "Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "queryProductDetails", "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryProductDetailsParams;LyF;)Ljava/lang/Object;", "Lcom/android/billingclient/api/QueryPurchasesParams;", "Lcom/adapty/internal/data/cloud/PurchasesResult;", BillingClientBridge.QUERY_PURCHASES_ASYNC_METHOD, "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryPurchasesParams;LyF;)Ljava/lang/Object;", "Lcom/android/billingclient/api/AcknowledgePurchaseParams;", "Lcom/android/billingclient/api/BillingResult;", "acknowledgePurchase", "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/AcknowledgePurchaseParams;LyF;)Ljava/lang/Object;", "Lcom/android/billingclient/api/ConsumeParams;", "Lcom/adapty/internal/data/cloud/ConsumeResult;", "consumePurchase", "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/ConsumeParams;LyF;)Ljava/lang/Object;", "adapty_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BillingClientExtKt {
    public static final Object acknowledgePurchase(BillingClient billingClient, AcknowledgePurchaseParams acknowledgePurchaseParams, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        billingClient.acknowledgePurchase(acknowledgePurchaseParams, new AcknowledgePurchaseResponseListener() { // from class: com.adapty.internal.data.cloud.BillingClientExtKt$acknowledgePurchase$2$1
            @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
            public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                AbstractC10379bz0.m10865q(billingResult, "billingResult");
                BillingClientExtKt.safeResume(InterfaceC7640lu.this, billingResult);
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    public static final Object consumePurchase(BillingClient billingClient, ConsumeParams consumeParams, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        billingClient.consumeAsync(consumeParams, new ConsumeResponseListener() { // from class: com.adapty.internal.data.cloud.BillingClientExtKt$consumePurchase$2$1
            @Override // com.android.billingclient.api.ConsumeResponseListener
            public final void onConsumeResponse(BillingResult billingResult, String str) {
                AbstractC10379bz0.m10865q(billingResult, "billingResult");
                AbstractC10379bz0.m10865q(str, "purchaseToken");
                BillingClientExtKt.safeResume(InterfaceC7640lu.this, new ConsumeResult(billingResult, str));
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    public static final Object queryProductDetails(BillingClient billingClient, QueryProductDetailsParams queryProductDetailsParams, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        billingClient.queryProductDetailsAsync(queryProductDetailsParams, new ProductDetailsResponseListener() { // from class: com.adapty.internal.data.cloud.BillingClientExtKt$queryProductDetails$2$1
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
                AbstractC10379bz0.m10865q(billingResult, "billingResult");
                AbstractC10379bz0.m10865q(queryProductDetailsResult, "queryProductDetailsResult");
                InterfaceC7640lu interfaceC7640lu = InterfaceC7640lu.this;
                List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
                AbstractC10379bz0.m10864p(productDetailsList, "queryProductDetailsResult.productDetailsList");
                List<UnfetchedProduct> unfetchedProductList = queryProductDetailsResult.getUnfetchedProductList();
                AbstractC10379bz0.m10864p(unfetchedProductList, "queryProductDetailsResult.unfetchedProductList");
                BillingClientExtKt.safeResume(interfaceC7640lu, new ProductDetailsResult(billingResult, productDetailsList, unfetchedProductList));
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    public static final Object queryPurchasesAsync(BillingClient billingClient, QueryPurchasesParams queryPurchasesParams, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        billingClient.queryPurchasesAsync(queryPurchasesParams, new PurchasesResponseListener() { // from class: com.adapty.internal.data.cloud.BillingClientExtKt$queryPurchasesAsync$2$1
            @Override // com.android.billingclient.api.PurchasesResponseListener
            public final void onQueryPurchasesResponse(BillingResult billingResult, List<Purchase> list) {
                AbstractC10379bz0.m10865q(billingResult, "billingResult");
                AbstractC10379bz0.m10865q(list, "purchasesList");
                BillingClientExtKt.safeResume(InterfaceC7640lu.this, new PurchasesResult(billingResult, list));
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void safeResume(InterfaceC7640lu interfaceC7640lu, T t) {
        if (interfaceC7640lu.isActive()) {
            try {
                interfaceC7640lu.resumeWith(t);
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
        }
    }

    public static final String toLogString(List<UnfetchedProduct> list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        return AbstractC8207tz.m34802X0(list, null, C5126m4.j.f36037d, C5126m4.j.f36039e, BillingClientExtKt$toLogString$1.INSTANCE, 25);
    }
}
