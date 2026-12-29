package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C10713e11;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderFlatLayoutScreen$3$1$2$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ ContentWrapper $contentWrapper;
    final /* synthetic */ Function1 $dispatch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderFlatLayoutScreen$3$1$2$1(ContentWrapper contentWrapper, Function1 function1, int i) {
        super(2);
        this.$contentWrapper = contentWrapper;
        this.$dispatch = function1;
        this.$$dirty = i;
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
        ElementBaseKt.render(this.$contentWrapper.getContent(), this.$dispatch, ModifierKt.fillWithBaseParams(C10713e11.f43760a, this.$contentWrapper.getContent(), interfaceC1537XB, 6), interfaceC1537XB, this.$$dirty & 112);
    }
}
