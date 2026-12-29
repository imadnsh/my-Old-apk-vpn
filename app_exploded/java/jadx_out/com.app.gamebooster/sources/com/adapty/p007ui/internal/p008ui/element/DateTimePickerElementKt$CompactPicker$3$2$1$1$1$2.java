package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13899xb2;
import p000.Ti2;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ InterfaceC13899xb2 $state;
    final /* synthetic */ V31 $timeDialogOpen$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2(Function1 function1, long j, InterfaceC13899xb2 interfaceC13899xb2, V31 v31) {
        super(0);
        this.$onChange = function1;
        this.$currentMs = j;
        this.$state = interfaceC13899xb2;
        this.$timeDialogOpen$delegate = v31;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36579invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36579invoke() {
        long replaceTime;
        Function1 function1 = this.$onChange;
        replaceTime = DateTimePickerElementKt.replaceTime(this.$currentMs, this.$state.mo2099h(), this.$state.mo2097f());
        function1.invoke(Long.valueOf(replaceTime));
        DateTimePickerElementKt.CompactPicker_V_9fs2A$lambda$30(this.$timeDialogOpen$delegate, false);
    }
}
