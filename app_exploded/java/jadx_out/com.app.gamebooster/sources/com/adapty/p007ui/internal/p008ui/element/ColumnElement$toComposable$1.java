package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.ZeroIntrinsicsModifier;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.MainAxisBehaviour;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12602pe0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1655Yz;
import p000.C0039Ab;
import p000.C0432GV;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1734aA;
import p000.C6415dA;
import p000.C6548fC;
import p000.C7560kq;
import p000.C7945qE;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC0719Kh;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7495jq;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ColumnElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ ColumnElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.ColumnElement$toComposable$1$1 */
    public static final class C22731 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC0719Kh $verticalArrangement;
        final /* synthetic */ ColumnElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22731(InterfaceC0719Kh interfaceC0719Kh, ColumnElement columnElement, Function1 function1) {
            super(3);
            this.$verticalArrangement = interfaceC0719Kh;
            this.this$0 = columnElement;
            this.$dispatch = function1;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
            if ((i & 14) == 0) {
                i |= ((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2;
            }
            if ((i & 91) == 18) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            boolean z = C7945qE.m33512g(((C7560kq) interfaceC7495jq).f51178b) != Integer.MAX_VALUE;
            InterfaceC11202h11 m9424c = AbstractC1783b.m9424c(AbstractC1783b.m9425d(C10713e11.f43760a, 1.0f), 1.0f);
            InterfaceC0719Kh interfaceC0719Kh = this.$verticalArrangement;
            ColumnElement columnElement = this.this$0;
            Function1 function1 = this.$dispatch;
            C1734aA m8779a = AbstractC1655Yz.m8779a(interfaceC0719Kh, C14046yV0.f61203n, interfaceC1537XB, 0);
            int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m9424c);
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
            for (GridItem gridItem : columnElement.getItems$adapty_ui_release()) {
                ElementBaseKt.withActiveAnimations(gridItem, function1, FB1.m2147S(interfaceC1537XB, -107861239, new ColumnElement$toComposable$1$1$1$1$1(gridItem, z, C6415dA.f43183a, 6, function1)), interfaceC1537XB, 384);
            }
            c6548fC2.m29367p(true);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MainAxisBehaviour.values().length];
            try {
                iArr[MainAxisBehaviour.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MainAxisBehaviour.HUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColumnElement$toComposable$1(ColumnElement columnElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = columnElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 allowVerticalOverflow;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        Float spacing = this.this$0.getSpacing();
        C0432GV c0432gv = spacing != null ? new C0432GV(spacing.floatValue()) : null;
        MainAxisBehaviour height = this.this$0.getHeight();
        if (height == null) {
            height = MainAxisBehaviour.FILL;
        }
        InterfaceC0719Kh m4472g = c0432gv != null ? AbstractC0785Lh.m4472g(c0432gv.f5027a) : AbstractC0785Lh.f8813c;
        int i2 = WhenMappings.$EnumSwitchMapping$0[height.ordinal()];
        if (i2 == 1) {
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29338Z(2144834958);
            AbstractC12602pe0.m33355c(AbstractC1783b.m9424c(AbstractC1783b.m9425d(C10713e11.f43760a, 1.0f), 1.0f).then(this.$modifier).then(ZeroIntrinsicsModifier.INSTANCE), null, FB1.m2147S(c6548fC2, -552113372, new C22731(m4472g, this.this$0, this.$dispatch)), c6548fC2, 3072, 6);
            c6548fC2.m29367p(false);
            return;
        }
        if (i2 != 2) {
            C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
            c6548fC3.m29338Z(2144837597);
            c6548fC3.m29367p(false);
            return;
        }
        C6548fC c6548fC4 = (C6548fC) interfaceC1537XB;
        c6548fC4.m29338Z(2144836637);
        List<GridItem> items$adapty_ui_release = this.this$0.getItems$adapty_ui_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items$adapty_ui_release) {
            if (((GridItem) obj).getBaseProps().getWeight$adapty_ui_release() == null) {
                arrayList.add(obj);
            }
        }
        c6548fC4.m29338Z(2144836774);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((GridItem) it.next()).getBaseProps().getHeightSpec$adapty_ui_release() instanceof DimSpec.FillMax) {
                    allowVerticalOverflow = this.$modifier;
                    break;
                }
            }
        }
        allowVerticalOverflow = ModifierKt.allowVerticalOverflow(this.$modifier, c6548fC4, 0);
        c6548fC4.m29367p(false);
        Function1 function1 = this.$dispatch;
        C1734aA m8779a = AbstractC1655Yz.m8779a(m4472g, C14046yV0.f61203n, c6548fC4, 0);
        int hashCode = Long.hashCode(c6548fC4.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC4.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC4, allowVerticalOverflow);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC4.m29344c0();
        if (c6548fC4.f44762S) {
            c6548fC4.m29359k(c1081qc);
        } else {
            c6548fC4.m29364m0();
        }
        C90.m1074Z(c6548fC4, m8779a, C1276TB.f14537f);
        C90.m1074Z(c6548fC4, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC4.f44762S || !AbstractC10379bz0.m10859k(c6548fC4.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC4, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC4, m34941E, C1276TB.f14535d);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            GridItem gridItem = (GridItem) it2.next();
            ElementBaseKt.withActiveAnimations(gridItem, function1, FB1.m2147S(c6548fC4, -1064064100, new ColumnElement$toComposable$1$2$1$1(gridItem, function1)), c6548fC4, 384);
        }
        c6548fC4.m29367p(true);
        c6548fC4.m29367p(false);
    }
}
