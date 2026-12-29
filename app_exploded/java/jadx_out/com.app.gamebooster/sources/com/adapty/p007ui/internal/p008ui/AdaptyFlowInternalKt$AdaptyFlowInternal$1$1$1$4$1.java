package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.GD0;
import p000.InterfaceC13254te0;
import p000.InterfaceC2015cR;
import p000.WE1;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$4$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC2015cR $density;
    final /* synthetic */ InsetWrapper $insets;
    final /* synthetic */ WE1 $maxHeightPxFromConstraints;
    final /* synthetic */ WE1 $screenHeightPxFromConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$4$1(InsetWrapper insetWrapper, InterfaceC2015cR interfaceC2015cR, WE1 we1, WE1 we12) {
        super(0);
        this.$insets = insetWrapper;
        this.$density = interfaceC2015cR;
        this.$screenHeightPxFromConfig = we1;
        this.$maxHeightPxFromConstraints = we12;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        int top = this.$insets.getTop(this.$density);
        int bottom = this.$insets.getBottom(this.$density);
        int i = this.$screenHeightPxFromConfig.f16818a;
        int i2 = this.$maxHeightPxFromConstraints.f16818a;
        StringBuilder m2533o = GD0.m2533o(top, "UI v4.0.2: non-skipping (", bottom, "; ", "; ");
        m2533o.append(i);
        m2533o.append("; ");
        m2533o.append(i2);
        m2533o.append(")");
        return m2533o.toString();
    }
}
