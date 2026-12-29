package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.Purchase;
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

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreHelper$consumePurchase$1", m28806f = "StoreManager.kt", m28807l = {537, 539}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LA90;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreHelper$consumePurchase$1 extends P32 implements Function2 {
    final /* synthetic */ Purchase $purchase;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StoreHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreHelper$consumePurchase$1(Purchase purchase, StoreHelper storeHelper, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$purchase = purchase;
        this.this$0 = storeHelper;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreHelper$consumePurchase$1 storeHelper$consumePurchase$1 = new StoreHelper$consumePurchase$1(this.$purchase, this.this$0, interfaceC8489yF);
        storeHelper$consumePurchase$1.L$0 = obj;
        return storeHelper$consumePurchase$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreHelper$consumePurchase$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AnalyticsEvent.GoogleAPIRequestData.ConsumePurchase create;
        AnalyticsTracker analyticsTracker;
        A90 a90;
        AdaptyError createException;
        AnalyticsTracker analyticsTracker2;
        AnalyticsEvent.GoogleAPIRequestData.ConsumePurchase consumePurchase;
        AnalyticsTracker analyticsTracker3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a902 = (A90) this.L$0;
            create = AnalyticsEvent.GoogleAPIRequestData.ConsumePurchase.INSTANCE.create(this.$purchase);
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, create, null, 2, null);
            ConsumeParams build = ConsumeParams.newBuilder().setPurchaseToken(this.$purchase.getPurchaseToken()).build();
            AbstractC10379bz0.m10864p(build, "newBuilder()\n           …\n                .build()");
            BillingClient billingClient = this.this$0.billingClient;
            this.L$0 = a902;
            this.L$1 = create;
            this.label = 1;
            Object consumePurchase2 = BillingClientExtKt.consumePurchase(billingClient, build, this);
            if (consumePurchase2 != enumC1281TG) {
                a90 = a902;
                obj = consumePurchase2;
            }
            return enumC1281TG;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            consumePurchase = (AnalyticsEvent.GoogleAPIRequestData.ConsumePurchase) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.Companion.create$default(AnalyticsEvent.GoogleAPIResponseData.INSTANCE, consumePurchase, null, 2, null), null, 2, null);
            return ti2;
        }
        create = (AnalyticsEvent.GoogleAPIRequestData.ConsumePurchase) this.L$1;
        a90 = (A90) this.L$0;
        AbstractC13426uh0.m34954S(obj);
        BillingResult billingResult = ((ConsumeResult) obj).getBillingResult();
        if (billingResult.getResponseCode() != 0) {
            createException = this.this$0.createException(billingResult, "on consume");
            analyticsTracker2 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker2, AnalyticsEvent.GoogleAPIResponseData.INSTANCE.create(create, createException), null, 2, null);
            throw createException;
        }
        this.L$0 = create;
        this.L$1 = null;
        this.label = 2;
        if (a90.emit(ti2, this) != enumC1281TG) {
            consumePurchase = create;
            analyticsTracker3 = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker3, AnalyticsEvent.GoogleAPIResponseData.Companion.create$default(AnalyticsEvent.GoogleAPIResponseData.INSTANCE, consumePurchase, null, 2, null), null, 2, null);
            return ti2;
        }
        return enumC1281TG;
    }
}
