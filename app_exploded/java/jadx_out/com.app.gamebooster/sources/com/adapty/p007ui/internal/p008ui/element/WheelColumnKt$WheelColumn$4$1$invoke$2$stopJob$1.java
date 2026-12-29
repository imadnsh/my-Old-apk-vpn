package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C13866xM0;
import p000.C14031yN1;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.Z31;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1", m28806f = "WheelColumn.kt", m28807l = {152}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1 extends P32 implements Function2 {
    final /* synthetic */ C13866xM0 $listState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1(C13866xM0 c13866xM0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listState = c13866xM0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1(this.$listState, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13866xM0 c13866xM0 = this.$listState;
            this.label = 1;
            Object mo2272b = c13866xM0.mo2272b(Z31.f18970a, new C14031yN1(2, null), this);
            if (mo2272b != enumC1281TG) {
                mo2272b = ti2;
            }
            if (mo2272b == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return ti2;
    }
}
