package com.adapty.internal.data.serialization.extractors;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.SingleVariationExtractHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C14167zB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "singleVariationExtractHelper", "<init>", "(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V", "LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VariationsExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String attributesKey = "attributes";

    @Deprecated
    public static final String dataKey = "data";

    @Deprecated
    public static final String metaKey = "meta";

    @Deprecated
    public static final String placementKey = "placement";

    @Deprecated
    public static final String responseCreatedAtKey = "response_created_at";

    @Deprecated
    public static final String snapshotAtKey = "snapshot_at";

    @Deprecated
    public static final String versionKey = "version";
    private final SingleVariationExtractHelper singleVariationExtractHelper;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;", "", "()V", "attributesKey", "", "dataKey", "metaKey", "placementKey", "responseCreatedAtKey", "snapshotAtKey", "versionKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public VariationsExtractor(SingleVariationExtractHelper singleVariationExtractHelper) {
        AbstractC10379bz0.m10865q(singleVariationExtractHelper, "singleVariationExtractHelper");
        this.singleVariationExtractHelper = singleVariationExtractHelper;
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        boolean z = jsonElement instanceof C11071gC0;
        C11071gC0 c11071gC0 = z ? (C11071gC0) jsonElement : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t("meta") : null;
        C11071gC0 c11071gC02 = m29753t instanceof C11071gC0 ? (C11071gC0) m29753t : null;
        PB0 m29753t2 = c11071gC02 != null ? c11071gC02.m29753t("response_created_at") : null;
        C11886lC0 c11886lC0 = m29753t2 instanceof C11886lC0 ? (C11886lC0) m29753t2 : null;
        if (c11886lC0 == null) {
            c11886lC0 = new C11886lC0((Number) 0);
        }
        PB0 m29753t3 = c11071gC02 != null ? c11071gC02.m29753t("version") : null;
        C11886lC0 c11886lC02 = m29753t3 instanceof C11886lC0 ? (C11886lC0) m29753t3 : null;
        if (c11886lC02 == null) {
            c11886lC02 = new C11886lC0((Number) 0);
        }
        PB0 m29753t4 = c11071gC02 != null ? c11071gC02.m29753t("placement") : null;
        C11071gC0 c11071gC03 = m29753t4 instanceof C11071gC0 ? (C11071gC0) m29753t4 : null;
        if (c11071gC03 == null) {
            throw new AdaptyError(null, "placement in meta should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        C14167zB0 c14167zB0 = new C14167zB0();
        C11071gC0 c11071gC04 = z ? (C11071gC0) jsonElement : null;
        PB0 m29753t5 = c11071gC04 != null ? c11071gC04.m29753t("data") : null;
        C14167zB0 c14167zB02 = m29753t5 instanceof C14167zB0 ? (C14167zB0) m29753t5 : null;
        if (c14167zB02 != null) {
            Iterator it = c14167zB02.f61712a.iterator();
            while (it.hasNext()) {
                PB0 pb0 = (PB0) it.next();
                C11071gC0 c11071gC05 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
                if (c11071gC05 != null) {
                    PB0 m29753t6 = c11071gC05.m29753t("attributes");
                    C11071gC0 c11071gC06 = m29753t6 instanceof C11071gC0 ? (C11071gC0) m29753t6 : null;
                    if (c11071gC06 != null) {
                        c11071gC05 = c11071gC06;
                    }
                    this.singleVariationExtractHelper.addSnapshotAtIfMissing(c11071gC05, c11886lC0);
                    this.singleVariationExtractHelper.addPlacementIfMissing(c11071gC05, c11071gC03);
                    c14167zB0.f61712a.add(c11071gC05);
                }
            }
        }
        C11071gC0 c11071gC07 = new C11071gC0();
        c11071gC07.m29749o("data", c14167zB0);
        c11071gC07.m29749o("snapshot_at", c11886lC0);
        c11071gC07.m29749o("version", c11886lC02);
        return c11071gC07;
    }
}
