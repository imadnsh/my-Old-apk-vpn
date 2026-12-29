package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Offset;", "", "value", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "y", "x", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "consumed", "", "getConsumed", "()Z", "setConsumed", "(Z)V", "getX", "()Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "getY", "component1", "component2", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class Offset {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Offset Default = new Offset(DimUnit.INSTANCE.getZero());
    private transient boolean consumed;
    private final DimUnit x;
    private final DimUnit y;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Offset$Companion;", "", "()V", "Default", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "getDefault", "()Lcom/adapty/ui/internal/ui/attributes/Offset;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Offset getDefault() {
            return Offset.Default;
        }

        private Companion() {
        }
    }

    public Offset(DimUnit dimUnit, DimUnit dimUnit2) {
        AbstractC10379bz0.m10865q(dimUnit, "y");
        AbstractC10379bz0.m10865q(dimUnit2, "x");
        this.y = dimUnit;
        this.x = dimUnit2;
    }

    public static /* synthetic */ Offset copy$default(Offset offset, DimUnit dimUnit, DimUnit dimUnit2, int i, Object obj) {
        if ((i & 1) != 0) {
            dimUnit = offset.y;
        }
        if ((i & 2) != 0) {
            dimUnit2 = offset.x;
        }
        return offset.copy(dimUnit, dimUnit2);
    }

    /* renamed from: component1, reason: from getter */
    public final DimUnit getY() {
        return this.y;
    }

    /* renamed from: component2, reason: from getter */
    public final DimUnit getX() {
        return this.x;
    }

    public final Offset copy(DimUnit y, DimUnit x) {
        AbstractC10379bz0.m10865q(y, "y");
        AbstractC10379bz0.m10865q(x, "x");
        return new Offset(y, x);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offset)) {
            return false;
        }
        Offset offset = (Offset) other;
        return AbstractC10379bz0.m10859k(this.y, offset.y) && AbstractC10379bz0.m10859k(this.x, offset.x);
    }

    public final boolean getConsumed() {
        return this.consumed;
    }

    public final DimUnit getX() {
        return this.x;
    }

    public final DimUnit getY() {
        return this.y;
    }

    public int hashCode() {
        return this.x.hashCode() + (this.y.hashCode() * 31);
    }

    public final void setConsumed(boolean z) {
        this.consumed = z;
    }

    public String toString() {
        return "Offset(y=" + this.y + ", x=" + this.x + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Offset(DimUnit dimUnit) {
        this(dimUnit, DimUnit.INSTANCE.getZero());
        AbstractC10379bz0.m10865q(dimUnit, "value");
    }
}
