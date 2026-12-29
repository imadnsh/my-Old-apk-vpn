package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.store.AlertDialogState;
import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.adapty.p007ui.internal.utils.InsetWrapperKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC12602pe0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.V31;
import p000.Z81;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1 extends EI0 implements Function2 {
    final /* synthetic */ V31 $insetsFallback$delegate;
    final /* synthetic */ UserArgs $userArgs;
    final /* synthetic */ AdaptyUI.FlowConfiguration $viewConfig;
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1(FlowViewModel flowViewModel, V31 v31, AdaptyUI.FlowConfiguration flowConfiguration, UserArgs userArgs) {
        super(2);
        this.$viewModel = flowViewModel;
        this.$insetsFallback$delegate = v31;
        this.$viewConfig = flowConfiguration;
        this.$userArgs = userArgs;
    }

    private static final boolean invoke$lambda$5$lambda$1(InterfaceC10548d02 interfaceC10548d02) {
        return ((Boolean) interfaceC10548d02.getValue()).booleanValue();
    }

    private static final AlertDialogState invoke$lambda$5$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return (AlertDialogState) interfaceC10548d02.getValue();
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
        InsetWrapper insets = InsetWrapperKt.getInsets(interfaceC1537XB, 0);
        FlowViewModel flowViewModel = this.$viewModel;
        V31 v31 = this.$insetsFallback$delegate;
        AdaptyUI.FlowConfiguration flowConfiguration = this.$viewConfig;
        UserArgs userArgs = this.$userArgs;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, C10713e11.f43760a);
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
        AbstractC12602pe0.m33355c(null, null, FB1.m2147S(interfaceC1537XB, 432598275, new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1(insets, flowViewModel, v31, flowConfiguration, userArgs)), interfaceC1537XB, 3072, 7);
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = AbstractC11621je0.m31691t(new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$isLoading$2$1(flowViewModel));
            c6548fC2.m29358j0(m29325L);
        }
        c6548fC2.m29338Z(2118245822);
        if (invoke$lambda$5$lambda$1((InterfaceC10548d02) m29325L)) {
            LoadingKt.Loading(null, interfaceC1537XB, 0, 1);
        }
        c6548fC2.m29367p(false);
        Object m29325L2 = c6548fC2.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = AbstractC11621je0.m31691t(new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$alertDialogState$2$1(flowViewModel));
            c6548fC2.m29358j0(m29325L2);
        }
        AlertDialogState invoke$lambda$5$lambda$3 = invoke$lambda$5$lambda$3((InterfaceC10548d02) m29325L2);
        if (invoke$lambda$5$lambda$3 != null) {
            AdaptyFlowInternalKt.AlertDialogHost(invoke$lambda$5$lambda$3, new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$2$1(flowViewModel, invoke$lambda$5$lambda$3), interfaceC1537XB, 8);
        }
        c6548fC2.m29367p(true);
    }
}
