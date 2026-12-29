package com.adapty.p007ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.GD0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView$resolveViewModelKey$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyFlowView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView$resolveViewModelKey$2(AdaptyFlowView adaptyFlowView) {
        super(0);
        this.this$0 = adaptyFlowView;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return GD0.m2526h(this.this$0.hashCode(), "UI v4.0.2: AdaptyFlowView (", ") has no stable id; falling back to a shared ViewModel. Set a stable id to give each paywall its own ViewModel that survives configuration changes.");
    }
}
