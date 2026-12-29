package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElement$toComposable$1$tickIntervalMs$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC10548d02 $updatesPerSecond$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerElement$toComposable$1$tickIntervalMs$2$1(InterfaceC10548d02 interfaceC10548d02) {
        super(0);
        this.$updatesPerSecond$delegate = interfaceC10548d02;
    }

    @Override // p000.InterfaceC13254te0
    public final Long invoke() {
        int invoke$lambda$1;
        invoke$lambda$1 = TimerElement$toComposable$1.invoke$lambda$1(this.$updatesPerSecond$delegate);
        if (invoke$lambda$1 < 1) {
            invoke$lambda$1 = 1;
        }
        long j = 1000 / invoke$lambda$1;
        if (j < 1) {
            j = 1;
        }
        return Long.valueOf(j);
    }
}
