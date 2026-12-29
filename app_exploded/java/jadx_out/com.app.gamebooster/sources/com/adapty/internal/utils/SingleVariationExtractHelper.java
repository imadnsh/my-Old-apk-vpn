package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.PB0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/utils/SingleVariationExtractHelper;", "", "<init>", "()V", "LgC0;", "jsonObject", "LlC0;", "snapshotAt", "LTi2;", "addSnapshotAtIfMissing", "(LgC0;LlC0;)V", "placementJsonObject", "addPlacementIfMissing", "(LgC0;LgC0;)V", "extractPlacementForCompatIfMissing", "(LgC0;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SingleVariationExtractHelper {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String placementKey = "placement";

    @Deprecated
    public static final String snapshotAtKey = "snapshot_at";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;", "", "()V", "placementKey", "", "snapshotAtKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void addPlacementIfMissing(C11071gC0 jsonObject, C11071gC0 placementJsonObject) {
        AbstractC10379bz0.m10865q(jsonObject, "jsonObject");
        AbstractC10379bz0.m10865q(placementJsonObject, "placementJsonObject");
        if (jsonObject.f45433a.containsKey("placement")) {
            return;
        }
        jsonObject.m29749o("placement", placementJsonObject);
    }

    public final void addSnapshotAtIfMissing(C11071gC0 jsonObject, C11886lC0 snapshotAt) {
        AbstractC10379bz0.m10865q(jsonObject, "jsonObject");
        AbstractC10379bz0.m10865q(snapshotAt, "snapshotAt");
        if (jsonObject.f45433a.containsKey("snapshot_at")) {
            return;
        }
        jsonObject.m29749o("snapshot_at", snapshotAt);
    }

    public final void extractPlacementForCompatIfMissing(C11071gC0 jsonObject) {
        AbstractC10379bz0.m10865q(jsonObject, "jsonObject");
        if (jsonObject.f45433a.containsKey("placement")) {
            return;
        }
        C11071gC0 c11071gC0 = new C11071gC0();
        for (String str : Uv2.m7484S("developer_id", "audience_name", "placement_audience_version_id", "revision", "ab_test_name", "is_tracking_purchases")) {
            PB0 m29753t = jsonObject.m29753t(str);
            if (m29753t != null) {
                c11071gC0.m29749o(str, m29753t);
            }
        }
        jsonObject.m29749o("placement", c11071gC0);
    }
}
