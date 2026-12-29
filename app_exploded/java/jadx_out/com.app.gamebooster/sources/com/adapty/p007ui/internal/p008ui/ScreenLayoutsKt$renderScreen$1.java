package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderScreen$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ String $key;
    final /* synthetic */ AdaptyUI.FlowConfiguration.ScreenBundle $screenBundle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderScreen$1(String str, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, Function1 function1, int i) {
        super(2);
        this.$key = str;
        this.$screenBundle = screenBundle;
        this.$dispatch = function1;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        ScreenLayoutsKt.renderScreen(this.$key, this.$screenBundle, this.$dispatch, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1));
    }
}
