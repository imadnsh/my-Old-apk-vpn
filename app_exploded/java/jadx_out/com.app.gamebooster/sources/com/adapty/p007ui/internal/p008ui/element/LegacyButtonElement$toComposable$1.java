package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.PressFeedbackKt;
import com.adapty.p007ui.internal.p008ui.PropProvidersKt;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC8323vk;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13004s31;
import p000.InterfaceC13119sn1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.TA1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyButtonElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ LegacyButtonElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.LegacyButtonElement$toComposable$1$1 */
    public static final class C22871 extends EI0 implements Function2 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC13004s31 $interactionSource;
        final /* synthetic */ UIElement $item;
        final /* synthetic */ InterfaceC11202h11 $modifier;
        final /* synthetic */ OpacityProvider $opacityProvider;
        final /* synthetic */ NavigationEntry $screen;
        final /* synthetic */ LegacyButtonElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22871(InterfaceC13004s31 interfaceC13004s31, InterfaceC11202h11 interfaceC11202h11, OpacityProvider opacityProvider, Function1 function1, LegacyButtonElement legacyButtonElement, NavigationEntry navigationEntry, UIElement uIElement) {
            super(2);
            this.$interactionSource = interfaceC13004s31;
            this.$modifier = interfaceC11202h11;
            this.$opacityProvider = opacityProvider;
            this.$dispatch = function1;
            this.this$0 = legacyButtonElement;
            this.$screen = navigationEntry;
            this.$item = uIElement;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            NavigationEntry navigationEntry;
            boolean z;
            if ((i & 11) == 2) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            InterfaceC11202h11 then = PressFeedbackKt.buttonPressDim(C10713e11.f43760a, this.$interactionSource, interfaceC1537XB, 54).then(this.$modifier);
            OpacityProvider opacityProvider = this.$opacityProvider;
            InterfaceC13004s31 interfaceC13004s31 = this.$interactionSource;
            Function1 function1 = this.$dispatch;
            LegacyButtonElement legacyButtonElement = this.this$0;
            NavigationEntry navigationEntry2 = this.$screen;
            UIElement uIElement = this.$item;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, then);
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
            TA1 ta1 = TA1.f14520b;
            AbstractC9028Gz0.m2871b(PropProvidersKt.getLocalOpacityProvider().mo1432a(null), FB1.m2147S(interfaceC1537XB, 1991932284, new LegacyButtonElement$toComposable$1$1$1$1(uIElement, function1)), interfaceC1537XB, 56);
            InterfaceC11202h11 m6960o = ta1.m6960o();
            if (((Number) opacityProvider.getAlpha().getValue()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                navigationEntry = navigationEntry2;
                z = true;
            } else {
                navigationEntry = navigationEntry2;
                z = false;
            }
            boolean m29349f = c6548fC2.m29349f(function1) | c6548fC2.m29349f(legacyButtonElement) | c6548fC2.m29349f(navigationEntry);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new LegacyButtonElement$toComposable$1$1$1$2$1(function1, legacyButtonElement, navigationEntry);
                c6548fC2.m29358j0(m29325L);
            }
            AbstractC1977bq.m10732a(AbstractC13019s81.m34114p(m6960o, interfaceC13004s31, null, z, null, (InterfaceC13254te0) m29325L, 24), interfaceC1537XB, 0);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyButtonElement$toComposable$1(LegacyButtonElement legacyButtonElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = legacyButtonElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        UIElement normal;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(interfaceC1537XB, 0);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29338Z(624823324);
        if (this.this$0.getSelected() == null || this.this$0.getIsSelected() == null) {
            normal = this.this$0.getNormal();
        } else {
            Object obj = StateHandlerKt.get(resolveState, this.this$0.getIsSelected(), c6548fC2, 64);
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            normal = bool != null ? bool.booleanValue() : false ? this.this$0.getSelected() : this.this$0.getNormal();
        }
        UIElement uIElement = normal;
        c6548fC2.m29367p(false);
        OpacityProvider rememberOpacityProvider = PropProvidersKt.rememberOpacityProvider(this.this$0.getBaseProps(), c6548fC2, 8);
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        Object m29325L = c6548fC2.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = AbstractC8323vk.m35193d(c6548fC2);
        }
        AbstractC9028Gz0.m2871b(PropProvidersKt.getLocalOpacityProvider().mo1432a(rememberOpacityProvider), FB1.m2147S(c6548fC2, 1387837366, new C22871((InterfaceC13004s31) m29325L, this.$modifier, rememberOpacityProvider, this.$dispatch, this.this$0, navigationEntry, uIElement)), c6548fC2, 56);
    }
}
