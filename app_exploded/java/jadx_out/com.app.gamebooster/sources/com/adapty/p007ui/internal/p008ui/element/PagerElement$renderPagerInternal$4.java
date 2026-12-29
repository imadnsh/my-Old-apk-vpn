package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.InteractionBehavior;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC9917Xk1;
import p000.C6548fC;
import p000.C7560kq;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.InterfaceC7495jq;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$4 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    final /* synthetic */ List<UIElement> $pages;
    final /* synthetic */ PagerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderPagerInternal$4(PagerElement pagerElement, AbstractC9917Xk1 abstractC9917Xk1, Function1 function1, InterfaceC11202h11 interfaceC11202h11, List<? extends UIElement> list, int i) {
        super(3);
        this.this$0 = pagerElement;
        this.$pagerState = abstractC9917Xk1;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
        this.$pages = list;
        this.$$dirty = i;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
        if ((i & 14) == 0) {
            i |= ((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2;
        }
        if ((i & 91) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        PagerElement pagerElement = this.this$0;
        C7560kq c7560kq = (C7560kq) interfaceC7495jq;
        float m32064b = c7560kq.m32064b();
        float m32063a = c7560kq.m32063a();
        AbstractC9917Xk1 abstractC9917Xk1 = this.$pagerState;
        InteractionBehavior interactionBehavior = this.this$0.getInteractionBehavior();
        Function1 function1 = this.$dispatch;
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        List<UIElement> list = this.$pages;
        int i2 = this.$$dirty;
        pagerElement.m36585renderHorizontalPagerX35cekY(m32064b, m32063a, abstractC9917Xk1, interactionBehavior, function1, interfaceC11202h11, list, interfaceC1537XB, ((i2 << 12) & 57344) | 2097152 | (458752 & (i2 << 12)) | ((i2 << 15) & 29360128));
    }
}
