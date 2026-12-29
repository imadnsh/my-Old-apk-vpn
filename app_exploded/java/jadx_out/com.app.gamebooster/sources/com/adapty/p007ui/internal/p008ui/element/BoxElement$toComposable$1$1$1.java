package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7869p7;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BoxElement$toComposable$1$1$1 extends EI0 implements Function2 {
    final /* synthetic */ InterfaceC7869p7 $contentAlignment;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $escapeContentHeight;
    final /* synthetic */ BoxElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxElement$toComposable$1$1$1(boolean z, InterfaceC7869p7 interfaceC7869p7, BoxElement boxElement, Function1 function1) {
        super(2);
        this.$escapeContentHeight = z;
        this.$contentAlignment = interfaceC7869p7;
        this.this$0 = boxElement;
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
        if (!this.$escapeContentHeight) {
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29338Z(1580473634);
            ElementBaseKt.render(this.this$0.getContent(), this.$dispatch, c6548fC2, 0);
            c6548fC2.m29367p(false);
            return;
        }
        C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
        c6548fC3.m29338Z(1580473244);
        InterfaceC11202h11 m9439r = AbstractC1783b.m9439r(C10713e11.f43760a, AlignKt.toVerticalAlignmentOrCenter(this.$contentAlignment), true);
        InterfaceC7869p7 interfaceC7869p7 = this.$contentAlignment;
        BoxElement boxElement = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, interfaceC7869p7);
        int hashCode = Long.hashCode(c6548fC3.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m9439r);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC3.m29344c0();
        if (c6548fC3.f44762S) {
            c6548fC3.m29359k(c1081qc);
        } else {
            c6548fC3.m29364m0();
        }
        C90.m1074Z(c6548fC3, m10735d, C1276TB.f14537f);
        C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC3, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
        ElementBaseKt.render(boxElement.getContent(), function1, c6548fC3, 0);
        c6548fC3.m29367p(true);
        c6548fC3.m29367p(false);
    }
}
