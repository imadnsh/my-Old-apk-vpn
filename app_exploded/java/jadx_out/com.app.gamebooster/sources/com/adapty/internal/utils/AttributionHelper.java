package com.adapty.internal.utils;

import com.adapty.internal.data.models.AttributionData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9696Ti0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u000b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/utils/AttributionHelper;", "", "LTi0;", "gson", "<init>", "(LTi0;)V", "", "", "attribution", "source", "profileId", "Lcom/adapty/internal/data/models/AttributionData;", "createAttributionData", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/models/AttributionData;", "attributionJson", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/models/AttributionData;", "LTi0;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AttributionHelper {
    private final C9696Ti0 gson;

    public AttributionHelper(C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.gson = c9696Ti0;
    }

    public final AttributionData createAttributionData(Map<String, ? extends Object> attribution, String source, String profileId) {
        AbstractC10379bz0.m10865q(attribution, "attribution");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(profileId, "profileId");
        String m7080j = this.gson.m7080j(attribution);
        AbstractC10379bz0.m10864p(m7080j, "gson.toJson(attribution)");
        return createAttributionData(m7080j, source, profileId);
    }

    public final AttributionData createAttributionData(String attributionJson, String source, String profileId) {
        AbstractC10379bz0.m10865q(attributionJson, "attributionJson");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(profileId, "profileId");
        return new AttributionData(source, attributionJson, profileId);
    }
}
