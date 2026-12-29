package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC1191Rq;
import p000.C8604zz;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class GradientProvidersKt$rememberAssetBasedGradientAnimation$1$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC10548d02 $animatedProgress;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> $endGradient;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> $fallbackGradient;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> $startGradient;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientProvidersKt$rememberAssetBasedGradientAnimation$1$1(InterfaceC10548d02 interfaceC10548d02, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite2, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite3) {
        super(0);
        this.$animatedProgress = interfaceC10548d02;
        this.$startGradient = composite;
        this.$endGradient = composite2;
        this.$fallbackGradient = composite3;
    }

    @Override // p000.InterfaceC13254te0
    public final AbstractC1191Rq invoke() {
        AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite;
        AbstractC1191Rq createInterpolatedGradientFromAssets;
        float floatValue = ((Number) this.$animatedProgress.getValue()).floatValue();
        AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite2 = this.$startGradient;
        if (composite2 == null || (composite = this.$endGradient) == null) {
            AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite3 = this.$fallbackGradient;
            return composite3 != null ? ShapeKt.m36552toComposeFill(composite3).getShader() : ColorKt.m36604color4WTKRHQ(AbstractC1191Rq.Companion, C8604zz.f62153f);
        }
        createInterpolatedGradientFromAssets = GradientProvidersKt.createInterpolatedGradientFromAssets(composite2, composite, floatValue);
        return createInterpolatedGradientFromAssets;
    }
}
