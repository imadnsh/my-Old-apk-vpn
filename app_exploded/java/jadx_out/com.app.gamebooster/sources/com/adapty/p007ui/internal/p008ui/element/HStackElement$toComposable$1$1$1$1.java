package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C10713e11;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HStackElement$toComposable$1$1$1$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $hasFlexibleChild;
    final /* synthetic */ UIElement $item;
    final /* synthetic */ InterfaceC11741kK1 $this_Row;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HStackElement$toComposable$1$1$1$1(UIElement uIElement, InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, int i, boolean z) {
        super(2);
        this.$item = uIElement;
        this.$this_Row = interfaceC11741kK1;
        this.$dispatch = function1;
        this.$$changed = i;
        this.$hasFlexibleChild = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        UIElement uIElement = this.$item;
        InterfaceC11741kK1 interfaceC11741kK1 = this.$this_Row;
        Function1 function1 = this.$dispatch;
        int i2 = this.$$changed;
        boolean z = this.$hasFlexibleChild;
        InterfaceC11202h11 fillWithBaseParams = ModifierKt.fillWithBaseParams(C10713e11.f43760a, uIElement, interfaceC1537XB, 6);
        if (z && ElementBaseKt.isVerticallyFlexible(uIElement)) {
            fillWithBaseParams = AbstractC1783b.m9424c(fillWithBaseParams, 1.0f);
        }
        ElementBaseKt.render(uIElement, uIElement.toComposableInRow(interfaceC11741kK1, function1, ElementBaseKt.fillModifierWithScopedParams(interfaceC11741kK1, uIElement, fillWithBaseParams, interfaceC1537XB, i2 & 14)), interfaceC1537XB, 0);
    }
}
