package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.C1090QL;
import p000.EI0;
import p000.InterfaceC1023PL;
import p000.InterfaceC13254te0;
import p000.Ti2;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$CompactPicker$2$2$1$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ V31 $dateDialogOpen$delegate;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ InterfaceC1023PL $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$CompactPicker$2$2$1$1(InterfaceC1023PL interfaceC1023PL, Function1 function1, long j, V31 v31) {
        super(0);
        this.$state = interfaceC1023PL;
        this.$onChange = function1;
        this.$currentMs = j;
        this.$dateDialogOpen$delegate = v31;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36575invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36575invoke() {
        long combineDateAndTime;
        Long m6003b = ((C1090QL) this.$state).m6003b();
        if (m6003b != null) {
            Function1 function1 = this.$onChange;
            combineDateAndTime = DateTimePickerElementKt.combineDateAndTime(m6003b.longValue(), this.$currentMs);
            function1.invoke(Long.valueOf(combineDateAndTime));
        }
        DateTimePickerElementKt.CompactPicker_V_9fs2A$lambda$27(this.$dateDialogOpen$delegate, false);
    }
}
