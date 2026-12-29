package com.adapty.p007ui;

import com.adapty.models.AdaptyFlow;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "rawConfig", "", "", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$getFlowConfiguration$1 extends EI0 implements Function1 {
    final /* synthetic */ AdaptyFlow $flow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUI$getFlowConfiguration$1(AdaptyFlow adaptyFlow) {
        super(1);
        this.$flow = adaptyFlow;
    }

    @Override // kotlin.jvm.functions.Function1
    public final AdaptyUI.FlowConfiguration invoke(Map<String, ? extends Object> map) {
        ViewConfigurationMapper viewConfigMapper;
        AbstractC10379bz0.m10865q(map, "rawConfig");
        viewConfigMapper = AdaptyUI.INSTANCE.getViewConfigMapper();
        return viewConfigMapper.map(map, this.$flow);
    }
}
