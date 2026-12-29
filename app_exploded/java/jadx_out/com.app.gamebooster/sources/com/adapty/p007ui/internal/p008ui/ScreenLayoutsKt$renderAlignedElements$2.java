package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderAlignedElements$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ List<OverlayItem> $items;
    final /* synthetic */ InterfaceC11202h11 $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderAlignedElements$2(List<OverlayItem> list, Function1 function1, InterfaceC11202h11 interfaceC11202h11, int i, int i2) {
        super(2);
        this.$items = list;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        ScreenLayoutsKt.renderAlignedElements(this.$items, this.$dispatch, this.$modifier, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1), this.$$default);
    }
}
