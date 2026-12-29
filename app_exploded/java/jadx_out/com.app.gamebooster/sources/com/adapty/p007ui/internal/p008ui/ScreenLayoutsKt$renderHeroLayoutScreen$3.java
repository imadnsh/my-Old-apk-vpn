package com.adapty.p007ui.internal.p008ui;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnitKt;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC1277TC;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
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
import p000.C7560kq;
import p000.C7945qE;
import p000.C8352wB;
import p000.C90;
import p000.C9271Ll1;
import p000.EI0;
import p000.FB1;
import p000.HN1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC12841r31;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.InterfaceC7495jq;
import p000.InterfaceC9040He0;
import p000.TA1;
import p000.Ti2;
import p000.Z81;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderHeroLayoutScreen$3 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ float $coverHeight;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;
    final /* synthetic */ InterfaceC12841r31 $measuredFooterHeightPxState;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Screen.Hero $screen;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$renderHeroLayoutScreen$3$2 */
    public static final class C22692 extends EI0 implements Function2 {
        final /* synthetic */ Function2 $renderScrollColumn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22692(Function2 function2) {
            super(2);
            this.$renderScrollColumn = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            if ((i & 11) == 2) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            this.$renderScrollColumn.invoke(interfaceC1537XB, 6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderHeroLayoutScreen$3(AdaptyUI.FlowConfiguration.Screen.Hero hero, Function1 function1, int i, float f, InterfaceC12841r31 interfaceC12841r31, InterfaceC12841r31 interfaceC12841r312) {
        super(3);
        this.$screen = hero;
        this.$dispatch = function1;
        this.$$dirty = i;
        this.$coverHeight = f;
        this.$measuredFooterHeightPxState = interfaceC12841r31;
        this.$measuredContentHeightPxState = interfaceC12841r312;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        boolean declaresScreenMinHeight;
        InterfaceC1537XB interfaceC1537XB2;
        boolean z;
        AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
        if ((i & 14) == 0) {
            i2 = i | (((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        List<OverlayItem> backgrounds$adapty_ui_release = this.$screen.getBackgrounds$adapty_ui_release();
        Function1 function1 = this.$dispatch;
        long j = ((C7560kq) interfaceC7495jq).f51178b;
        TA1 ta1 = TA1.f14520b;
        ScreenLayoutsKt.renderAlignedElements(backgrounds$adapty_ui_release, function1, ta1.m6960o(), interfaceC1537XB, (this.$$dirty & 112) | 8, 0);
        C0250Dn c0250Dn = C14046yV0.f61195f;
        C10713e11 c10713e11 = C10713e11.f43760a;
        InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(AbstractC1783b.m9425d(c10713e11, 1.0f), this.$coverHeight);
        AdaptyUI.FlowConfiguration.Screen.Hero hero = this.$screen;
        Function1 function12 = this.$dispatch;
        int i3 = this.$$dirty;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m9426e);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        ElementBaseKt.render(hero.getCover().getContent(), function12, interfaceC1537XB, i3 & 112);
        c6548fC2.m29367p(true);
        int m33512g = C7945qE.m33512g(j);
        ContentWrapper contentWrapper = this.$screen.getContentWrapper();
        Offset offset = contentWrapper.getOffset();
        DimUnit y = offset != null ? offset.getY() : null;
        c6548fC2.m29338Z(1968417404);
        C0432GV c0432gv = y == null ? null : new C0432GV(DimUnitKt.toExactDp(y, DimSpec.Axis.Y, interfaceC1537XB, 48));
        c6548fC2.m29367p(false);
        float f = c0432gv != null ? c0432gv.f5027a : 0;
        float f2 = this.$coverHeight;
        boolean m29349f = c6548fC2.m29349f(new C0432GV(f2));
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f || m29325L == z81) {
            float f3 = f2 + f;
            float f4 = 0;
            if (f3 < f4) {
                f3 = f4;
            }
            m29325L = new C0432GV(f3);
            c6548fC2.m29358j0(m29325L);
        }
        float f5 = ((C0432GV) m29325L).f5027a;
        Offset offset2 = contentWrapper.getOffset();
        if (offset2 != null) {
            offset2.setConsumed(true);
        }
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h);
        declaresScreenMinHeight = ScreenLayoutsKt.declaresScreenMinHeight(contentWrapper.getContent());
        HN1 m34950N = AbstractC13426uh0.m34950N(interfaceC1537XB);
        ScreenLayoutsKt.handleScrollCommand(m34950N, "content", this.$dispatch, false, interfaceC1537XB, ((this.$$dirty << 3) & 896) | 48, 8);
        ScreenLayoutsKt.observeScrollValue(m34950N, this.$screen.getContentScrollValue(), this.$dispatch, false, interfaceC1537XB, ((this.$$dirty << 3) & 896) | 64, 8);
        BaseProps wrapperProps = contentWrapper.getWrapperProps();
        C8352wB m2147S = FB1.m2147S(interfaceC1537XB, -2056366518, new ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1(contentWrapper, m34950N, f5, interfaceC2015cR, wrapperProps, m33512g, this.$measuredFooterHeightPxState, declaresScreenMinHeight, this.$measuredContentHeightPxState, this.$dispatch, this.$$dirty));
        if (wrapperProps != null) {
            c6548fC2.m29338Z(1968421669);
            ElementBaseKt.withActiveAnimations(wrapperProps, this.$dispatch, FB1.m2147S(interfaceC1537XB, -70640776, new C22692(m2147S)), interfaceC1537XB, (this.$$dirty & 112) | 392);
            c6548fC2.m29367p(false);
        } else {
            c6548fC2.m29338Z(1968421768);
            m2147S.invoke(interfaceC1537XB, 6);
            c6548fC2.m29367p(false);
        }
        UIElement footer = this.$screen.getFooter();
        c6548fC2.m29338Z(1968421837);
        if (footer == null) {
            interfaceC1537XB2 = interfaceC1537XB;
            z = false;
        } else {
            InterfaceC12841r31 interfaceC12841r31 = this.$measuredFooterHeightPxState;
            Function1 function13 = this.$dispatch;
            int i4 = this.$$dirty;
            AdaptyUI.FlowConfiguration.Screen.Hero hero2 = this.$screen;
            boolean m29349f2 = c6548fC2.m29349f(interfaceC12841r31);
            Object m29325L2 = c6548fC2.m29325L();
            if (m29349f2 || m29325L2 == z81) {
                m29325L2 = new ScreenLayoutsKt$renderHeroLayoutScreen$3$3$footerSizeProbe$1$1(interfaceC12841r31);
                c6548fC2.m29358j0(m29325L2);
            }
            InterfaceC11202h11 m2165o0 = FB1.m2165o0(c10713e11, (Function1) m29325L2);
            int m4510h = ((C9271Ll1) interfaceC12841r31).m4510h();
            if (m4510h <= 0 || m4510h < C7945qE.m33512g(j)) {
                interfaceC1537XB2 = interfaceC1537XB;
                z = false;
                c6548fC2.m29338Z(-477343582);
                ElementBaseKt.render(footer, function13, ModifierKt.fillWithBaseParams(ta1.m6959e(C14046yV0.f61198i).then(m2165o0), footer, interfaceC1537XB2, 0), interfaceC1537XB2, i4 & 112);
                c6548fC2.m29367p(false);
            } else {
                c6548fC2.m29338Z(-477344496);
                HN1 m34950N2 = AbstractC13426uh0.m34950N(interfaceC1537XB);
                int i5 = (i4 << 3) & 896;
                ScreenLayoutsKt.handleScrollCommand(m34950N2, "footer", function13, false, interfaceC1537XB, i5 | 48, 8);
                ScreenLayoutsKt.observeScrollValue(m34950N2, hero2.getFooterScrollValue(), function13, false, interfaceC1537XB, i5 | 64, 8);
                interfaceC1537XB2 = interfaceC1537XB;
                AbstractC9028Gz0.m2871b(AbstractC8835Dj1.f2865a.mo1432a(null), FB1.m2147S(interfaceC1537XB2, -1229051544, new ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1(interfaceC7495jq, m34950N2, footer, function13, m2165o0, i4)), interfaceC1537XB2, 56);
                z = false;
                c6548fC2.m29367p(false);
            }
        }
        c6548fC2.m29367p(z);
        ScreenLayoutsKt.renderAlignedElements(this.$screen.getOverlays$adapty_ui_release(), this.$dispatch, ta1.m6960o(), interfaceC1537XB2, (this.$$dirty & 112) | 8, 0);
    }
}
