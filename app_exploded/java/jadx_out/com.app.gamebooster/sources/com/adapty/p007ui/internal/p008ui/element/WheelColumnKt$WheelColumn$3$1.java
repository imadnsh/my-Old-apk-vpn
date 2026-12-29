package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C13866xM0;
import p000.EnumC1281TG;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$3$1", m28806f = "WheelColumn.kt", m28807l = {126}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$3$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC10548d02 $centeredIndex$delegate;
    final /* synthetic */ C13866xM0 $listState;
    final /* synthetic */ int $safeIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$3$1(C13866xM0 c13866xM0, int i, InterfaceC10548d02 interfaceC10548d02, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listState = c13866xM0;
        this.$safeIndex = i;
        this.$centeredIndex$delegate = interfaceC10548d02;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WheelColumnKt$WheelColumn$3$1(this.$listState, this.$safeIndex, this.$centeredIndex$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((WheelColumnKt$WheelColumn$3$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int WheelColumn_VED5Zb4$lambda$3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            if (!this.$listState.f60308i.mo2271a()) {
                WheelColumn_VED5Zb4$lambda$3 = WheelColumnKt.WheelColumn_VED5Zb4$lambda$3(this.$centeredIndex$delegate);
                int i2 = this.$safeIndex;
                if (WheelColumn_VED5Zb4$lambda$3 != i2) {
                    C13866xM0 c13866xM0 = this.$listState;
                    this.label = 1;
                    if (C13866xM0.m35740f(c13866xM0, i2, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
