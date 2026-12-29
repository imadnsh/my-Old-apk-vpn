package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.utils.Logger;
import com.adapty.utils.AdaptyLogLevel;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.QueryProductDetailsParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreHelper$queryProductDetailsForType$1", m28806f = "StoreManager.kt", m28807l = {470, 477}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreHelper$queryProductDetailsForType$1 extends P32 implements Function2 {
    final /* synthetic */ List<String> $productList;
    final /* synthetic */ String $productType;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StoreHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreHelper$queryProductDetailsForType$1(List<String> list, String str, StoreHelper storeHelper, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$productList = list;
        this.$productType = str;
        this.this$0 = storeHelper;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreHelper$queryProductDetailsForType$1 storeHelper$queryProductDetailsForType$1 = new StoreHelper$queryProductDetailsForType$1(this.$productList, this.$productType, this.this$0, interfaceC8489yF);
        storeHelper$queryProductDetailsForType$1.L$0 = obj;
        return storeHelper$queryProductDetailsForType$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreHelper$queryProductDetailsForType$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AnalyticsEvent.GoogleAPIRequestData.QueryProductDetails create;
        AnalyticsTracker analyticsTracker;
        A90 a90;
        AdaptyError createException;
        AnalyticsTracker analyticsTracker2;
        ProductDetailsResult productDetailsResult;
        AnalyticsTracker analyticsTracker3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a902 = (A90) this.L$0;
            create = AnalyticsEvent.GoogleAPIRequestData.QueryProductDetails.INSTANCE.create(this.$productList, this.$productType);
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, create, null, 2, null);
            QueryProductDetailsParams.Builder newBuilder = QueryProductDetailsParams.newBuilder();
            List<String> list = this.$productList;
            String str = this.$productType;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build());
            }
            QueryProductDetailsParams build = newBuilder.setProductList(arrayList).build();
            AbstractC10379bz0.m10864p(build, "newBuilder().setProductL…  }\n            ).build()");
            BillingClient billingClient = this.this$0.billingClient;
            this.L$0 = a902;
            this.L$1 = create;
            this.label = 1;
            Object queryProductDetails = BillingClientExtKt.queryProductDetails(billingClient, build, this);
            if (queryProductDetails != enumC1281TG) {
                a90 = a902;
                obj = queryProductDetails;
            }
            return enumC1281TG;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            productDetailsResult = (ProductDetailsResult) this.L$1;
            create = (AnalyticsEvent.GoogleAPIRequestData.QueryProductDetails) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.QueryProductDetails.INSTANCE.create(productDetailsResult.getProductDetailsList(), create), null, 2, null);
            return Ti2.f14964a;
        }
        create = (AnalyticsEvent.GoogleAPIRequestData.QueryProductDetails) this.L$1;
        a90 = (A90) this.L$0;
        AbstractC13426uh0.m34954S(obj);
        ProductDetailsResult productDetailsResult2 = (ProductDetailsResult) obj;
        if (productDetailsResult2.getBillingResult().getResponseCode() != 0) {
            createException = this.this$0.createException(productDetailsResult2.getBillingResult(), "on query product details");
            analyticsTracker2 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker2, AnalyticsEvent.GoogleAPIResponseData.QueryProductDetails.INSTANCE.create(createException, create), null, 2, null);
            throw createException;
        }
        if (!productDetailsResult2.getUnfetchedProductList().isEmpty()) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
            String str2 = this.$productType;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC9327Mm1.m4812s("Google Play did not return some of the requested ", str2, " products: ", BillingClientExtKt.toLogString(productDetailsResult2.getUnfetchedProductList())), logger.getLogExecutor());
            }
        }
        this.L$0 = create;
        this.L$1 = productDetailsResult2;
        this.label = 2;
        if (a90.emit(productDetailsResult2, this) != enumC1281TG) {
            productDetailsResult = productDetailsResult2;
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.QueryProductDetails.INSTANCE.create(productDetailsResult.getProductDetailsList(), create), null, 2, null);
            return Ti2.f14964a;
        }
        return enumC1281TG;
    }
}
