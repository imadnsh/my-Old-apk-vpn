package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7718n7;
import p000.InterfaceC7869p7;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GridItem$toComposableInRow$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ InterfaceC11741kK1 $this_toComposableInRow;
    final /* synthetic */ GridItem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridItem$toComposableInRow$1(GridItem gridItem, InterfaceC11202h11 interfaceC11202h11, InterfaceC11741kK1 interfaceC11741kK1, Function1 function1) {
        super(2);
        this.this$0 = gridItem;
        this.$modifier = interfaceC11202h11;
        this.$this_toComposableInRow = interfaceC11741kK1;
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
        InterfaceC7718n7 composeVerticalAlignment = AlignKt.toComposeVerticalAlignment(this.this$0.getAlign());
        InterfaceC7869p7 composeAlignment = AlignKt.toComposeAlignment(this.this$0.getAlign());
        InterfaceC11202h11 then = this.$modifier.then(ElementBaseKt.explicitlyFillsRowHeight(this.this$0.getContent()) ? AbstractC1783b.m9424c(C10713e11.f43760a, 1.0f) : this.$this_toComposableInRow.mo691b(composeVerticalAlignment));
        GridItem gridItem = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC11741kK1 interfaceC11741kK1 = this.$this_toComposableInRow;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, composeAlignment);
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
        gridItem.provideOverflowAnchors((gridItem.getBaseProps().getWidthSpec$adapty_ui_release() == null && gridItem.getBaseProps().getWeight$adapty_ui_release() == null) ? false : true, ElementBaseKt.explicitlyFillsRowHeight(gridItem.getContent()), FB1.m2147S(interfaceC1537XB, 1870937209, new GridItem$toComposableInRow$1$1$1(gridItem, function1, interfaceC11741kK1)), interfaceC1537XB, 384);
        c6548fC2.m29367p(true);
    }
}
