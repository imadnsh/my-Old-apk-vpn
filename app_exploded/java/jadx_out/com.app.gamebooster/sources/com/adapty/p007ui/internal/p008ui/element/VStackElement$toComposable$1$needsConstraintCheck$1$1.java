package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VStackElement$toComposable$1$needsConstraintCheck$1$1 extends EI0 implements Function1 {
    public static final VStackElement$toComposable$1$needsConstraintCheck$1$1 INSTANCE = new VStackElement$toComposable$1$needsConstraintCheck$1$1();

    public VStackElement$toComposable$1$needsConstraintCheck$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(UIElement uIElement) {
        AbstractC10379bz0.m10865q(uIElement, "it");
        return Boolean.valueOf(ElementBaseKt.fillsColumnMainAxis(uIElement));
    }
}
