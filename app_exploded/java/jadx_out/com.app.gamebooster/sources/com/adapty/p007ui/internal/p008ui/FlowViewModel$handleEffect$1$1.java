package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public /* synthetic */ class FlowViewModel$handleEffect$1$1 extends C10319bf0 implements Function1 {
    public FlowViewModel$handleEffect$1$1(Object obj) {
        super(1, 0, FlowViewModel.class, obj, "dispatch", "dispatch(Lcom/adapty/ui/internal/store/Message;)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Message) obj);
        return Ti2.f14964a;
    }

    public final void invoke(Message message) {
        AbstractC10379bz0.m10865q(message, "p0");
        ((FlowViewModel) this.receiver).dispatch(message);
    }
}
