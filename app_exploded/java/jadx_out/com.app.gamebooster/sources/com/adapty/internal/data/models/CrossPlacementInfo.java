package com.adapty.internal.data.models;

import com.ironsource.C3447Ig;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C13157t00;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/internal/data/models/CrossPlacementInfo;", "", "placementWithVariationMap", "", "", "version", "", "(Ljava/util/Map;J)V", "getPlacementWithVariationMap", "()Ljava/util/Map;", C3447Ig.f28626b, "()J", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class CrossPlacementInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("placement_with_variation_map")
    private final Map<String, String> placementWithVariationMap;
    private final long version;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/CrossPlacementInfo$Companion;", "", "()V", "forNewProfile", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CrossPlacementInfo forNewProfile() {
            return new CrossPlacementInfo(C13157t00.f57499a, 0L);
        }

        private Companion() {
        }
    }

    public CrossPlacementInfo(Map<String, String> map, long j) {
        AbstractC10379bz0.m10865q(map, "placementWithVariationMap");
        this.placementWithVariationMap = map;
        this.version = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CrossPlacementInfo copy$default(CrossPlacementInfo crossPlacementInfo, Map map, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            map = crossPlacementInfo.placementWithVariationMap;
        }
        if ((i & 2) != 0) {
            j = crossPlacementInfo.version;
        }
        return crossPlacementInfo.copy(map, j);
    }

    public final Map<String, String> component1() {
        return this.placementWithVariationMap;
    }

    /* renamed from: component2, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    public final CrossPlacementInfo copy(Map<String, String> placementWithVariationMap, long version) {
        AbstractC10379bz0.m10865q(placementWithVariationMap, "placementWithVariationMap");
        return new CrossPlacementInfo(placementWithVariationMap, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrossPlacementInfo)) {
            return false;
        }
        CrossPlacementInfo crossPlacementInfo = (CrossPlacementInfo) other;
        return AbstractC10379bz0.m10859k(this.placementWithVariationMap, crossPlacementInfo.placementWithVariationMap) && this.version == crossPlacementInfo.version;
    }

    public final Map<String, String> getPlacementWithVariationMap() {
        return this.placementWithVariationMap;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Long.hashCode(this.version) + (this.placementWithVariationMap.hashCode() * 31);
    }

    public String toString() {
        return "CrossPlacementInfo(placementWithVariationMap=" + this.placementWithVariationMap + ", version=" + this.version + ")";
    }
}
