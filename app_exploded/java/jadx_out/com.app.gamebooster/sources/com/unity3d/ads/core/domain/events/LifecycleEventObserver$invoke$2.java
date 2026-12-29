package com.unity3d.ads.core.domain.events;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2", m28806f = "LifecycleEventObserver.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_START_EVENT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION_VALUE, Sdk.SDKMetric.SDKMetricType.AD_CLOSED_BEFORE_IMPRESSION_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "isActive", "LTi2;", "<anonymous>", "(Z)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LifecycleEventObserver$invoke$2 extends P32 implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LifecycleEventObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleEventObserver$invoke$2(LifecycleEventObserver lifecycleEventObserver, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = lifecycleEventObserver;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        LifecycleEventObserver$invoke$2 lifecycleEventObserver$invoke$2 = new LifecycleEventObserver$invoke$2(this.this$0, interfaceC8489yF);
        lifecycleEventObserver$invoke$2.Z$0 = ((Boolean) obj).booleanValue();
        return lifecycleEventObserver$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (InterfaceC8489yF) obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x010b, code lost:
    
        if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r0, null, r2, r3, r1, null, r14, 17, null) != r9) goto L32;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return ((LifecycleEventObserver$invoke$2) create(Boolean.valueOf(z), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
