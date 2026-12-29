package com.adapty.internal.data.serialization.extractors;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyProfileTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.InterfaceC13254te0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\u000e\u001a\u00020\r*\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0082\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/ProfileExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "<init>", "()V", "LgC0;", "jsonObject", "LPB0;", "extractInternal", "(LgC0;)LPB0;", "", "key", "Lkotlin/Function0;", "errorMessage", "LTi2;", "requires", "(LgC0;Ljava/lang/String;Lte0;)V", "jsonElement", "extract", "(LPB0;)LPB0;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ProfileExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String attributesKey = "attributes";

    @Deprecated
    public static final String dataKey = "data";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/ProfileExtractor$Companion;", "", "()V", "attributesKey", "", "dataKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final PB0 extractInternal(C11071gC0 jsonObject) {
        if (!jsonObject.f45433a.containsKey(AnalyticsEventTypeAdapter.PROFILE_ID)) {
            throw new AdaptyError(null, "profileId in Profile should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (jsonObject.f45433a.containsKey(AdaptyProfileTypeAdapterFactory.SEGMENT_HASH)) {
            return jsonObject;
        }
        throw new AdaptyError(null, "segmentHash in Profile should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    private final void requires(C11071gC0 c11071gC0, String str, InterfaceC13254te0 interfaceC13254te0) {
        if (!c11071gC0.f45433a.containsKey(str)) {
            throw new AdaptyError(null, (String) interfaceC13254te0.invoke(), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        C11071gC0 m5557j = jsonElement.m5557j();
        if (!m5557j.f45433a.containsKey("data")) {
            return extractInternal(m5557j);
        }
        C11071gC0 m29755v = m5557j.m29755v("data").m29755v("attributes");
        AbstractC10379bz0.m10864p(m29755v, "data");
        return extractInternal(m29755v);
    }
}
