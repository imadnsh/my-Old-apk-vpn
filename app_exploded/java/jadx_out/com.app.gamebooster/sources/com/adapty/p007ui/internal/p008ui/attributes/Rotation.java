package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Rotation;", "", "degrees", "", "anchor", "Lcom/adapty/ui/internal/ui/attributes/Point;", "(FLcom/adapty/ui/internal/ui/attributes/Point;)V", "getAnchor", "()Lcom/adapty/ui/internal/ui/attributes/Point;", "getDegrees", "()F", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class Rotation {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Rotation Default = new Rotation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Point.INSTANCE.getNormalizedCenter());
    private final Point anchor;
    private final float degrees;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Rotation$Companion;", "", "()V", "Default", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "getDefault", "()Lcom/adapty/ui/internal/ui/attributes/Rotation;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Rotation getDefault() {
            return Rotation.Default;
        }

        private Companion() {
        }
    }

    public Rotation(float f, Point point) {
        AbstractC10379bz0.m10865q(point, "anchor");
        this.degrees = f;
        this.anchor = point;
    }

    public static /* synthetic */ Rotation copy$default(Rotation rotation, float f, Point point, int i, Object obj) {
        if ((i & 1) != 0) {
            f = rotation.degrees;
        }
        if ((i & 2) != 0) {
            point = rotation.anchor;
        }
        return rotation.copy(f, point);
    }

    /* renamed from: component1, reason: from getter */
    public final float getDegrees() {
        return this.degrees;
    }

    /* renamed from: component2, reason: from getter */
    public final Point getAnchor() {
        return this.anchor;
    }

    public final Rotation copy(float degrees, Point anchor) {
        AbstractC10379bz0.m10865q(anchor, "anchor");
        return new Rotation(degrees, anchor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rotation)) {
            return false;
        }
        Rotation rotation = (Rotation) other;
        return Float.compare(this.degrees, rotation.degrees) == 0 && AbstractC10379bz0.m10859k(this.anchor, rotation.anchor);
    }

    public final Point getAnchor() {
        return this.anchor;
    }

    public final float getDegrees() {
        return this.degrees;
    }

    public int hashCode() {
        return this.anchor.hashCode() + (Float.hashCode(this.degrees) * 31);
    }

    public String toString() {
        return "Rotation(degrees=" + this.degrees + ", anchor=" + this.anchor + ")";
    }
}
