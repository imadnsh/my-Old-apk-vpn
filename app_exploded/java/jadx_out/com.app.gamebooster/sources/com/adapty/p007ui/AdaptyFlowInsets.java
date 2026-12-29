package com.adapty.p007ui;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/AdaptyFlowInsets;", "", "start", "", "top", "end", "bottom", "(IIII)V", "getBottom", "()I", "getEnd", "getStart", "getTop", "equals", "", C5266r2.f37146d, "hashCode", "toString", "", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyFlowInsets {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AdaptyFlowInsets None;
    public static final AdaptyFlowInsets Unspecified;
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007J(\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0007J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyFlowInsets$Companion;", "", "()V", "None", "Lcom/adapty/ui/AdaptyFlowInsets;", "Unspecified", "horizontal", "start", "", "end", "of", "all", "top", "bottom", "vertical", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyFlowInsets horizontal(int start, int end) {
            return new AdaptyFlowInsets(start, 0, end, 0, null);
        }

        /* renamed from: of */
        public final AdaptyFlowInsets m11243of(int start, int top, int end, int bottom) {
            return new AdaptyFlowInsets(start, top, end, bottom, null);
        }

        public final AdaptyFlowInsets vertical(int top, int bottom) {
            return new AdaptyFlowInsets(0, top, 0, bottom, null);
        }

        private Companion() {
        }

        /* renamed from: of */
        public final AdaptyFlowInsets m11242of(int all) {
            return new AdaptyFlowInsets(all, all, all, all, null);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        None = companion.m11242of(0);
        Unspecified = companion.m11242of(-1);
    }

    public /* synthetic */ AdaptyFlowInsets(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }

    public static final AdaptyFlowInsets horizontal(int i, int i2) {
        return INSTANCE.horizontal(i, i2);
    }

    /* renamed from: of */
    public static final AdaptyFlowInsets m11240of(int i) {
        return INSTANCE.m11242of(i);
    }

    public static final AdaptyFlowInsets vertical(int i, int i2) {
        return INSTANCE.vertical(i, i2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdaptyFlowInsets)) {
            return false;
        }
        AdaptyFlowInsets adaptyFlowInsets = (AdaptyFlowInsets) other;
        return this.start == adaptyFlowInsets.start && this.top == adaptyFlowInsets.top && this.end == adaptyFlowInsets.end && this.bottom == adaptyFlowInsets.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final int getTop() {
        return this.top;
    }

    public int hashCode() {
        return (((((this.start * 31) + this.top) * 31) + this.end) * 31) + this.bottom;
    }

    public String toString() {
        int i = this.start;
        int i2 = this.top;
        int i3 = this.end;
        int i4 = this.bottom;
        StringBuilder m2533o = GD0.m2533o(i, "AdaptyFlowInsets(start=", i2, ", top=", ", end=");
        m2533o.append(i3);
        m2533o.append(", bottom=");
        m2533o.append(i4);
        m2533o.append(")");
        return m2533o.toString();
    }

    private AdaptyFlowInsets(int i, int i2, int i3, int i4) {
        this.start = i;
        this.top = i2;
        this.end = i3;
        this.bottom = i4;
    }

    /* renamed from: of */
    public static final AdaptyFlowInsets m11241of(int i, int i2, int i3, int i4) {
        return INSTANCE.m11243of(i, i2, i3, i4);
    }
}
