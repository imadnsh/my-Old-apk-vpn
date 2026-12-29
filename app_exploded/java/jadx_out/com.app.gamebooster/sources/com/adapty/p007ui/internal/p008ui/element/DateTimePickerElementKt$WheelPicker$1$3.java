package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC8207tz;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$WheelPicker$1$3 extends EI0 implements Function1 {
    final /* synthetic */ int $day;
    final /* synthetic */ int $hour;
    final /* synthetic */ int $minute;
    final /* synthetic */ int $month;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ int $year;
    final /* synthetic */ List<Integer> $years;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$WheelPicker$1$3(List<Integer> list, int i, Function1 function1, int i2, int i3, int i4, int i5) {
        super(1);
        this.$years = list;
        this.$year = i;
        this.$onChange = function1;
        this.$month = i2;
        this.$day = i3;
        this.$hour = i4;
        this.$minute = i5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i) {
        int intValue;
        long buildMs;
        Integer num = (Integer) AbstractC8207tz.m34798T0(i, this.$years);
        if (num == null || (intValue = num.intValue()) == this.$year) {
            return;
        }
        Function1 function1 = this.$onChange;
        buildMs = DateTimePickerElementKt.buildMs(intValue, this.$month, this.$day, this.$hour, this.$minute);
        function1.invoke(Long.valueOf(buildMs));
    }
}
