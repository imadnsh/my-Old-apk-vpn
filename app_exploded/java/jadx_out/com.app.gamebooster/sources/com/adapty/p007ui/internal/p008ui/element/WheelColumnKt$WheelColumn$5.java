package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC9087Ib0;
import p000.C13506v72;
import p000.C8604zz;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$5 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C8604zz $backgroundColor;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ AbstractC9087Ib0 $fontFamily;
    final /* synthetic */ long $fontSize;
    final /* synthetic */ long $indicatorColor;
    final /* synthetic */ AS1 $indicatorShape;
    final /* synthetic */ float $itemHeightDp;
    final /* synthetic */ List<String> $labels;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ Function1 $onSelectedIndexChange;
    final /* synthetic */ int $selectedIndex;
    final /* synthetic */ long $selectedTextColor;
    final /* synthetic */ long $textColor;
    final /* synthetic */ C13506v72 $textDecoration;
    final /* synthetic */ int $visibleItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$5(List<String> list, int i, Function1 function1, InterfaceC11202h11 interfaceC11202h11, boolean z, float f, int i2, long j, long j2, C8604zz c8604zz, C13506v72 c13506v72, long j3, AS1 as1, AbstractC9087Ib0 abstractC9087Ib0, long j4, int i3, int i4, int i5) {
        super(2);
        this.$labels = list;
        this.$selectedIndex = i;
        this.$onSelectedIndexChange = function1;
        this.$modifier = interfaceC11202h11;
        this.$enabled = z;
        this.$itemHeightDp = f;
        this.$visibleItems = i2;
        this.$textColor = j;
        this.$selectedTextColor = j2;
        this.$backgroundColor = c8604zz;
        this.$textDecoration = c13506v72;
        this.$indicatorColor = j3;
        this.$indicatorShape = as1;
        this.$fontFamily = abstractC9087Ib0;
        this.$fontSize = j4;
        this.$$changed = i3;
        this.$$changed1 = i4;
        this.$$default = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        WheelColumnKt.m36603WheelColumnVED5Zb4(this.$labels, this.$selectedIndex, this.$onSelectedIndexChange, this.$modifier, this.$enabled, this.$itemHeightDp, this.$visibleItems, this.$textColor, this.$selectedTextColor, this.$backgroundColor, this.$textDecoration, this.$indicatorColor, this.$indicatorShape, this.$fontFamily, this.$fontSize, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1), Cg2.m1345r0(this.$$changed1), this.$$default);
    }
}
