package com.adapty.internal.data.serialization.extractors;

import com.adapty.internal.utils.SingleVariationExtractHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C14167zB0;
import p000.PB0;
import p000.PO0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "singleVariationExtractHelper", "<init>", "(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V", "LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FallbackVariationsExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String attributesKey = "attributes";

    @Deprecated
    public static final String dataKey = "data";

    @Deprecated
    public static final String metaKey = "meta";

    @Deprecated
    public static final String placementIdKey = "placement_id";

    @Deprecated
    public static final String placementKey = "placement";

    @Deprecated
    public static final String responseCreatedAtKey = "response_created_at";
    private final SingleVariationExtractHelper singleVariationExtractHelper;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;", "", "()V", "attributesKey", "", "dataKey", "metaKey", "placementIdKey", "placementKey", "responseCreatedAtKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FallbackVariationsExtractor(SingleVariationExtractHelper singleVariationExtractHelper) {
        AbstractC10379bz0.m10865q(singleVariationExtractHelper, "singleVariationExtractHelper");
        this.singleVariationExtractHelper = singleVariationExtractHelper;
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        C11071gC0 m5557j = jsonElement.m5557j();
        PB0 m29757x = m5557j.m29757x("meta");
        C11071gC0 c11071gC0 = m29757x instanceof C11071gC0 ? (C11071gC0) m29757x : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t("response_created_at") : null;
        C11886lC0 c11886lC0 = m29753t instanceof C11886lC0 ? (C11886lC0) m29753t : null;
        if (c11886lC0 == null) {
            c11886lC0 = new C11886lC0((Number) 0);
        }
        C14167zB0 c14167zB0 = new C14167zB0();
        Iterator it = ((PO0) m5557j.m29755v("data").f45433a.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC10379bz0.m10864p(entry, "(key, value)");
            String str = (String) entry.getKey();
            PB0 pb0 = (PB0) entry.getValue();
            C11071gC0 c11071gC02 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
            boolean z = (c11071gC02 == null || c11071gC02.f45433a.f13083d == 0) ? false : true;
            if (z) {
                m5557j.m29752s(placementIdKey, str);
            }
            if (z) {
                C11071gC0 m5557j2 = ((PB0) entry.getValue()).m5557j();
                C11071gC0 m29755v = m5557j2.m29755v("meta").m29755v("placement");
                C14167zB0 m29754u = m5557j2.m29754u("data");
                AbstractC10379bz0.m10864p(m29754u, "value.getAsJsonArray(dataKey)");
                Iterator it2 = m29754u.f61712a.iterator();
                while (it2.hasNext()) {
                    PB0 pb02 = (PB0) it2.next();
                    if (pb02 instanceof C11071gC0) {
                        C11071gC0 c11071gC03 = (C11071gC0) pb02;
                        PB0 m29753t2 = c11071gC03.m29753t("attributes");
                        C11071gC0 c11071gC04 = m29753t2 instanceof C11071gC0 ? (C11071gC0) m29753t2 : null;
                        if (c11071gC04 != null) {
                            c11071gC03 = c11071gC04;
                        }
                        this.singleVariationExtractHelper.addSnapshotAtIfMissing(c11071gC03, c11886lC0);
                        SingleVariationExtractHelper singleVariationExtractHelper = this.singleVariationExtractHelper;
                        AbstractC10379bz0.m10864p(m29755v, "placement");
                        singleVariationExtractHelper.addPlacementIfMissing(c11071gC03, m29755v);
                        c14167zB0.f61712a.add(c11071gC03);
                    }
                }
                m5557j.m29749o("data", c14167zB0);
                return m5557j;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
