package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0492HP;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12519p42;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C1081QC;
import p000.C11701k42;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8604zz;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ToggleElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ ToggleElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleElement$toComposable$1(ToggleElement toggleElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = toggleElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        AdaptyUI.FlowConfiguration.Asset.Composite composite;
        AdaptyUI.FlowConfiguration.Asset.Color color;
        AdaptyUI.FlowConfiguration.Asset.Color color2;
        boolean z;
        Boolean bool;
        C11701k42 m3129m;
        int i2 = 2;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(interfaceC1537XB, 0);
        VisualValue color3 = this.this$0.getColor();
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29338Z(-1909120037);
        Z81 z81 = C1472WB.f16785a;
        AdaptyUI.FlowConfiguration.Asset asset = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (color3 == null) {
            composite = null;
        } else {
            String m4591h = AbstractC0804Lz.m4591h(c6548fC2, 903680242, color3, c6548fC2, 0);
            if (m4591h != null) {
                Iterator<T> it = color3.getOrderedTypes().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (((Boolean) ((VisualValue.Type) obj).getCondition().invoke(m4591h)).booleanValue()) {
                            break;
                        }
                    }
                }
                VisualValue.Type type = (VisualValue.Type) obj;
                int i3 = type == null ? -1 : AssetKt.WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i3 == 1) {
                    c6548fC2.m29338Z(778861027);
                    boolean m29349f = c6548fC2.m29349f(m4591h);
                    Object m29325L = c6548fC2.m29325L();
                    if (m29349f || m29325L == z81) {
                        AdaptyUI.FlowConfiguration.Asset.Composite composite2 = new AdaptyUI.FlowConfiguration.Asset.Composite(new AdaptyUI.FlowConfiguration.Asset.Color(ColorKt.parseColorInt(m4591h), objArr4 == true ? 1 : 0, i2, objArr3 == true ? 1 : 0), objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                        m29325L = composite2.getMain() instanceof AdaptyUI.FlowConfiguration.Asset.Color ? composite2 : null;
                        c6548fC2.m29358j0(m29325L);
                    }
                    composite = (AdaptyUI.FlowConfiguration.Asset.Composite) m29325L;
                    c6548fC2.m29367p(false);
                } else if (i3 != 2) {
                    c6548fC2.m29338Z(-1625105397);
                    c6548fC2.m29367p(false);
                } else {
                    Map m4598o = AbstractC0804Lz.m4598o(c6548fC2, 778861199, c6548fC2, 0, -1200797525);
                    AdaptyUI.FlowConfiguration.Asset asset2 = UtilsKt.getAsset(m4598o, m4591h, true, c6548fC2, 392);
                    if (asset2 != null) {
                        if (!(asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                            asset2 = null;
                        }
                        color = (AdaptyUI.FlowConfiguration.Asset.Color) asset2;
                    } else {
                        color = null;
                    }
                    AdaptyUI.FlowConfiguration.Asset asset3 = UtilsKt.getAsset(m4598o, m4591h, false, c6548fC2, 392);
                    if (asset3 != null) {
                        if (!(asset3 instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                            asset3 = null;
                        }
                        color2 = (AdaptyUI.FlowConfiguration.Asset.Color) asset3;
                    } else {
                        color2 = null;
                    }
                    composite = (color == null || color2 == null) ? color2 != null ? new AdaptyUI.FlowConfiguration.Asset.Composite(color2, asset, i2, objArr5 == true ? 1 : 0) : null : new AdaptyUI.FlowConfiguration.Asset.Composite(color, color2);
                    c6548fC2.m29367p(false);
                    c6548fC2.m29367p(false);
                }
                c6548fC2.m29367p(false);
            }
            composite = null;
            c6548fC2.m29367p(false);
        }
        c6548fC2.m29367p(false);
        if (composite != null) {
            c6548fC2.m29338Z(-1909119970);
            long color4 = ShapeKt.toComposeFill((AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color>) composite).getColor();
            z = true;
            bool = null;
            m3129m = AbstractC0492HP.m3131o(0L, color4, 0L, 0L, 0L, C8604zz.m36408b(0.4f, color4), c6548fC2, 65021);
            c6548fC2 = c6548fC2;
            c6548fC2.m29367p(false);
        } else {
            z = true;
            bool = null;
            c6548fC2.m29338Z(-1909119727);
            m3129m = AbstractC0492HP.m3129m(c6548fC2);
            c6548fC2.m29367p(false);
        }
        C11701k42 c11701k42 = m3129m;
        InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(C10713e11.f43760a, 1.0f);
        C0250Dn c0250Dn = C14046yV0.f61196g;
        ToggleElement toggleElement = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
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
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        Object obj2 = StateHandlerKt.get(resolveState, toggleElement.getValue(), c6548fC2, 64);
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : bool;
        boolean booleanValue = bool2 != null ? bool2.booleanValue() : false;
        boolean booleanValue2 = ((Boolean) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalUiEnabled())).booleanValue();
        boolean m29349f2 = c6548fC2.m29349f(function1) | c6548fC2.m29349f(toggleElement) | c6548fC2.m29349f(navigationEntry);
        Object m29325L2 = c6548fC2.m29325L();
        if (m29349f2 || m29325L2 == z81) {
            m29325L2 = new ToggleElement$toComposable$1$1$1$1(function1, toggleElement, navigationEntry);
            c6548fC2.m29358j0(m29325L2);
        }
        AbstractC12519p42.m33138a(booleanValue, (Function1) m29325L2, interfaceC11202h11, booleanValue2, c11701k42, c6548fC2, 0);
        c6548fC2.m29367p(z);
    }
}
