package com.adapty.p007ui.internal.p008ui.attributes;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC0905NY;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Transition;", "LNY;", "getEasing", "(Lcom/adapty/ui/internal/ui/attributes/Transition;)LNY;", "easing", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TransitionKt {
    public static final InterfaceC0905NY getEasing(Transition transition) {
        AbstractC10379bz0.m10865q(transition, "<this>");
        return AnimationKt.toEasing(transition.getInterpolator());
    }
}
