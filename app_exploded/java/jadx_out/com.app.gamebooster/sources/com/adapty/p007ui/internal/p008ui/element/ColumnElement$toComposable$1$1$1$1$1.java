package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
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
import p000.InterfaceC1934bA;
import p000.InterfaceC7869p7;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ColumnElement$toComposable$1$1$1$1$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $heightBounded;
    final /* synthetic */ GridItem $item;
    final /* synthetic */ InterfaceC1934bA $this_Column;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColumnElement$toComposable$1$1$1$1$1(GridItem gridItem, boolean z, InterfaceC1934bA interfaceC1934bA, int i, Function1 function1) {
        super(2);
        this.$item = gridItem;
        this.$heightBounded = z;
        this.$this_Column = interfaceC1934bA;
        this.$$changed = i;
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
        InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(ModifierKt.fillWithBaseParams(C10713e11.f43760a, this.$item, interfaceC1537XB, 6), 1.0f);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29338Z(1768391753);
        if (this.$heightBounded) {
            m9425d = ElementBaseKt.fillModifierWithScopedParams(this.$this_Column, this.$item, m9425d, c6548fC2, this.$$changed & 14);
        } else if (this.$item.getBaseProps().getWeight$adapty_ui_release() != null) {
            m9425d = AbstractC1783b.m9426e(m9425d, 0);
        }
        c6548fC2.m29367p(false);
        InterfaceC7869p7 composeAlignment = AlignKt.toComposeAlignment(this.$item.getAlign());
        GridItem gridItem = this.$item;
        Function1 function1 = this.$dispatch;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, composeAlignment);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m9425d);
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
        ElementBaseKt.render(gridItem.getContent(), function1, c6548fC2, 0);
        c6548fC2.m29367p(true);
    }
}
