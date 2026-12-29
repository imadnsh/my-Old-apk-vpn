package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseResult;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPurchaseResultTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyPurchaseResultTypeAdapterFactory implements InterfaceC12770qf2 {
    public static final String PROFILE = "profile";
    public static final String PURCHASE_TOKEN = "google_purchase_token";
    public static final String TYPE = "type";

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!AdaptyPurchaseResult.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, Rg2.get(AdaptyProfile.class));
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyPurchaseResultTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public AdaptyPurchaseResult read(C12541pC0 in) {
                AbstractC10379bz0.m10865q(in, "in");
                return null;
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, AdaptyPurchaseResult value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                C11071gC0 c11071gC0 = new C11071gC0();
                AbstractC12607pf2 abstractC12607pf2 = m7078h;
                if (value instanceof AdaptyPurchaseResult.Success) {
                    AdaptyPurchaseResult.Success success = (AdaptyPurchaseResult.Success) value;
                    c11071gC0.m29749o("profile", abstractC12607pf2.toJsonTree(success.getProfile()).m5557j());
                    Purchase purchase = success.getPurchase();
                    c11071gC0.m29752s(AdaptyPurchaseResultTypeAdapterFactory.PURCHASE_TOKEN, purchase != null ? purchase.getPurchaseToken() : null);
                    c11071gC0.m29752s("type", "success");
                } else if (value instanceof AdaptyPurchaseResult.UserCanceled) {
                    c11071gC0.m29752s("type", "user_cancelled");
                } else if (value instanceof AdaptyPurchaseResult.Pending) {
                    c11071gC0.m29752s("type", "pending");
                }
                AbstractC12607pf2.this.write(out, c11071gC0);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyPurchaseResultTypeAdapterFactory.create>");
        return nullSafe;
    }
}
