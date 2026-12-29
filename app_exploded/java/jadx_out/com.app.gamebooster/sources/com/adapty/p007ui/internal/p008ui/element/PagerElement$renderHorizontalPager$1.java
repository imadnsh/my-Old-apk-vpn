package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C0432GV;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC9094Ie0;
import p000.InterfaceC9269Lk1;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderHorizontalPager$1 extends EI0 implements InterfaceC9094Ie0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ C0432GV $pageHeight;
    final /* synthetic */ float $pageWidth;
    final /* synthetic */ List<UIElement> $pages;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderHorizontalPager$1(C0432GV c0432gv, float f, List<? extends UIElement> list, Function1 function1, int i) {
        super(4);
        this.$pageHeight = c0432gv;
        this.$pageWidth = f;
        this.$pages = list;
        this.$dispatch = function1;
        this.$$dirty = i;
    }

    @Override // p000.InterfaceC9094Ie0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((InterfaceC9269Lk1) obj, ((Number) obj2).intValue(), (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC9269Lk1 interfaceC9269Lk1, int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        AbstractC10379bz0.m10865q(interfaceC9269Lk1, "$this$HorizontalPager");
        C0432GV c0432gv = this.$pageHeight;
        C10713e11 c10713e11 = C10713e11.f43760a;
        InterfaceC11202h11 m9426e = c0432gv != null ? AbstractC1783b.m9426e(AbstractC1783b.m9437p(c10713e11, this.$pageWidth), this.$pageHeight.f5027a) : AbstractC1783b.m9437p(c10713e11, this.$pageWidth);
        C0250Dn c0250Dn = C14046yV0.f61195f;
        List<UIElement> list = this.$pages;
        Function1 function1 = this.$dispatch;
        int i3 = this.$$dirty;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m9426e);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC.m29344c0();
        if (c6548fC.f44762S) {
            c6548fC.m29359k(c1081qc);
        } else {
            c6548fC.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        ElementBaseKt.render(list.get(i), function1, interfaceC1537XB, (i3 >> 9) & 112);
        c6548fC.m29367p(true);
    }
}
