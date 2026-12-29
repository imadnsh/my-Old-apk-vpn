package com.adapty.p007ui.internal.p008ui;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC1655Yz;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C1276TB;
import p000.C1734aA;
import p000.C6548fC;
import p000.C90;
import p000.C9271Ll1;
import p000.EI0;
import p000.FB1;
import p000.HN1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12841r31;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.InterfaceC7495jq;
import p000.InterfaceC7587l7;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderFlatLayoutScreen$3 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;
    final /* synthetic */ InterfaceC12841r31 $measuredFooterHeightPxState;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Screen.Flat $screen;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$renderFlatLayoutScreen$3$1 */
    public static final class C22681 extends EI0 implements Function2 {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ boolean $contentFillsViewport;
        final /* synthetic */ HN1 $contentScrollState;
        final /* synthetic */ ContentWrapper $contentWrapper;
        final /* synthetic */ InterfaceC2015cR $density;
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;
        final /* synthetic */ InterfaceC12841r31 $measuredFooterHeightPxState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22681(boolean z, ContentWrapper contentWrapper, HN1 hn1, InterfaceC12841r31 interfaceC12841r31, Function1 function1, int i, InterfaceC12841r31 interfaceC12841r312, InterfaceC2015cR interfaceC2015cR) {
            super(2);
            this.$contentFillsViewport = z;
            this.$contentWrapper = contentWrapper;
            this.$contentScrollState = hn1;
            this.$measuredContentHeightPxState = interfaceC12841r31;
            this.$dispatch = function1;
            this.$$dirty = i;
            this.$measuredFooterHeightPxState = interfaceC12841r312;
            this.$density = interfaceC2015cR;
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
            boolean z = this.$contentFillsViewport;
            C10713e11 c10713e11 = C10713e11.f43760a;
            if (!z) {
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                c6548fC2.m29338Z(-1180024373);
                InterfaceC7587l7 composeHorizontalAlignment = AlignKt.toComposeHorizontalAlignment(this.$contentWrapper.getContentAlign());
                InterfaceC11202h11 m34957V = AbstractC13426uh0.m34957V(C10987fk0.m29542P(AbstractC1783b.m9425d(c10713e11, 1.0f)), this.$contentScrollState, 14);
                ContentWrapper contentWrapper = this.$contentWrapper;
                Function1 function1 = this.$dispatch;
                int i2 = this.$$dirty;
                InterfaceC12841r31 interfaceC12841r31 = this.$measuredFooterHeightPxState;
                InterfaceC2015cR interfaceC2015cR = this.$density;
                C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, composeHorizontalAlignment, c6548fC2, 0);
                int hashCode = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m34957V);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m8779a, C1276TB.f14537f);
                C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
                C0039Ab c0039Ab = C1276TB.f14538g;
                if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                    AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
                }
                C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
                ElementBaseKt.withActiveAnimations(contentWrapper.getContent(), function1, FB1.m2147S(c6548fC2, 866734746, new ScreenLayoutsKt$renderFlatLayoutScreen$3$1$2$1(contentWrapper, function1, i2)), c6548fC2, (i2 & 112) | 384);
                int m4510h = ((C9271Ll1) interfaceC12841r31).m4510h();
                if (m4510h > 0) {
                    AbstractC9028Gz0.m2892q(c6548fC2, AbstractC1783b.m9426e(c10713e11, interfaceC2015cR.mo1651X(m4510h)));
                }
                c6548fC2.m29367p(true);
                c6548fC2.m29367p(false);
                return;
            }
            C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
            c6548fC3.m29338Z(-1180026159);
            InterfaceC7587l7 composeHorizontalAlignment2 = AlignKt.toComposeHorizontalAlignment(this.$contentWrapper.getContentAlign());
            InterfaceC11202h11 m34957V2 = AbstractC13426uh0.m34957V(C10987fk0.m29542P(AbstractC1783b.m9425d(c10713e11, 1.0f)), this.$contentScrollState, 14);
            InterfaceC12841r31 interfaceC12841r312 = this.$measuredContentHeightPxState;
            ContentWrapper contentWrapper2 = this.$contentWrapper;
            Function1 function12 = this.$dispatch;
            int i3 = this.$$dirty;
            InterfaceC12841r31 interfaceC12841r313 = this.$measuredFooterHeightPxState;
            InterfaceC2015cR interfaceC2015cR2 = this.$density;
            C1734aA m8779a2 = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, composeHorizontalAlignment2, c6548fC3, 0);
            int hashCode2 = Long.hashCode(c6548fC3.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC3.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC3, m34957V2);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc2 = C1276TB.f14533b;
            c6548fC3.m29344c0();
            if (c6548fC3.f44762S) {
                c6548fC3.m29359k(c1081qc2);
            } else {
                c6548fC3.m29364m0();
            }
            C90.m1074Z(c6548fC3, m8779a2, C1276TB.f14537f);
            C90.m1074Z(c6548fC3, m29361l2, C1276TB.f14536e);
            C0039Ab c0039Ab2 = C1276TB.f14538g;
            if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode2))) {
                AbstractC0804Lz.m4602s(hashCode2, c6548fC3, hashCode2, c0039Ab2);
            }
            C90.m1074Z(c6548fC3, m34941E2, C1276TB.f14535d);
            C9271Ll1 c9271Ll1 = (C9271Ll1) interfaceC12841r312;
            ElementBaseKt.withActiveAnimations(contentWrapper2.getContent(), function12, FB1.m2147S(c6548fC3, -1834840765, new ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1(contentWrapper2, function12, c9271Ll1, c9271Ll1.m4510h(), interfaceC2015cR2, i3)), c6548fC3, (i3 & 112) | 384);
            int m4510h2 = ((C9271Ll1) interfaceC12841r313).m4510h();
            if (m4510h2 > 0) {
                AbstractC9028Gz0.m2892q(c6548fC3, AbstractC1783b.m9426e(c10713e11, interfaceC2015cR2.mo1651X(m4510h2)));
            }
            c6548fC3.m29367p(true);
            c6548fC3.m29367p(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderFlatLayoutScreen$3(AdaptyUI.FlowConfiguration.Screen.Flat flat, Function1 function1, int i, InterfaceC12841r31 interfaceC12841r31, InterfaceC12841r31 interfaceC12841r312) {
        super(3);
        this.$screen = flat;
        this.$dispatch = function1;
        this.$$dirty = i;
        this.$measuredContentHeightPxState = interfaceC12841r31;
        this.$measuredFooterHeightPxState = interfaceC12841r312;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e9, code lost:
    
        if (r15 == p000.C1472WB.f16785a) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC7495jq r25, p000.InterfaceC1537XB r26, int r27) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ScreenLayoutsKt$renderFlatLayoutScreen$3.invoke(jq, XB, int):void");
    }
}
