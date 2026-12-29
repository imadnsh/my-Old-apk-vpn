package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.BI1;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13592vi0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PressFeedbackKt$buttonPressDim$1$1 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC10548d02 $alpha$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PressFeedbackKt$buttonPressDim$1$1(InterfaceC10548d02 interfaceC10548d02) {
        super(1);
        this.$alpha$delegate = interfaceC10548d02;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC13592vi0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC13592vi0 interfaceC13592vi0) {
        float buttonPressDim$lambda$1;
        AbstractC10379bz0.m10865q(interfaceC13592vi0, "$this$graphicsLayer");
        buttonPressDim$lambda$1 = PressFeedbackKt.buttonPressDim$lambda$1(this.$alpha$delegate);
        BI1 bi1 = (BI1) interfaceC13592vi0;
        bi1.m497c(buttonPressDim$lambda$1);
        if (bi1.f959o == 2) {
            return;
        }
        bi1.f945a |= 32768;
        bi1.f959o = 2;
    }
}
