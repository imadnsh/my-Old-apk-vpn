package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyWebPresentation;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11886lC0;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyWebPresentationTypeAdapterFactory implements InterfaceC12770qf2 {
    public static final String BROWSER_IN_APP = "browser_in_app";
    public static final String BROWSER_OUT_APP = "browser_out_app";

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!AdaptyWebPresentation.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyWebPresentationTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public AdaptyWebPresentation read(C12541pC0 in) {
                AbstractC10379bz0.m10865q(in, "in");
                String mo5561n = ((PB0) AbstractC12607pf2.this.read(in)).mo5561n();
                if (AbstractC10379bz0.m10859k(mo5561n, "browser_in_app")) {
                    return AdaptyWebPresentation.InAppBrowser;
                }
                if (AbstractC10379bz0.m10859k(mo5561n, "browser_out_app")) {
                    return AdaptyWebPresentation.ExternalBrowser;
                }
                return null;
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, AdaptyWebPresentation value) {
                String str;
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                if (value instanceof AdaptyWebPresentation.InAppBrowser) {
                    str = "browser_in_app";
                } else {
                    if (!(value instanceof AdaptyWebPresentation.ExternalBrowser)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "browser_out_app";
                }
                AbstractC12607pf2.this.write(out, new C11886lC0(str));
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyWebPresentationTypeAdapterFactory.create>");
        return nullSafe;
    }
}
