package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.OverflowResult;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$phAutoSize$1$1 extends EI0 implements Function1 {
    final /* synthetic */ V31 $phOverflowAtMinState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$phAutoSize$1$1(V31 v31) {
        super(1);
        this.$phOverflowAtMinState = v31;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OverflowResult) obj);
        return Ti2.f14964a;
    }

    public final void invoke(OverflowResult overflowResult) {
        AbstractC10379bz0.m10865q(overflowResult, "overflow");
        this.$phOverflowAtMinState.setValue(overflowResult);
    }
}
