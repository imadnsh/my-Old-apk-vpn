package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\b¢\u0006\u0002\u0010\tB%\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006 "}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "", "vertical", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "horizontal", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "all", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "", "(F)V", "start", "top", "end", "bottom", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "getBottom", "()Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "getEnd", "getStart", "getTop", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* data */ class EdgeEntities {
    private final DimUnit bottom;
    private final DimUnit end;
    private final DimUnit start;
    private final DimUnit top;

    public EdgeEntities(DimUnit dimUnit, DimUnit dimUnit2, DimUnit dimUnit3, DimUnit dimUnit4) {
        AbstractC10379bz0.m10865q(dimUnit, "start");
        AbstractC10379bz0.m10865q(dimUnit2, "top");
        AbstractC10379bz0.m10865q(dimUnit3, "end");
        AbstractC10379bz0.m10865q(dimUnit4, "bottom");
        this.start = dimUnit;
        this.top = dimUnit2;
        this.end = dimUnit3;
        this.bottom = dimUnit4;
    }

    public static /* synthetic */ EdgeEntities copy$default(EdgeEntities edgeEntities, DimUnit dimUnit, DimUnit dimUnit2, DimUnit dimUnit3, DimUnit dimUnit4, int i, Object obj) {
        if ((i & 1) != 0) {
            dimUnit = edgeEntities.start;
        }
        if ((i & 2) != 0) {
            dimUnit2 = edgeEntities.top;
        }
        if ((i & 4) != 0) {
            dimUnit3 = edgeEntities.end;
        }
        if ((i & 8) != 0) {
            dimUnit4 = edgeEntities.bottom;
        }
        return edgeEntities.copy(dimUnit, dimUnit2, dimUnit3, dimUnit4);
    }

    /* renamed from: component1, reason: from getter */
    public final DimUnit getStart() {
        return this.start;
    }

    /* renamed from: component2, reason: from getter */
    public final DimUnit getTop() {
        return this.top;
    }

    /* renamed from: component3, reason: from getter */
    public final DimUnit getEnd() {
        return this.end;
    }

    /* renamed from: component4, reason: from getter */
    public final DimUnit getBottom() {
        return this.bottom;
    }

    public final EdgeEntities copy(DimUnit start, DimUnit top, DimUnit end, DimUnit bottom) {
        AbstractC10379bz0.m10865q(start, "start");
        AbstractC10379bz0.m10865q(top, "top");
        AbstractC10379bz0.m10865q(end, "end");
        AbstractC10379bz0.m10865q(bottom, "bottom");
        return new EdgeEntities(start, top, end, bottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EdgeEntities)) {
            return false;
        }
        EdgeEntities edgeEntities = (EdgeEntities) other;
        return AbstractC10379bz0.m10859k(this.start, edgeEntities.start) && AbstractC10379bz0.m10859k(this.top, edgeEntities.top) && AbstractC10379bz0.m10859k(this.end, edgeEntities.end) && AbstractC10379bz0.m10859k(this.bottom, edgeEntities.bottom);
    }

    public final DimUnit getBottom() {
        return this.bottom;
    }

    public final DimUnit getEnd() {
        return this.end;
    }

    public final DimUnit getStart() {
        return this.start;
    }

    public final DimUnit getTop() {
        return this.top;
    }

    public int hashCode() {
        return this.bottom.hashCode() + ((this.end.hashCode() + ((this.top.hashCode() + (this.start.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "EdgeEntities(start=" + this.start + ", top=" + this.top + ", end=" + this.end + ", bottom=" + this.bottom + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EdgeEntities(DimUnit dimUnit, DimUnit dimUnit2) {
        this(dimUnit2, dimUnit, dimUnit2, dimUnit);
        AbstractC10379bz0.m10865q(dimUnit, "vertical");
        AbstractC10379bz0.m10865q(dimUnit2, "horizontal");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EdgeEntities(DimUnit dimUnit) {
        this(dimUnit, dimUnit);
        AbstractC10379bz0.m10865q(dimUnit, "all");
    }

    public EdgeEntities(float f) {
        this(new DimUnit.Exact(f));
    }
}
