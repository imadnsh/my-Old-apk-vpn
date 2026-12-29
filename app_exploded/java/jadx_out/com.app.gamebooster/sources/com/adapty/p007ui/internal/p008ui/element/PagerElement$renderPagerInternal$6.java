package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.ZeroIntrinsicsModifier;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12602pe0;
import p000.AbstractC12819qw0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1655Yz;
import p000.AbstractC9917Xk1;
import p000.C0039Ab;
import p000.C0117Bn;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C10762eK0;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1734aA;
import p000.C6548fC;
import p000.C7560kq;
import p000.C7945qE;
import p000.C90;
import p000.C9808Vk0;
import p000.Cg2;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7495jq;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$6 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    final /* synthetic */ List<UIElement> $pages;
    final /* synthetic */ PagerElement this$0;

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
                iArr[VerticalAlign.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderPagerInternal$6(InterfaceC11202h11 interfaceC11202h11, int i, PagerElement pagerElement, AbstractC9917Xk1 abstractC9917Xk1, Function1 function1, List<? extends UIElement> list) {
        super(3);
        this.$modifier = interfaceC11202h11;
        this.$$dirty = i;
        this.this$0 = pagerElement;
        this.$pagerState = abstractC9917Xk1;
        this.$dispatch = function1;
        this.$pages = list;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC11202h11 interfaceC11202h11;
        C0117Bn c0117Bn = C14046yV0.f61204o;
        C0250Dn c0250Dn = C14046yV0.f61195f;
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
        boolean m33508c = C7945qE.m33508c(((C7560kq) interfaceC7495jq).f51178b);
        InterfaceC11202h11 interfaceC11202h112 = this.$modifier;
        PagerElement pagerElement = this.this$0;
        AbstractC9917Xk1 abstractC9917Xk1 = this.$pagerState;
        int i3 = this.$$dirty;
        Function1 function1 = this.$dispatch;
        List<UIElement> list = this.$pages;
        C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61203n, interfaceC1537XB, 0);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h112);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m8779a, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        if (m33508c) {
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            interfaceC11202h11 = new C10762eK0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
        } else {
            interfaceC11202h11 = C10713e11.f43760a;
        }
        InterfaceC11202h11 then = Cg2.m1307W(interfaceC11202h11, PagerElement$renderPagerInternal$6$1$viewportModifier$1.INSTANCE).then(ZeroIntrinsicsModifier.INSTANCE);
        int i4 = WhenMappings.$EnumSwitchMapping$0[pagerElement.getPagerIndicator().getVAlign().ordinal()];
        if (i4 == 1) {
            c6548fC2.m29338Z(-1743342586);
            pagerElement.renderHorizontalPagerIndicator(abstractC9917Xk1, pagerElement.getPagerIndicator(), new C9808Vk0(c0117Bn), interfaceC1537XB, ((i3 << 3) & 7168) | 64, 0);
            AbstractC12602pe0.m33355c(then, c0250Dn, FB1.m2147S(interfaceC1537XB, 191068990, new PagerElement$renderPagerInternal$6$1$1(pagerElement, abstractC9917Xk1, function1, list, i3)), interfaceC1537XB, 3120, 4);
            c6548fC2.m29367p(false);
        } else if (i4 != 2) {
            c6548fC2.m29338Z(-1743340652);
            c6548fC2.m29367p(false);
        } else {
            c6548fC2.m29338Z(-1743341611);
            AbstractC12602pe0.m33355c(then, c0250Dn, FB1.m2147S(interfaceC1537XB, -223774617, new PagerElement$renderPagerInternal$6$1$2(pagerElement, abstractC9917Xk1, function1, list, i3)), interfaceC1537XB, 3120, 4);
            pagerElement.renderHorizontalPagerIndicator(abstractC9917Xk1, pagerElement.getPagerIndicator(), new C9808Vk0(c0117Bn), interfaceC1537XB, ((i3 << 3) & 7168) | 64, 0);
            c6548fC2.m29367p(false);
        }
        c6548fC2.m29367p(true);
    }
}
