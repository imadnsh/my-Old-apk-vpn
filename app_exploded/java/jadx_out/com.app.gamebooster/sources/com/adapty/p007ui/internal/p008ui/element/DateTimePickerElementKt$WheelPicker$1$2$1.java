package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$WheelPicker$1$2$1 extends EI0 implements Function1 {
    final /* synthetic */ int $day;
    final /* synthetic */ int $hour;
    final /* synthetic */ int $minute;
    final /* synthetic */ int $month;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ int $year;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$WheelPicker$1$2$1(int i, Function1 function1, int i2, int i3, int i4, int i5) {
        super(1);
        this.$day = i;
        this.$onChange = function1;
        this.$year = i2;
        this.$month = i3;
        this.$hour = i4;
        this.$minute = i5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i) {
        long buildMs;
        int i2 = i + 1;
        if (i2 != this.$day) {
            Function1 function1 = this.$onChange;
            buildMs = DateTimePickerElementKt.buildMs(this.$year, this.$month, i2, this.$hour, this.$minute);
            function1.invoke(Long.valueOf(buildMs));
        }
    }
}
