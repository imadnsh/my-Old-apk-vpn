package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.FB1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1", m28806f = "EventHandlerSubscription.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.APP_BACKGROUND_DURING_AD_LOAD_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2321x52eadf4c extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $entry;
    final /* synthetic */ List<Action> $finishActions;
    final /* synthetic */ Long $totalMs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2321x52eadf4c(Long l, Function1 function1, List<Action> list, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$totalMs = l;
        this.$dispatch = function1;
        this.$finishActions = list;
        this.$entry = navigationEntry;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C2321x52eadf4c(this.$totalMs, this.$dispatch, this.$finishActions, this.$entry, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((C2321x52eadf4c) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            if (this.$totalMs.longValue() > 0) {
                long longValue = this.$totalMs.longValue();
                this.label = 1;
                if (FB1.m2152Y(longValue, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        Function1 function1 = this.$dispatch;
        List<Action> list = this.$finishActions;
        AbstractC10379bz0.m10862n(list);
        function1.invoke(new Message.ActionsRequested(list, this.$entry));
        return Ti2.f14964a;
    }
}
