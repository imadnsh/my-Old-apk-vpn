package com.adapty.internal.data.cloud;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$sendData$2", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT_VALUE, 96}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LA90;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnalyticsEventQueueDispatcher$sendData$2 extends P32 implements Function2 {
    final /* synthetic */ List<AnalyticsEvent> $filteredEvents;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventQueueDispatcher$sendData$2(List<AnalyticsEvent> list, AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$filteredEvents = list;
        this.this$0 = analyticsEventQueueDispatcher;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AnalyticsEventQueueDispatcher$sendData$2 analyticsEventQueueDispatcher$sendData$2 = new AnalyticsEventQueueDispatcher$sendData$2(this.$filteredEvents, this.this$0, interfaceC8489yF);
        analyticsEventQueueDispatcher$sendData$2.L$0 = obj;
        return analyticsEventQueueDispatcher$sendData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((AnalyticsEventQueueDispatcher$sendData$2) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        HttpClient httpClient;
        MainRequestFactory mainRequestFactory;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i == 1) {
                AbstractC13426uh0.m34954S(obj);
                return ti2;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        A90 a90 = (A90) this.L$0;
        if (this.$filteredEvents.isEmpty()) {
            this.label = 1;
            if (a90.emit(ti2, this) != enumC1281TG) {
                return ti2;
            }
        } else {
            httpClient = this.this$0.httpClient;
            mainRequestFactory = this.this$0.mainRequestFactory;
            httpClient.newCall(mainRequestFactory.sendAnalyticsEventsRequest(this.$filteredEvents), Ti2.class);
            this.label = 2;
            if (a90.emit(ti2, this) != enumC1281TG) {
                return ti2;
            }
        }
        return enumC1281TG;
    }
}
