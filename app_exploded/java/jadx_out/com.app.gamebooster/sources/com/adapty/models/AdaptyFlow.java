package com.adapty.models;

import com.adapty.utils.ImmutableList;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bk\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0013\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016R\u0011\u0010\u0013\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u0006)"}, m32050d2 = {"Lcom/adapty/models/AdaptyFlow;", "", "id", "", "variationId", "name", "remoteConfigs", "Lcom/adapty/utils/ImmutableList;", "Lcom/adapty/models/AdaptyRemoteConfig;", "placement", "Lcom/adapty/models/AdaptyPlacement;", "paywalls", "Lcom/adapty/models/AdaptyFlowPaywall;", "viewConfigurationId", "viewConfig", "", "snapshotAt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ImmutableList;Lcom/adapty/models/AdaptyPlacement;Lcom/adapty/utils/ImmutableList;Ljava/lang/String;Ljava/util/Map;J)V", "hasViewConfiguration", "", "()Z", "getId", "()Ljava/lang/String;", "getName", "getPaywalls", "()Lcom/adapty/utils/ImmutableList;", "getPlacement", "()Lcom/adapty/models/AdaptyPlacement;", "getRemoteConfigs", "getSnapshotAt$adapty_release", "()J", "getVariationId", "getViewConfig$adapty_release", "()Ljava/util/Map;", "getViewConfigurationId$adapty_release", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyFlow {
    private final String id;
    private final String name;
    private final ImmutableList<AdaptyFlowPaywall> paywalls;
    private final AdaptyPlacement placement;
    private final ImmutableList<AdaptyRemoteConfig> remoteConfigs;
    private final long snapshotAt;
    private final String variationId;
    private final Map<String, Object> viewConfig;
    private final String viewConfigurationId;

    public AdaptyFlow(String str, String str2, String str3, ImmutableList<AdaptyRemoteConfig> immutableList, AdaptyPlacement adaptyPlacement, ImmutableList<AdaptyFlowPaywall> immutableList2, String str4, Map<String, ? extends Object> map, long j) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(str3, "name");
        AbstractC10379bz0.m10865q(immutableList, "remoteConfigs");
        AbstractC10379bz0.m10865q(adaptyPlacement, "placement");
        AbstractC10379bz0.m10865q(immutableList2, "paywalls");
        this.id = str;
        this.variationId = str2;
        this.name = str3;
        this.remoteConfigs = immutableList;
        this.placement = adaptyPlacement;
        this.paywalls = immutableList2;
        this.viewConfigurationId = str4;
        this.viewConfig = map;
        this.snapshotAt = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyFlow.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyFlow");
        AdaptyFlow adaptyFlow = (AdaptyFlow) other;
        return AbstractC10379bz0.m10859k(this.id, adaptyFlow.id) && AbstractC10379bz0.m10859k(this.variationId, adaptyFlow.variationId) && AbstractC10379bz0.m10859k(this.name, adaptyFlow.name) && AbstractC10379bz0.m10859k(this.remoteConfigs, adaptyFlow.remoteConfigs) && AbstractC10379bz0.m10859k(this.placement, adaptyFlow.placement) && AbstractC10379bz0.m10859k(this.paywalls, adaptyFlow.paywalls);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ImmutableList<AdaptyFlowPaywall> getPaywalls() {
        return this.paywalls;
    }

    public final AdaptyPlacement getPlacement() {
        return this.placement;
    }

    public final ImmutableList<AdaptyRemoteConfig> getRemoteConfigs() {
        return this.remoteConfigs;
    }

    /* renamed from: getSnapshotAt$adapty_release, reason: from getter */
    public final /* synthetic */ long getSnapshotAt() {
        return this.snapshotAt;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    /* renamed from: getViewConfig$adapty_release, reason: from getter */
    public final /* synthetic */ Map getViewConfig() {
        return this.viewConfig;
    }

    /* renamed from: getViewConfigurationId$adapty_release, reason: from getter */
    public final /* synthetic */ String getViewConfigurationId() {
        return this.viewConfigurationId;
    }

    public final boolean hasViewConfiguration() {
        return this.viewConfigurationId != null;
    }

    public int hashCode() {
        return this.paywalls.hashCode() + ((this.placement.hashCode() + ((this.remoteConfigs.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.id.hashCode() * 31, 31, this.variationId), 31, this.name)) * 31)) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.variationId;
        String str3 = this.name;
        ImmutableList<AdaptyRemoteConfig> immutableList = this.remoteConfigs;
        AdaptyPlacement adaptyPlacement = this.placement;
        ImmutableList<AdaptyFlowPaywall> immutableList2 = this.paywalls;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyFlow(id='", str, "', variationId='", str2, "', name='");
        m34593k.append(str3);
        m34593k.append("', remoteConfigs=");
        m34593k.append(immutableList);
        m34593k.append(", placement=");
        m34593k.append(adaptyPlacement);
        m34593k.append(", paywalls=");
        m34593k.append(immutableList2);
        m34593k.append(")");
        return m34593k.toString();
    }
}
