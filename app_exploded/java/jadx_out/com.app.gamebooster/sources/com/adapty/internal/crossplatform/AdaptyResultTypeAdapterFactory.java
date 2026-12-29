package com.adapty.internal.crossplatform;

import com.adapty.utils.AdaptyResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyResultTypeAdapterFactory implements InterfaceC12770qf2 {
    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!AdaptyResult.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, Rg2.get(AdaptyResult.Success.class));
        final AbstractC12607pf2 m7078h2 = gson.m7078h(this, Rg2.get(AdaptyResult.Error.class));
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyResultTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public AdaptyResult<?> read(C12541pC0 in) {
                AbstractC10379bz0.m10865q(in, "in");
                return null;
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, AdaptyResult<?> value) {
                C11071gC0 m5557j;
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                if (value instanceof AdaptyResult.Success) {
                    m5557j = AbstractC12607pf2.this.toJsonTree(value).m5557j();
                    m5557j.m29749o("success", m5557j.m29757x("value"));
                    if (((AdaptyResult.Success) value).getValue() == null) {
                        out.f5564k = true;
                    }
                } else {
                    if (!(value instanceof AdaptyResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m5557j = m7078h2.toJsonTree(value).m5557j();
                }
                m7077g.write(out, m5557j);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyResultTypeAdapterFactory.create>");
        return nullSafe;
    }
}
