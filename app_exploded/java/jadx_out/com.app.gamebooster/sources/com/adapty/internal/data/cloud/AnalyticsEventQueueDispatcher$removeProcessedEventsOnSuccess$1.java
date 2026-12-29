package com.adapty.internal.data.cloud;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m28808m = "removeProcessedEventsOnSuccess")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = analyticsEventQueueDispatcher;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object removeProcessedEventsOnSuccess;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        removeProcessedEventsOnSuccess = this.this$0.removeProcessedEventsOnSuccess(null, false, this);
        return removeProcessedEventsOnSuccess;
    }
}
