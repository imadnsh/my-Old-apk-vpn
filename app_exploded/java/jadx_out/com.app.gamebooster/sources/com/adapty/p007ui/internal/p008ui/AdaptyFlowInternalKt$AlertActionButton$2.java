package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.Ti2;
import p000.V82;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AlertActionButton$2 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ Message.JSCallback.ShowAlertDialog.AlertAction $action;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AlertActionButton$2(Message.JSCallback.ShowAlertDialog.AlertAction alertAction) {
        super(3);
        this.$action = alertAction;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC11741kK1) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC11741kK1 interfaceC11741kK1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11741kK1, "$this$TextButton");
        if ((i & 81) == 16) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        String title = this.$action.getTitle();
        if (title == null) {
            title = "";
        }
        V82.m7584b(title, null, 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB, 0, 0, 131070);
    }
}
