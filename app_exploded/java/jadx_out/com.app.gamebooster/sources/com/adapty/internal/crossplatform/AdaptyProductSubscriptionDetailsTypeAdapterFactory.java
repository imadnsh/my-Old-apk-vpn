package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.C14167zB0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyProductSubscriptionDetailsTypeAdapterFactory implements InterfaceC12770qf2 {
    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!AdaptyProductSubscriptionDetails.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, Rg2.get(AdaptyProductSubscriptionDetails.class));
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public AdaptyProductSubscriptionDetails read(C12541pC0 in) {
                AbstractC10379bz0.m10865q(in, "in");
                C11071gC0 m5557j = ((PB0) m7077g.read(in)).m5557j();
                m5557j.m29757x("offer");
                return (AdaptyProductSubscriptionDetails) AbstractC12607pf2.this.fromJsonTree(m5557j);
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, AdaptyProductSubscriptionDetails value) {
                PB0 m29757x;
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                C11071gC0 m5557j = AbstractC12607pf2.this.toJsonTree(value).m5557j();
                PB0 m29757x2 = m5557j.m29757x("introductory_offer_phases");
                if (m29757x2 != null && (m29757x2 instanceof C14167zB0) && !((C14167zB0) m29757x2).f61712a.isEmpty() && (m29757x = m5557j.m29757x(AdaptyFlowPaywallTypeAdapterFactory.OFFER_ID)) != null) {
                    C11071gC0 c11071gC0 = new C11071gC0();
                    c11071gC0.m29749o("id", m29757x);
                    c11071gC0.m29752s("type", "introductory");
                    C11071gC0 c11071gC02 = new C11071gC0();
                    c11071gC02.m29749o("phases", m29757x2);
                    c11071gC02.m29749o("offer_identifier", c11071gC0);
                    UtilsKt.moveNodeIfExists(m5557j, c11071gC02, "offer_tags");
                    m5557j.m29749o("offer", c11071gC02);
                }
                m7077g.write(out, m5557j);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyProductSubscriptionDetailsTypeAdapterFactory.create>");
        return nullSafe;
    }
}
