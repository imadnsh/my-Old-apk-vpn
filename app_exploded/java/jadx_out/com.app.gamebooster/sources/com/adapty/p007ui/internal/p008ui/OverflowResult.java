package com.adapty.p007ui.internal.p008ui;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/OverflowResult;", "", "hasVisualOverflow", "", "widthOverflow", "heightOverflow", "(ZZZ)V", "didOverflow", "getDidOverflow", "()Z", "getHasVisualOverflow", "getHeightOverflow", "getWidthOverflow", "component1", "component2", "component3", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class OverflowResult {
    private final boolean hasVisualOverflow;
    private final boolean heightOverflow;
    private final boolean widthOverflow;

    public OverflowResult(boolean z, boolean z2, boolean z3) {
        this.hasVisualOverflow = z;
        this.widthOverflow = z2;
        this.heightOverflow = z3;
    }

    public static /* synthetic */ OverflowResult copy$default(OverflowResult overflowResult, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = overflowResult.hasVisualOverflow;
        }
        if ((i & 2) != 0) {
            z2 = overflowResult.widthOverflow;
        }
        if ((i & 4) != 0) {
            z3 = overflowResult.heightOverflow;
        }
        return overflowResult.copy(z, z2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getHasVisualOverflow() {
        return this.hasVisualOverflow;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getWidthOverflow() {
        return this.widthOverflow;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHeightOverflow() {
        return this.heightOverflow;
    }

    public final OverflowResult copy(boolean hasVisualOverflow, boolean widthOverflow, boolean heightOverflow) {
        return new OverflowResult(hasVisualOverflow, widthOverflow, heightOverflow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverflowResult)) {
            return false;
        }
        OverflowResult overflowResult = (OverflowResult) other;
        return this.hasVisualOverflow == overflowResult.hasVisualOverflow && this.widthOverflow == overflowResult.widthOverflow && this.heightOverflow == overflowResult.heightOverflow;
    }

    public final boolean getDidOverflow() {
        return this.hasVisualOverflow || this.widthOverflow || this.heightOverflow;
    }

    public final boolean getHasVisualOverflow() {
        return this.hasVisualOverflow;
    }

    public final boolean getHeightOverflow() {
        return this.heightOverflow;
    }

    public final boolean getWidthOverflow() {
        return this.widthOverflow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.hasVisualOverflow;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.widthOverflow;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.heightOverflow;
        return i3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "OverflowResult(hasVisualOverflow=" + this.hasVisualOverflow + ", widthOverflow=" + this.widthOverflow + ", heightOverflow=" + this.heightOverflow + ")";
    }
}
