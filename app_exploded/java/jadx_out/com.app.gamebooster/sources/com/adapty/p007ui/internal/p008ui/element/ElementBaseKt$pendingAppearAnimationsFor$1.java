package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.event.EventDispatcher;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ElementBaseKt$pendingAppearAnimationsFor$1 extends EI0 implements Function1 {
    final /* synthetic */ EventDispatcher $dispatcher;
    final /* synthetic */ String $instanceId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementBaseKt$pendingAppearAnimationsFor$1(EventDispatcher eventDispatcher, String str) {
        super(1);
        this.$dispatcher = eventDispatcher;
        this.$instanceId = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(String str) {
        AbstractC10379bz0.m10865q(str, "eventId");
        return Integer.valueOf(this.$dispatcher.fireCount(this.$instanceId, str) + 1);
    }
}
