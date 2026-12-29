package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "", "()V", "CubicBezier", "Named", "Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;", "Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Interpolator {

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "a", "", FutureC5932b.f41786b, "c", "d", "(FFFF)V", "getA", "()F", "getB", "getC", "getD", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class CubicBezier extends Interpolator {
        public static final int $stable = 0;
        private final float a;
        private final float b;
        private final float c;
        private final float d;

        public CubicBezier(float f, float f2, float f3, float f4) {
            super(null);
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public static /* synthetic */ CubicBezier copy$default(CubicBezier cubicBezier, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = cubicBezier.a;
            }
            if ((i & 2) != 0) {
                f2 = cubicBezier.b;
            }
            if ((i & 4) != 0) {
                f3 = cubicBezier.c;
            }
            if ((i & 8) != 0) {
                f4 = cubicBezier.d;
            }
            return cubicBezier.copy(f, f2, f3, f4);
        }

        /* renamed from: component1, reason: from getter */
        public final float getA() {
            return this.a;
        }

        /* renamed from: component2, reason: from getter */
        public final float getB() {
            return this.b;
        }

        /* renamed from: component3, reason: from getter */
        public final float getC() {
            return this.c;
        }

        /* renamed from: component4, reason: from getter */
        public final float getD() {
            return this.d;
        }

        public final CubicBezier copy(float a, float b, float c, float d) {
            return new CubicBezier(a, b, c, d);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CubicBezier)) {
                return false;
            }
            CubicBezier cubicBezier = (CubicBezier) other;
            return Float.compare(this.a, cubicBezier.a) == 0 && Float.compare(this.b, cubicBezier.b) == 0 && Float.compare(this.c, cubicBezier.c) == 0 && Float.compare(this.d, cubicBezier.d) == 0;
        }

        public final float getA() {
            return this.a;
        }

        public final float getB() {
            return this.b;
        }

        public final float getC() {
            return this.c;
        }

        public final float getD() {
            return this.d;
        }

        public int hashCode() {
            return Float.hashCode(this.d) + AbstractC8432xM.m35716b(this.c, AbstractC8432xM.m35716b(this.b, Float.hashCode(this.a) * 31, 31), 31);
        }

        public String toString() {
            return "CubicBezier(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Named extends Interpolator {
        public static final int $stable = 0;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Named(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "name");
            this.name = str;
        }

        public static /* synthetic */ Named copy$default(Named named, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = named.name;
            }
            return named.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Named copy(String name) {
            AbstractC10379bz0.m10865q(name, "name");
            return new Named(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Named) && AbstractC10379bz0.m10859k(this.name, ((Named) other).name);
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Named(name=", this.name, ")");
        }
    }

    public /* synthetic */ Interpolator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Interpolator() {
    }
}
