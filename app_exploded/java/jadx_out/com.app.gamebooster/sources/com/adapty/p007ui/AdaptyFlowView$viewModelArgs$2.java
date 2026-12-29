package com.adapty.p007ui;

import android.content.Context;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView$viewModelArgs$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView$viewModelArgs$2(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // p000.InterfaceC13254te0
    public final FlowViewModelArgs invoke() {
        FlowViewModelArgs.Companion companion = FlowViewModelArgs.INSTANCE;
        String valueOf = String.valueOf(UUID.randomUUID().toString().hashCode());
        Locale currentLocale = UtilsKt.getCurrentLocale(this.$context);
        AbstractC10379bz0.m10864p(currentLocale, "context.getCurrentLocale()");
        return companion.create(valueOf, currentLocale);
    }
}
