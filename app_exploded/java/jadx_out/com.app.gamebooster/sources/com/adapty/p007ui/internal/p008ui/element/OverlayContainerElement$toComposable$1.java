package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.PropProvidersKt;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10837eo1;
import p000.AbstractC12937rh0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC6490eM;
import p000.AbstractC8158tE;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C13157t00;
import p000.C14046yV0;
import p000.C14125yx0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.EnumC10270bJ0;
import p000.InterfaceC11202h11;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12255nX0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC13004s31;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC9674Sy0;
import p000.InterfaceC9728Ty0;
import p000.Ti2;
import p000.Uv2;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OverlayContainerElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ OverlayContainerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayContainerElement$toComposable$1(InterfaceC11202h11 interfaceC11202h11, OverlayContainerElement overlayContainerElement, Function1 function1) {
        super(2);
        this.$modifier = interfaceC11202h11;
        this.this$0 = overlayContainerElement;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        C10713e11 c10713e11;
        Z81 z81;
        C0250Dn c0250Dn = C14046yV0.f61191b;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        final OverlayContainerElement overlayContainerElement = this.this$0;
        InterfaceC12255nX0 interfaceC12255nX0 = new InterfaceC12255nX0() { // from class: com.adapty.ui.internal.ui.element.OverlayContainerElement$toComposable$1.1
            private final int getMainIndex() {
                return OverlayContainerElement.this.getBackgrounds$adapty_ui_release().size();
            }

            private static final long measure_3p2s80s$alignedConstraints(OverlayItem overlayItem, int i2, int i3) {
                DimSpec widthSpec$adapty_ui_release = overlayItem.getContent$adapty_ui_release().getLayoutRelevantProps().getWidthSpec$adapty_ui_release();
                DimSpec heightSpec$adapty_ui_release = overlayItem.getContent$adapty_ui_release().getLayoutRelevantProps().getHeightSpec$adapty_ui_release();
                boolean z = widthSpec$adapty_ui_release instanceof DimSpec.FillMax;
                boolean z2 = z || widthSpec$adapty_ui_release == null;
                int i4 = z ? i2 : 0;
                if (!z2) {
                    i2 = Integer.MAX_VALUE;
                }
                boolean z3 = heightSpec$adapty_ui_release instanceof DimSpec.FillMax;
                int i5 = z3 ? i3 : 0;
                if (!z3) {
                    i3 = Integer.MAX_VALUE;
                }
                return AbstractC8158tE.m34611a(i4, i2, i5, i3);
            }

            private static final Pair<AbstractC10837eo1, C14125yx0> measure_3p2s80s$placeAndOffset(OverlayItem overlayItem, int i2, int i3, EnumC10270bJ0 enumC10270bJ0, InterfaceC11440iX0 interfaceC11440iX0) {
                return new Pair<>(interfaceC11440iX0.mo936P(measure_3p2s80s$alignedConstraints(overlayItem, i2, i3)), new C14125yx0(AlignKt.toComposeAlignment(overlayItem.getAlign$adapty_ui_release()).mo312a((r12.f44409a << 32) | (r12.f44410b & 4294967295L), (i3 & 4294967295L) | (i2 << 32), enumC10270bJ0)));
            }

            @Override // p000.InterfaceC12255nX0
            public int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List<? extends InterfaceC9674Sy0> list, int i2) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(list, "measurables");
                return list.get(getMainIndex()).mo937c(i2);
            }

            @Override // p000.InterfaceC12255nX0
            public int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List<? extends InterfaceC9674Sy0> list, int i2) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(list, "measurables");
                return list.get(getMainIndex()).mo935N(i2);
            }

            @Override // p000.InterfaceC12255nX0
            /* renamed from: measure-3p2s80s */
            public InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List<? extends InterfaceC11440iX0> list, long j) {
                AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$measure");
                AbstractC10379bz0.m10865q(list, "measurables");
                EnumC10270bJ0 layoutDirection = interfaceC12584pX0.getLayoutDirection();
                AbstractC10837eo1 mo936P = list.get(getMainIndex()).mo936P(j);
                int i2 = mo936P.f44409a;
                int i3 = mo936P.f44410b;
                List<OverlayItem> backgrounds$adapty_ui_release = OverlayContainerElement.this.getBackgrounds$adapty_ui_release();
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(backgrounds$adapty_ui_release, 10));
                int i4 = 0;
                int i5 = 0;
                for (Object obj : backgrounds$adapty_ui_release) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        Uv2.m7523p0();
                        throw null;
                    }
                    arrayList.add(measure_3p2s80s$placeAndOffset((OverlayItem) obj, i2, i3, layoutDirection, list.get(i5)));
                    i5 = i6;
                }
                List<OverlayItem> overlays$adapty_ui_release = OverlayContainerElement.this.getOverlays$adapty_ui_release();
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(overlays$adapty_ui_release, 10));
                for (Object obj2 : overlays$adapty_ui_release) {
                    int i7 = i4 + 1;
                    if (i4 < 0) {
                        Uv2.m7523p0();
                        throw null;
                    }
                    arrayList2.add(measure_3p2s80s$placeAndOffset((OverlayItem) obj2, i2, i3, layoutDirection, list.get(getMainIndex() + 1 + i4)));
                    i4 = i7;
                }
                return interfaceC12584pX0.mo3059R(i2, i3, C13157t00.f57499a, new OverlayContainerElement$toComposable$1$1$measure$1(arrayList, mo936P, arrayList2));
            }

            @Override // p000.InterfaceC12255nX0
            public int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List<? extends InterfaceC9674Sy0> list, int i2) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(list, "measurables");
                return list.get(getMainIndex()).mo932E(i2);
            }

            @Override // p000.InterfaceC12255nX0
            public int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List<? extends InterfaceC9674Sy0> list, int i2) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(list, "measurables");
                return list.get(getMainIndex()).mo934L(i2);
            }
        };
        OverlayContainerElement overlayContainerElement2 = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h11);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, interfaceC12255nX0, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        c6548fC2.m29338Z(-1790970408);
        Iterator<T> it = overlayContainerElement2.getBackgrounds$adapty_ui_release().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c10713e11 = C10713e11.f43760a;
            z81 = C1472WB.f16785a;
            if (!hasNext) {
                break;
            }
            OverlayItem overlayItem = (OverlayItem) it.next();
            Object m29325L = c6548fC2.m29325L();
            if (m29325L == z81) {
                m29325L = AbstractC8323vk.m35193d(c6548fC2);
            }
            InterfaceC11202h11 m34114p = AbstractC13019s81.m34114p(c10713e11, (InterfaceC13004s31) m29325L, null, false, null, OverlayContainerElement$toComposable$1$2$1$2.INSTANCE, 28);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int m33931y2 = AbstractC12937rh0.m33931y(interfaceC1537XB);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(interfaceC1537XB, m34114p);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc2 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc2);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
            C90.m1074Z(interfaceC1537XB, m29361l2, C1276TB.f14536e);
            C0039Ab c0039Ab2 = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y2))) {
                AbstractC0804Lz.m4602s(m33931y2, c6548fC2, m33931y2, c0039Ab2);
            }
            C90.m1074Z(interfaceC1537XB, m34941E2, C1276TB.f14535d);
            ElementBaseKt.render(overlayItem.getContent$adapty_ui_release(), function1, interfaceC1537XB, 0);
            c6548fC2.m29367p(true);
        }
        c6548fC2.m29367p(false);
        ShadowProvider rememberShadowProvider = PropProvidersKt.rememberShadowProvider(overlayContainerElement2.getMain().getBaseProps(), interfaceC1537XB, 8);
        Rotation rotation = (Rotation) PropProvidersKt.rememberRotationProvider(overlayContainerElement2.getMain().getBaseProps(), interfaceC1537XB, 8).getRotation().getValue();
        Scale scale = (Scale) PropProvidersKt.rememberScaleProvider(overlayContainerElement2.getMain().getBaseProps(), interfaceC1537XB, 8).getScale().getValue();
        Shape shape$adapty_ui_release = overlayContainerElement2.getMain().getBaseProps().getShape$adapty_ui_release();
        Shape.Type type = shape$adapty_ui_release != null ? shape$adapty_ui_release.getType() : null;
        c6548fC2.m29338Z(-1790969761);
        AS1 composeShape = type != null ? ShapeKt.toComposeShape(type, interfaceC1537XB, 0) : null;
        c6548fC2.m29367p(false);
        if (composeShape == null) {
            composeShape = AbstractC6490eM.f44028d;
        }
        BoxProvider rememberBoxProvider = PropProvidersKt.rememberBoxProvider(overlayContainerElement2.getMain().getBaseProps(), interfaceC1537XB, 8);
        boolean z = false;
        C10713e11 c10713e112 = c10713e11;
        overlayContainerElement2.getMain().toComposable(function1, ModifierKt.backgroundOrSkip(ModifierKt.shadowOrSkip$default(ModifierKt.m36500blurOrSkipwH6b6FI(ModifierKt.sideDimensionOrSkip(ModifierKt.sideDimensionOrSkip(c10713e11, overlayContainerElement2.getMain().getBaseProps().getWidthSpec$adapty_ui_release(), null, rememberBoxProvider, interfaceC1537XB, 390), overlayContainerElement2.getMain().getBaseProps().getHeightSpec$adapty_ui_release(), null, rememberBoxProvider, interfaceC1537XB, 384), PropProvidersKt.rememberBlurProvider(overlayContainerElement2.getMain().getBaseProps(), interfaceC1537XB, 8), ModifierKt.getCaptureExpand(rememberShadowProvider)), rememberShadowProvider, composeShape, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rotation, scale, 4, null), overlayContainerElement2.getMain().getBaseProps(), null, interfaceC1537XB, 64, 2)).invoke(interfaceC1537XB, 0);
        for (OverlayItem overlayItem2 : overlayContainerElement2.getOverlays$adapty_ui_release()) {
            Object m29325L2 = c6548fC2.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = AbstractC8323vk.m35193d(c6548fC2);
            }
            Z81 z812 = z81;
            C10713e11 c10713e113 = c10713e112;
            InterfaceC11202h11 m34114p2 = AbstractC13019s81.m34114p(c10713e113, (InterfaceC13004s31) m29325L2, null, false, null, OverlayContainerElement$toComposable$1$2$2$2.INSTANCE, 28);
            boolean z2 = z;
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(z2, c0250Dn);
            int m33931y3 = AbstractC12937rh0.m33931y(interfaceC1537XB);
            InterfaceC13119sn1 m29361l3 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(interfaceC1537XB, m34114p2);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc3 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc3);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m10735d2, C1276TB.f14537f);
            C90.m1074Z(interfaceC1537XB, m29361l3, C1276TB.f14536e);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y3))) {
                AbstractC0804Lz.m4602s(m33931y3, c6548fC2, m33931y3, c0039Ab3);
            }
            C90.m1074Z(interfaceC1537XB, m34941E3, C1276TB.f14535d);
            ElementBaseKt.render(overlayItem2.getContent$adapty_ui_release(), function1, interfaceC1537XB, z2 ? 1 : 0);
            c6548fC2.m29367p(true);
            z81 = z812;
            z = z2 ? 1 : 0;
            c10713e112 = c10713e113;
        }
        c6548fC2.m29367p(true);
    }
}
