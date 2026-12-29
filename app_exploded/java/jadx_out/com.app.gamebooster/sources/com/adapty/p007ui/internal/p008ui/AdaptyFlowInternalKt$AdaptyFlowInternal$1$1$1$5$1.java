package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$5$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InsetWrapper $insets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$5$1(InsetWrapper insetWrapper) {
        super(0);
        this.$insets = insetWrapper;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        InsetWrapper insetWrapper = this.$insets;
        InsetWrapper.Custom custom = insetWrapper instanceof InsetWrapper.Custom ? (InsetWrapper.Custom) insetWrapper : null;
        return "UI v4.0.2: non-skipping (custom insets: " + (custom != null ? custom.getInsets() : null);
    }
}
