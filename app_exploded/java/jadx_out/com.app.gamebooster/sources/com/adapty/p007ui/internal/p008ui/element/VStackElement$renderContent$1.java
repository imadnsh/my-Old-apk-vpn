package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C6548fC;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VStackElement$renderContent$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $heightBounded;
    final /* synthetic */ InterfaceC1934bA $this_renderContent;
    final /* synthetic */ VStackElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VStackElement$renderContent$1(VStackElement vStackElement, Function1 function1, int i, InterfaceC1934bA interfaceC1934bA, boolean z) {
        super(2);
        this.this$0 = vStackElement;
        this.$dispatch = function1;
        this.$$dirty = i;
        this.$this_renderContent = interfaceC1934bA;
        this.$heightBounded = z;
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
        List<? extends UIElement> content = this.this$0.getContent();
        Function1 function1 = this.$dispatch;
        int i2 = this.$$dirty;
        InterfaceC1934bA interfaceC1934bA = this.$this_renderContent;
        VStackElement vStackElement = this.this$0;
        boolean z = this.$heightBounded;
        for (UIElement uIElement : content) {
            ElementBaseKt.withActiveAnimations(uIElement, function1, FB1.m2147S(interfaceC1537XB, 1422521673, new VStackElement$renderContent$1$1$1(uIElement, interfaceC1934bA, function1, vStackElement, z, i2)), interfaceC1537XB, (i2 & 112) | 384);
        }
    }
}
