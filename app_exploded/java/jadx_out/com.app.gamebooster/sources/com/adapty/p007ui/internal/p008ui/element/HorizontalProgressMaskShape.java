package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC13590vh1;
import p000.C10987fk0;
import p000.C11403iE1;
import p000.C13101sh1;
import p000.EnumC10270bJ0;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;", "LAS1;", "", ReactProgressBarViewManager.PROP_PROGRESS, "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "align", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "cornerRadius", "<init>", "(FLcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V", "LoV1;", "size", "LbJ0;", "layoutDirection", "LcR;", "density", "Lvh1;", "createOutline-Pq9zytI", "(JLbJ0;LcR;)Lvh1;", "createOutline", "F", "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class HorizontalProgressMaskShape implements AS1 {
    private final HorizontalAlign align;
    private final Shape.CornerRadius cornerRadius;
    private final float progress;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HorizontalAlign.values().length];
            try {
                iArr[HorizontalAlign.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HorizontalAlign.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HorizontalAlign.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HorizontalAlign.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HorizontalAlign.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HorizontalProgressMaskShape(float f, HorizontalAlign horizontalAlign, Shape.CornerRadius cornerRadius) {
        AbstractC10379bz0.m10865q(horizontalAlign, "align");
        this.progress = f;
        this.align = horizontalAlign;
        this.cornerRadius = cornerRadius;
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public AbstractC13590vh1 mo36416createOutlinePq9zytI(long size, EnumC10270bJ0 layoutDirection, InterfaceC2015cR density) {
        float intBitsToFloat;
        float f;
        InterfaceC11809km1 buildProgressPath;
        AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
        AbstractC10379bz0.m10865q(density, "density");
        int i = (int) (size >> 32);
        float m29585q = C10987fk0.m29585q(this.progress, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * Float.intBitsToFloat(i);
        boolean z = layoutDirection == EnumC10270bJ0.f21743b;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.align.ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (z) {
                intBitsToFloat = Float.intBitsToFloat(i);
                f = intBitsToFloat - m29585q;
            }
            f = 0.0f;
        } else if (i2 == 3 || i2 == 4) {
            if (!z) {
                intBitsToFloat = Float.intBitsToFloat(i);
                f = intBitsToFloat - m29585q;
            }
            f = 0.0f;
        } else if (i2 != 5) {
            if (z) {
                intBitsToFloat = Float.intBitsToFloat(i);
                f = intBitsToFloat - m29585q;
            }
            f = 0.0f;
        } else {
            f = (Float.intBitsToFloat(i) - m29585q) / 2.0f;
        }
        buildProgressPath = LinearProgressElementKt.buildProgressPath(new C11403iE1(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m29585q + f, Float.intBitsToFloat((int) (size & 4294967295L))), this.cornerRadius, density);
        return new C13101sh1(buildProgressPath);
    }
}
