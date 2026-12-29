package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryPurchasesParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForType$1", m28806f = "StoreManager.kt", m28807l = {493, 495}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "", "Lcom/android/billingclient/api/Purchase;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreHelper$queryActivePurchasesForType$1 extends P32 implements Function2 {
    final /* synthetic */ String $type;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StoreHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreHelper$queryActivePurchasesForType$1(String str, StoreHelper storeHelper, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$type = str;
        this.this$0 = storeHelper;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreHelper$queryActivePurchasesForType$1 storeHelper$queryActivePurchasesForType$1 = new StoreHelper$queryActivePurchasesForType$1(this.$type, this.this$0, interfaceC8489yF);
        storeHelper$queryActivePurchasesForType$1.L$0 = obj;
        return storeHelper$queryActivePurchasesForType$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreHelper$queryActivePurchasesForType$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AnalyticsEvent.GoogleAPIRequestData.QueryActivePurchases create;
        AnalyticsTracker analyticsTracker;
        A90 a90;
        AdaptyError createException;
        AnalyticsTracker analyticsTracker2;
        PurchasesResult purchasesResult;
        AnalyticsTracker analyticsTracker3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a902 = (A90) this.L$0;
            create = AnalyticsEvent.GoogleAPIRequestData.QueryActivePurchases.INSTANCE.create(this.$type);
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, create, null, 2, null);
            QueryPurchasesParams build = QueryPurchasesParams.newBuilder().setProductType(this.$type).build();
            AbstractC10379bz0.m10864p(build, "newBuilder().setProductType(type).build()");
            BillingClient billingClient = this.this$0.billingClient;
            this.L$0 = a902;
            this.L$1 = create;
            this.label = 1;
            Object queryPurchasesAsync = BillingClientExtKt.queryPurchasesAsync(billingClient, build, this);
            if (queryPurchasesAsync != enumC1281TG) {
                a90 = a902;
                obj = queryPurchasesAsync;
            }
            return enumC1281TG;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            purchasesResult = (PurchasesResult) this.L$1;
            create = (AnalyticsEvent.GoogleAPIRequestData.QueryActivePurchases) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.QueryActivePurchases.INSTANCE.create(purchasesResult.getPurchasesList(), create), null, 2, null);
            return Ti2.f14964a;
        }
        create = (AnalyticsEvent.GoogleAPIRequestData.QueryActivePurchases) this.L$1;
        a90 = (A90) this.L$0;
        AbstractC13426uh0.m34954S(obj);
        PurchasesResult purchasesResult2 = (PurchasesResult) obj;
        if (purchasesResult2.getBillingResult().getResponseCode() != 0) {
            createException = this.this$0.createException(purchasesResult2.getBillingResult(), "on query active purchases");
            analyticsTracker2 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker2, AnalyticsEvent.GoogleAPIResponseData.QueryActivePurchases.INSTANCE.create(createException, create), null, 2, null);
            throw createException;
        }
        List<Purchase> purchasesList = purchasesResult2.getPurchasesList();
        this.L$0 = create;
        this.L$1 = purchasesResult2;
        this.label = 2;
        if (a90.emit(purchasesList, this) != enumC1281TG) {
            purchasesResult = purchasesResult2;
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.QueryActivePurchases.INSTANCE.create(purchasesResult.getPurchasesList(), create), null, 2, null);
            return Ti2.f14964a;
        }
        return enumC1281TG;
    }
}
