package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElement$toComposable$1$updatesPerSecond$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Map<String, AdaptyUI.FlowConfiguration.TextItem> $texts;
    final /* synthetic */ TimerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerElement$toComposable$1$updatesPerSecond$2$1(TimerElement timerElement, Map<String, AdaptyUI.FlowConfiguration.TextItem> map) {
        super(0);
        this.this$0 = timerElement;
        this.$texts = map;
    }

    @Override // p000.InterfaceC13254te0
    public final Integer invoke() {
        int computeUpdatesPerSecond;
        computeUpdatesPerSecond = TimerElementKt.computeUpdatesPerSecond(this.this$0.getFormat(), this.$texts);
        return Integer.valueOf(computeUpdatesPerSecond);
    }
}
