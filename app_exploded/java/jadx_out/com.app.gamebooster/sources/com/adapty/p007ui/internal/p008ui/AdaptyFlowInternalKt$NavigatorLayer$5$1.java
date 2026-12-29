package com.adapty.p007ui.internal.p008ui;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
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
import p000.InterfaceC7869p7;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$NavigatorLayer$5$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ AdaptyUI.FlowConfiguration.NavigatorConfig $config;
    final /* synthetic */ InterfaceC11202h11 $contentAnimModifier;
    final /* synthetic */ Function1 $dispatch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$NavigatorLayer$5$1(InterfaceC11202h11 interfaceC11202h11, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig, Function1 function1, int i) {
        super(2);
        this.$contentAnimModifier = interfaceC11202h11;
        this.$config = navigatorConfig;
        this.$dispatch = function1;
        this.$$dirty = i;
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
        InterfaceC11202h11 interfaceC11202h11 = this.$contentAnimModifier;
        AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = this.$config;
        Function1 function1 = this.$dispatch;
        int i2 = this.$$dirty;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h11);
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
        ElementBaseKt.render(navigatorConfig.getContent(), function1, interfaceC1537XB, i2 & 112);
        c6548fC2.m29367p(true);
        List<OverlayItem> overlays = this.$config.getOverlays();
        Function1 function12 = this.$dispatch;
        int i3 = this.$$dirty;
        for (OverlayItem overlayItem : overlays) {
            InterfaceC7869p7 composeAlignment = AlignKt.toComposeAlignment(overlayItem.getAlign$adapty_ui_release());
            FillElement fillElement = AbstractC1783b.f20567c;
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, composeAlignment);
            int m33931y2 = AbstractC12937rh0.m33931y(interfaceC1537XB);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(interfaceC1537XB, fillElement);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc2 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc2);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m10735d2, C1276TB.f14537f);
            C90.m1074Z(interfaceC1537XB, m29361l2, C1276TB.f14536e);
            C0039Ab c0039Ab2 = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y2))) {
                AbstractC0804Lz.m4602s(m33931y2, c6548fC2, m33931y2, c0039Ab2);
            }
            C90.m1074Z(interfaceC1537XB, m34941E2, C1276TB.f14535d);
            ElementBaseKt.render(overlayItem.getContent$adapty_ui_release(), function12, interfaceC1537XB, i3 & 112);
            c6548fC2.m29367p(true);
        }
    }
}
