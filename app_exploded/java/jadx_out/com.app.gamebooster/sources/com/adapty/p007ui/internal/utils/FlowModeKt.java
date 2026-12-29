package com.adapty.p007ui.internal.utils;

import com.adapty.p007ui.internal.utils.FlowMode;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\u0010\u0000(\u0000ò\u0001\u0004\n\u00020\u0003¨\u0006\u0004"}, m32050d2 = {"isLive", "", "Lcom/adapty/ui/internal/utils/FlowMode;", "Lcom/adapty/ui/internal/utils/FlowMode$Live;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowModeKt {
    public static final boolean isLive(FlowMode flowMode) {
        AbstractC10379bz0.m10865q(flowMode, "<this>");
        return flowMode instanceof FlowMode.Live;
    }
}
