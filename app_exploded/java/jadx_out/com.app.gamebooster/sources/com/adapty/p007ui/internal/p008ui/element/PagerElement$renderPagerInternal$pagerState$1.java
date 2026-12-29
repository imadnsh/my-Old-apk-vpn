package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$pagerState$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ List<UIElement> $pages;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderPagerInternal$pagerState$1(List<? extends UIElement> list) {
        super(0);
        this.$pages = list;
    }

    @Override // p000.InterfaceC13254te0
    public final Integer invoke() {
        return Integer.valueOf(this.$pages.size());
    }
}
