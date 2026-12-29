package com.adapty.internal.data.serialization.extractors;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bá\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "", "LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface ResponseDataExtractor {
    PB0 extract(PB0 jsonElement);
}
