package com.adapty.p007ui.internal.store;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/store/EffectHandler;", "", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface EffectHandler {
    void handle(Effect effect, Function1 dispatch);
}
