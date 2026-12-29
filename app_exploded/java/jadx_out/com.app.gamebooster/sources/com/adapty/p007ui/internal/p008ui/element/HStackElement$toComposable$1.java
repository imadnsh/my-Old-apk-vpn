package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpecKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11415iK1;
import p000.AbstractC13426uh0;
import p000.C0039Ab;
import p000.C0432GV;
import p000.C10713e11;
import p000.C1081QC;
import p000.C11578jK1;
import p000.C12067mK1;
import p000.C1276TB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC0573Ih;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7718n7;
import p000.Ti2;
import p000.V81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HStackElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ HStackElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HStackElement$toComposable$1(HStackElement hStackElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = hStackElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 interfaceC11202h11;
        boolean z;
        InterfaceC0573Ih interfaceC0573Ih;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        Float spacing = this.this$0.getSpacing();
        C0432GV c0432gv = spacing != null ? new C0432GV(spacing.floatValue()) : null;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29338Z(-1807044179);
        List<? extends UIElement> content = this.this$0.getContent();
        if (!(content instanceof Collection) || !content.isEmpty()) {
            for (UIElement uIElement : content) {
                BaseProps layoutRelevantPropsResolved = uIElement.layoutRelevantPropsResolved(c6548fC2, 0);
                if ((layoutRelevantPropsResolved.getWidthSpec$adapty_ui_release() instanceof DimSpec.FillMax) || layoutRelevantPropsResolved.getWidthSpec$adapty_ui_release() == null || layoutRelevantPropsResolved.getWeight$adapty_ui_release() != null || (uIElement instanceof SizeDrivenElement)) {
                    interfaceC11202h11 = this.$modifier;
                    break;
                }
            }
        }
        interfaceC11202h11 = ModifierKt.allowHorizontalOverflow(this.$modifier, c6548fC2, 0);
        c6548fC2.m29367p(false);
        List<? extends UIElement> content2 = this.this$0.getContent();
        if (!(content2 instanceof Collection) || !content2.isEmpty()) {
            Iterator<T> it = content2.iterator();
            while (it.hasNext()) {
                if (ElementBaseKt.isVerticallyFlexible((UIElement) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        c6548fC2.m29338Z(-1807043689);
        InterfaceC11202h11 interfaceC11202h112 = C10713e11.f43760a;
        if (z) {
            c6548fC2.m29338Z(-1807043603);
            boolean booleanValue = ((Boolean) c6548fC2.m29357j(DimSpecKt.getLocalParentImposesHeight())).booleanValue();
            c6548fC2.m29367p(false);
            interfaceC11202h112 = booleanValue ? ModifierKt.fillBoundedHeightOrIntrinsic(interfaceC11202h112) : ModifierKt.intrinsicHeightOrHug(interfaceC11202h112);
        }
        c6548fC2.m29367p(false);
        if (c0432gv != null) {
            V81 v81 = AbstractC0785Lh.f8811a;
            interfaceC0573Ih = AbstractC0785Lh.m4472g(c0432gv.f5027a);
        } else {
            interfaceC0573Ih = AbstractC0785Lh.f8811a;
        }
        InterfaceC7718n7 composeAlignment = AlignKt.toComposeAlignment(this.this$0.getAlign());
        InterfaceC11202h11 then = interfaceC11202h112.then(interfaceC11202h11);
        HStackElement hStackElement = this.this$0;
        Function1 function1 = this.$dispatch;
        C11578jK1 m30281a = AbstractC11415iK1.m30281a(interfaceC0573Ih, composeAlignment, c6548fC2, 0);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, then);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(c6548fC2, m30281a, C1276TB.f14537f);
        C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
        for (UIElement uIElement2 : hStackElement.getContent()) {
            ElementBaseKt.withActiveAnimations(uIElement2, function1, FB1.m2147S(c6548fC2, -1092887756, new HStackElement$toComposable$1$1$1$1(uIElement2, C12067mK1.f52348a, function1, 6, z)), c6548fC2, 384);
        }
        c6548fC2.m29367p(true);
    }
}
