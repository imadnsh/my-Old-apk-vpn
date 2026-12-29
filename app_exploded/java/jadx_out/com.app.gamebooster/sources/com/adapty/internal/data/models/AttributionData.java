package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/models/AttributionData;", "", "source", "", "attribution", "profileId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttribution", "()Ljava/lang/String;", "getProfileId", "getSource", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AttributionData {

    @JQ1("attribution_json")
    private final String attribution;

    @JQ1(AnalyticsEventTypeAdapter.PROFILE_ID)
    private final String profileId;

    @JQ1("source")
    private final String source;

    public AttributionData(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "source");
        AbstractC10379bz0.m10865q(str2, "attribution");
        this.source = str;
        this.attribution = str2;
        this.profileId = str3;
    }

    public final String getAttribution() {
        return this.attribution;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getSource() {
        return this.source;
    }
}
