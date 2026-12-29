package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement$toComposable$1$1$1 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ SectionElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionElement$toComposable$1$1$1(SectionElement sectionElement, Function1 function1) {
        super(3);
        this.this$0 = sectionElement;
        this.$dispatch = function1;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        if ((i2 & 14) == 0) {
            i2 |= ((C6548fC) interfaceC1537XB).m29345d(i) ? 4 : 2;
        }
        if ((i2 & 91) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        ElementBaseKt.render(this.this$0.getContent().get(i), this.$dispatch, interfaceC1537XB, 0);
    }
}
