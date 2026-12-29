package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnitKt;
import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntitiesKt;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.BlurProvider;
import com.adapty.p007ui.internal.p008ui.element.BoxProvider;
import com.adapty.p007ui.internal.p008ui.element.InnerShadowProvider;
import com.adapty.p007ui.internal.p008ui.element.OffsetProvider;
import com.adapty.p007ui.internal.p008ui.element.OverlayContainerElement;
import com.adapty.p007ui.internal.p008ui.element.ShadowProvider;
import com.adapty.p007ui.internal.p008ui.element.TextFieldElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.InsetWrapperKt;
import com.adapty.p007ui.internal.utils.SafeAreaInsets;
import com.adapty.p007ui.internal.utils.ScreenDimensions;
import com.facebook.react.modules.appstate.AppStateModule;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AS1;
import p000.AbstractC10075a61;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC1277TC;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.AbstractC9028Gz0;
import p000.C0432GV;
import p000.C10713e11;
import p000.C10987fk0;
import p000.C13101sh1;
import p000.C13273tk1;
import p000.C6432dR;
import p000.C6548fC;
import p000.C7945qE;
import p000.C8604zz;
import p000.C90;
import p000.Cg2;
import p000.EnumC10270bJ0;
import p000.EnumC9836Vy0;
import p000.GD0;
import p000.H02;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.InterfaceC7587l7;
import p000.InterfaceC7718n7;
import p000.R81;

@Metadata(m32049d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0003\u0010\n\u001a\u001d\u0010\r\u001a\u00020\u0000*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\r\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a1\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001b\u001a1\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001c\u0010\u001a\u001a1\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"\u001a#\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b*\u0010)\u001a\u0013\u0010+\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b-\u0010,\u001a/\u00102\u001a\u00020\u0000*\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b2\u00103\u001a\u001d\u00104\u001a\u00020\u0000*\u00020\u00002\b\u00101\u001a\u0004\u0018\u000100H\u0001¢\u0006\u0004\b4\u00105\u001a\u001b\u00106\u001a\u00020\u0000*\u00020\u00002\u0006\u00101\u001a\u000200H\u0001¢\u0006\u0004\b6\u00105\u001a9\u0010=\u001a\u00020\u0000*\u00020\u00002\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b;\u0010<\u001a)\u0010D\u001a\u00020\u0000*\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bB\u0010C\u001a\u001d\u0010G\u001a\u00020\u0000*\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010EH\u0001¢\u0006\u0004\bG\u0010H\u001a\u001b\u0010G\u001a\u00020\u0000*\u00020\u00002\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bG\u0010K\u001a#\u0010M\u001a\u00020\u0000*\u00020\u00002\u0006\u0010L\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bM\u0010N\u001aA\u0010V\u001a\u00020\u0000*\u00020\u00002\u0006\u0010P\u001a\u00020O2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020>2\b\b\u0002\u0010S\u001a\u00020R2\b\b\u0002\u0010U\u001a\u00020TH\u0000¢\u0006\u0004\bV\u0010W\u001aM\u0010P\u001a\u00020\u0000*\u00020\u00002\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020[2\b\b\u0002\u0010S\u001a\u00020R2\b\b\u0002\u0010U\u001a\u00020TH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\\\u0010]\u001a#\u0010_\u001a\u00020\u0000*\u00020\u00002\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b_\u0010`\u001a9\u0010^\u001a\u00020\u0000*\u00020\u00002\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020[H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\ba\u0010b\u001a+\u0010h\u001a\u00020\u0000*\u00020\u00002\u0006\u0010d\u001a\u00020c2\b\b\u0002\u0010e\u001a\u00020\u001fH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bf\u0010g\u001a+\u0010k\u001a\u00020\u0000*\u00020\u00002\u0006\u0010Z\u001a\u00020\u001f2\b\b\u0002\u0010e\u001a\u00020\u001fH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bi\u0010j\"\u001b\u0010e\u001a\u00020\u001f*\u00020O8@X\u0080\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bl\u0010m\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006n"}, m32050d2 = {"Lh11;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "element", "fillWithBaseParams", "(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "", "isOverlayContainer", "handlesOwnFocus", "(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;ZZLXB;II)Lh11;", "Lcom/adapty/ui/internal/ui/attributes/Shape;", "decorator", "backgroundOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/attributes/Shape;LXB;I)Lh11;", "Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;", "innerShadowProvider", "(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;LXB;II)Lh11;", "LAS1;", "shape", "clipToShape", "(Lh11;LAS1;)Lh11;", "clipToShapeOrSkip", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", AppStateModule.APP_STATE_BACKGROUND, "(Lh11;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lh11;", "(Lh11;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;LXB;I)Lh11;", "border", "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "brush", "LGV;", "thickness", "borderWithCrossFade-eqLRuRQ", "(Lh11;Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;F)Lh11;", "borderWithCrossFade", "Lcom/adapty/ui/internal/ui/element/BoxProvider;", "boxProvider", "sizeAndMarginsOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/element/BoxProvider;LXB;I)Lh11;", "allowVerticalOverflow", "(Lh11;LXB;I)Lh11;", "allowHorizontalOverflow", "fillBoundedHeightOrIntrinsic", "(Lh11;)Lh11;", "intrinsicHeightOrHug", "Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "sideDimension", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "margins", "sideDimensionOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/element/BoxProvider;LXB;I)Lh11;", "marginsOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lh11;", "negativePaddingInset", "start", "top", "end", "bottom", "paddingAllowNegative-qDBjuR0", "(Lh11;FFFF)Lh11;", "paddingAllowNegative", "", "ratio", "LqE;", "constraints", "fitImageWithinBounds-3p2s80s", "(Lh11;FJ)Lh11;", "fitImageWithinBounds", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "offset", "offsetOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lh11;", "Lcom/adapty/ui/internal/ui/element/OffsetProvider;", "offsetProvider", "(Lh11;Lcom/adapty/ui/internal/ui/element/OffsetProvider;)Lh11;", "crossFadeBrush", "backgroundWithCrossFade", "(Lh11;Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;LXB;I)Lh11;", "Lcom/adapty/ui/internal/ui/element/ShadowProvider;", "shadow", "contentAlpha", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "rotation", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "scale", "shadowOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/element/ShadowProvider;LAS1;FLcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;)Lh11;", "Lzz;", C5126m4.i.f35949V, "blurRadius", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "shadow-N8B1yIo", "(Lh11;JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;)Lh11;", "innerShadow", "innerShadowOrSkip", "(Lh11;Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;LAS1;)Lh11;", "innerShadow-K7VD59E", "(Lh11;JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;)Lh11;", "Lcom/adapty/ui/internal/ui/element/BlurProvider;", "blurProvider", "captureExpand", "blurOrSkip-wH6b6FI", "(Lh11;Lcom/adapty/ui/internal/ui/element/BlurProvider;F)Lh11;", "blurOrSkip", "blur-VpY3zN4", "(Lh11;FF)Lh11;", "blur", "getCaptureExpand", "(Lcom/adapty/ui/internal/ui/element/ShadowProvider;)F", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ModifierKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DimSpec.Axis.values().length];
            try {
                iArr[DimSpec.Axis.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DimSpec.Axis.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final InterfaceC11202h11 allowHorizontalOverflow(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(942715259);
        InterfaceC11202h11 then = AbstractC1783b.m9442u(C10713e11.f43760a, (InterfaceC7587l7) c6548fC.m29357j(AlignKt.getLocalOverflowAnchorHorizontal()), true).then(interfaceC11202h11);
        c6548fC.m29367p(false);
        return then;
    }

    public static final InterfaceC11202h11 allowVerticalOverflow(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1244274583);
        InterfaceC11202h11 then = AbstractC1783b.m9439r(C10713e11.f43760a, (InterfaceC7718n7) c6548fC.m29357j(AlignKt.getLocalOverflowAnchorVertical()), true).then(interfaceC11202h11);
        c6548fC.m29367p(false);
        return then;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0280 A[EDGE_INSN: B:87:0x0280->B:38:0x0280 BREAK  A[LOOP:0: B:40:0x004a->B:53:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final p000.InterfaceC11202h11 background(p000.InterfaceC11202h11 r20, com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite<com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Filling.Local> r21, p000.AS1 r22, com.adapty.p007ui.internal.p008ui.element.BaseProps r23, p000.InterfaceC1537XB r24, int r25) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ModifierKt.background(h11, com.adapty.ui.AdaptyUI$FlowConfiguration$Asset$Composite, AS1, com.adapty.ui.internal.ui.element.BaseProps, XB, int):h11");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0150, code lost:
    
        if (((r1 != null ? (com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Filling.Local) r1.getMain() : null) instanceof com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Gradient) != false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC11202h11 backgroundOrSkip(p000.InterfaceC11202h11 r19, com.adapty.p007ui.internal.p008ui.element.BaseProps r20, com.adapty.p007ui.internal.p008ui.element.InnerShadowProvider r21, p000.InterfaceC1537XB r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ModifierKt.backgroundOrSkip(h11, com.adapty.ui.internal.ui.element.BaseProps, com.adapty.ui.internal.ui.element.InnerShadowProvider, XB, int, int):h11");
    }

    private static final InterfaceC11202h11 backgroundWithCrossFade(InterfaceC11202h11 interfaceC11202h11, CrossFadeGradientBrush crossFadeGradientBrush, AS1 as1, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1517414725);
        InterfaceC11202h11 then = interfaceC11202h11.then(new BackgroundWithCrossFadeElement(crossFadeGradientBrush, as1, AbstractC10379bz0.m10829L(c6548fC)));
        c6548fC.m29367p(false);
        return then;
    }

    /* renamed from: blur-VpY3zN4, reason: not valid java name */
    public static final InterfaceC11202h11 m36498blurVpY3zN4(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "$this$blur");
        return interfaceC11202h11.then(new BlurElement(f, f2, null));
    }

    /* renamed from: blur-VpY3zN4$default, reason: not valid java name */
    public static InterfaceC11202h11 m36499blurVpY3zN4$default(InterfaceC11202h11 interfaceC11202h11, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return m36498blurVpY3zN4(interfaceC11202h11, f, f2);
    }

    /* renamed from: blurOrSkip-wH6b6FI, reason: not valid java name */
    public static final InterfaceC11202h11 m36500blurOrSkipwH6b6FI(InterfaceC11202h11 interfaceC11202h11, BlurProvider blurProvider, float f) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "$this$blurOrSkip");
        AbstractC10379bz0.m10865q(blurProvider, "blurProvider");
        float floatValue = ((Number) blurProvider.getRadius().getValue()).floatValue();
        return floatValue <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? interfaceC11202h11 : m36498blurVpY3zN4(interfaceC11202h11, floatValue, f);
    }

    /* renamed from: blurOrSkip-wH6b6FI$default, reason: not valid java name */
    public static InterfaceC11202h11 m36501blurOrSkipwH6b6FI$default(InterfaceC11202h11 interfaceC11202h11, BlurProvider blurProvider, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0;
        }
        return m36500blurOrSkipwH6b6FI(interfaceC11202h11, blurProvider, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029b A[EDGE_INSN: B:91:0x029b->B:38:0x029b BREAK  A[LOOP:0: B:40:0x004d->B:57:0x004d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final p000.InterfaceC11202h11 border(p000.InterfaceC11202h11 r20, com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite<com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Filling.Local> r21, p000.AS1 r22, com.adapty.p007ui.internal.p008ui.element.BaseProps r23, p000.InterfaceC1537XB r24, int r25) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ModifierKt.border(h11, com.adapty.ui.AdaptyUI$FlowConfiguration$Asset$Composite, AS1, com.adapty.ui.internal.ui.element.BaseProps, XB, int):h11");
    }

    /* renamed from: borderWithCrossFade-eqLRuRQ, reason: not valid java name */
    private static final InterfaceC11202h11 m36502borderWithCrossFadeeqLRuRQ(InterfaceC11202h11 interfaceC11202h11, CrossFadeGradientBrush crossFadeGradientBrush, AS1 as1, float f) {
        InterfaceC11202h11 m8930i = AbstractC1676ZI.m8930i(interfaceC11202h11, f, crossFadeGradientBrush.getStartBrush(), as1);
        return Cg2.m1307W(Cg2.m1307W(interfaceC11202h11.then(m8930i), new ModifierKt$borderWithCrossFade$1(crossFadeGradientBrush)).then(AbstractC1676ZI.m8930i(interfaceC11202h11, f, crossFadeGradientBrush.getEndBrush(), as1)), new ModifierKt$borderWithCrossFade$2(crossFadeGradientBrush));
    }

    private static final InterfaceC11202h11 clipToShape(InterfaceC11202h11 interfaceC11202h11, AS1 as1) {
        C6432dR m2686b = AbstractC8978Ga2.m2686b();
        return as1.mo36416createOutlinePq9zytI((((long) Float.floatToRawIntBits(100.0f)) << 32) | (((long) Float.floatToRawIntBits(100.0f)) & 4294967295L), EnumC10270bJ0.f21742a, m2686b) instanceof C13101sh1 ? interfaceC11202h11.then(new ClipToShapeElement(as1)) : R81.m6242s(interfaceC11202h11, as1);
    }

    private static final InterfaceC11202h11 clipToShapeOrSkip(InterfaceC11202h11 interfaceC11202h11, AS1 as1) {
        return as1 == null ? interfaceC11202h11 : clipToShape(interfaceC11202h11, as1);
    }

    public static final InterfaceC11202h11 fillBoundedHeightOrIntrinsic(InterfaceC11202h11 interfaceC11202h11) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        return C90.m1067S(interfaceC11202h11, ModifierKt$fillBoundedHeightOrIntrinsic$1.INSTANCE);
    }

    @InternalAdaptyApi
    public static final InterfaceC11202h11 fillWithBaseParams(InterfaceC11202h11 interfaceC11202h11, UIElement uIElement, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(uIElement, "element");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1907005826);
        InterfaceC11202h11 fillWithBaseParams = fillWithBaseParams(interfaceC11202h11, uIElement.getBaseProps(), uIElement instanceof OverlayContainerElement, uIElement instanceof TextFieldElement, c6548fC, (i & 14) | 64, 0);
        c6548fC.m29367p(false);
        return fillWithBaseParams;
    }

    /* renamed from: fitImageWithinBounds-3p2s80s, reason: not valid java name */
    public static final InterfaceC11202h11 m36503fitImageWithinBounds3p2s80s(InterfaceC11202h11 interfaceC11202h11, float f, long j) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "$this$fitImageWithinBounds");
        return (!C7945qE.m33508c(j) || ((float) C7945qE.m33513h(j)) / f <= ((float) C7945qE.m33512g(j))) ? AbstractC10379bz0.m10860l(AbstractC1783b.m9425d(interfaceC11202h11, 1.0f), f) : AbstractC10379bz0.m10860l(AbstractC1783b.m9424c(interfaceC11202h11, 1.0f), f);
    }

    public static final float getCaptureExpand(ShadowProvider shadowProvider) {
        AbstractC10379bz0.m10865q(shadowProvider, "<this>");
        if (C8604zz.m36410d(((C8604zz) shadowProvider.getColor().getValue()).f62156a) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0;
        }
        DpOffset dpOffset = (DpOffset) shadowProvider.getOffset().getValue();
        return Math.max(Math.abs(dpOffset.getX()), Math.abs(dpOffset.getY())) + ((Number) shadowProvider.getBlurRadius().getValue()).floatValue();
    }

    /* renamed from: innerShadow-K7VD59E, reason: not valid java name */
    public static final InterfaceC11202h11 m36504innerShadowK7VD59E(InterfaceC11202h11 interfaceC11202h11, long j, AS1 as1, float f, DpOffset dpOffset) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "$this$innerShadow");
        AbstractC10379bz0.m10865q(as1, "shape");
        AbstractC10379bz0.m10865q(dpOffset, "offset");
        return interfaceC11202h11.then(new InnerShadowElement(j, as1, f, dpOffset, null));
    }

    public static final InterfaceC11202h11 innerShadowOrSkip(InterfaceC11202h11 interfaceC11202h11, InnerShadowProvider innerShadowProvider, AS1 as1) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(innerShadowProvider, "innerShadow");
        AbstractC10379bz0.m10865q(as1, "shape");
        long j = ((C8604zz) innerShadowProvider.getColor().getValue()).f62156a;
        return C8604zz.m36410d(j) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? interfaceC11202h11 : m36504innerShadowK7VD59E(interfaceC11202h11, j, as1, ((Number) innerShadowProvider.getBlurRadius().getValue()).floatValue(), (DpOffset) innerShadowProvider.getOffset().getValue());
    }

    public static final InterfaceC11202h11 intrinsicHeightOrHug(InterfaceC11202h11 interfaceC11202h11) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        return C90.m1067S(interfaceC11202h11, ModifierKt$intrinsicHeightOrHug$1.INSTANCE);
    }

    public static final InterfaceC11202h11 marginsOrSkip(InterfaceC11202h11 interfaceC11202h11, EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-964707327);
        if (edgeEntities == null) {
            c6548fC.m29367p(false);
            return interfaceC11202h11;
        }
        DimUnit start = edgeEntities.getStart();
        DimUnit top = edgeEntities.getTop();
        DimUnit end = edgeEntities.getEnd();
        DimUnit bottom = edgeEntities.getBottom();
        DimSpec.Axis axis = DimSpec.Axis.X;
        float exactDp = DimUnitKt.toExactDp(start, axis, c6548fC, 48);
        DimSpec.Axis axis2 = DimSpec.Axis.Y;
        float exactDp2 = DimUnitKt.toExactDp(top, axis2, c6548fC, 48);
        float exactDp3 = DimUnitKt.toExactDp(end, axis, c6548fC, 48);
        float exactDp4 = DimUnitKt.toExactDp(bottom, axis2, c6548fC, 48);
        InterfaceC11202h11 m36505paddingAllowNegativeqDBjuR0 = EdgeEntitiesKt.getHasAnyNegative(edgeEntities) ? m36505paddingAllowNegativeqDBjuR0(interfaceC11202h11, exactDp, exactDp2, exactDp3, exactDp4) : H02.m2908G(interfaceC11202h11, new C13273tk1(exactDp, exactDp2, exactDp3, exactDp4));
        c6548fC.m29367p(false);
        return m36505paddingAllowNegativeqDBjuR0;
    }

    public static final InterfaceC11202h11 negativePaddingInset(InterfaceC11202h11 interfaceC11202h11, EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(edgeEntities, "margins");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1839573867);
        DimUnit start = edgeEntities.getStart();
        DimUnit top = edgeEntities.getTop();
        DimUnit end = edgeEntities.getEnd();
        DimUnit bottom = edgeEntities.getBottom();
        DimSpec.Axis axis = DimSpec.Axis.X;
        float f = 0;
        float f2 = ((C0432GV) C10987fk0.m29581o(new C0432GV(DimUnitKt.toExactDp(start, axis, c6548fC, 48)), new C0432GV(f))).f5027a;
        DimSpec.Axis axis2 = DimSpec.Axis.Y;
        InterfaceC11202h11 m36505paddingAllowNegativeqDBjuR0 = m36505paddingAllowNegativeqDBjuR0(interfaceC11202h11, f2, ((C0432GV) C10987fk0.m29581o(new C0432GV(DimUnitKt.toExactDp(top, axis2, c6548fC, 48)), new C0432GV(f))).f5027a, ((C0432GV) C10987fk0.m29581o(new C0432GV(DimUnitKt.toExactDp(end, axis, c6548fC, 48)), new C0432GV(f))).f5027a, ((C0432GV) C10987fk0.m29581o(new C0432GV(DimUnitKt.toExactDp(bottom, axis2, c6548fC, 48)), new C0432GV(f))).f5027a);
        c6548fC.m29367p(false);
        return m36505paddingAllowNegativeqDBjuR0;
    }

    public static final InterfaceC11202h11 offsetOrSkip(InterfaceC11202h11 interfaceC11202h11, Offset offset, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(830748790);
        if (offset == null || offset.getConsumed()) {
            c6548fC.m29367p(false);
            return interfaceC11202h11;
        }
        SafeAreaInsets safeAreaInsets = (SafeAreaInsets) c6548fC.m29357j(InsetWrapperKt.getLocalSafeAreaInsets());
        ScreenDimensions screenDimensions = (ScreenDimensions) c6548fC.m29357j(InsetWrapperKt.getLocalScreenDimensions());
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
        InterfaceC11202h11 then = interfaceC11202h11.then(new StaticOffsetElement(DimUnitKt.toExactDpInLayout(offset.getX(), DimSpec.Axis.X, safeAreaInsets, screenDimensions, enumC10270bJ0), DimUnitKt.toExactDpInLayout(offset.getY(), DimSpec.Axis.Y, safeAreaInsets, screenDimensions, enumC10270bJ0), null));
        c6548fC.m29367p(false);
        return then;
    }

    /* renamed from: paddingAllowNegative-qDBjuR0, reason: not valid java name */
    private static final InterfaceC11202h11 m36505paddingAllowNegativeqDBjuR0(InterfaceC11202h11 interfaceC11202h11, float f, float f2, float f3, float f4) {
        return C90.m1067S(interfaceC11202h11, new ModifierKt$paddingAllowNegative$1(f, f2, f3, f4));
    }

    /* renamed from: shadow-N8B1yIo, reason: not valid java name */
    public static final InterfaceC11202h11 m36506shadowN8B1yIo(InterfaceC11202h11 interfaceC11202h11, long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "$this$shadow");
        AbstractC10379bz0.m10865q(as1, "shape");
        AbstractC10379bz0.m10865q(dpOffset, "offset");
        AbstractC10379bz0.m10865q(rotation, "rotation");
        AbstractC10379bz0.m10865q(scale, "scale");
        return interfaceC11202h11.then(new ShadowElement(j, as1, f, dpOffset, rotation, scale, null));
    }

    /* renamed from: shadow-N8B1yIo$default, reason: not valid java name */
    public static /* synthetic */ InterfaceC11202h11 m36507shadowN8B1yIo$default(InterfaceC11202h11 interfaceC11202h11, long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale, int i, Object obj) {
        if ((i & 16) != 0) {
            rotation = Rotation.INSTANCE.getDefault();
        }
        return m36506shadowN8B1yIo(interfaceC11202h11, j, as1, f, dpOffset, rotation, (i & 32) != 0 ? Scale.INSTANCE.getDefault() : scale);
    }

    public static final InterfaceC11202h11 shadowOrSkip(InterfaceC11202h11 interfaceC11202h11, ShadowProvider shadowProvider, AS1 as1, float f, Rotation rotation, Scale scale) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(shadowProvider, "shadow");
        AbstractC10379bz0.m10865q(as1, "shape");
        AbstractC10379bz0.m10865q(rotation, "rotation");
        AbstractC10379bz0.m10865q(scale, "scale");
        long j = ((C8604zz) shadowProvider.getColor().getValue()).f62156a;
        if (f < 1.0f) {
            j = C8604zz.m36408b(C8604zz.m36410d(j) * f, j);
        }
        long j2 = j;
        return C8604zz.m36410d(j2) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? interfaceC11202h11 : m36506shadowN8B1yIo(interfaceC11202h11, j2, as1, ((Number) shadowProvider.getBlurRadius().getValue()).floatValue(), (DpOffset) shadowProvider.getOffset().getValue(), rotation, scale);
    }

    public static /* synthetic */ InterfaceC11202h11 shadowOrSkip$default(InterfaceC11202h11 interfaceC11202h11, ShadowProvider shadowProvider, AS1 as1, float f, Rotation rotation, Scale scale, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            rotation = Rotation.INSTANCE.getDefault();
        }
        Rotation rotation2 = rotation;
        if ((i & 16) != 0) {
            scale = Scale.INSTANCE.getDefault();
        }
        return shadowOrSkip(interfaceC11202h11, shadowProvider, as1, f2, rotation2, scale);
    }

    public static final InterfaceC11202h11 sideDimensionOrSkip(InterfaceC11202h11 interfaceC11202h11, DimSpec dimSpec, EdgeEntities edgeEntities, BoxProvider boxProvider, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(boxProvider, "boxProvider");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-2112783344);
        if (dimSpec == null) {
            c6548fC.m29338Z(2112652607);
            c6548fC.m29367p(false);
        } else if (dimSpec instanceof DimSpec.FillMax) {
            c6548fC.m29338Z(2112652638);
            c6548fC.m29367p(false);
            int i2 = WhenMappings.$EnumSwitchMapping$0[((DimSpec.FillMax) dimSpec).getAxis().ordinal()];
            if (i2 == 1) {
                interfaceC11202h11 = AbstractC1783b.m9425d(interfaceC11202h11, 1.0f);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC11202h11 = AbstractC1783b.m9424c(interfaceC11202h11, 1.0f);
            }
        } else {
            float f = Float.NaN;
            if (dimSpec instanceof DimSpec.Min) {
                c6548fC.m29338Z(2112652787);
                DimSpec.Min min = (DimSpec.Min) dimSpec;
                DimSpec.Axis axis = min.getAxis();
                int i3 = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
                if (i3 == 1) {
                    c6548fC.m29338Z(2112652857);
                    int i4 = (i >> 6) & 14;
                    float f2 = 0;
                    float f3 = ((C0432GV) GD0.m2523e(f2, new C0432GV(EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, i4) + DimUnitKt.toExactDp(min.getValue(), axis, c6548fC, 0)))).f5027a;
                    DimUnit maxValue = min.getMaxValue();
                    C0432GV c0432gv = maxValue == null ? null : new C0432GV(EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, i4) + DimUnitKt.toExactDp(maxValue, axis, c6548fC, 0));
                    if (c0432gv != null) {
                        C0432GV c0432gv2 = C0432GV.m2635a(c0432gv.f5027a, f2) > 0 ? c0432gv : null;
                        if (c0432gv2 != null) {
                            f = c0432gv2.f5027a;
                        }
                    }
                    interfaceC11202h11 = AbstractC1783b.m9438q(interfaceC11202h11, f3, f);
                    c6548fC.m29367p(false);
                } else {
                    if (i3 != 2) {
                        c6548fC.m29338Z(2112629287);
                        c6548fC.m29367p(false);
                        throw new NoWhenBranchMatchedException();
                    }
                    c6548fC.m29338Z(2112653195);
                    int i5 = (i >> 6) & 14;
                    float f4 = 0;
                    float f5 = ((C0432GV) GD0.m2523e(f4, new C0432GV(EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, i5) + DimUnitKt.toExactDp(min.getValue(), axis, c6548fC, 0)))).f5027a;
                    DimUnit maxValue2 = min.getMaxValue();
                    C0432GV c0432gv3 = maxValue2 == null ? null : new C0432GV(EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, i5) + DimUnitKt.toExactDp(maxValue2, axis, c6548fC, 0));
                    if (c0432gv3 != null) {
                        C0432GV c0432gv4 = C0432GV.m2635a(c0432gv3.f5027a, f4) > 0 ? c0432gv3 : null;
                        if (c0432gv4 != null) {
                            f = c0432gv4.f5027a;
                        }
                    }
                    interfaceC11202h11 = AbstractC1783b.m9427f(interfaceC11202h11, f5, f);
                    c6548fC.m29367p(false);
                }
                c6548fC.m29367p(false);
            } else if (dimSpec instanceof DimSpec.Specified) {
                c6548fC.m29338Z(2112653533);
                DimSpec.Specified specified = (DimSpec.Specified) dimSpec;
                DimSpec.Axis axis2 = specified.getAxis();
                int i6 = WhenMappings.$EnumSwitchMapping$0[axis2.ordinal()];
                if (i6 == 1) {
                    c6548fC.m29338Z(2112653598);
                    Object value = boxProvider.getWidth().getValue();
                    C0432GV c0432gv5 = (C0432GV) (Float.isNaN(((C0432GV) value).f5027a) ? null : value);
                    if (c0432gv5 != null) {
                        c6548fC.m29338Z(2112653721);
                        interfaceC11202h11 = AbstractC1783b.m9437p(interfaceC11202h11, ((C0432GV) GD0.m2523e(0, new C0432GV(EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, (i >> 6) & 14) + c0432gv5.f5027a))).f5027a);
                        c6548fC.m29367p(false);
                    } else {
                        c6548fC.m29338Z(2112653839);
                        interfaceC11202h11 = AbstractC1783b.m9437p(interfaceC11202h11, ((C0432GV) GD0.m2523e(0, new C0432GV(EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, (i >> 6) & 14) + DimUnitKt.toExactDp(specified.getValue(), axis2, c6548fC, 0)))).f5027a);
                        c6548fC.m29367p(false);
                    }
                    c6548fC.m29367p(false);
                } else {
                    if (i6 != 2) {
                        c6548fC.m29338Z(2112629287);
                        c6548fC.m29367p(false);
                        throw new NoWhenBranchMatchedException();
                    }
                    c6548fC.m29338Z(2112654010);
                    Object value2 = boxProvider.getHeight().getValue();
                    C0432GV c0432gv6 = (C0432GV) (Float.isNaN(((C0432GV) value2).f5027a) ? null : value2);
                    if (c0432gv6 != null) {
                        c6548fC.m29338Z(2112654136);
                        interfaceC11202h11 = AbstractC1783b.m9426e(interfaceC11202h11, ((C0432GV) GD0.m2523e(0, new C0432GV(EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, (i >> 6) & 14) + c0432gv6.f5027a))).f5027a);
                        c6548fC.m29367p(false);
                    } else {
                        c6548fC.m29338Z(2112654254);
                        interfaceC11202h11 = AbstractC1783b.m9426e(interfaceC11202h11, ((C0432GV) GD0.m2523e(0, new C0432GV(EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, (i >> 6) & 14) + DimUnitKt.toExactDp(specified.getValue(), axis2, c6548fC, 0)))).f5027a);
                        c6548fC.m29367p(false);
                    }
                    c6548fC.m29367p(false);
                }
                c6548fC.m29367p(false);
            } else {
                if (!(dimSpec instanceof DimSpec.Shrink)) {
                    c6548fC.m29338Z(2112629287);
                    c6548fC.m29367p(false);
                    throw new NoWhenBranchMatchedException();
                }
                c6548fC.m29338Z(2112654429);
                DimSpec.Shrink shrink = (DimSpec.Shrink) dimSpec;
                DimSpec.Axis axis3 = shrink.getAxis();
                int i7 = WhenMappings.$EnumSwitchMapping$0[axis3.ordinal()];
                if (i7 == 1) {
                    c6548fC.m29338Z(2112654886);
                    int i8 = (i >> 6) & 14;
                    float horizontalSumOrDefault = EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, i8) + DimUnitKt.toExactDp(shrink.getMin(), axis3, c6548fC, 0);
                    C0432GV c0432gv7 = new C0432GV(horizontalSumOrDefault);
                    float f6 = 0;
                    if (C0432GV.m2635a(horizontalSumOrDefault, f6) <= 0) {
                        c0432gv7 = null;
                    }
                    float f7 = c0432gv7 != null ? c0432gv7.f5027a : Float.NaN;
                    DimUnit maxValue3 = shrink.getMaxValue();
                    C0432GV c0432gv8 = maxValue3 == null ? null : new C0432GV(EdgeEntitiesKt.getHorizontalSumOrDefault(edgeEntities, c6548fC, i8) + DimUnitKt.toExactDp(maxValue3, axis3, c6548fC, 0));
                    if (c0432gv8 != null) {
                        C0432GV c0432gv9 = C0432GV.m2635a(c0432gv8.f5027a, f6) > 0 ? c0432gv8 : null;
                        if (c0432gv9 != null) {
                            f = c0432gv9.f5027a;
                        }
                    }
                    interfaceC11202h11 = AbstractC11188gw2.m29905h0(AbstractC1783b.m9438q(interfaceC11202h11, f7, f), EnumC9836Vy0.f16598a);
                    c6548fC.m29367p(false);
                } else {
                    if (i7 != 2) {
                        c6548fC.m29338Z(2112629287);
                        c6548fC.m29367p(false);
                        throw new NoWhenBranchMatchedException();
                    }
                    c6548fC.m29338Z(2112655326);
                    int i9 = (i >> 6) & 14;
                    float verticalSumOrDefault = EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, i9) + DimUnitKt.toExactDp(shrink.getMin(), axis3, c6548fC, 0);
                    C0432GV c0432gv10 = new C0432GV(verticalSumOrDefault);
                    float f8 = 0;
                    if (C0432GV.m2635a(verticalSumOrDefault, f8) <= 0) {
                        c0432gv10 = null;
                    }
                    float f9 = c0432gv10 != null ? c0432gv10.f5027a : Float.NaN;
                    DimUnit maxValue4 = shrink.getMaxValue();
                    C0432GV c0432gv11 = maxValue4 == null ? null : new C0432GV(EdgeEntitiesKt.getVerticalSumOrDefault(edgeEntities, c6548fC, i9) + DimUnitKt.toExactDp(maxValue4, axis3, c6548fC, 0));
                    if (c0432gv11 != null) {
                        C0432GV c0432gv12 = C0432GV.m2635a(c0432gv11.f5027a, f8) > 0 ? c0432gv11 : null;
                        if (c0432gv12 != null) {
                            f = c0432gv12.f5027a;
                        }
                    }
                    InterfaceC11202h11 m9427f = AbstractC1783b.m9427f(interfaceC11202h11, f9, f);
                    EnumC9836Vy0 enumC9836Vy0 = EnumC9836Vy0.f16598a;
                    interfaceC11202h11 = AbstractC11188gw2.m29874G(m9427f);
                    c6548fC.m29367p(false);
                }
                c6548fC.m29367p(false);
            }
        }
        c6548fC.m29367p(false);
        return interfaceC11202h11;
    }

    public static final InterfaceC11202h11 sizeAndMarginsOrSkip(InterfaceC11202h11 interfaceC11202h11, BaseProps baseProps, BoxProvider boxProvider, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        AbstractC10379bz0.m10865q(boxProvider, "boxProvider");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(97599418);
        int i2 = i & 14;
        int i3 = (i << 3) & 7168;
        InterfaceC11202h11 marginsOrSkip = marginsOrSkip(sideDimensionOrSkip(sideDimensionOrSkip(interfaceC11202h11, baseProps.getWidthSpec$adapty_ui_release(), baseProps.getPadding$adapty_ui_release(), boxProvider, c6548fC, i2 | i3), baseProps.getHeightSpec$adapty_ui_release(), baseProps.getPadding$adapty_ui_release(), boxProvider, c6548fC, i3), baseProps.getPadding$adapty_ui_release(), c6548fC, 0);
        c6548fC.m29367p(false);
        return marginsOrSkip;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f  */
    /* JADX WARN: Type inference failed for: r14v7, types: [s31] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v8, types: [AS1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC11202h11 fillWithBaseParams(p000.InterfaceC11202h11 r36, com.adapty.p007ui.internal.p008ui.element.BaseProps r37, boolean r38, boolean r39, p000.InterfaceC1537XB r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ModifierKt.fillWithBaseParams(h11, com.adapty.ui.internal.ui.element.BaseProps, boolean, boolean, XB, int, int):h11");
    }

    public static final InterfaceC11202h11 offsetOrSkip(InterfaceC11202h11 interfaceC11202h11, OffsetProvider offsetProvider) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(offsetProvider, "offsetProvider");
        return !offsetProvider.getActive() ? interfaceC11202h11 : AbstractC10075a61.m9206v0(interfaceC11202h11, new ModifierKt$offsetOrSkip$1(offsetProvider));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC11202h11 backgroundOrSkip(p000.InterfaceC11202h11 r18, com.adapty.p007ui.internal.p008ui.attributes.Shape r19, p000.InterfaceC1537XB r20, int r21) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ModifierKt.backgroundOrSkip(h11, com.adapty.ui.internal.ui.attributes.Shape, XB, int):h11");
    }

    private static final InterfaceC11202h11 background(InterfaceC11202h11 interfaceC11202h11, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> composite, AS1 as1, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 then;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(711191972);
        AdaptyUI.FlowConfiguration.Asset.Filling.Local main = composite.getMain();
        if (main instanceof AdaptyUI.FlowConfiguration.Asset.Color) {
            then = AbstractC9028Gz0.m2901z(interfaceC11202h11, ShapeKt.toComposeFill((AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color>) composite).getColor(), as1);
        } else if (main instanceof AdaptyUI.FlowConfiguration.Asset.Gradient) {
            then = AbstractC9028Gz0.m2900y(interfaceC11202h11, ShapeKt.m36552toComposeFill((AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient>) composite).getShader(), as1, 4);
        } else if (main instanceof AdaptyUI.FlowConfiguration.Asset.Image) {
            then = interfaceC11202h11.then(new ImageBackgroundElement(composite, as1, (Context) c6548fC.m29357j(AbstractC1010P8.f11357b)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        c6548fC.m29367p(false);
        return then;
    }
}
