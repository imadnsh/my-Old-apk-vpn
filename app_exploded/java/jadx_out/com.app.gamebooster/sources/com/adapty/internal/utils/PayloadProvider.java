package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ&\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/internal/utils/PayloadProvider;", "", "hashingHelper", "Lcom/adapty/internal/utils/HashingHelper;", "metaInfoRetriever", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "(Lcom/adapty/internal/utils/HashingHelper;Lcom/adapty/internal/utils/MetaInfoRetriever;)V", "getPayloadHashForFlowRequest", "", "builderVersion", "getPayloadHashForFlowVariationsRequest", "segmentId", "crossPlacementEligibility", "", "getPayloadHashForOnboardingRequest", "locale", "getPayloadHashForPaywallBuilderRequest", "getPayloadHashForPaywallRequest", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class PayloadProvider {
    private final HashingHelper hashingHelper;
    private final MetaInfoRetriever metaInfoRetriever;

    public PayloadProvider(HashingHelper hashingHelper, MetaInfoRetriever metaInfoRetriever) {
        AbstractC10379bz0.m10865q(hashingHelper, "hashingHelper");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        this.hashingHelper = hashingHelper;
        this.metaInfoRetriever = metaInfoRetriever;
    }

    public final String getPayloadHashForFlowRequest(String builderVersion) {
        AbstractC10379bz0.m10865q(builderVersion, "builderVersion");
        return this.hashingHelper.md5(AbstractC0804Lz.m4594k("{\"builder_version\":\"", builderVersion, "\",\"store\":\"", this.metaInfoRetriever.getStore(), "\"}"));
    }

    public final String getPayloadHashForFlowVariationsRequest(String segmentId, String builderVersion, boolean crossPlacementEligibility) {
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        AbstractC10379bz0.m10865q(builderVersion, "builderVersion");
        return this.hashingHelper.md5(AbstractC8432xM.m35722h(AbstractC13186t92.m34593k("{\"builder_version\":\"", builderVersion, "\",", crossPlacementEligibility ? "\"cross_placement_eligibility\":true," : "", "\"segment_hash\":\""), segmentId, "\",\"store\":\"", this.metaInfoRetriever.getStore(), "\"}"));
    }

    public final String getPayloadHashForOnboardingRequest(String locale, String segmentId, boolean crossPlacementEligibility) {
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        Locale locale2 = Locale.ENGLISH;
        StringBuilder m34593k = AbstractC13186t92.m34593k("{\"locale\":\"", AbstractC8432xM.m35723i(locale2, "ENGLISH", locale, locale2, "this as java.lang.String).toLowerCase(locale)"), "\",\"segment_hash\":\"", segmentId, "\",\"cross_placement_eligibility\":\"");
        m34593k.append(crossPlacementEligibility);
        m34593k.append("\"}");
        return this.hashingHelper.md5(m34593k.toString());
    }

    public final String getPayloadHashForPaywallBuilderRequest(String locale, String builderVersion) {
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(builderVersion, "builderVersion");
        Locale locale2 = Locale.ENGLISH;
        return this.hashingHelper.md5(AbstractC0804Lz.m4594k("{\"builder_version\":\"", builderVersion, "\",\"locale\":\"", AbstractC8432xM.m35723i(locale2, "ENGLISH", locale, locale2, "this as java.lang.String).toLowerCase(locale)"), "\"}"));
    }

    public final String getPayloadHashForPaywallRequest(String locale, String segmentId, String builderVersion, boolean crossPlacementEligibility) {
        String str;
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(segmentId, "segmentId");
        AbstractC10379bz0.m10865q(builderVersion, "builderVersion");
        Locale locale2 = Locale.ENGLISH;
        String m35723i = AbstractC8432xM.m35723i(locale2, "ENGLISH", locale, locale2, "this as java.lang.String).toLowerCase(locale)");
        String store = this.metaInfoRetriever.getStore();
        if (crossPlacementEligibility) {
            str = ",\"cross_placement_eligibility\":" + crossPlacementEligibility;
        } else {
            str = "";
        }
        StringBuilder m34593k = AbstractC13186t92.m34593k("{\"builder_version\":\"", builderVersion, "\",\"locale\":\"", m35723i, "\",\"segment_hash\":\"");
        AbstractC8323vk.m35210u(m34593k, segmentId, "\",\"store\":\"", store, "\"");
        return this.hashingHelper.md5(AbstractC0804Lz.m4595l(str, "}", m34593k));
    }
}
