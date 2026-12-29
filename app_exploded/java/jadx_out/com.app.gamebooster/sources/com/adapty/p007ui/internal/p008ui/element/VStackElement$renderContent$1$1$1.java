package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C10713e11;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VStackElement$renderContent$1$1$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $heightBounded;
    final /* synthetic */ UIElement $item;
    final /* synthetic */ InterfaceC1934bA $this_renderContent;
    final /* synthetic */ VStackElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VStackElement$renderContent$1$1$1(UIElement uIElement, InterfaceC1934bA interfaceC1934bA, Function1 function1, VStackElement vStackElement, boolean z, int i) {
        super(2);
        this.$item = uIElement;
        this.$this_renderContent = interfaceC1934bA;
        this.$dispatch = function1;
        this.this$0 = vStackElement;
        this.$heightBounded = z;
        this.$$dirty = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 fillModifierForFlexibleColumn;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        UIElement uIElement = this.$item;
        InterfaceC1934bA interfaceC1934bA = this.$this_renderContent;
        Function1 function1 = this.$dispatch;
        VStackElement vStackElement = this.this$0;
        boolean z = this.$heightBounded;
        int i2 = this.$$dirty;
        int i3 = i2 & 14;
        int i4 = i2 << 3;
        fillModifierForFlexibleColumn = vStackElement.fillModifierForFlexibleColumn(interfaceC1934bA, uIElement, ModifierKt.fillWithBaseParams(C10713e11.f43760a, uIElement, interfaceC1537XB, 6), z, interfaceC1537XB, i3 | (i4 & 7168) | (i4 & 57344));
        ElementBaseKt.render(uIElement, uIElement.toComposableInColumn(interfaceC1934bA, function1, fillModifierForFlexibleColumn), interfaceC1537XB, 0);
    }
}
