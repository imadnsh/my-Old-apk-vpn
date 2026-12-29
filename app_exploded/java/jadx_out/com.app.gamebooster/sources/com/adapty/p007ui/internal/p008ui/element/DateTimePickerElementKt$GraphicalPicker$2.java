package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$GraphicalPicker$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Long $maxMs;
    final /* synthetic */ Long $minMs;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ boolean $showDate;
    final /* synthetic */ boolean $showTime;
    final /* synthetic */ long $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$GraphicalPicker$2(long j, boolean z, boolean z2, Long l, Long l2, long j2, Function1 function1, int i) {
        super(2);
        this.$currentMs = j;
        this.$showDate = z;
        this.$showTime = z2;
        this.$minMs = l;
        this.$maxMs = l2;
        this.$tint = j2;
        this.$onChange = function1;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        DateTimePickerElementKt.m36564GraphicalPickerV9fs2A(this.$currentMs, this.$showDate, this.$showTime, this.$minMs, this.$maxMs, this.$tint, this.$onChange, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1));
    }
}
