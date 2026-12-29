package com.adapty.internal.data.cloud;

import com.adapty.internal.data.models.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsManager$trackSystemEvent$1", m28806f = "AnalyticsManager.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent;", "event", "LTi2;", "<anonymous>", "(Lcom/adapty/internal/data/models/AnalyticsEvent;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AnalyticsManager$trackSystemEvent$1 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AnalyticsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsManager$trackSystemEvent$1(AnalyticsManager analyticsManager, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = analyticsManager;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AnalyticsManager$trackSystemEvent$1 analyticsManager$trackSystemEvent$1 = new AnalyticsManager$trackSystemEvent$1(this.this$0, interfaceC8489yF);
        analyticsManager$trackSystemEvent$1.L$0 = obj;
        return analyticsManager$trackSystemEvent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AnalyticsEvent analyticsEvent, InterfaceC8489yF interfaceC8489yF) {
        return ((AnalyticsManager$trackSystemEvent$1) create(analyticsEvent, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        AnalyticsEvent analyticsEvent = (AnalyticsEvent) this.L$0;
        analyticsEventQueueDispatcher = this.this$0.eventQueueDispatcher;
        analyticsEventQueueDispatcher.addToQueue(analyticsEvent);
        return Ti2.f14964a;
    }
}
