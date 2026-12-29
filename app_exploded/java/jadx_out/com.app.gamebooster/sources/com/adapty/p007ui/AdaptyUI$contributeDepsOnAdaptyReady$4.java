package com.adapty.p007ui;

import com.adapty.p007ui.internal.script.JSStateHandler;
import com.adapty.p007ui.internal.script.JSStateMachine;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C9696Ti0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/script/JSStateHandler;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$contributeDepsOnAdaptyReady$4 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ C9696Ti0 $gson;
    final /* synthetic */ JSStateMachine $jsEngine;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUI$contributeDepsOnAdaptyReady$4(JSStateMachine jSStateMachine, C9696Ti0 c9696Ti0) {
        super(0);
        this.$jsEngine = jSStateMachine;
        this.$gson = c9696Ti0;
    }

    @Override // p000.InterfaceC13254te0
    public final JSStateHandler invoke() {
        return new JSStateHandler(this.$jsEngine, this.$gson);
    }
}
