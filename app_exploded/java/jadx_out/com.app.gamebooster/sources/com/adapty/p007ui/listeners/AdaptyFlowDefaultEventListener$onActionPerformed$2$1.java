package com.adapty.p007ui.listeners;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyFlowDefaultEventListener$onActionPerformed$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyUI.Action $action;

    /* renamed from: $e */
    final /* synthetic */ Throwable f22912$e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowDefaultEventListener$onActionPerformed$2$1(AdaptyUI.Action action, Throwable th) {
        super(0);
        this.$action = action;
        this.f22912$e = th;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC0804Lz.m4594k("UI v4.0.2 error: couldn't process this url (", ((AdaptyUI.Action.OpenUrl) this.$action).getUrl(), "): (", this.f22912$e.getLocalizedMessage(), ")");
    }
}
