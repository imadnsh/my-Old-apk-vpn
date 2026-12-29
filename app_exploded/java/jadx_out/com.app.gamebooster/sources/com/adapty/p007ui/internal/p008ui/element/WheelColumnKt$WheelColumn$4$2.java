package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC6490eM;
import p000.AbstractC9028Gz0;
import p000.AbstractC9087Ib0;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C1276TB;
import p000.C13506v72;
import p000.C13866xM0;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8352wB;
import p000.C8604zz;
import p000.C90;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC12725qM0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC9094Ie0;
import p000.J62;
import p000.OK0;
import p000.Ti2;
import p000.V82;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$4$2 extends EI0 implements Function1 {
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ C8604zz $backgroundColor;
    final /* synthetic */ AbstractC9087Ib0 $fontFamily;
    final /* synthetic */ long $fontSize;
    final /* synthetic */ int $halfVisible;
    final /* synthetic */ float $itemHeightDp;
    final /* synthetic */ float $itemHeightPx;
    final /* synthetic */ List<String> $labels;
    final /* synthetic */ C13866xM0 $listState;
    final /* synthetic */ long $selectedTextColor;
    final /* synthetic */ long $textColor;
    final /* synthetic */ C13506v72 $textDecoration;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$2$1 */
    public static final class C23181 extends EI0 implements InterfaceC9094Ie0 {
        final /* synthetic */ int $$dirty1;
        final /* synthetic */ C8604zz $backgroundColor;
        final /* synthetic */ AbstractC9087Ib0 $fontFamily;
        final /* synthetic */ long $fontSize;
        final /* synthetic */ int $halfVisible;
        final /* synthetic */ float $itemHeightDp;
        final /* synthetic */ float $itemHeightPx;
        final /* synthetic */ List<String> $labels;
        final /* synthetic */ C13866xM0 $listState;
        final /* synthetic */ long $selectedTextColor;
        final /* synthetic */ long $textColor;
        final /* synthetic */ C13506v72 $textDecoration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23181(C13866xM0 c13866xM0, float f, int i, float f2, List<String> list, C8604zz c8604zz, long j, long j2, long j3, AbstractC9087Ib0 abstractC9087Ib0, C13506v72 c13506v72, int i2) {
            super(4);
            this.$listState = c13866xM0;
            this.$itemHeightPx = f;
            this.$halfVisible = i;
            this.$itemHeightDp = f2;
            this.$labels = list;
            this.$backgroundColor = c8604zz;
            this.$selectedTextColor = j;
            this.$textColor = j2;
            this.$fontSize = j3;
            this.$fontFamily = abstractC9087Ib0;
            this.$textDecoration = c13506v72;
            this.$$dirty1 = i2;
        }

        @Override // p000.InterfaceC9094Ie0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((OK0) obj, ((Number) obj2).intValue(), (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(OK0 ok0, int i, InterfaceC1537XB interfaceC1537XB, int i2) {
            float lerpFloat;
            AbstractC10379bz0.m10865q(ok0, "$this$items");
            if ((((i2 & 112) == 0 ? i2 | (((C6548fC) interfaceC1537XB).m29345d(i) ? 32 : 16) : i2) & 721) == 144) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            float m4510h = i - ((this.$listState.f60304e.f61776c.m4510h() / this.$itemHeightPx) + this.$listState.f60304e.f61775b.m4510h());
            float abs = Math.abs(m4510h);
            int i3 = this.$halfVisible;
            if (i3 < 1) {
                i3 = 1;
            }
            float f = abs / i3;
            float radians = (float) Math.toRadians(50.0f);
            float f2 = -m4510h;
            int i4 = this.$halfVisible;
            if (i4 < 1) {
                i4 = 1;
            }
            float m29585q = C10987fk0.m29585q((f2 / i4) * 50.0f, -80.0f, 80.0f);
            float cos = (float) Math.cos(Math.toRadians(m29585q));
            int i5 = this.$halfVisible;
            if (i5 < 1) {
                i5 = 1;
            }
            float sin = (this.$halfVisible / radians) * ((float) Math.sin(Math.toRadians(C10987fk0.m29585q((m4510h / i5) * 50.0f, -85.0f, 85.0f))));
            float f3 = this.$itemHeightPx;
            float f4 = (sin * f3) - (m4510h * f3);
            lerpFloat = WheelColumnKt.lerpFloat(1.0f, 0.35f, f);
            float m29585q2 = C10987fk0.m29585q(lerpFloat, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            boolean z = abs < 0.5f;
            float f5 = this.$itemHeightDp;
            InterfaceC11202h11 interfaceC11202h11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(AbstractC1783b.m9426e(interfaceC11202h11, f5), 1.0f);
            Object[] objArr = {Float.valueOf(m29585q), Float.valueOf(f4), Float.valueOf(cos), Float.valueOf(m29585q2)};
            boolean z2 = false;
            for (int i6 = 0; i6 < 4; i6++) {
                z2 |= ((C6548fC) interfaceC1537XB).m29349f(objArr[i6]);
            }
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            Object m29325L = c6548fC2.m29325L();
            if (z2 || m29325L == C1472WB.f16785a) {
                m29325L = new WheelColumnKt$WheelColumn$4$2$1$1$1(m29585q, f4, cos, m29585q2);
                c6548fC2.m29358j0(m29325L);
            }
            InterfaceC11202h11 m1307W = Cg2.m1307W(m9425d, (Function1) m29325L);
            C0250Dn c0250Dn = C14046yV0.f61195f;
            List<String> list = this.$labels;
            C8604zz c8604zz = this.$backgroundColor;
            long j = this.$selectedTextColor;
            long j2 = this.$textColor;
            long j3 = this.$fontSize;
            AbstractC9087Ib0 abstractC9087Ib0 = this.$fontFamily;
            boolean z3 = z;
            C13506v72 c13506v72 = this.$textDecoration;
            int i7 = this.$$dirty1;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m1307W);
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
            String str = list.get(i);
            if (c8604zz != null) {
                interfaceC11202h11 = AbstractC9028Gz0.m2901z(interfaceC11202h11, c8604zz.f62156a, AbstractC6490eM.f44028d);
            }
            V82.m7584b(str, interfaceC11202h11, z3 ? j : j2, j3, abstractC9087Ib0, 0L, c13506v72, new J62(3), 0L, 0, false, 0, 0, null, c6548fC2, ((i7 >> 3) & 7168) | ((i7 << 9) & 3670016) | ((i7 << 24) & 234881024), 0, 130224);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$4$2(List<String> list, C13866xM0 c13866xM0, float f, int i, float f2, C8604zz c8604zz, long j, long j2, long j3, AbstractC9087Ib0 abstractC9087Ib0, C13506v72 c13506v72, int i2) {
        super(1);
        this.$labels = list;
        this.$listState = c13866xM0;
        this.$itemHeightPx = f;
        this.$halfVisible = i;
        this.$itemHeightDp = f2;
        this.$backgroundColor = c8604zz;
        this.$selectedTextColor = j;
        this.$textColor = j2;
        this.$fontSize = j3;
        this.$fontFamily = abstractC9087Ib0;
        this.$textDecoration = c13506v72;
        this.$$dirty1 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC12725qM0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC12725qM0 interfaceC12725qM0) {
        AbstractC10379bz0.m10865q(interfaceC12725qM0, "$this$LazyColumn");
        InterfaceC12725qM0.m33521n(interfaceC12725qM0, this.$labels.size(), new C8352wB(new C23181(this.$listState, this.$itemHeightPx, this.$halfVisible, this.$itemHeightDp, this.$labels, this.$backgroundColor, this.$selectedTextColor, this.$textColor, this.$fontSize, this.$fontFamily, this.$textDecoration, this.$$dirty1), true, -1445483907));
    }
}
