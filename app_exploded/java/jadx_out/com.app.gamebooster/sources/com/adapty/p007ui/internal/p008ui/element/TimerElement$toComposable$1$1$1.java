package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.store.TimerSetCommand;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.FB1;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC13982y31;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.TimerElement$toComposable$1$1$1", m28806f = "TimerElement.kt", m28807l = {81}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElement$toComposable$1$1$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ InterfaceC10548d02 $tickIntervalMs$delegate;
    final /* synthetic */ TimerSetCommand $timerCommand;
    final /* synthetic */ InterfaceC13982y31 $timerMillis$delegate;
    long J$0;
    int label;
    final /* synthetic */ TimerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerElement$toComposable$1$1$1(TimerSetCommand timerSetCommand, Function1 function1, TimerElement timerElement, NavigationEntry navigationEntry, InterfaceC13982y31 interfaceC13982y31, InterfaceC10548d02 interfaceC10548d02, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$timerCommand = timerSetCommand;
        this.$dispatch = function1;
        this.this$0 = timerElement;
        this.$screen = navigationEntry;
        this.$timerMillis$delegate = interfaceC13982y31;
        this.$tickIntervalMs$delegate = interfaceC10548d02;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new TimerElement$toComposable$1$1$1(this.$timerCommand, this.$dispatch, this.this$0, this.$screen, this.$timerMillis$delegate, this.$tickIntervalMs$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((TimerElement$toComposable$1$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        long endAtSeconds;
        long currentTimeMillis;
        long invoke$lambda$3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            TimerSetCommand timerSetCommand = this.$timerCommand;
            if (timerSetCommand == null) {
                return ti2;
            }
            endAtSeconds = timerSetCommand.getEndAtSeconds() * 1000;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            endAtSeconds = this.J$0;
            AbstractC13426uh0.m34954S(obj);
        }
        do {
            currentTimeMillis = endAtSeconds - System.currentTimeMillis();
            if (currentTimeMillis < 0) {
                currentTimeMillis = 0;
            }
            TimerElement$toComposable$1.invoke$lambda$6(this.$timerMillis$delegate, currentTimeMillis);
            if (currentTimeMillis == 0) {
                this.$dispatch.invoke(new Message.TimerCompleted(this.this$0.getId(), this.this$0.getActions$adapty_ui_release(), this.$screen));
                return ti2;
            }
            invoke$lambda$3 = TimerElement$toComposable$1.invoke$lambda$3(this.$tickIntervalMs$delegate);
            this.J$0 = endAtSeconds;
            this.label = 1;
        } while (FB1.m2152Y((currentTimeMillis % invoke$lambda$3) + 1, this) != enumC1281TG);
        return enumC1281TG;
    }
}
