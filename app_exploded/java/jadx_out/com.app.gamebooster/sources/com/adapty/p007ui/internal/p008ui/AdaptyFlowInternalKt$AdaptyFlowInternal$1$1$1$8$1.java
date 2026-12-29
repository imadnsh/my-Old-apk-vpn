package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$8$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC10548d02 $derivedAssets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$8$1(InterfaceC10548d02 interfaceC10548d02) {
        super(0);
        this.$derivedAssets = interfaceC10548d02;
    }

    @Override // p000.InterfaceC13254te0
    public final Map<String, AdaptyUI.FlowConfiguration.Asset> invoke() {
        return (Map) this.$derivedAssets.getValue();
    }
}
