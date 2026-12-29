package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Transition;", "", "durationMillis", "", "startDelayMillis", "interpolator", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "(FFLcom/adapty/ui/internal/ui/attributes/Interpolator;)V", "getDurationMillis$adapty_ui_release", "()F", "getInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getStartDelayMillis$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Transition {
    public static final int $stable = 0;
    private final float durationMillis;
    private final Interpolator interpolator;
    private final float startDelayMillis;

    public Transition(float f, float f2, Interpolator interpolator) {
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        this.durationMillis = f;
        this.startDelayMillis = f2;
        this.interpolator = interpolator;
    }

    /* renamed from: getDurationMillis$adapty_ui_release, reason: from getter */
    public final float getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: getInterpolator$adapty_ui_release, reason: from getter */
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    /* renamed from: getStartDelayMillis$adapty_ui_release, reason: from getter */
    public final float getStartDelayMillis() {
        return this.startDelayMillis;
    }
}
