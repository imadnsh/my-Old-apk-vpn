package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.extractors.SingleVariationExtractor;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/internal/data/models/FlowDto;", "Lcom/adapty/internal/data/models/Variation;", "name", "", "variationId", "id", "placement", "Lcom/adapty/internal/data/models/Placement;", "remoteConfigs", "", "Lcom/adapty/internal/data/models/RemoteConfigDto;", "weight", "", "viewConfigurationId", "paywalls", "Lcom/adapty/internal/data/models/FlowPaywallDto;", "crossPlacementInfo", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "snapshotAt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/Placement;Ljava/util/List;ILjava/lang/String;Ljava/util/List;Lcom/adapty/internal/data/models/CrossPlacementInfo;J)V", "getId", "()Ljava/lang/String;", "getName", "getPaywalls", "()Ljava/util/List;", "getRemoteConfigs", "getViewConfigurationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowDto extends Variation {

    @JQ1("flow_id")
    private final String id;

    @JQ1("flow_name")
    private final String name;

    @JQ1(SingleVariationExtractor.flowPaywallsKey)
    private final List<FlowPaywallDto> paywalls;

    @JQ1("remote_configs")
    private final List<RemoteConfigDto> remoteConfigs;

    @JQ1("flow_version_id")
    private final String viewConfigurationId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowDto(String str, String str2, String str3, Placement placement, List<RemoteConfigDto> list, int i, String str4, List<FlowPaywallDto> list2, CrossPlacementInfo crossPlacementInfo, long j) {
        super(str2, placement, null, i, crossPlacementInfo, j, null);
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(str3, "id");
        AbstractC10379bz0.m10865q(placement, "placement");
        this.name = str;
        this.id = str3;
        this.remoteConfigs = list;
        this.viewConfigurationId = str4;
        this.paywalls = list2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<FlowPaywallDto> getPaywalls() {
        return this.paywalls;
    }

    public final List<RemoteConfigDto> getRemoteConfigs() {
        return this.remoteConfigs;
    }

    public final String getViewConfigurationId() {
        return this.viewConfigurationId;
    }
}
