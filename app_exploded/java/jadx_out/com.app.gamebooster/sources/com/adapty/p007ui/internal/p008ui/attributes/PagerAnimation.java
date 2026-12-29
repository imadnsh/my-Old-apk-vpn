package com.adapty.p007ui.internal.p008ui.attributes;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;", "", "startDelayMillis", "", "afterInteractionDelayMillis", "pageTransition", "Lcom/adapty/ui/internal/ui/attributes/Transition;", "repeatTransition", "(JJLcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;)V", "getAfterInteractionDelayMillis$adapty_ui_release", "()J", "getPageTransition$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Transition;", "getRepeatTransition$adapty_ui_release", "getStartDelayMillis$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class PagerAnimation {
    private final long afterInteractionDelayMillis;
    private final Transition pageTransition;
    private final Transition repeatTransition;
    private final long startDelayMillis;

    public PagerAnimation(long j, long j2, Transition transition, Transition transition2) {
        AbstractC10379bz0.m10865q(transition, "pageTransition");
        this.startDelayMillis = j;
        this.afterInteractionDelayMillis = j2;
        this.pageTransition = transition;
        this.repeatTransition = transition2;
    }

    /* renamed from: getAfterInteractionDelayMillis$adapty_ui_release, reason: from getter */
    public final long getAfterInteractionDelayMillis() {
        return this.afterInteractionDelayMillis;
    }

    /* renamed from: getPageTransition$adapty_ui_release, reason: from getter */
    public final Transition getPageTransition() {
        return this.pageTransition;
    }

    /* renamed from: getRepeatTransition$adapty_ui_release, reason: from getter */
    public final Transition getRepeatTransition() {
        return this.repeatTransition;
    }

    /* renamed from: getStartDelayMillis$adapty_ui_release, reason: from getter */
    public final long getStartDelayMillis() {
        return this.startDelayMillis;
    }
}
