package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.NavigatorAnimationsKt;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.ScreenTransition;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcher;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcherKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C1081QC;
import p000.C10862ew2;
import p000.C10950fW1;
import p000.C12372oB0;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.EnumC10270bJ0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7869p7;
import p000.Ti2;
import p000.Uv2;
import p000.V31;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenHolderElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenHolderElement$toComposable$1(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    private static final NavigationEntry invoke$lambda$1(V31 v31) {
        return (NavigationEntry) v31.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry invoke$lambda$4(V31 v31) {
        return (NavigationEntry) v31.getValue();
    }

    private static final boolean invoke$lambda$7(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$8(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [p7] */
    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        C0250Dn c0250Dn;
        V31 v31;
        boolean z;
        List<Pair> m7483R;
        boolean shouldPlayTransition;
        C0250Dn c0250Dn2 = C14046yV0.f61191b;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalNavigatorEntry());
        AdaptyUI.FlowConfiguration.ScreenBundle screenBundle = (AdaptyUI.FlowConfiguration.ScreenBundle) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenBundle());
        AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = (AdaptyUI.FlowConfiguration.NavigatorConfig) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalNavigatorConfig());
        ?? r4 = (InterfaceC7869p7) c6548fC2.m29357j(AlignKt.getLocalContentAlignment());
        EventDispatcher eventDispatcher = (EventDispatcher) c6548fC2.m29357j(EventDispatcherKt.getLocalEventDispatcher());
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = AbstractC11621je0.m31648I(null);
            c6548fC2.m29358j0(m29325L);
        }
        V31 v312 = (V31) m29325L;
        Object m29325L2 = c6548fC2.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = AbstractC11621je0.m31648I(navigationEntry);
            c6548fC2.m29358j0(m29325L2);
        }
        V31 v313 = (V31) m29325L2;
        Object m29325L3 = c6548fC2.m29325L();
        if (m29325L3 == z81) {
            m29325L3 = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC2.m29358j0(m29325L3);
        }
        V31 v314 = (V31) m29325L3;
        if (!AbstractC10379bz0.m10859k(navigationEntry.getScreenInstanceId(), invoke$lambda$4(v313).getScreenInstanceId())) {
            v312.setValue(invoke$lambda$4(v313));
            shouldPlayTransition = ScreenHolderElementKt.shouldPlayTransition(invoke$lambda$4(v313), navigationEntry, navigatorConfig);
            invoke$lambda$8(v314, shouldPlayTransition);
            v313.setValue(navigationEntry);
        }
        boolean z2 = c6548fC2.m29357j(AbstractC1277TC.f14557n) == EnumC10270bJ0.f21743b;
        String transitionId = invoke$lambda$4(v313).getTransitionId();
        ScreenTransition screenTransition = (transitionId == null || navigatorConfig == null) ? null : (ScreenTransition) UtilsKt.getRtlAware(navigatorConfig.getTransitions(), transitionId, z2);
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        Function1 function1 = this.$dispatch;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn2);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, interfaceC11202h11);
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
        if (!invoke$lambda$7(v314) || screenTransition == null || invoke$lambda$1(v312) == null) {
            c0250Dn = c0250Dn2;
            v31 = v313;
            z = false;
            c6548fC2.m29338Z(715194021);
            invoke$lambda$8(v314, false);
            NavigationEntry invoke$lambda$1 = invoke$lambda$1(v312);
            if (invoke$lambda$1 != null) {
                String screenInstanceId = invoke$lambda$4(v31).getScreenInstanceId();
                ScreenHolderElement$toComposable$1$1$2 screenHolderElement$toComposable$1$1$2 = new ScreenHolderElement$toComposable$1$1$2(eventDispatcher, invoke$lambda$1, navigatorConfig, screenBundle, v31, function1, v312, null);
                function1 = function1;
                v31 = v31;
                AbstractC9028Gz0.m2883h(c6548fC2, screenInstanceId, screenHolderElement$toComposable$1$1$2);
            }
            c6548fC2.m29367p(false);
        } else {
            c6548fC2.m29338Z(715190687);
            v31 = v313;
            c0250Dn = c0250Dn2;
            z = false;
            AbstractC9028Gz0.m2883h(c6548fC2, invoke$lambda$4(v313).getScreenInstanceId(), new ScreenHolderElement$toComposable$1$1$1(invoke$lambda$1(v312), eventDispatcher, navigatorConfig, screenBundle, Math.max(NavigatorAnimationsKt.totalDurationMillis(screenTransition.getOutgoing()), NavigatorAnimationsKt.totalDurationMillis(screenTransition.getIncoming())), v31, function1, v314, v312, null));
            c6548fC2.m29367p(false);
        }
        boolean z3 = (!invoke$lambda$7(v314) || screenTransition == null || invoke$lambda$1(v312) == null) ? z : true;
        c6548fC2.m29338Z(-1458450635);
        if (z3) {
            AbstractC10379bz0.m10862n(screenTransition);
            float f = screenTransition.isIncomingOnTop() ? 0.0f : 1.0f;
            float f2 = screenTransition.isIncomingOnTop() ? 1.0f : 0.0f;
            NavigationEntry invoke$lambda$12 = invoke$lambda$1(v312);
            AbstractC10379bz0.m10862n(invoke$lambda$12);
            FillElement fillElement = AbstractC1783b.f20567c;
            m7483R = Uv2.m7484S(new Pair(invoke$lambda$12, NavigatorAnimationsKt.applyAnimations(fillElement.then(new C10862ew2(f)), screenTransition.getOutgoing(), c6548fC2, 64)), new Pair(invoke$lambda$4(v31), NavigatorAnimationsKt.applyAnimations(fillElement.then(new C10862ew2(f2)), screenTransition.getIncoming(), c6548fC2, 64)));
        } else {
            m7483R = Uv2.m7483R(new Pair(invoke$lambda$4(v31), C10713e11.f43760a));
        }
        c6548fC2.m29367p(z);
        for (Pair pair : m7483R) {
            NavigationEntry navigationEntry2 = (NavigationEntry) pair.f51157a;
            InterfaceC11202h11 interfaceC11202h112 = (InterfaceC11202h11) pair.f51158b;
            String screenInstanceId2 = navigationEntry2.getScreenInstanceId();
            Long valueOf = Long.valueOf(navigationEntry2.getEpoch());
            C10950fW1 c10950fW1 = c6548fC2.f44750G;
            int i2 = c10950fW1.f45019g;
            Object m29921z = AbstractC11188gw2.m29921z(i2 < c10950fW1.f45020h ? c10950fW1.m29466p(i2, c10950fW1.f45014b) : null, screenInstanceId2, valueOf);
            if (m29921z == null) {
                m29921z = new C12372oB0(screenInstanceId2, valueOf);
            }
            c6548fC2.m29334V(715198099, m29921z);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(z, z3 ? r4 : c0250Dn);
            int hashCode2 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, interfaceC11202h112);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc2 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc2);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d2, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l2, C1276TB.f14536e);
            C0039Ab c0039Ab2 = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode2))) {
                AbstractC0804Lz.m4602s(hashCode2, c6548fC2, hashCode2, c0039Ab2);
            }
            C90.m1074Z(c6548fC2, m34941E2, C1276TB.f14535d);
            AbstractC9028Gz0.m2871b(CompositionLocalUtilsKt.getLocalScreenInstance().mo1432a(navigationEntry2), FB1.m2147S(c6548fC2, 621685309, new ScreenHolderElement$toComposable$1$1$3$1(navigationEntry2, screenBundle, function1)), c6548fC2, 56);
            c6548fC2.m29367p(true);
            c6548fC2.m29367p(z);
        }
        c6548fC2.m29367p(true);
    }
}
