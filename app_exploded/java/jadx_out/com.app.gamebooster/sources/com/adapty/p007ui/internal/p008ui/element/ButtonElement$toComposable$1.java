package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.PressFeedbackKt;
import com.adapty.p007ui.internal.p008ui.PropProvidersKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13100sh0;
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
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ButtonElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ ButtonElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.ButtonElement$toComposable$1$1 */
    public static final class C22721 extends EI0 implements Function2 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ InterfaceC13004s31 $interactionSource;
        final /* synthetic */ InterfaceC11202h11 $modifier;
        final /* synthetic */ OpacityProvider $opacityProvider;
        final /* synthetic */ NavigationEntry $screen;
        final /* synthetic */ ButtonElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22721(boolean z, InterfaceC11202h11 interfaceC11202h11, InterfaceC13004s31 interfaceC13004s31, OpacityProvider opacityProvider, Function1 function1, ButtonElement buttonElement, NavigationEntry navigationEntry) {
            super(2);
            this.$enabled = z;
            this.$modifier = interfaceC11202h11;
            this.$interactionSource = interfaceC13004s31;
            this.$opacityProvider = opacityProvider;
            this.$dispatch = function1;
            this.this$0 = buttonElement;
            this.$screen = navigationEntry;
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
            InterfaceC11202h11 then = PressFeedbackKt.buttonPressDim(C10713e11.f43760a, this.$interactionSource, interfaceC1537XB, 54).then(this.$enabled ? this.$modifier : AbstractC13100sh0.m34366n(this.$modifier, 0.4f));
            boolean z = ((Number) this.$opacityProvider.getAlpha().getValue()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.$enabled;
            InterfaceC13004s31 interfaceC13004s31 = this.$interactionSource;
            Function1 function1 = this.$dispatch;
            ButtonElement buttonElement = this.this$0;
            NavigationEntry navigationEntry = this.$screen;
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            boolean m29349f = c6548fC2.m29349f(function1) | c6548fC2.m29349f(buttonElement) | c6548fC2.m29349f(navigationEntry);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new ButtonElement$toComposable$1$1$1$1(function1, buttonElement, navigationEntry);
                c6548fC2.m29358j0(m29325L);
            }
            InterfaceC11202h11 m34114p = AbstractC13019s81.m34114p(then, interfaceC13004s31, null, z, null, (InterfaceC13254te0) m29325L, 24);
            ButtonElement buttonElement2 = this.this$0;
            Function1 function12 = this.$dispatch;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m34114p);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            AbstractC9028Gz0.m2871b(PropProvidersKt.getLocalOpacityProvider().mo1432a(null), FB1.m2147S(c6548fC2, -713136676, new ButtonElement$toComposable$1$1$2$1(buttonElement2, function12)), c6548fC2, 56);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonElement$toComposable$1(ButtonElement buttonElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = buttonElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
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
        OpacityProvider rememberOpacityProvider = PropProvidersKt.rememberOpacityProvider(this.this$0.getBaseProps(), interfaceC1537XB, 8);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        Object m29325L = c6548fC2.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = AbstractC8323vk.m35193d(c6548fC2);
        }
        boolean booleanValue = ((Boolean) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalUiEnabled())).booleanValue();
        AbstractC9028Gz0.m2871b(PropProvidersKt.getLocalOpacityProvider().mo1432a(rememberOpacityProvider), FB1.m2147S(c6548fC2, -1140020458, new C22721(booleanValue, this.$modifier, (InterfaceC13004s31) m29325L, rememberOpacityProvider, this.$dispatch, this.this$0, navigationEntry)), c6548fC2, 56);
    }
}
