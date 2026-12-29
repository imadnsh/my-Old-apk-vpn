package com.adapty.p007ui.internal.p008ui;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13100sh0;
import p000.C10713e11;
import p000.C1472WB;
import p000.C6548fC;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12841r31;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ ContentWrapper $contentWrapper;
    final /* synthetic */ InterfaceC2015cR $density;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ int $measuredContentHeightPx;
    final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1(ContentWrapper contentWrapper, Function1 function1, InterfaceC12841r31 interfaceC12841r31, int i, InterfaceC2015cR interfaceC2015cR, int i2) {
        super(2);
        this.$contentWrapper = contentWrapper;
        this.$dispatch = function1;
        this.$measuredContentHeightPxState = interfaceC12841r31;
        this.$measuredContentHeightPx = i;
        this.$density = interfaceC2015cR;
        this.$$dirty = i2;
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
        UIElement content = this.$contentWrapper.getContent();
        Function1 function1 = this.$dispatch;
        InterfaceC12841r31 interfaceC12841r31 = this.$measuredContentHeightPxState;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC2.m29349f(interfaceC12841r31);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1$1$1(interfaceC12841r31);
            c6548fC2.m29358j0(m29325L);
        }
        C10713e11 c10713e11 = C10713e11.f43760a;
        InterfaceC11202h11 m2165o0 = FB1.m2165o0(c10713e11, (Function1) m29325L);
        int i2 = this.$measuredContentHeightPx;
        ElementBaseKt.render(content, function1, ModifierKt.fillWithBaseParams(m2165o0.then(i2 > 0 ? AbstractC1783b.m9426e(c10713e11, this.$density.mo1651X(i2)) : AbstractC13100sh0.m34366n(c10713e11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)), this.$contentWrapper.getContent(), c6548fC2, 0), c6548fC2, this.$$dirty & 112);
    }
}
