package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$GraphicalPicker$1$1$1$1 extends EI0 implements Function1 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Function1 $onChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$GraphicalPicker$1$1$1$1(Function1 function1, long j) {
        super(1);
        this.$onChange = function1;
        this.$currentMs = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Ti2.f14964a;
    }

    public final void invoke(long j) {
        long combineDateAndTime;
        Function1 function1 = this.$onChange;
        combineDateAndTime = DateTimePickerElementKt.combineDateAndTime(j, this.$currentMs);
        function1.invoke(Long.valueOf(combineDateAndTime));
    }
}
