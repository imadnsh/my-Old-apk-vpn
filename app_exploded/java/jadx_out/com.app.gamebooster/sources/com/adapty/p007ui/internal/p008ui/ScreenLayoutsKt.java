package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnitKt;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.SingleContainer;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC12602pe0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC8323vk;
import p000.AbstractC8835Dj1;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C0432GV;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.C9271Ll1;
import p000.FB1;
import p000.HN1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC12841r31;
import p000.InterfaceC13004s31;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.ND1;
import p000.TA1;
import p000.Ti2;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a3\u0010\n\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0011\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0014\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00132\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00162\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010\"\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010&\u001a\u00020%*\u00020\u00192\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'\u001a;\u0010-\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u00072\b\b\u0002\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.\u001a\u0013\u00100\u001a\u00020\u001c*\u00020/H\u0002¢\u0006\u0004\b0\u00101\u001a\u001b\u00104\u001a\u00020+*\u00020+2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105\"\u0014\u00106\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m32050d2 = {"LTi2;", "ForceAdjustResize", "(LXB;I)V", "", "key", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "screenBundle", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "renderScreen", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;", "screen", "renderPlainLayoutScreen", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;", "renderHeroLayoutScreen", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;", "renderFlatLayoutScreen", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;", "renderTransparentLayoutScreen", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;Lkotlin/jvm/functions/Function1;LXB;I)V", "LHN1;", "scrollState", "kind", "", "reverseScrolling", "handleScrollCommand", "(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "binding", "observeScrollValue", "(LHN1;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lkotlin/jvm/functions/Function1;ZLXB;II)V", "reversed", "", "normalizedScrollValue", "(LHN1;Z)F", "", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "items", "Lh11;", "modifier", "renderAlignedElements", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lh11;LXB;II)V", "Lcom/adapty/ui/internal/ui/element/UIElement;", "declaresScreenMinHeight", "(Lcom/adapty/ui/internal/ui/element/UIElement;)Z", "", "reservePx", "cancelReserveHeight", "(Lh11;I)Lh11;", "HERO_CONTENT_BOTTOM_RESERVE_FRACTION", "F", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt {
    private static final float HERO_CONTENT_BOTTOM_RESERVE_FRACTION = 1.0f;

    public static final void ForceAdjustResize(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(9474982);
        if (i == 0 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            AbstractC9028Gz0.m2877e(Ti2.f14964a, new ScreenLayoutsKt$ForceAdjustResize$1((Context) c6548fC.m29357j(AbstractC1010P8.f11357b)), c6548fC);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$ForceAdjustResize$2(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC11202h11 cancelReserveHeight(InterfaceC11202h11 interfaceC11202h11, int i) {
        return i <= 0 ? interfaceC11202h11 : C90.m1067S(interfaceC11202h11, new ScreenLayoutsKt$cancelReserveHeight$1(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean declaresScreenMinHeight(UIElement uIElement) {
        do {
            DimSpec heightSpec$adapty_ui_release = uIElement.getBaseProps().getHeightSpec$adapty_ui_release();
            if (!(heightSpec$adapty_ui_release instanceof DimSpec.Min)) {
                if (heightSpec$adapty_ui_release instanceof DimSpec.Specified ? true : heightSpec$adapty_ui_release instanceof DimSpec.Shrink) {
                    return false;
                }
            } else if (((DimSpec.Min) heightSpec$adapty_ui_release).getValue() instanceof DimUnit.ScreenFraction) {
                return true;
            }
            SingleContainer singleContainer = uIElement instanceof SingleContainer ? (SingleContainer) uIElement : null;
            if (singleContainer == null) {
                break;
            }
            uIElement = singleContainer.getContent();
        } while (uIElement != null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[LOOP:0: B:29:0x00a8->B:31:0x00ab, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void handleScrollCommand(p000.HN1 r14, java.lang.String r15, kotlin.jvm.functions.Function1 r16, boolean r17, p000.InterfaceC1537XB r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ScreenLayoutsKt.handleScrollCommand(HN1, java.lang.String, kotlin.jvm.functions.Function1, boolean, XB, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float normalizedScrollValue(HN1 hn1, boolean z) {
        int m4510h = hn1.f5683e.m4510h();
        if (m4510h <= 0 || m4510h == Integer.MAX_VALUE) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float m4510h2 = hn1.f5679a.m4510h() / m4510h;
        return z ? HERO_CONTENT_BOTTOM_RESERVE_FRACTION - m4510h2 : m4510h2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeScrollValue(HN1 hn1, TwoWayBinding twoWayBinding, Function1 function1, boolean z, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1173373725);
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if (twoWayBinding == null) {
            ND1 m29369r = c6548fC.m29369r();
            if (m29369r == null) {
                return;
            }
            m29369r.f9985d = new ScreenLayoutsKt$observeScrollValue$1(hn1, twoWayBinding, function1, z2, i, i2);
            return;
        }
        AbstractC9028Gz0.m2883h(c6548fC, twoWayBinding, new ScreenLayoutsKt$observeScrollValue$2(hn1, z2, function1, twoWayBinding, (NavigationEntry) c6548fC.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance()), null));
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new ScreenLayoutsKt$observeScrollValue$3(hn1, twoWayBinding, function1, z2, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderAlignedElements(List<OverlayItem> list, Function1 function1, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1104318681);
        if ((i2 & 4) != 0) {
            interfaceC11202h11 = C10713e11.f43760a;
        }
        InterfaceC11202h11 interfaceC11202h112 = interfaceC11202h11;
        for (OverlayItem overlayItem : list) {
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, AlignKt.toComposeAlignment(overlayItem.getAlign$adapty_ui_release()));
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h112);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            ElementBaseKt.render(overlayItem.getContent$adapty_ui_release(), function1, c6548fC, i & 112);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderAlignedElements$2(list, function1, interfaceC11202h112, i, i2);
    }

    public static final void renderFlatLayoutScreen(AdaptyUI.FlowConfiguration.Screen.Flat flat, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(flat, "screen");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1415119405);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = new C9271Ll1(0);
            c6548fC.m29358j0(m29325L);
        }
        InterfaceC12841r31 interfaceC12841r31 = (InterfaceC12841r31) m29325L;
        Object m29325L2 = c6548fC.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = new C9271Ll1(0);
            c6548fC.m29358j0(m29325L2);
        }
        InterfaceC12841r31 interfaceC12841r312 = (InterfaceC12841r31) m29325L2;
        C0250Dn c0250Dn = C14046yV0.f61192c;
        FillElement fillElement = AbstractC1783b.f20567c;
        Object m29325L3 = c6548fC.m29325L();
        if (m29325L3 == z81) {
            m29325L3 = AbstractC8323vk.m35193d(c6548fC);
        }
        AbstractC12602pe0.m33355c(AbstractC13019s81.m34114p(fillElement, (InterfaceC13004s31) m29325L3, null, false, null, ScreenLayoutsKt$renderFlatLayoutScreen$2.INSTANCE, 28), c0250Dn, FB1.m2147S(c6548fC, 1579257661, new ScreenLayoutsKt$renderFlatLayoutScreen$3(flat, function1, i, interfaceC12841r31, interfaceC12841r312)), c6548fC, 3120, 4);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderFlatLayoutScreen$4(flat, function1, i);
    }

    public static final void renderHeroLayoutScreen(AdaptyUI.FlowConfiguration.Screen.Hero hero, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(hero, "screen");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1556326477);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = new C9271Ll1(0);
            c6548fC.m29358j0(m29325L);
        }
        InterfaceC12841r31 interfaceC12841r31 = (InterfaceC12841r31) m29325L;
        Object m29325L2 = c6548fC.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = new C9271Ll1(0);
            c6548fC.m29358j0(m29325L2);
        }
        InterfaceC12841r31 interfaceC12841r312 = (InterfaceC12841r31) m29325L2;
        DimSpec heightSpec$adapty_ui_release = hero.getCover().getBaseProps().getHeightSpec$adapty_ui_release();
        DimSpec.Specified specified = heightSpec$adapty_ui_release instanceof DimSpec.Specified ? (DimSpec.Specified) heightSpec$adapty_ui_release : null;
        DimUnit value = specified != null ? specified.getValue() : null;
        c6548fC.m29338Z(856567444);
        C0432GV c0432gv = value != null ? new C0432GV(DimUnitKt.toExactDp(value, DimSpec.Axis.Y, c6548fC, 48)) : null;
        c6548fC.m29367p(false);
        float f = c0432gv != null ? c0432gv.f5027a : 0;
        C0250Dn c0250Dn = C14046yV0.f61192c;
        FillElement fillElement = AbstractC1783b.f20567c;
        Object m29325L3 = c6548fC.m29325L();
        if (m29325L3 == z81) {
            m29325L3 = AbstractC8323vk.m35193d(c6548fC);
        }
        AbstractC12602pe0.m33355c(AbstractC13019s81.m34114p(fillElement, (InterfaceC13004s31) m29325L3, null, false, null, ScreenLayoutsKt$renderHeroLayoutScreen$2.INSTANCE, 28), c0250Dn, FB1.m2147S(c6548fC, 1438050589, new ScreenLayoutsKt$renderHeroLayoutScreen$3(hero, function1, i, f, interfaceC12841r312, interfaceC12841r31)), c6548fC, 3120, 4);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderHeroLayoutScreen$4(hero, function1, i);
    }

    public static final void renderPlainLayoutScreen(AdaptyUI.FlowConfiguration.Screen.Plain plain, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        Function1 function12;
        AbstractC10379bz0.m10865q(plain, "screen");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1883751427);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(plain) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            function12 = function1;
        } else {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC);
            }
            InterfaceC11202h11 m34114p = AbstractC13019s81.m34114p(C10713e11.f43760a, (InterfaceC13004s31) m29325L, null, false, null, ScreenLayoutsKt$renderPlainLayoutScreen$2.INSTANCE, 28);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m34114p);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            TA1 ta1 = TA1.f14520b;
            int i3 = i2 & 112;
            int i4 = i3 | 8;
            function12 = function1;
            renderAlignedElements(plain.getBackgrounds$adapty_ui_release(), function12, ta1.m6960o(), c6548fC, i4, 0);
            ElementBaseKt.render(plain.getContent(), function12, c6548fC, i3);
            renderAlignedElements(plain.getOverlays$adapty_ui_release(), function12, ta1.m6960o(), c6548fC, i4, 0);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderPlainLayoutScreen$4(plain, function12, i);
    }

    public static final void renderScreen(String str, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(screenBundle, "screenBundle");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1305949872);
        AdaptyUI.FlowConfiguration.Screen screen = screenBundle.getScreens().get(str);
        if (screen instanceof AdaptyUI.FlowConfiguration.Screen.Plain) {
            c6548fC.m29338Z(-538631477);
            renderPlainLayoutScreen((AdaptyUI.FlowConfiguration.Screen.Plain) screen, function1, c6548fC, (i >> 3) & 112);
            c6548fC.m29367p(false);
        } else if (screen instanceof AdaptyUI.FlowConfiguration.Screen.Hero) {
            c6548fC.m29338Z(-538631374);
            renderHeroLayoutScreen((AdaptyUI.FlowConfiguration.Screen.Hero) screen, function1, c6548fC, ((i >> 3) & 112) | 8);
            c6548fC.m29367p(false);
        } else if (screen instanceof AdaptyUI.FlowConfiguration.Screen.Flat) {
            c6548fC.m29338Z(-538631272);
            renderFlatLayoutScreen((AdaptyUI.FlowConfiguration.Screen.Flat) screen, function1, c6548fC, ((i >> 3) & 112) | 8);
            c6548fC.m29367p(false);
        } else if (screen instanceof AdaptyUI.FlowConfiguration.Screen.Transparent) {
            c6548fC.m29338Z(-538631163);
            renderTransparentLayoutScreen((AdaptyUI.FlowConfiguration.Screen.Transparent) screen, function1, c6548fC, (i >> 3) & 112);
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29338Z(-538631064);
            c6548fC.m29367p(false);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderScreen$1(str, screenBundle, function1, i);
    }

    public static final void renderTransparentLayoutScreen(AdaptyUI.FlowConfiguration.Screen.Transparent transparent, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        Function1 function12 = function1;
        AbstractC10379bz0.m10865q(transparent, "screen");
        AbstractC10379bz0.m10865q(function12, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-142887181);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(transparent) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function12) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C0250Dn c0250Dn = C14046yV0.f61191b;
            FillElement fillElement = AbstractC1783b.f20567c;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, fillElement);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            TA1 ta1 = TA1.f14520b;
            C0250Dn c0250Dn2 = C14046yV0.f61198i;
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC);
            }
            InterfaceC11202h11 m34114p = AbstractC13019s81.m34114p(C10713e11.f43760a, (InterfaceC13004s31) m29325L, null, false, null, ScreenLayoutsKt$renderTransparentLayoutScreen$1$2.INSTANCE, 28);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn2);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m34114p);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode2))) {
                AbstractC0804Lz.m4602s(hashCode2, c6548fC, hashCode2, c0039Ab3);
            }
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            int i4 = i3 & 112;
            int i5 = i4 | 8;
            renderAlignedElements(transparent.getBackgrounds$adapty_ui_release(), function12, ta1.m6960o(), c6548fC, i5, 0);
            ElementBaseKt.render(transparent.getContent(), function12, c6548fC, i4);
            UIElement footer = transparent.getFooter();
            c6548fC.m29338Z(-1416261374);
            if (footer != null) {
                HN1 m34950N = AbstractC13426uh0.m34950N(c6548fC);
                int i6 = (i3 << 3) & 896;
                handleScrollCommand(m34950N, "footer", function1, true, c6548fC, i6 | 3120, 0);
                observeScrollValue(m34950N, transparent.getFooterScrollValue(), function1, true, c6548fC, i6 | 3136, 0);
                function12 = function1;
                c6548fC = c6548fC;
                AbstractC9028Gz0.m2871b(AbstractC8835Dj1.f2865a.mo1432a(null), FB1.m2147S(c6548fC, 1891419460, new ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1(m34950N, footer, function12, i3)), c6548fC, 56);
            }
            c6548fC.m29367p(false);
            renderAlignedElements(transparent.getOverlays$adapty_ui_release(), function12, ta1.m6960o(), c6548fC, i5, 0);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ScreenLayoutsKt$renderTransparentLayoutScreen$2(transparent, function12, i);
    }
}
