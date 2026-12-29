package com.adapty.internal.crossplatform;

import com.adapty.internal.crossplatform.WebPaywallArgs;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyWebPresentation;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WebPurchaseArgsTypeAdapterFactory implements InterfaceC12770qf2 {
    public static final String BROWSER_IN_APP = "browser_in_app";
    public static final String BROWSER_OUT_APP = "browser_out_app";
    public static final String OPEN_IN = "open_in";
    public static final String PAYWALL = "paywall";
    public static final String PRODUCT = "product";

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!WebPaywallArgs.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, Rg2.get(AdaptyFlowPaywall.class));
        final AbstractC12607pf2 m7078h2 = gson.m7078h(this, Rg2.get(AdaptyPaywallProduct.class));
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, WebPaywallArgs value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
            }

            @Override // p000.AbstractC12607pf2
            public WebPaywallArgs read(C12541pC0 in) {
                Object m34972o;
                Object m34972o2;
                Object m34972o3;
                AbstractC10379bz0.m10865q(in, "in");
                C11071gC0 m5557j = ((PB0) AbstractC12607pf2.this.read(in)).m5557j();
                try {
                    PB0 m29753t = m5557j.m29753t("open_in");
                    String mo5561n = m29753t != null ? m29753t.mo5561n() : null;
                    m34972o = AbstractC10379bz0.m10859k(mo5561n, "browser_in_app") ? AdaptyWebPresentation.InAppBrowser : AbstractC10379bz0.m10859k(mo5561n, "browser_out_app") ? AdaptyWebPresentation.ExternalBrowser : null;
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = null;
                }
                AdaptyWebPresentation adaptyWebPresentation = (AdaptyWebPresentation) m34972o;
                try {
                    m34972o2 = m5557j.m29755v(WebPurchaseArgsTypeAdapterFactory.PAYWALL);
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = null;
                }
                C11071gC0 c11071gC0 = (C11071gC0) m34972o2;
                if (c11071gC0 != null) {
                    Object fromJsonTree = m7078h.fromJsonTree(c11071gC0);
                    AbstractC10379bz0.m10864p(fromJsonTree, "paywallAdapter.fromJsonTree(paywallJson)");
                    return new WebPaywallArgs.Paywall((AdaptyFlowPaywall) fromJsonTree, adaptyWebPresentation);
                }
                try {
                    m34972o3 = m5557j.m29755v("product");
                } catch (Throwable th3) {
                    m34972o3 = AbstractC13426uh0.m34972o(th3);
                }
                if (m34972o3 instanceof C11411iI1) {
                    m34972o3 = null;
                }
                C11071gC0 c11071gC02 = (C11071gC0) m34972o3;
                if (c11071gC02 == null) {
                    return null;
                }
                Object fromJsonTree2 = m7078h2.fromJsonTree(c11071gC02);
                AbstractC10379bz0.m10864p(fromJsonTree2, "productAdapter.fromJsonTree(productJson)");
                return new WebPaywallArgs.Product((AdaptyPaywallProduct) fromJsonTree2, adaptyWebPresentation);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory.create>");
        return nullSafe;
    }
}
