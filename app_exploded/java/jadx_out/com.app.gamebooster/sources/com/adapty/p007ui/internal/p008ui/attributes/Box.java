package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Box;", "", "width", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "height", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "getHeight", "()Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "getWidth", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class Box {
    private final DimUnit height;
    private final DimUnit width;

    /* JADX WARN: Multi-variable type inference failed */
    public Box() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Box copy$default(Box box, DimUnit dimUnit, DimUnit dimUnit2, int i, Object obj) {
        if ((i & 1) != 0) {
            dimUnit = box.width;
        }
        if ((i & 2) != 0) {
            dimUnit2 = box.height;
        }
        return box.copy(dimUnit, dimUnit2);
    }

    /* renamed from: component1, reason: from getter */
    public final DimUnit getWidth() {
        return this.width;
    }

    /* renamed from: component2, reason: from getter */
    public final DimUnit getHeight() {
        return this.height;
    }

    public final Box copy(DimUnit width, DimUnit height) {
        return new Box(width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Box)) {
            return false;
        }
        Box box = (Box) other;
        return AbstractC10379bz0.m10859k(this.width, box.width) && AbstractC10379bz0.m10859k(this.height, box.height);
    }

    public final DimUnit getHeight() {
        return this.height;
    }

    public final DimUnit getWidth() {
        return this.width;
    }

    public int hashCode() {
        DimUnit dimUnit = this.width;
        int hashCode = (dimUnit == null ? 0 : dimUnit.hashCode()) * 31;
        DimUnit dimUnit2 = this.height;
        return hashCode + (dimUnit2 != null ? dimUnit2.hashCode() : 0);
    }

    public String toString() {
        return "Box(width=" + this.width + ", height=" + this.height + ")";
    }

    public Box(DimUnit dimUnit, DimUnit dimUnit2) {
        this.width = dimUnit;
        this.height = dimUnit2;
    }

    public /* synthetic */ Box(DimUnit dimUnit, DimUnit dimUnit2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dimUnit, (i & 2) != 0 ? null : dimUnit2);
    }
}
