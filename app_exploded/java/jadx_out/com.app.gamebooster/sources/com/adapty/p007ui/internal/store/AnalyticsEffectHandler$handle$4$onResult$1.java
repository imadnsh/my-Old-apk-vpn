package com.adapty.p007ui.internal.store;

import com.adapty.errors.AdaptyError;
import com.adapty.p007ui.internal.store.Effect;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC13186t92;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AnalyticsEffectHandler$handle$4$onResult$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Effect $effect;
    final /* synthetic */ AdaptyError $error;
    final /* synthetic */ AnalyticsEffectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEffectHandler$handle$4$onResult$1(AnalyticsEffectHandler analyticsEffectHandler, Effect effect, AdaptyError adaptyError) {
        super(0);
        this.this$0 = analyticsEffectHandler;
        this.$effect = effect;
        this.$error = adaptyError;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        String str;
        str = this.this$0.flowKey;
        String name = ((Effect.LogFlowEvent) this.$effect).getName();
        String message = this.$error.getMessage();
        StringBuilder m34593k = AbstractC13186t92.m34593k("UI v4.0.2 error: ", str, " logFlowEvent (", name, ") error: ");
        m34593k.append(message);
        return m34593k.toString();
    }
}
