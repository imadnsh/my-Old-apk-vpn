package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.applovin.sdk.AppLovinMediationProvider;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001:\u0001IBy\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0#2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104R\u001a\u0010\f\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b5\u00104R\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0013\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\b?\u00108R\u001a\u0010\u0015\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010@\u001a\u0004\bA\u0010BR \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/LinearProgressElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", C5126m4.i.f35979n, "Lcom/adapty/ui/internal/utils/VisualValue;", "assetId", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "value", "", "durationMillis", "", "min", AppLovinMediationProvider.MAX, "", "skipAnimationOnOverflow", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "cornerRadius", "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "imageAspect", "clip", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "interpolator", "", "Lcom/adapty/ui/internal/ui/element/Action;", "actions", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", "getOrientation$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", "Lcom/adapty/ui/internal/utils/VisualValue;", "getAssetId$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "I", "getDurationMillis$adapty_ui_release", "()I", "F", "getMin$adapty_ui_release", "()F", "getMax$adapty_ui_release", "Z", "getSkipAnimationOnOverflow$adapty_ui_release", "()Z", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "getCornerRadius$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "getImageAspect$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "getClip$adapty_ui_release", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "Ljava/util/List;", "getActions$adapty_ui_release", "()Ljava/util/List;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "Orientation", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LinearProgressElement implements UIElement {
    public static final int $stable = 0;
    private final List<Action> actions;
    private final VisualValue assetId;
    private final BaseProps baseProps;
    private final boolean clip;
    private final Shape.CornerRadius cornerRadius;
    private final int durationMillis;
    private final AspectRatio imageAspect;
    private final Interpolator interpolator;
    private final float max;
    private final float min;
    private final Orientation orientation;
    private final boolean skipAnimationOnOverflow;
    private final OneWayBinding value;

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", "", "()V", "Horizontal", "Vertical", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Orientation {

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", "align", "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)V", "getAlign", "()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Horizontal extends Orientation {
            public static final int $stable = 0;
            private final HorizontalAlign align;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Horizontal(HorizontalAlign horizontalAlign) {
                super(null);
                AbstractC10379bz0.m10865q(horizontalAlign, "align");
                this.align = horizontalAlign;
            }

            public final HorizontalAlign getAlign() {
                return this.align;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;", "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;", "align", "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)V", "getAlign", "()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Vertical extends Orientation {
            public static final int $stable = 0;
            private final VerticalAlign align;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Vertical(VerticalAlign verticalAlign) {
                super(null);
                AbstractC10379bz0.m10865q(verticalAlign, "align");
                this.align = verticalAlign;
            }

            public final VerticalAlign getAlign() {
                return this.align;
            }
        }

        public /* synthetic */ Orientation(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Orientation() {
        }
    }

    public LinearProgressElement(Orientation orientation, VisualValue visualValue, OneWayBinding oneWayBinding, int i, float f, float f2, boolean z, Shape.CornerRadius cornerRadius, AspectRatio aspectRatio, boolean z2, Interpolator interpolator, List<Action> list, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(orientation, C5126m4.i.f35979n);
        AbstractC10379bz0.m10865q(visualValue, "assetId");
        AbstractC10379bz0.m10865q(oneWayBinding, "value");
        AbstractC10379bz0.m10865q(aspectRatio, "imageAspect");
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        AbstractC10379bz0.m10865q(list, "actions");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.orientation = orientation;
        this.assetId = visualValue;
        this.value = oneWayBinding;
        this.durationMillis = i;
        this.min = f;
        this.max = f2;
        this.skipAnimationOnOverflow = z;
        this.cornerRadius = cornerRadius;
        this.imageAspect = aspectRatio;
        this.clip = z2;
        this.interpolator = interpolator;
        this.actions = list;
        this.baseProps = baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    public final List<Action> getActions$adapty_ui_release() {
        return this.actions;
    }

    /* renamed from: getAssetId$adapty_ui_release, reason: from getter */
    public final VisualValue getAssetId() {
        return this.assetId;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    /* renamed from: getClip$adapty_ui_release, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: getCornerRadius$adapty_ui_release, reason: from getter */
    public final Shape.CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* renamed from: getDurationMillis$adapty_ui_release, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: getImageAspect$adapty_ui_release, reason: from getter */
    public final AspectRatio getImageAspect() {
        return this.imageAspect;
    }

    /* renamed from: getInterpolator$adapty_ui_release, reason: from getter */
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getMax$adapty_ui_release, reason: from getter */
    public final float getMax() {
        return this.max;
    }

    /* renamed from: getMin$adapty_ui_release, reason: from getter */
    public final float getMin() {
        return this.min;
    }

    /* renamed from: getOrientation$adapty_ui_release, reason: from getter */
    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* renamed from: getSkipAnimationOnOverflow$adapty_ui_release, reason: from getter */
    public final boolean getSkipAnimationOnOverflow() {
        return this.skipAnimationOnOverflow;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final OneWayBinding getValue() {
        return this.value;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new LinearProgressElement$toComposable$1(this, dispatch, modifier), true, 2026933078);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInColumn(this, interfaceC1934bA, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInRow(this, interfaceC11741kK1, function1, interfaceC11202h11);
    }
}
