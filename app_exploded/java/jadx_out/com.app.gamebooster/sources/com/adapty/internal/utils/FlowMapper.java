package com.adapty.internal.utils;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.models.FlowDto;
import com.adapty.internal.data.models.FlowPaywallDto;
import com.adapty.internal.data.models.RemoteConfigDto;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPlacement;
import com.adapty.utils.ImmutableList;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/utils/FlowMapper;", "", "placementMapper", "Lcom/adapty/internal/utils/PlacementMapper;", "remoteConfigMapper", "Lcom/adapty/internal/utils/RemoteConfigMapper;", "productMapper", "Lcom/adapty/internal/utils/ProductMapper;", "(Lcom/adapty/internal/utils/PlacementMapper;Lcom/adapty/internal/utils/RemoteConfigMapper;Lcom/adapty/internal/utils/ProductMapper;)V", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/models/AdaptyFlow;", "flowDto", "Lcom/adapty/internal/data/models/FlowDto;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowMapper {
    private final PlacementMapper placementMapper;
    private final ProductMapper productMapper;
    private final RemoteConfigMapper remoteConfigMapper;

    public FlowMapper(PlacementMapper placementMapper, RemoteConfigMapper remoteConfigMapper, ProductMapper productMapper) {
        AbstractC10379bz0.m10865q(placementMapper, "placementMapper");
        AbstractC10379bz0.m10865q(remoteConfigMapper, "remoteConfigMapper");
        AbstractC10379bz0.m10865q(productMapper, "productMapper");
        this.placementMapper = placementMapper;
        this.remoteConfigMapper = remoteConfigMapper;
        this.productMapper = productMapper;
    }

    public final AdaptyFlow map(FlowDto flowDto) {
        FlowMapper flowMapper = this;
        AbstractC10379bz0.m10865q(flowDto, "flowDto");
        AdaptyPlacement map = flowMapper.placementMapper.map(flowDto.getPlacement());
        String id = flowDto.getId();
        String variationId = flowDto.getVariationId();
        String name = flowDto.getName();
        List<RemoteConfigDto> remoteConfigs = flowDto.getRemoteConfigs();
        List<RemoteConfigDto> list = C12994s00.f56619a;
        if (remoteConfigs == null) {
            remoteConfigs = list;
        }
        List<RemoteConfigDto> list2 = remoteConfigs;
        RemoteConfigMapper remoteConfigMapper = flowMapper.remoteConfigMapper;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(remoteConfigMapper.map((RemoteConfigDto) it.next()));
        }
        ImmutableList immutableWithInterop = UtilsKt.immutableWithInterop(arrayList);
        String viewConfigurationId = flowDto.getViewConfigurationId();
        List<FlowPaywallDto> paywalls = flowDto.getPaywalls();
        if (paywalls != null) {
            list = paywalls;
        }
        List<RemoteConfigDto> list3 = list;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            FlowPaywallDto flowPaywallDto = (FlowPaywallDto) it2.next();
            arrayList2.add(new AdaptyFlowPaywall(flowPaywallDto.getId(), flowPaywallDto.getVariationId(), flowPaywallDto.getName(), map, flowMapper.productMapper.map(flowPaywallDto.getProducts()), flowPaywallDto.getWebPurchaseUrl()));
            flowMapper = this;
        }
        return new AdaptyFlow(id, variationId, name, immutableWithInterop, map, UtilsKt.immutableWithInterop(arrayList2), viewConfigurationId, null, flowDto.getSnapshotAt());
    }
}
