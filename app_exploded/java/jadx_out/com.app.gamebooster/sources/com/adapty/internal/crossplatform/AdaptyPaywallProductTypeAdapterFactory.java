package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPaywallProduct;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C12541pC0;
import p000.HC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/models/AdaptyPaywallProduct;", "<init>", "()V", "LHC0;", "out", "value", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "LTi2;", "write", "(LHC0;Lcom/adapty/models/AdaptyPaywallProduct;Lpf2;Lpf2;)V", "LpC0;", "in", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPaywallProduct;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyPaywallProductTypeAdapterFactory extends BaseTypeAdapterFactory<AdaptyPaywallProduct> {

    @Deprecated
    public static final String ADAPTY_PRODUCT_ID = "adapty_product_id";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String FLOW_PRODUCT_ID = "flow_product_id";

    @Deprecated
    public static final String PAYLOAD_DATA = "payload_data";

    @Deprecated
    public static final String PAYWALL_PRODUCT_INDEX = "paywall_product_index";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;", "", "()V", "ADAPTY_PRODUCT_ID", "", "FLOW_PRODUCT_ID", "PAYLOAD_DATA", "PAYWALL_PRODUCT_INDEX", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdaptyPaywallProductTypeAdapterFactory() {
        super(AdaptyPaywallProduct.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public AdaptyPaywallProduct read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = ((PB0) elementAdapter.read(in)).m5557j();
        String mo5561n = m5557j.m29753t(PAYLOAD_DATA).mo5561n();
        AbstractC10379bz0.m10864p(mo5561n, "jsonObject.get(PAYLOAD_DATA).asString");
        C11071gC0 m5557j2 = ((PB0) elementAdapter.fromJson(UtilsKt.fromBase64(mo5561n))).m5557j();
        UtilsKt.moveNode(m5557j, m5557j2, PAYWALL_PRODUCT_INDEX, new C11886lC0((Number) (-1)));
        UtilsKt.moveNode(m5557j, m5557j2, ADAPTY_PRODUCT_ID, new C11886lC0("unknown"));
        UtilsKt.moveNodeIfExists(m5557j, m5557j2, FLOW_PRODUCT_ID);
        m5557j.m29749o(PAYLOAD_DATA, m5557j2);
        return (AdaptyPaywallProduct) delegateAdapter.fromJsonTree(m5557j);
    }

    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public void write(HC0 out, AdaptyPaywallProduct value, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(out, "out");
        AbstractC10379bz0.m10865q(value, "value");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = delegateAdapter.toJsonTree(value).m5557j();
        C11071gC0 m29755v = m5557j.m29755v(PAYLOAD_DATA);
        AbstractC10379bz0.m10864p(m29755v, "payloadData");
        UtilsKt.moveNode(m29755v, m5557j, PAYWALL_PRODUCT_INDEX, new C11886lC0((Number) (-1)));
        UtilsKt.moveNode(m29755v, m5557j, ADAPTY_PRODUCT_ID, new C11886lC0("unknown"));
        UtilsKt.moveNodeIfExists(m29755v, m5557j, FLOW_PRODUCT_ID);
        String json = elementAdapter.toJson(m29755v);
        AbstractC10379bz0.m10864p(json, "elementAdapter.toJson(payloadData)");
        m5557j.m29752s(PAYLOAD_DATA, UtilsKt.toBase64(json));
        elementAdapter.write(out, m5557j);
    }
}
