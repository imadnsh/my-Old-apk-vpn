package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.HN1;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$observeScrollValue$3 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ TwoWayBinding $binding;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $reverseScrolling;
    final /* synthetic */ HN1 $scrollState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$observeScrollValue$3(HN1 hn1, TwoWayBinding twoWayBinding, Function1 function1, boolean z, int i, int i2) {
        super(2);
        this.$scrollState = hn1;
        this.$binding = twoWayBinding;
        this.$dispatch = function1;
        this.$reverseScrolling = z;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        ScreenLayoutsKt.observeScrollValue(this.$scrollState, this.$binding, this.$dispatch, this.$reverseScrolling, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1), this.$$default);
    }
}
