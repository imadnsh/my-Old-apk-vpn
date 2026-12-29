package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.store.TimerSetCommand;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C9325Ml1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13982y31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElement$toComposable$1$timerMillis$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ TimerSetCommand $timerCommand;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerElement$toComposable$1$timerMillis$2$1(TimerSetCommand timerSetCommand) {
        super(0);
        this.$timerCommand = timerSetCommand;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13982y31 invoke() {
        TimerSetCommand timerSetCommand = this.$timerCommand;
        long j = 0;
        if (timerSetCommand != null) {
            long endAtSeconds = (timerSetCommand.getEndAtSeconds() * 1000) - System.currentTimeMillis();
            if (endAtSeconds >= 0) {
                j = endAtSeconds;
            }
        }
        return new C9325Ml1(j);
    }
}
