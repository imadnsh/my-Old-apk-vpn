package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.C10987fk0;
import p000.EI0;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WheelPickerElementKt$WheelPickerContent$2$1 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ WheelPickerElement $element;
    final /* synthetic */ List<WheelPickerItem> $items;
    final /* synthetic */ NavigationEntry $screen;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelPickerElementKt$WheelPickerContent$2$1(List<WheelPickerItem> list, Function1 function1, WheelPickerElement wheelPickerElement, NavigationEntry navigationEntry) {
        super(1);
        this.$items = list;
        this.$dispatch = function1;
        this.$element = wheelPickerElement;
        this.$screen = navigationEntry;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i) {
        this.$dispatch.invoke(new Message.ValueChanged(this.$element.getValue(), this.$items.get(C10987fk0.m29587r(i, 0, Uv2.m7475H(this.$items))).getValue(), this.$screen));
    }
}
