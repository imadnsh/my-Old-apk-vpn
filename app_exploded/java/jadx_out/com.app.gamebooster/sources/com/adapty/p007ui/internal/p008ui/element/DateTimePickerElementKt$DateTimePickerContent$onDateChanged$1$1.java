package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ DateTimePickerElement $element;
    final /* synthetic */ Long $maxMs;
    final /* synthetic */ Long $minMs;
    final /* synthetic */ NavigationEntry $screen;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1(Long l, Long l2, Function1 function1, DateTimePickerElement dateTimePickerElement, NavigationEntry navigationEntry) {
        super(1);
        this.$minMs = l;
        this.$maxMs = l2;
        this.$dispatch = function1;
        this.$element = dateTimePickerElement;
        this.$screen = navigationEntry;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Ti2.f14964a;
    }

    public final void invoke(long j) {
        long clampMs;
        clampMs = DateTimePickerElementKt.clampMs(j, this.$minMs, this.$maxMs);
        this.$dispatch.invoke(new Message.ValueChanged(this.$element.getValue(), Long.valueOf(clampMs), this.$screen));
    }
}
