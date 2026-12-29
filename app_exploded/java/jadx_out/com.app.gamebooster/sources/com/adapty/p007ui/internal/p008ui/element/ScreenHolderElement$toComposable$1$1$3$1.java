package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.ScreenLayoutsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenHolderElement$toComposable$1$1$3$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;

    /* renamed from: $e */
    final /* synthetic */ NavigationEntry f22898$e;
    final /* synthetic */ AdaptyUI.FlowConfiguration.ScreenBundle $screenBundle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenHolderElement$toComposable$1$1$3$1(NavigationEntry navigationEntry, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, Function1 function1) {
        super(2);
        this.f22898$e = navigationEntry;
        this.$screenBundle = screenBundle;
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
        ScreenLayoutsKt.renderScreen(this.f22898$e.getScreenType(), this.$screenBundle, this.$dispatch, interfaceC1537XB, 64);
    }
}
