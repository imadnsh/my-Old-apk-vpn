package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, m32050d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EventHandlerKt$appearAnimations$5 extends EI0 implements Function1 {
    public static final EventHandlerKt$appearAnimations$5 INSTANCE = new EventHandlerKt$appearAnimations$5();

    public EventHandlerKt$appearAnimations$5() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Comparable<?> invoke(Pair<Integer, ? extends Animation<?>> pair) {
        AbstractC10379bz0.m10865q(pair, "it");
        return Integer.valueOf(((Animation) pair.f51158b).getStartDelayMillis());
    }
}
