package com.adapty.p007ui.internal.p008ui.element;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.applovin.sdk.AppLovinMediationProvider;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC1191Rq;
import p000.AbstractC6476e8;
import p000.AbstractC7544ka;
import p000.C6768ia;
import p000.C8352wB;
import p000.G70;
import p000.InterfaceC0562IW;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.InterfaceC8202tu;

@Metadata(m32049d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJI\u0010(\u001a\u00020%*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'JI\u0010-\u001a\u00020%*\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010,J9\u00101\u001a\u00020%*\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b/\u00100J1\u00108\u001a\b\u0012\u0004\u0012\u00020%072\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020%022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\n\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bF\u0010ER\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u000e\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bM\u0010ER\u001a\u0010\u000f\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bN\u0010ER\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010G\u001a\u0004\bO\u0010IR\u001a\u0010\u0011\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\bP\u0010IR\u001a\u0010\u0012\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bQ\u0010IR\u001a\u0010\u0014\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010R\u001a\u0004\bS\u0010TR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010X\u001a\u0004\bY\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006["}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/RadialProgressElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/utils/VisualValue;", "assetId", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "value", "", "durationMillis", "", "min", AppLovinMediationProvider.MAX, "", "skipAnimationOnOverflow", "thickness", "sweepAngle", "startAngle", "clockwise", "roundedCaps", "clip", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "interpolator", "", "Lcom/adapty/ui/internal/ui/element/Action;", "actions", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLjava/lang/Float;FFZZZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "LIW;", "LRq;", "brush", "Lsd1;", "topLeft", "arcSize", "strokeWidth", "roundCaps", "directedSweep", "LTi2;", "drawArcWithBrushFill-JHbHoSQ", "(LIW;LRq;JFFZF)V", "drawArcWithBrushFill", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;", "imageFill", "drawArcWithImageFill-JHbHoSQ", "(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V", "drawArcWithImageFill", "diameter", "drawDiscWithImageFill-38CYSgM", "(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V", "drawDiscWithImageFill", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/VisualValue;", "getAssetId$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "I", "getDurationMillis$adapty_ui_release", "()I", "F", "getMin$adapty_ui_release", "()F", "getMax$adapty_ui_release", "Z", "getSkipAnimationOnOverflow$adapty_ui_release", "()Z", "Ljava/lang/Float;", "getThickness$adapty_ui_release", "()Ljava/lang/Float;", "getSweepAngle$adapty_ui_release", "getStartAngle$adapty_ui_release", "getClockwise$adapty_ui_release", "getRoundedCaps$adapty_ui_release", "getClip$adapty_ui_release", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "Ljava/util/List;", "getActions$adapty_ui_release", "()Ljava/util/List;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RadialProgressElement implements UIElement {
    public static final int $stable = 0;
    private final List<Action> actions;
    private final VisualValue assetId;
    private final BaseProps baseProps;
    private final boolean clip;
    private final boolean clockwise;
    private final int durationMillis;
    private final Interpolator interpolator;
    private final float max;
    private final float min;
    private final boolean roundedCaps;
    private final boolean skipAnimationOnOverflow;
    private final float startAngle;
    private final float sweepAngle;
    private final Float thickness;
    private final OneWayBinding value;

    public RadialProgressElement(VisualValue visualValue, OneWayBinding oneWayBinding, int i, float f, float f2, boolean z, Float f3, float f4, float f5, boolean z2, boolean z3, boolean z4, Interpolator interpolator, List<Action> list, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(visualValue, "assetId");
        AbstractC10379bz0.m10865q(oneWayBinding, "value");
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        AbstractC10379bz0.m10865q(list, "actions");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.assetId = visualValue;
        this.value = oneWayBinding;
        this.durationMillis = i;
        this.min = f;
        this.max = f2;
        this.skipAnimationOnOverflow = z;
        this.thickness = f3;
        this.sweepAngle = f4;
        this.startAngle = f5;
        this.clockwise = z2;
        this.roundedCaps = z3;
        this.clip = z4;
        this.interpolator = interpolator;
        this.actions = list;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drawArcWithBrushFill-JHbHoSQ, reason: not valid java name */
    public final void m36590drawArcWithBrushFillJHbHoSQ(InterfaceC0562IW interfaceC0562IW, AbstractC1191Rq abstractC1191Rq, long j, float f, float f2, boolean z, float f3) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        RectF rectF = new RectF(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + f, Float.intBitsToFloat(i2) + f);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        if (z) {
            paint.setStrokeCap(Paint.Cap.ROUND);
        }
        Path path = new Path();
        path.addArc(rectF, this.startAngle, f3);
        Path path2 = new Path();
        paint.getFillPath(path, path2);
        C6768ia m32011a = AbstractC7544ka.m32011a();
        m32011a.f47186a.set(path2);
        InterfaceC0562IW.m3582c0(interfaceC0562IW, m32011a, abstractC1191Rq, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, G70.f4784a, 52);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drawArcWithImageFill-JHbHoSQ, reason: not valid java name */
    public final void m36591drawArcWithImageFillJHbHoSQ(InterfaceC0562IW interfaceC0562IW, ComposeFill.Image image, long j, float f, float f2, boolean z, float f3) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        RectF rectF = new RectF(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + f, Float.intBitsToFloat(i2) + f);
        Paint paint = new Paint(image.getPaint());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        if (z) {
            paint.setStrokeCap(Paint.Cap.ROUND);
        }
        Path path = new Path();
        path.addArc(rectF, this.startAngle, f3);
        Path path2 = new Path();
        paint.getFillPath(path, path2);
        InterfaceC8202tu m3155B = interfaceC0562IW.mo3594h0().m3155B();
        m3155B.mo28761n();
        C6768ia m32011a = AbstractC7544ka.m32011a();
        m32011a.f47186a.set(path2);
        m3155B.mo28749b(m32011a);
        AbstractC6476e8.m29000a(m3155B).drawBitmap(image.getImage(), image.getMatrix(), image.getPaint());
        m3155B.mo28755h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drawDiscWithImageFill-38CYSgM, reason: not valid java name */
    public final void m36592drawDiscWithImageFill38CYSgM(InterfaceC0562IW interfaceC0562IW, ComposeFill.Image image, long j, float f, float f2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        RectF rectF = new RectF(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + f, Float.intBitsToFloat(i2) + f);
        C6768ia m32011a = AbstractC7544ka.m32011a();
        Path path = m32011a.f47186a;
        float f3 = f / 2.0f;
        path.moveTo(Float.intBitsToFloat(i) + f3, Float.intBitsToFloat(i2) + f3);
        path.arcTo(rectF, this.startAngle, f2, false);
        path.close();
        InterfaceC8202tu m3155B = interfaceC0562IW.mo3594h0().m3155B();
        m3155B.mo28761n();
        m3155B.mo28749b(m32011a);
        AbstractC6476e8.m29000a(m3155B).drawBitmap(image.getImage(), image.getMatrix(), image.getPaint());
        m3155B.mo28755h();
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

    /* renamed from: getClockwise$adapty_ui_release, reason: from getter */
    public final boolean getClockwise() {
        return this.clockwise;
    }

    /* renamed from: getDurationMillis$adapty_ui_release, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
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

    /* renamed from: getRoundedCaps$adapty_ui_release, reason: from getter */
    public final boolean getRoundedCaps() {
        return this.roundedCaps;
    }

    /* renamed from: getSkipAnimationOnOverflow$adapty_ui_release, reason: from getter */
    public final boolean getSkipAnimationOnOverflow() {
        return this.skipAnimationOnOverflow;
    }

    /* renamed from: getStartAngle$adapty_ui_release, reason: from getter */
    public final float getStartAngle() {
        return this.startAngle;
    }

    /* renamed from: getSweepAngle$adapty_ui_release, reason: from getter */
    public final float getSweepAngle() {
        return this.sweepAngle;
    }

    /* renamed from: getThickness$adapty_ui_release, reason: from getter */
    public final Float getThickness() {
        return this.thickness;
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
        return new C8352wB(new RadialProgressElement$toComposable$1(this, dispatch, modifier), true, -1492030826);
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
