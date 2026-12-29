package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.utils.StringSource;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0004\u001a\u001b\u001c\u001dBC\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape;", "", "fill", "Lcom/adapty/ui/internal/utils/VisualValue;", "type", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "border", "Lcom/adapty/ui/internal/ui/attributes/Shape$Border;", "shadow", "Lcom/adapty/ui/internal/ui/attributes/Shadow;", "innerShadow", "blurRadius", "", "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;)V", "getBlurRadius$adapty_ui_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBorder$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape$Border;", "getFill$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getInnerShadow$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shadow;", "getShadow$adapty_ui_release", "getType$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "Border", "Companion", "CornerRadius", "Type", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Shape {
    private final Float blurRadius;
    private final Border border;
    private final VisualValue fill;
    private final Shadow innerShadow;
    private final Shadow shadow;
    private final Type type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Border;", "", C5126m4.i.f35949V, "Lcom/adapty/ui/internal/utils/VisualValue;", "shapeType", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "thickness", "", "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;F)V", "getColor", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getShapeType", "()Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "getThickness", "()F", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Border {
        private final VisualValue color;
        private final Type shapeType;
        private final float thickness;

        public Border(VisualValue visualValue, Type type, float f) {
            AbstractC10379bz0.m10865q(visualValue, C5126m4.i.f35949V);
            AbstractC10379bz0.m10865q(type, "shapeType");
            this.color = visualValue;
            this.shapeType = type;
            this.thickness = f;
        }

        public final VisualValue getColor() {
            return this.color;
        }

        public final Type getShapeType() {
            return this.shapeType;
        }

        public final float getThickness() {
            return this.thickness;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;", "", "()V", "plain", "Lcom/adapty/ui/internal/ui/attributes/Shape;", "assetId", "", "plainAny", "value", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Shape plain(String assetId) {
            AbstractC10379bz0.m10865q(assetId, "assetId");
            return new Shape(VisualValue.INSTANCE.assetId(assetId), new Type.Rectangle(null), null, null, null, null, 32, null);
        }

        public final Shape plainAny(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new Shape(VisualValue.INSTANCE.any(new StringSource.Value(value)), new Type.Rectangle(null), null, null, null, null, 32, null);
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "", "()V", "Circle", "RectWithArc", "Rectangle", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Circle;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type$RectWithArc;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Type {
        public static final int $stable = 0;

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Circle;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Circle extends Type {
            public static final int $stable = 0;
            public static final Circle INSTANCE = new Circle();

            private Circle() {
                super(null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Type$RectWithArc;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "arcHeight", "", "(F)V", "getArcHeight$adapty_ui_release", "()F", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class RectWithArc extends Type {
            public static final int $stable = 0;
            public static final float ABS_ARC_HEIGHT = 32.0f;
            private final float arcHeight;

            public RectWithArc(float f) {
                super(null);
                this.arcHeight = f;
            }

            /* renamed from: getArcHeight$adapty_ui_release, reason: from getter */
            public final float getArcHeight() {
                return this.arcHeight;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "cornerRadius", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "(Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V", "getCornerRadius$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Rectangle extends Type {
            public static final int $stable = 0;
            private final CornerRadius cornerRadius;

            public Rectangle(CornerRadius cornerRadius) {
                super(null);
                this.cornerRadius = cornerRadius;
            }

            /* renamed from: getCornerRadius$adapty_ui_release, reason: from getter */
            public final CornerRadius getCornerRadius() {
                return this.cornerRadius;
            }
        }

        public /* synthetic */ Type(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Type() {
        }
    }

    public Shape(VisualValue visualValue, Type type, Border border, Shadow shadow, Shadow shadow2, Float f) {
        AbstractC10379bz0.m10865q(type, "type");
        this.fill = visualValue;
        this.type = type;
        this.border = border;
        this.shadow = shadow;
        this.innerShadow = shadow2;
        this.blurRadius = f;
    }

    /* renamed from: getBlurRadius$adapty_ui_release, reason: from getter */
    public final Float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: getBorder$adapty_ui_release, reason: from getter */
    public final Border getBorder() {
        return this.border;
    }

    /* renamed from: getFill$adapty_ui_release, reason: from getter */
    public final VisualValue getFill() {
        return this.fill;
    }

    /* renamed from: getInnerShadow$adapty_ui_release, reason: from getter */
    public final Shadow getInnerShadow() {
        return this.innerShadow;
    }

    /* renamed from: getShadow$adapty_ui_release, reason: from getter */
    public final Shadow getShadow() {
        return this.shadow;
    }

    /* renamed from: getType$adapty_ui_release, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B%\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "", "value", "", "(F)V", "topLeft", "topRight", "bottomRight", "bottomLeft", "(FFFF)V", "getBottomLeft", "()F", "getBottomRight", "getTopLeft", "getTopRight", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class CornerRadius {
        private final float bottomLeft;
        private final float bottomRight;
        private final float topLeft;
        private final float topRight;

        public CornerRadius(float f, float f2, float f3, float f4) {
            this.topLeft = f;
            this.topRight = f2;
            this.bottomRight = f3;
            this.bottomLeft = f4;
        }

        public final float getBottomLeft() {
            return this.bottomLeft;
        }

        public final float getBottomRight() {
            return this.bottomRight;
        }

        public final float getTopLeft() {
            return this.topLeft;
        }

        public final float getTopRight() {
            return this.topRight;
        }

        public CornerRadius(float f) {
            this(f, f, f, f);
        }
    }

    public /* synthetic */ Shape(VisualValue visualValue, Type type, Border border, Shadow shadow, Shadow shadow2, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(visualValue, type, border, shadow, shadow2, (i & 32) != 0 ? null : f);
    }
}
