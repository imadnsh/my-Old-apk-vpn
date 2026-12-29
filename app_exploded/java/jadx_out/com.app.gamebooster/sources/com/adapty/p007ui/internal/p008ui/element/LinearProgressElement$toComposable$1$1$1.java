package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.FB1;
import p000.InterfaceC12023m31;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.LinearProgressElement$toComposable$1$1$1", m28806f = "LinearProgressElement.kt", m28807l = {Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LinearProgressElement$toComposable$1$1$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC12023m31 $prevRaw$delegate;
    final /* synthetic */ float $rawValue;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ boolean $skipAnimation;
    int label;
    final /* synthetic */ LinearProgressElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearProgressElement$toComposable$1$1$1(float f, LinearProgressElement linearProgressElement, boolean z, Function1 function1, NavigationEntry navigationEntry, InterfaceC12023m31 interfaceC12023m31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$rawValue = f;
        this.this$0 = linearProgressElement;
        this.$skipAnimation = z;
        this.$dispatch = function1;
        this.$screen = navigationEntry;
        this.$prevRaw$delegate = interfaceC12023m31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new LinearProgressElement$toComposable$1$1$1(this.$rawValue, this.this$0, this.$skipAnimation, this.$dispatch, this.$screen, this.$prevRaw$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((LinearProgressElement$toComposable$1$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        float invoke$lambda$1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            float f = this.$rawValue;
            invoke$lambda$1 = LinearProgressElement$toComposable$1.invoke$lambda$1(this.$prevRaw$delegate);
            if (f != invoke$lambda$1) {
                LinearProgressElement$toComposable$1.invoke$lambda$2(this.$prevRaw$delegate, this.$rawValue);
                if (!this.this$0.getActions$adapty_ui_release().isEmpty()) {
                    long durationMillis = this.$skipAnimation ? 0L : this.this$0.getDurationMillis();
                    this.label = 1;
                    if (FB1.m2152Y(durationMillis, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        this.$dispatch.invoke(new Message.ActionsRequested(this.this$0.getActions$adapty_ui_release(), this.$screen));
        return Ti2.f14964a;
    }
}
