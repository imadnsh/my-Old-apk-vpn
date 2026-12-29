package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.AlertDialogState;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$2$1 extends EI0 implements Function1 {
    final /* synthetic */ AlertDialogState $alert;
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$2$1(FlowViewModel flowViewModel, AlertDialogState alertDialogState) {
        super(1);
        this.$viewModel = flowViewModel;
        this.$alert = alertDialogState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Ti2.f14964a;
    }

    public final void invoke(String str) {
        this.$viewModel.dispatch(new Message.AlertDialogResolved(this.$alert.getCallbackId(), str));
    }
}
