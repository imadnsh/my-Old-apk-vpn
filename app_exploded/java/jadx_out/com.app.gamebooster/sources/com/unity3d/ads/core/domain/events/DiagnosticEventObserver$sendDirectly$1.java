package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C12290nj2;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$sendDirectly$1", m28806f = "DiagnosticEventObserver.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DiagnosticEventObserver$sendDirectly$1 extends P32 implements Function2 {
    final /* synthetic */ C12290nj2 $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DiagnosticEventObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticEventObserver$sendDirectly$1(DiagnosticEventObserver diagnosticEventObserver, C12290nj2 c12290nj2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = diagnosticEventObserver;
        this.$request = c12290nj2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DiagnosticEventObserver$sendDirectly$1 diagnosticEventObserver$sendDirectly$1 = new DiagnosticEventObserver$sendDirectly$1(this.this$0, this.$request, interfaceC8489yF);
        diagnosticEventObserver$sendDirectly$1.L$0 = obj;
        return diagnosticEventObserver$sendDirectly$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DiagnosticEventObserver$sendDirectly$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        UniversalRequestEventSender universalRequestEventSender;
        GetRequestPolicy getRequestPolicy;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                DiagnosticEventObserver diagnosticEventObserver = this.this$0;
                C12290nj2 c12290nj2 = this.$request;
                universalRequestEventSender = diagnosticEventObserver.universalRequestEventSender;
                getRequestPolicy = diagnosticEventObserver.diagnosticRequestPolicy;
                RequestPolicy invoke = getRequestPolicy.invoke();
                this.label = 1;
                if (universalRequestEventSender.invoke(c12290nj2, invoke, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        return Ti2.f14964a;
    }
}
