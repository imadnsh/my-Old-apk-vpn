package com.adapty.internal.domain;

import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.models.AdaptyFlow;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.FlowInteractor$getViewConfiguration$baseFlow$1", m28806f = "FlowInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, m32050d2 = {"<anonymous>", "", "", ""}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowInteractor$getViewConfiguration$baseFlow$1 extends P32 implements Function1 {
    final /* synthetic */ AdaptyFlow $flow;
    final /* synthetic */ String $viewConfigurationId;
    int label;
    final /* synthetic */ FlowInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowInteractor$getViewConfiguration$baseFlow$1(FlowInteractor flowInteractor, AdaptyFlow adaptyFlow, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = flowInteractor;
        this.$flow = adaptyFlow;
        this.$viewConfigurationId = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new FlowInteractor$getViewConfiguration$baseFlow$1(this.this$0, this.$flow, this.$viewConfigurationId, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((FlowInteractor$getViewConfiguration$baseFlow$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CloudRepository cloudRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        cloudRepository = this.this$0.cloudRepository;
        return cloudRepository.getFlowViewConfigurationFallback(this.$flow.getId(), this.$viewConfigurationId).getData();
    }
}
