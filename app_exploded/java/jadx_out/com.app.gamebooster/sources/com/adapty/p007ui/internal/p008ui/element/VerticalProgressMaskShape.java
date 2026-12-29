package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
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

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/VerticalProgressMaskShape;", "LAS1;", "", ReactProgressBarViewManager.PROP_PROGRESS, "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "align", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "cornerRadius", "<init>", "(FLcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V", "LoV1;", "size", "LbJ0;", "layoutDirection", "LcR;", "density", "Lvh1;", "createOutline-Pq9zytI", "(JLbJ0;LcR;)Lvh1;", "createOutline", "F", "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class VerticalProgressMaskShape implements AS1 {
    private final VerticalAlign align;
    private final Shape.CornerRadius cornerRadius;
    private final float progress;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalAlign.values().length];
            try {
                iArr[VerticalAlign.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerticalAlign.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VerticalProgressMaskShape(float f, VerticalAlign verticalAlign, Shape.CornerRadius cornerRadius) {
        AbstractC10379bz0.m10865q(verticalAlign, "align");
        this.progress = f;
        this.align = verticalAlign;
        this.cornerRadius = cornerRadius;
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public AbstractC13590vh1 mo36416createOutlinePq9zytI(long size, EnumC10270bJ0 layoutDirection, InterfaceC2015cR density) {
        InterfaceC11809km1 buildProgressPath;
        AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
        AbstractC10379bz0.m10865q(density, "density");
        int i = (int) (4294967295L & size);
        float m29585q = C10987fk0.m29585q(this.progress, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * Float.intBitsToFloat(i);
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.align.ordinal()];
        float intBitsToFloat = i2 != 1 ? i2 != 2 ? Float.intBitsToFloat(i) - m29585q : (Float.intBitsToFloat(i) - m29585q) / 2.0f : 0.0f;
        buildProgressPath = LinearProgressElementKt.buildProgressPath(new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat, Float.intBitsToFloat((int) (size >> 32)), m29585q + intBitsToFloat), this.cornerRadius, density);
        return new C13101sh1(buildProgressPath);
    }
}
