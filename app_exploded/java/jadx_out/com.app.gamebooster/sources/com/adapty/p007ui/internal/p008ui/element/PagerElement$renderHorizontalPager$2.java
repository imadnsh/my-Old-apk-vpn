package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.InteractionBehavior;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC9917Xk1;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderHorizontalPager$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InteractionBehavior $interactionBehavior;
    final /* synthetic */ float $maxAvailableHeight;
    final /* synthetic */ float $maxAvailableWidth;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    final /* synthetic */ List<UIElement> $pages;
    final /* synthetic */ PagerElement $tmp6_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderHorizontalPager$2(PagerElement pagerElement, float f, float f2, AbstractC9917Xk1 abstractC9917Xk1, InteractionBehavior interactionBehavior, Function1 function1, InterfaceC11202h11 interfaceC11202h11, List<? extends UIElement> list, int i) {
        super(2);
        this.$tmp6_rcvr = pagerElement;
        this.$maxAvailableWidth = f;
        this.$maxAvailableHeight = f2;
        this.$pagerState = abstractC9917Xk1;
        this.$interactionBehavior = interactionBehavior;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
        this.$pages = list;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        this.$tmp6_rcvr.m36585renderHorizontalPagerX35cekY(this.$maxAvailableWidth, this.$maxAvailableHeight, this.$pagerState, this.$interactionBehavior, this.$dispatch, this.$modifier, this.$pages, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1));
    }
}
