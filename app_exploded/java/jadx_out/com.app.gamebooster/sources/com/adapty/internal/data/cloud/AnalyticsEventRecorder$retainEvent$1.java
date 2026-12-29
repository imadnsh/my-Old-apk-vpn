package com.adapty.internal.data.cloud;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventRecorder", m28806f = "AnalyticsEventRecorder.kt", m28807l = {119}, m28808m = "retainEvent")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AnalyticsEventRecorder$retainEvent$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AnalyticsEventRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventRecorder$retainEvent$1(AnalyticsEventRecorder analyticsEventRecorder, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = analyticsEventRecorder;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object retainEvent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        retainEvent = this.this$0.retainEvent(null, this);
        return retainEvent;
    }
}
