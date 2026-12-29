package com.adapty.internal.crossplatform;

import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.internal.domain.models.ProductType;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyProductTypeTypeAdapterFactory implements InterfaceC12770qf2 {
    private static final String BASE_PLAN_ID = "base_plan_id";
    private static final String IS_CONSUMABLE = "is_consumable";
    private static final String OFFER_ID = "offer_id";

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!ProductType.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyProductTypeTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public ProductType read(C12541pC0 in) {
                AbstractC10379bz0.m10865q(in, "in");
                C11071gC0 m5557j = ((PB0) AbstractC12607pf2.this.read(in)).m5557j();
                PB0 m29757x = m5557j.m29757x(AdaptyFlowPaywallTypeAdapterFactory.BASE_PLAN_ID);
                C11886lC0 c11886lC0 = m29757x instanceof C11886lC0 ? (C11886lC0) m29757x : null;
                String mo5561n = c11886lC0 != null ? c11886lC0.mo5561n() : null;
                PB0 m29757x2 = m5557j.m29757x(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID);
                C11886lC0 c11886lC02 = m29757x2 instanceof C11886lC0 ? (C11886lC0) m29757x2 : null;
                String mo5561n2 = c11886lC02 != null ? c11886lC02.mo5561n() : null;
                PB0 m29757x3 = m5557j.m29757x(AdaptyFlowPaywallTypeAdapterFactory.IS_CONSUMABLE);
                C11886lC0 c11886lC03 = m29757x3 instanceof C11886lC0 ? (C11886lC0) m29757x3 : null;
                boolean mo5554b = c11886lC03 != null ? c11886lC03.mo5554b() : false;
                BackendProduct.SubscriptionData subscriptionData = mo5561n != null ? new BackendProduct.SubscriptionData(mo5561n, mo5561n2) : null;
                return subscriptionData != null ? new ProductType.Subscription(subscriptionData) : mo5554b ? ProductType.Consumable.INSTANCE : ProductType.NonConsumable.INSTANCE;
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, ProductType value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                C11071gC0 c11071gC0 = new C11071gC0();
                if (value instanceof ProductType.Subscription) {
                    BackendProduct.SubscriptionData subscriptionData = ((ProductType.Subscription) value).getSubscriptionData();
                    c11071gC0.m29752s(AdaptyFlowPaywallTypeAdapterFactory.BASE_PLAN_ID, subscriptionData.getBasePlanId());
                    String offerId = subscriptionData.getOfferId();
                    if (offerId != null) {
                        c11071gC0.m29752s(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID, offerId);
                    }
                }
                c11071gC0.m29751r(AdaptyFlowPaywallTypeAdapterFactory.IS_CONSUMABLE, Boolean.valueOf(value instanceof ProductType.Consumable));
                AbstractC12607pf2.this.write(out, c11071gC0);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyProductTypeTypeAdapterFactory.create>");
        return nullSafe;
    }
}
