package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.utils.VisualValue;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shadow;", "", C5126m4.i.f35949V, "Lcom/adapty/ui/internal/utils/VisualValue;", "blurRadius", "", "offset", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Offset;)V", "getBlurRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getColor", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getOffset", "()Lcom/adapty/ui/internal/ui/attributes/Offset;", "component1", "component2", "component3", "copy", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Offset;)Lcom/adapty/ui/internal/ui/attributes/Shadow;", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class Shadow {
    private final Float blurRadius;
    private final VisualValue color;
    private final Offset offset;

    public Shadow(VisualValue visualValue, Float f, Offset offset) {
        this.color = visualValue;
        this.blurRadius = f;
        this.offset = offset;
    }

    public static /* synthetic */ Shadow copy$default(Shadow shadow, VisualValue visualValue, Float f, Offset offset, int i, Object obj) {
        if ((i & 1) != 0) {
            visualValue = shadow.color;
        }
        if ((i & 2) != 0) {
            f = shadow.blurRadius;
        }
        if ((i & 4) != 0) {
            offset = shadow.offset;
        }
        return shadow.copy(visualValue, f, offset);
    }

    /* renamed from: component1, reason: from getter */
    public final VisualValue getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final Float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: component3, reason: from getter */
    public final Offset getOffset() {
        return this.offset;
    }

    public final Shadow copy(VisualValue color, Float blurRadius, Offset offset) {
        return new Shadow(color, blurRadius, offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) other;
        return AbstractC10379bz0.m10859k(this.color, shadow.color) && AbstractC10379bz0.m10859k(this.blurRadius, shadow.blurRadius) && AbstractC10379bz0.m10859k(this.offset, shadow.offset);
    }

    public final Float getBlurRadius() {
        return this.blurRadius;
    }

    public final VisualValue getColor() {
        return this.color;
    }

    public final Offset getOffset() {
        return this.offset;
    }

    public int hashCode() {
        VisualValue visualValue = this.color;
        int hashCode = (visualValue == null ? 0 : visualValue.hashCode()) * 31;
        Float f = this.blurRadius;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        Offset offset = this.offset;
        return hashCode2 + (offset != null ? offset.hashCode() : 0);
    }

    public String toString() {
        return "Shadow(color=" + this.color + ", blurRadius=" + this.blurRadius + ", offset=" + this.offset + ")";
    }
}
