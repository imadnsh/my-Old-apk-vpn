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
public final class SliderElement$toComposable$1$1$1 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ SliderElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderElement$toComposable$1$1$1(Function1 function1, SliderElement sliderElement, NavigationEntry navigationEntry) {
        super(1);
        this.$dispatch = function1;
        this.this$0 = sliderElement;
        this.$screen = navigationEntry;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Ti2.f14964a;
    }

    public final void invoke(float f) {
        this.$dispatch.invoke(new Message.ValueChanged(this.this$0.getValue(), Float.valueOf(f), this.$screen));
    }
}
