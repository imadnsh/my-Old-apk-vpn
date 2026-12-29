package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC0868Mz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0737Kz;
import p000.C10297bW1;
import p000.C10713e11;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C1986bz;
import p000.C6548fC;
import p000.C8604zz;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.IK1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.SJ1;
import p000.TJ1;
import p000.Ti2;
import p000.YV1;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SliderElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ SliderElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.SliderElement$toComposable$1$2 */
    public static final class C22972 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ long $thumbColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22972(long j) {
            super(3);
            this.$thumbColor = j;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((C10297bW1) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(C10297bW1 c10297bW1, InterfaceC1537XB interfaceC1537XB, int i) {
            float f;
            float f2;
            AbstractC10379bz0.m10865q(c10297bW1, "it");
            if ((i & 81) == 16) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            C10713e11 c10713e11 = C10713e11.f43760a;
            f = SliderElementKt.ThumbSize;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, f);
            f2 = SliderElementKt.ThumbElevation;
            SJ1 sj1 = TJ1.f14627a;
            AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(IK1.m3498w0(m9433l, f2, sj1), this.$thumbColor, sj1), interfaceC1537XB, 0);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.SliderElement$toComposable$1$3 */
    public static final class C22983 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ long $activeTrackColor;
        final /* synthetic */ float $fraction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22983(float f, long j) {
            super(3);
            this.$fraction = f;
            this.$activeTrackColor = j;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((C10297bW1) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(C10297bW1 c10297bW1, InterfaceC1537XB interfaceC1537XB, int i) {
            float f;
            float f2;
            long j;
            float f3;
            AbstractC10379bz0.m10865q(c10297bW1, "it");
            if ((i & 81) == 16) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            f = SliderElementKt.TrackHeight;
            InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(m9425d, f);
            float f4 = this.$fraction;
            long j2 = this.$activeTrackColor;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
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
            InterfaceC11202h11 m9425d2 = AbstractC1783b.m9425d(c10713e11, 1.0f);
            f2 = SliderElementKt.TrackHeight;
            InterfaceC11202h11 m9426e2 = AbstractC1783b.m9426e(m9425d2, f2);
            j = SliderElementKt.InactiveTrackColor;
            SJ1 sj1 = TJ1.f14627a;
            AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(m9426e2, j, sj1), interfaceC1537XB, 0);
            InterfaceC11202h11 m9425d3 = AbstractC1783b.m9425d(c10713e11, f4);
            f3 = SliderElementKt.TrackHeight;
            AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC1783b.m9426e(m9425d3, f3), j2, sj1), interfaceC1537XB, 0);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderElement$toComposable$1(SliderElement sliderElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = sliderElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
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
        StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(interfaceC1537XB, 0);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        boolean booleanValue = ((Boolean) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalUiEnabled())).booleanValue();
        Float jsFloat = StateHandlerKt.toJsFloat(StateHandlerKt.get(resolveState, this.this$0.getValue(), c6548fC2, 64));
        float m29585q = C10987fk0.m29585q(jsFloat != null ? jsFloat.floatValue() : this.this$0.getMin(), this.this$0.getMin(), this.this$0.getMax());
        long j = ((C0737Kz) c6548fC2.m29357j(AbstractC0868Mz.f9806a)).f8327a;
        if (!booleanValue) {
            j = C8604zz.m36408b(0.4f, j);
        }
        long m36408b = booleanValue ? C8604zz.f62150c : C8604zz.m36408b(0.4f, C8604zz.f62150c);
        float max = this.this$0.getMax();
        float min = this.this$0.getMin();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (max > min) {
            f = C10987fk0.m29585q((m29585q - this.this$0.getMin()) / (this.this$0.getMax() - this.this$0.getMin()), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        }
        C1986bz c1986bz = new C1986bz(this.this$0.getMin(), this.this$0.getMax());
        int steps = this.this$0.getSteps();
        Function1 function1 = this.$dispatch;
        SliderElement sliderElement = this.this$0;
        boolean m29349f = c6548fC2.m29349f(function1) | c6548fC2.m29349f(sliderElement) | c6548fC2.m29349f(navigationEntry);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new SliderElement$toComposable$1$1$1(function1, sliderElement, navigationEntry);
            c6548fC2.m29358j0(m29325L);
        }
        YV1.m8628a(m29585q, (Function1) m29325L, this.$modifier, booleanValue, null, null, steps, FB1.m2147S(c6548fC2, 9921906, new C22972(m36408b)), FB1.m2147S(c6548fC2, 711856499, new C22983(f, j)), c1986bz, c6548fC2, 905969664, 112);
    }
}
