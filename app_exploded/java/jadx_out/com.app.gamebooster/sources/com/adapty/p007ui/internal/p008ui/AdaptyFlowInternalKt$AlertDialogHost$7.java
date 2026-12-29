package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.AlertDialogState;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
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
import p000.C10713e11;
import p000.C1081QC;
import p000.C11578jK1;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.U51;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AlertDialogHost$7 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ AlertDialogState $alert;
    final /* synthetic */ List<Message.JSCallback.ShowAlertDialog.AlertAction> $nonCancelActions;
    final /* synthetic */ Function1 $onResolved;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AlertDialogHost$7(AlertDialogState alertDialogState, Function1 function1, int i, List<Message.JSCallback.ShowAlertDialog.AlertAction> list) {
        super(2);
        this.$alert = alertDialogState;
        this.$onResolved = function1;
        this.$$dirty = i;
        this.$nonCancelActions = list;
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
        if (this.$alert.getActions().isEmpty()) {
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29338Z(2003385513);
            Function1 function1 = this.$onResolved;
            boolean m29349f = c6548fC2.m29349f(function1);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new AdaptyFlowInternalKt$AlertDialogHost$7$1$1(function1);
                c6548fC2.m29358j0(m29325L);
            }
            U51.m7247f((InterfaceC13254te0) m29325L, null, false, null, null, null, ComposableSingletons$AdaptyFlowInternalKt.INSTANCE.m36487getLambda1$adapty_ui_release(), c6548fC2, 805306368, 510);
            c6548fC2.m29367p(false);
            return;
        }
        C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
        c6548fC3.m29338Z(2003385698);
        List<Message.JSCallback.ShowAlertDialog.AlertAction> list = this.$nonCancelActions;
        Function1 function12 = this.$onResolved;
        int i2 = this.$$dirty;
        C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8811a, C14046yV0.f61200k, c6548fC3, 0);
        int hashCode = Long.hashCode(c6548fC3.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, C10713e11.f43760a);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC3.m29344c0();
        if (c6548fC3.f44762S) {
            c6548fC3.m29359k(c1081qc);
        } else {
            c6548fC3.m29364m0();
        }
        C90.m1074Z(c6548fC3, m30281a, C1276TB.f14537f);
        C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC3, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AdaptyFlowInternalKt.AlertActionButton((Message.JSCallback.ShowAlertDialog.AlertAction) it.next(), function12, c6548fC3, i2 & 112);
        }
        c6548fC3.m29367p(true);
        c6548fC3.m29367p(false);
    }
}
