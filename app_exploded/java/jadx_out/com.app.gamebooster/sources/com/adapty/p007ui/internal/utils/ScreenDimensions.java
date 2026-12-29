package com.adapty.p007ui.internal.utils;

import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/ScreenDimensions;", "", "widthDp", "", "heightDp", "(FF)V", "getHeightDp", "()F", "getWidthDp", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class ScreenDimensions {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ScreenDimensions Zero = new ScreenDimensions(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    private final float heightDp;
    private final float widthDp;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;", "", "()V", "Zero", "Lcom/adapty/ui/internal/utils/ScreenDimensions;", "getZero", "()Lcom/adapty/ui/internal/utils/ScreenDimensions;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScreenDimensions getZero() {
            return ScreenDimensions.Zero;
        }

        private Companion() {
        }
    }

    public ScreenDimensions(float f, float f2) {
        this.widthDp = f;
        this.heightDp = f2;
    }

    public static /* synthetic */ ScreenDimensions copy$default(ScreenDimensions screenDimensions, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = screenDimensions.widthDp;
        }
        if ((i & 2) != 0) {
            f2 = screenDimensions.heightDp;
        }
        return screenDimensions.copy(f, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final float getWidthDp() {
        return this.widthDp;
    }

    /* renamed from: component2, reason: from getter */
    public final float getHeightDp() {
        return this.heightDp;
    }

    public final ScreenDimensions copy(float widthDp, float heightDp) {
        return new ScreenDimensions(widthDp, heightDp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenDimensions)) {
            return false;
        }
        ScreenDimensions screenDimensions = (ScreenDimensions) other;
        return Float.compare(this.widthDp, screenDimensions.widthDp) == 0 && Float.compare(this.heightDp, screenDimensions.heightDp) == 0;
    }

    public final float getHeightDp() {
        return this.heightDp;
    }

    public final float getWidthDp() {
        return this.widthDp;
    }

    public int hashCode() {
        return Float.hashCode(this.heightDp) + (Float.hashCode(this.widthDp) * 31);
    }

    public String toString() {
        return "ScreenDimensions(widthDp=" + this.widthDp + ", heightDp=" + this.heightDp + ")";
    }
}
