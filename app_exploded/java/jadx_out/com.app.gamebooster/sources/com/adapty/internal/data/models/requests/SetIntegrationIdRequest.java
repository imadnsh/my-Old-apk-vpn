package com.adapty.internal.data.models.requests;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetIntegrationIdRequest;", "", "data", "", "", "(Ljava/util/Map;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SetIntegrationIdRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("data")
    private final Map<String, String> data;

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetIntegrationIdRequest$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/SetIntegrationIdRequest;", "profileId", "", "keyValues", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SetIntegrationIdRequest create(String profileId, Map<String, String> keyValues) {
            AbstractC10379bz0.m10865q(profileId, "profileId");
            AbstractC10379bz0.m10865q(keyValues, "keyValues");
            return new SetIntegrationIdRequest(AbstractC10949fW0.m29442o0(keyValues, new Pair(AnalyticsEventTypeAdapter.PROFILE_ID, profileId)));
        }

        private Companion() {
        }
    }

    public SetIntegrationIdRequest(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, "data");
        this.data = map;
    }
}
