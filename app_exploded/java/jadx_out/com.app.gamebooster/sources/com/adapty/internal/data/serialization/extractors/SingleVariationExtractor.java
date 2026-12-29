package com.adapty.internal.data.serialization.extractors;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyPaywallProductTypeAdapterFactory;
import com.adapty.internal.utils.SingleVariationExtractHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C11886lC0;
import p000.C14167zB0;
import p000.C8754Bx0;
import p000.InterfaceC13254te0;
import p000.PB0;
import p000.RO0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u0012*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0084\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "singleVariationExtractHelper", "<init>", "(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V", "LgC0;", "jsonObject", "LPB0;", "extractInternal", "(LgC0;)LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "", "key", "Lkotlin/Function0;", "errorMessage", "LTi2;", "requires", "(LgC0;Ljava/lang/String;Lte0;)V", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SingleVariationExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String attributesKey = "attributes";

    @Deprecated
    public static final String dataKey = "data";

    @Deprecated
    public static final String flowPaywallsKey = "variations";

    @Deprecated
    public static final String metaKey = "meta";

    @Deprecated
    public static final String onboardingBuilderKey = "onboarding_builder";

    @Deprecated
    public static final String placementKey = "placement";

    @Deprecated
    public static final String responseCreatedAtKey = "response_created_at";
    private final SingleVariationExtractHelper singleVariationExtractHelper;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;", "", "()V", "attributesKey", "", "dataKey", "flowPaywallsKey", "metaKey", "onboardingBuilderKey", "placementKey", "responseCreatedAtKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SingleVariationExtractor(SingleVariationExtractHelper singleVariationExtractHelper) {
        AbstractC10379bz0.m10865q(singleVariationExtractHelper, "singleVariationExtractHelper");
        this.singleVariationExtractHelper = singleVariationExtractHelper;
    }

    private final PB0 extractInternal(C11071gC0 jsonObject) {
        Object m34972o;
        Object m34972o2;
        Object m34972o3;
        Object m34972o4;
        try {
            m34972o = jsonObject.m29755v("placement");
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        C11071gC0 c11071gC0 = (C11071gC0) m34972o;
        if (c11071gC0 == null) {
            throw new AdaptyError(null, "placement in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        RO0 ro0 = c11071gC0.f45433a;
        if (!ro0.containsKey("developer_id")) {
            throw new AdaptyError(null, "id in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (!ro0.containsKey("placement_audience_version_id")) {
            throw new AdaptyError(null, "audienceVersionId in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (!ro0.containsKey("audience_name")) {
            throw new AdaptyError(null, "audienceName in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (!ro0.containsKey("revision")) {
            throw new AdaptyError(null, "revision in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (!ro0.containsKey("ab_test_name")) {
            throw new AdaptyError(null, "abTestName in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        RO0 ro02 = jsonObject.f45433a;
        if (!ro02.containsKey("variation_id")) {
            throw new AdaptyError(null, "variationId in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        int i = 0;
        if (ro02.containsKey("flow_id")) {
            if (!ro02.containsKey("flow_name")) {
                throw new AdaptyError(null, "name in Flow should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            PB0 m29753t = jsonObject.m29753t(flowPaywallsKey);
            C14167zB0 c14167zB0 = m29753t instanceof C14167zB0 ? (C14167zB0) m29753t : null;
            if (c14167zB0 != null) {
                Iterator it = c14167zB0.f61712a.iterator();
                while (it.hasNext()) {
                    PB0 pb0 = (PB0) it.next();
                    C11071gC0 c11071gC02 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
                    PB0 m29753t2 = c11071gC02 != null ? c11071gC02.m29753t(AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS) : null;
                    C14167zB0 c14167zB02 = m29753t2 instanceof C14167zB0 ? (C14167zB0) m29753t2 : null;
                    if (c14167zB02 != null) {
                        Iterator it2 = c14167zB02.f61712a.iterator();
                        int i2 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                Uv2.m7523p0();
                                throw null;
                            }
                            PB0 pb02 = (PB0) next;
                            C11071gC0 c11071gC03 = pb02 instanceof C11071gC0 ? (C11071gC0) pb02 : null;
                            if (c11071gC03 != null && !c11071gC03.f45433a.containsKey(AdaptyPaywallProductTypeAdapterFactory.PAYWALL_PRODUCT_INDEX)) {
                                c11071gC03.m29750q(Integer.valueOf(i2), AdaptyPaywallProductTypeAdapterFactory.PAYWALL_PRODUCT_INDEX);
                            }
                            i2 = i3;
                        }
                    }
                }
            }
        } else if (ro02.containsKey("onboarding_id")) {
            if (!ro02.containsKey("onboarding_name")) {
                throw new AdaptyError(null, "name in Onboarding should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            if (!ro0.containsKey("is_tracking_purchases")) {
                throw new AdaptyError(null, "isTrackingPurchases in Placement should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            try {
                m34972o3 = jsonObject.m29755v(onboardingBuilderKey);
            } catch (Throwable th2) {
                m34972o3 = AbstractC13426uh0.m34972o(th2);
            }
            if (m34972o3 instanceof C11411iI1) {
                m34972o3 = null;
            }
            C11071gC0 c11071gC04 = (C11071gC0) m34972o3;
            if (c11071gC04 == null) {
                throw new AdaptyError(null, "placement in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            RO0 ro03 = c11071gC04.f45433a;
            if (!ro03.containsKey("config_url")) {
                throw new AdaptyError(null, "configUrl in OnboardingBuilder should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            if (!ro03.containsKey("lang")) {
                throw new AdaptyError(null, "lang in OnboardingBuilder should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
        } else {
            if (!ro02.containsKey("paywall_id")) {
                throw new AdaptyError(null, "paywallId in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            if (!ro02.containsKey("paywall_name")) {
                throw new AdaptyError(null, "name in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            try {
                m34972o2 = jsonObject.m29754u(AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
            } catch (Throwable th3) {
                m34972o2 = AbstractC13426uh0.m34972o(th3);
            }
            if (m34972o2 instanceof C11411iI1) {
                m34972o2 = null;
            }
            C14167zB0 c14167zB03 = (C14167zB0) m34972o2;
            if (c14167zB03 == null) {
                throw new AdaptyError(null, "products in Paywall should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Iterator it3 = c14167zB03.f61712a.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i4 = i + 1;
                if (i < 0) {
                    Uv2.m7523p0();
                    throw null;
                }
                PB0 pb03 = (PB0) next2;
                C11071gC0 c11071gC05 = pb03 instanceof C11071gC0 ? (C11071gC0) pb03 : null;
                if (c11071gC05 != null && !c11071gC05.f45433a.containsKey(AdaptyPaywallProductTypeAdapterFactory.PAYWALL_PRODUCT_INDEX)) {
                    c11071gC05.m29750q(Integer.valueOf(i), AdaptyPaywallProductTypeAdapterFactory.PAYWALL_PRODUCT_INDEX);
                }
                i = i4;
            }
        }
        try {
            m34972o4 = Integer.valueOf(jsonObject.m29756w("weight").mo5555d());
        } catch (Throwable th4) {
            m34972o4 = AbstractC13426uh0.m34972o(th4);
        }
        Integer num = (Integer) (m34972o4 instanceof C11411iI1 ? null : m34972o4);
        if (num != null && new C8754Bx0(1, 100, 1).m941h(num.intValue())) {
            return jsonObject;
        }
        throw new AdaptyError(null, "weight in Variation should be between 1 and 100. Currently, it is " + num, AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        C11071gC0 m5557j = jsonElement.m5557j();
        RO0 ro0 = m5557j.f45433a;
        if (!ro0.containsKey("data") || !ro0.containsKey("meta")) {
            this.singleVariationExtractHelper.extractPlacementForCompatIfMissing(m5557j);
            return extractInternal(m5557j);
        }
        C11071gC0 c11071gC0 = jsonElement instanceof C11071gC0 ? (C11071gC0) jsonElement : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t("meta") : null;
        C11071gC0 c11071gC02 = m29753t instanceof C11071gC0 ? (C11071gC0) m29753t : null;
        PB0 m29753t2 = c11071gC02 != null ? c11071gC02.m29753t("response_created_at") : null;
        C11886lC0 c11886lC0 = m29753t2 instanceof C11886lC0 ? (C11886lC0) m29753t2 : null;
        if (c11886lC0 == null) {
            c11886lC0 = new C11886lC0((Number) 0);
        }
        Object m29753t3 = c11071gC02 != null ? c11071gC02.m29753t("placement") : null;
        C11071gC0 c11071gC03 = m29753t3 instanceof C11071gC0 ? (C11071gC0) m29753t3 : null;
        if (c11071gC03 == null) {
            throw new AdaptyError(null, "placement in meta should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        C11071gC0 m29755v = m5557j.m29755v("data");
        C11071gC0 m29755v2 = m29755v.m29755v("attributes");
        if (m29755v2 != null) {
            m29755v = m29755v2;
        }
        this.singleVariationExtractHelper.addSnapshotAtIfMissing(m29755v, c11886lC0);
        this.singleVariationExtractHelper.addPlacementIfMissing(m29755v, c11071gC03);
        return extractInternal(m29755v);
    }

    public final void requires(C11071gC0 c11071gC0, String str, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "errorMessage");
        if (!c11071gC0.f45433a.containsKey(str)) {
            throw new AdaptyError(null, (String) interfaceC13254te0.invoke(), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
    }
}
