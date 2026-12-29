package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$GraphicalPicker$1$1$2$1 extends EI0 implements Function2 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Function1 $onChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$GraphicalPicker$1$1$2$1(Function1 function1, long j) {
        super(2);
        this.$onChange = function1;
        this.$currentMs = j;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i, int i2) {
        long replaceTime;
        Function1 function1 = this.$onChange;
        replaceTime = DateTimePickerElementKt.replaceTime(this.$currentMs, i, i2);
        function1.invoke(Long.valueOf(replaceTime));
    }
}
