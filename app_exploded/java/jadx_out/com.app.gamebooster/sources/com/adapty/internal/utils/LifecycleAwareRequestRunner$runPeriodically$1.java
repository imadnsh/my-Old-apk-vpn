package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.LifecycleAwareRequestRunner", m28806f = "LifecycleAwareRequestRunner.kt", m28807l = {171, 175, 176}, m28808m = "runPeriodically")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LifecycleAwareRequestRunner$runPeriodically$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LifecycleAwareRequestRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleAwareRequestRunner$runPeriodically$1(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = lifecycleAwareRequestRunner;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object runPeriodically;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runPeriodically = this.this$0.runPeriodically(0L, null, null, this);
        return runPeriodically;
    }
}
