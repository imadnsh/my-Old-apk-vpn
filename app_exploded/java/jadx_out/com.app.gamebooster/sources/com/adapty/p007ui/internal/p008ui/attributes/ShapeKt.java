package com.adapty.p007ui.internal.p008ui.attributes;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CircleShape;
import com.adapty.p007ui.internal.p008ui.RectWithArcShape;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.utils.BitmapKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC1191Rq;
import p000.AbstractC12738qS1;
import p000.AbstractC1277TC;
import p000.AbstractC14007yB2;
import p000.AbstractC6490eM;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C1056Pq;
import p000.C10987fk0;
import p000.C12994s00;
import p000.C6548fC;
import p000.C8604zz;
import p000.FB1;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.TJ1;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\t\u001a\u0019\u0010\u0003\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u000b\u001aZ\u0010\u0014\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\u00130\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0003\u001a\u0004\u0018\u00010\u001b*\b\u0012\u0004\u0012\u00020\u00160\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;", "toComposeFill", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "targetGradient", "toGradientAsset", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;", "", "Lkotlin/Pair;", "", "Lzz;", "colorStops", "startRadiusPx", "endRadiusPx", "", "adjustRadialColorStops", "([Lkotlin/Pair;FF)Lkotlin/Pair;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "Landroid/content/Context;", "context", "LoV1;", "size", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;", "toComposeFill-cSwnlzA", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;J)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;", "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;", "LAS1;", "toComposeShape", "(Lcom/adapty/ui/internal/ui/attributes/Shape$Type;LXB;I)LAS1;", "MIN_RADIAL_RADIUS_PX", "F", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ShapeKt {
    private static final float MIN_RADIAL_RADIUS_PX = 0.001f;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.values().length];
            try {
                iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.RADIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.CONIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Pair<Float, List<Pair<Float, C8604zz>>> adjustRadialColorStops(Pair<Float, C8604zz>[] pairArr, float f, float f2) {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        AbstractC10379bz0.m10865q(pairArr, "colorStops");
        float f3 = MIN_RADIAL_RADIUS_PX;
        float f4 = f2 < MIN_RADIAL_RADIUS_PX ? 0.001f : f2;
        if (pairArr.length == 0) {
            return new Pair<>(Float.valueOf(f4), C12994s00.f56619a);
        }
        if (f == f2) {
            long j = ((C8604zz) ((Pair) AbstractC7626li.m32269G0(pairArr)).f51158b).f62156a;
            return new Pair<>(Float.valueOf(f4), Uv2.m7484S(new Pair(valueOf2, new C8604zz(j)), new Pair(valueOf, new C8604zz(j))));
        }
        float max = Math.max(f, f2);
        if (max >= MIN_RADIAL_RADIUS_PX) {
            f3 = max;
        }
        List<Pair> arrayList = new ArrayList(pairArr.length);
        int i = 0;
        for (Pair<Float, C8604zz> pair : pairArr) {
            arrayList.add(new Pair(Float.valueOf((((f2 - f) * ((Number) pair.f51157a).floatValue()) + f) / f3), new C8604zz(((C8604zz) pair.f51158b).f62156a)));
        }
        if (f2 < f) {
            arrayList = AbstractC8207tz.m34812h1(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair2 : arrayList) {
            i++;
            float floatValue = ((Number) pair2.f51157a).floatValue();
            long j2 = ((C8604zz) pair2.f51158b).f62156a;
            if (floatValue <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                Pair pair3 = (Pair) AbstractC8207tz.m34798T0(i, arrayList);
                if (pair3 != null) {
                    Object obj = pair3.f51157a;
                    if (((Number) obj).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        arrayList2.add(new Pair(valueOf2, new C8604zz(AbstractC14007yB2.m36008L(j2, ((C8604zz) pair3.f51158b).f62156a, (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - floatValue) / (((Number) obj).floatValue() - floatValue)))));
                    }
                }
            } else {
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new Pair(valueOf2, new C8604zz(j2)));
                }
                arrayList2.add(new Pair(Float.valueOf(floatValue), new C8604zz(j2)));
            }
        }
        if (!arrayList2.isEmpty()) {
            return new Pair<>(Float.valueOf(f3), arrayList2);
        }
        long j3 = ((C8604zz) ((Pair) AbstractC8207tz.m34804Z0(arrayList)).f51158b).f62156a;
        return new Pair<>(Float.valueOf(f3), Uv2.m7484S(new Pair(valueOf2, new C8604zz(j3)), new Pair(valueOf, new C8604zz(j3))));
    }

    public static final ComposeFill.Color toComposeFill(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color> composite) {
        AbstractC10379bz0.m10865q(composite, "<this>");
        return new ComposeFill.Color(AbstractC14007yB2.m36028e(composite.getMain().getValue()), null);
    }

    /* renamed from: toComposeFill-cSwnlzA, reason: not valid java name */
    public static final ComposeFill.Image m36551toComposeFillcSwnlzA(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, Context context, long j) {
        Bitmap bitmap;
        AbstractC10379bz0.m10865q(composite, "$this$toComposeFill");
        AbstractC10379bz0.m10865q(context, "context");
        int i = (int) (j >> 32);
        if (Float.intBitsToFloat(i) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return null;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || (bitmap = BitmapKt.getBitmap(context, composite, C10987fk0.m29576l0(Float.intBitsToFloat(i)), C10987fk0.m29576l0(Float.intBitsToFloat(i2)), AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.FIT_MAX)) == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        Paint paint = new Paint();
        Matrix matrix = new Matrix();
        float max = Math.max(Float.intBitsToFloat(i) / bitmap.getWidth(), Float.intBitsToFloat(i2) / bitmap.getHeight());
        matrix.reset();
        matrix.setScale(max, max);
        matrix.postTranslate((Float.intBitsToFloat(i) - (bitmap.getWidth() * max)) / 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        return new ComposeFill.Image(bitmap, matrix, paint);
    }

    public static final AS1 toComposeShape(Shape.Type type, InterfaceC1537XB interfaceC1537XB, int i) {
        AS1 m6992b;
        AbstractC10379bz0.m10865q(type, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-127934936);
        int i2 = 0;
        if (type instanceof Shape.Type.Circle) {
            m6992b = CircleShape.INSTANCE;
        } else if (type instanceof Shape.Type.RectWithArc) {
            m6992b = new RectWithArcShape(((InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h)).mo1656f0(((Shape.Type.RectWithArc) type).getArcHeight()), i2, 2, null);
        } else {
            if (!(type instanceof Shape.Type.Rectangle)) {
                throw new NoWhenBranchMatchedException();
            }
            Shape.CornerRadius cornerRadius = ((Shape.Type.Rectangle) type).getCornerRadius();
            m6992b = cornerRadius != null ? TJ1.m6992b(cornerRadius.getTopLeft(), cornerRadius.getTopRight(), cornerRadius.getBottomRight(), cornerRadius.getBottomLeft()) : AbstractC6490eM.f44028d;
        }
        c6548fC.m29367p(false);
        return m6992b;
    }

    public static final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> toGradientAsset(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color> composite, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite2) {
        AdaptyUI.FlowConfiguration.Asset.Gradient gradient;
        AbstractC10379bz0.m10865q(composite, "<this>");
        AbstractC10379bz0.m10865q(composite2, "targetGradient");
        AdaptyUI.FlowConfiguration.Asset.Color main = composite.getMain();
        AdaptyUI.FlowConfiguration.Asset.Gradient main2 = composite2.getMain();
        AdaptyUI.FlowConfiguration.Asset.Gradient.Type type = main2.getType();
        List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release = main2.getValues$adapty_ui_release();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release, 10));
        Iterator<T> it = values$adapty_ui_release.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdaptyUI.FlowConfiguration.Asset.Gradient.Value(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it.next()).getP(), main));
        }
        AdaptyUI.FlowConfiguration.Asset.Gradient gradient2 = new AdaptyUI.FlowConfiguration.Asset.Gradient(type, arrayList, main2.getPoints(), main.getCustomId());
        AdaptyUI.FlowConfiguration.Asset.Color fallback = composite.getFallback();
        if (fallback != null) {
            AdaptyUI.FlowConfiguration.Asset.Gradient fallback2 = composite2.getFallback();
            if (fallback2 != null) {
                main2 = fallback2;
            }
            AdaptyUI.FlowConfiguration.Asset.Gradient.Type type2 = main2.getType();
            List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release2 = main2.getValues$adapty_ui_release();
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release2, 10));
            Iterator<T> it2 = values$adapty_ui_release2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new AdaptyUI.FlowConfiguration.Asset.Gradient.Value(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it2.next()).getP(), fallback));
            }
            gradient = new AdaptyUI.FlowConfiguration.Asset.Gradient(type2, arrayList2, main2.getPoints(), fallback.getCustomId());
        } else {
            gradient = null;
        }
        return new AdaptyUI.FlowConfiguration.Asset.Composite<>(gradient2, gradient);
    }

    /* renamed from: toComposeFill, reason: collision with other method in class */
    public static final ComposeFill.Gradient m36552toComposeFill(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite) {
        AbstractC12738qS1 abstractC12738qS1;
        AbstractC12738qS1 abstractC12738qS12;
        long j;
        AbstractC10379bz0.m10865q(composite, "<this>");
        AdaptyUI.FlowConfiguration.Asset.Gradient main = composite.getMain();
        List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release = main.getValues$adapty_ui_release();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release, 10));
        for (AdaptyUI.FlowConfiguration.Asset.Gradient.Value value : values$adapty_ui_release) {
            arrayList.add(new Pair(Float.valueOf(value.getP()), new C8604zz(AbstractC14007yB2.m36028e(value.getColor().getValue()))));
        }
        final Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        if (pairArr.length < 2) {
            C1056Pq c1056Pq = AbstractC1191Rq.Companion;
            Pair pair = (Pair) AbstractC7626li.m32304w0(pairArr);
            if (pair != null) {
                j = ((C8604zz) pair.f51158b).f62156a;
            } else {
                int i = C8604zz.f62155h;
                j = C8604zz.f62153f;
            }
            return new ComposeFill.Gradient(ColorKt.m36604color4WTKRHQ(c1056Pq, j));
        }
        AdaptyUI.FlowConfiguration.Asset.Gradient.Points points = main.getPoints();
        final float x0 = points.getX0();
        final float y0 = points.getY0();
        final float x1 = points.getX1();
        final float y1 = points.getY1();
        int i2 = WhenMappings.$EnumSwitchMapping$0[main.getType().ordinal()];
        if (i2 == 1) {
            abstractC12738qS1 = new AbstractC12738qS1() { // from class: com.adapty.ui.internal.ui.attributes.ShapeKt$toComposeFill$shader$1
                @Override // p000.AbstractC12738qS1
                /* renamed from: createShader-uvyYCjk */
                public Shader mo36438createShaderuvyYCjk(long size) {
                    int i3 = (int) (size >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i3) * x0;
                    int i4 = (int) (size & 4294967295L);
                    float intBitsToFloat2 = Float.intBitsToFloat(i4) * y0;
                    long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                    float intBitsToFloat3 = Float.intBitsToFloat(i3) * x1;
                    float intBitsToFloat4 = Float.intBitsToFloat(i4) * y1;
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
                    Pair<Float, C8604zz>[] pairArr2 = pairArr;
                    ArrayList arrayList2 = new ArrayList(pairArr2.length);
                    for (Pair<Float, C8604zz> pair2 : pairArr2) {
                        arrayList2.add(Float.valueOf(((Number) pair2.f51157a).floatValue()));
                    }
                    Pair<Float, C8604zz>[] pairArr3 = pairArr;
                    ArrayList arrayList3 = new ArrayList(pairArr3.length);
                    for (Pair<Float, C8604zz> pair3 : pairArr3) {
                        arrayList3.add(new C8604zz(((C8604zz) pair3.f51158b).f62156a));
                    }
                    return FB1.m2132G(floatToRawIntBits, floatToRawIntBits2, arrayList3, arrayList2);
                }
            };
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                abstractC12738qS12 = new AbstractC12738qS1() { // from class: com.adapty.ui.internal.ui.attributes.ShapeKt$toComposeFill$shader$3
                    @Override // p000.AbstractC12738qS1
                    /* renamed from: createShader-uvyYCjk */
                    public Shader mo36438createShaderuvyYCjk(long size) {
                        float intBitsToFloat = Float.intBitsToFloat((int) (size >> 32)) * x0;
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (size & 4294967295L)) * y0;
                        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                        Pair<Float, C8604zz>[] pairArr2 = pairArr;
                        ArrayList arrayList2 = new ArrayList(pairArr2.length);
                        for (Pair<Float, C8604zz> pair2 : pairArr2) {
                            arrayList2.add(Float.valueOf(((Number) pair2.f51157a).floatValue()));
                        }
                        Pair<Float, C8604zz>[] pairArr3 = pairArr;
                        ArrayList arrayList3 = new ArrayList(pairArr3.length);
                        for (Pair<Float, C8604zz> pair3 : pairArr3) {
                            arrayList3.add(new C8604zz(((C8604zz) pair3.f51158b).f62156a));
                        }
                        return FB1.m2141L(floatToRawIntBits, arrayList3, arrayList2);
                    }
                };
                return new ComposeFill.Gradient(abstractC12738qS12);
            }
            abstractC12738qS1 = new AbstractC12738qS1() { // from class: com.adapty.ui.internal.ui.attributes.ShapeKt$toComposeFill$shader$2
                @Override // p000.AbstractC12738qS1
                /* renamed from: createShader-uvyYCjk */
                public Shader mo36438createShaderuvyYCjk(long size) {
                    float f = Resources.getSystem().getDisplayMetrics().density;
                    float intBitsToFloat = Float.intBitsToFloat((int) (size >> 32)) * x0;
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (size & 4294967295L)) * y0;
                    long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                    Pair<Float, List<Pair<Float, C8604zz>>> adjustRadialColorStops = ShapeKt.adjustRadialColorStops(pairArr, x1 * f, y1 * f);
                    float floatValue = ((Number) adjustRadialColorStops.f51157a).floatValue();
                    List list = (List) adjustRadialColorStops.f51158b;
                    ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Float.valueOf(((Number) ((Pair) it.next()).f51157a).floatValue()));
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new C8604zz(((C8604zz) ((Pair) it2.next()).f51158b).f62156a));
                    }
                    return FB1.m2139K(floatToRawIntBits, floatValue, arrayList3, arrayList2);
                }
            };
        }
        abstractC12738qS12 = abstractC12738qS1;
        return new ComposeFill.Gradient(abstractC12738qS12);
    }

    public static final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> toGradientAsset(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color> composite) {
        AbstractC10379bz0.m10865q(composite, "<this>");
        return toGradientAsset(composite, new AdaptyUI.FlowConfiguration.Asset.Composite(new AdaptyUI.FlowConfiguration.Asset.Gradient(AdaptyUI.FlowConfiguration.Asset.Gradient.Type.LINEAR, Uv2.m7484S(new AdaptyUI.FlowConfiguration.Asset.Gradient.Value(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new AdaptyUI.FlowConfiguration.Asset.Color(0, null, 2, null)), new AdaptyUI.FlowConfiguration.Asset.Gradient.Value(1.0f, new AdaptyUI.FlowConfiguration.Asset.Color(0, null, 2, null))), new AdaptyUI.FlowConfiguration.Asset.Gradient.Points(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f), null, 8, null), null, 2, null));
    }
}
