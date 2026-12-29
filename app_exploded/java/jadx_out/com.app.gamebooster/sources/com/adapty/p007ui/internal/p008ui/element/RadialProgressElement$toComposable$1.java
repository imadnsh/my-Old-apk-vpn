package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC1191Rq;
import p000.C9217Kl1;
import p000.EI0;
import p000.F12;
import p000.G70;
import p000.InterfaceC0562IW;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12023m31;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RadialProgressElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ RadialProgressElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.RadialProgressElement$toComposable$1$2 */
    public static final class C22962 extends EI0 implements Function1 {
        final /* synthetic */ Context $context;
        final /* synthetic */ float $currentSweep;
        final /* synthetic */ float $directedSweep;
        final /* synthetic */ AbstractC1191Rq $fillBrush;
        final /* synthetic */ long $fillColor;
        final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> $fillImage;
        final /* synthetic */ Float $thicknessDp;
        final /* synthetic */ RadialProgressElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22962(Float f, RadialProgressElement radialProgressElement, float f2, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, Context context, float f3, AbstractC1191Rq abstractC1191Rq, long j) {
            super(1);
            this.$thicknessDp = f;
            this.this$0 = radialProgressElement;
            this.$currentSweep = f2;
            this.$fillImage = composite;
            this.$context = context;
            this.$directedSweep = f3;
            this.$fillBrush = abstractC1191Rq;
            this.$fillColor = j;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InterfaceC0562IW) obj);
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC0562IW interfaceC0562IW) {
            AbstractC10379bz0.m10865q(interfaceC0562IW, "$this$Canvas");
            float min = Math.min(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)), Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)));
            Float f = this.$thicknessDp;
            if (f == null) {
                long floatToRawIntBits = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)) - min) / 2.0f) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)) - min) / 2.0f) & 4294967295L);
                AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite = this.$fillImage;
                ComposeFill.Image m36551toComposeFillcSwnlzA = composite != null ? ShapeKt.m36551toComposeFillcSwnlzA(composite, this.$context, interfaceC0562IW.mo3592b()) : null;
                if (m36551toComposeFillcSwnlzA != null) {
                    this.this$0.m36592drawDiscWithImageFill38CYSgM(interfaceC0562IW, m36551toComposeFillcSwnlzA, floatToRawIntBits, min, this.$directedSweep);
                    return;
                }
                AbstractC1191Rq abstractC1191Rq = this.$fillBrush;
                G70 g70 = G70.f4784a;
                if (abstractC1191Rq != null) {
                    interfaceC0562IW.mo3589U(abstractC1191Rq, this.this$0.getStartAngle(), this.$directedSweep, floatToRawIntBits, (Float.floatToRawIntBits(min) & 4294967295L) | (Float.floatToRawIntBits(min) << 32), g70);
                    return;
                } else {
                    interfaceC0562IW.mo3599s(this.$fillColor, this.this$0.getStartAngle(), this.$directedSweep, true, floatToRawIntBits, (Float.floatToRawIntBits(min) & 4294967295L) | (Float.floatToRawIntBits(min) << 32), g70);
                    return;
                }
            }
            float density = interfaceC0562IW.getDensity() * f.floatValue();
            float f2 = min - density;
            if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return;
            }
            long floatToRawIntBits2 = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)) - f2) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)) - f2) / 2.0f) << 32);
            int i = (!this.this$0.getRoundedCaps() || this.$currentSweep >= 360.0f) ? 0 : 1;
            F12 f12 = new F12(density, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, 0, 26);
            AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite2 = this.$fillImage;
            ComposeFill.Image m36551toComposeFillcSwnlzA2 = composite2 != null ? ShapeKt.m36551toComposeFillcSwnlzA(composite2, this.$context, interfaceC0562IW.mo3592b()) : null;
            if (m36551toComposeFillcSwnlzA2 != null) {
                this.this$0.m36591drawArcWithImageFillJHbHoSQ(interfaceC0562IW, m36551toComposeFillcSwnlzA2, floatToRawIntBits2, f2, density, i == 1, this.$directedSweep);
                return;
            }
            AbstractC1191Rq abstractC1191Rq2 = this.$fillBrush;
            if (abstractC1191Rq2 != null) {
                this.this$0.m36590drawArcWithBrushFillJHbHoSQ(interfaceC0562IW, abstractC1191Rq2, floatToRawIntBits2, f2, density, i == 1, this.$directedSweep);
            } else {
                interfaceC0562IW.mo3599s(this.$fillColor, this.this$0.getStartAngle(), this.$directedSweep, false, floatToRawIntBits2, (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), f12);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadialProgressElement$toComposable$1(RadialProgressElement radialProgressElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = radialProgressElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$1(InterfaceC12023m31 interfaceC12023m31) {
        return ((C9217Kl1) interfaceC12023m31).m4181h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(InterfaceC12023m31 interfaceC12023m31, float f) {
        ((C9217Kl1) interfaceC12023m31).m4182i(f);
    }

    private static final float invoke$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).floatValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r20, int r21) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.RadialProgressElement$toComposable$1.invoke(XB, int):void");
    }
}
