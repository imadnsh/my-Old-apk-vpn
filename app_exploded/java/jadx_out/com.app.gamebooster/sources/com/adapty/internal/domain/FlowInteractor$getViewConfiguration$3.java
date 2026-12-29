package com.adapty.internal.domain;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.models.AdaptyFlow;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.FlowInteractor$getViewConfiguration$3", m28806f = "FlowInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.TEMP_PLACEMENT_BID_LOAD_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {"LA90;", "", "", "", "", "e", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowInteractor$getViewConfiguration$3 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ AdaptyFlow $flow;
    final /* synthetic */ String $viewConfigurationId;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ FlowInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowInteractor$getViewConfiguration$3(FlowInteractor flowInteractor, AdaptyFlow adaptyFlow, String str, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = flowInteractor;
        this.$flow = adaptyFlow;
        this.$viewConfigurationId = str;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        FlowInteractor$getViewConfiguration$3 flowInteractor$getViewConfiguration$3 = new FlowInteractor$getViewConfiguration$3(this.this$0, this.$flow, this.$viewConfigurationId, interfaceC8489yF);
        flowInteractor$getViewConfiguration$3.L$0 = a90;
        flowInteractor$getViewConfiguration$3.L$1 = th;
        return flowInteractor$getViewConfiguration$3.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CloudRepository cloudRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            Throwable th = (Throwable) this.L$1;
            boolean z = th instanceof AdaptyError;
            if (z && ((AdaptyError) th).getAdaptyErrorCode() == AdaptyErrorCode.DECODING_FAILED) {
                throw th;
            }
            if (!(th instanceof TimeoutException) && !z) {
                throw th;
            }
            cloudRepository = this.this$0.cloudRepository;
            Map<String, Object> data = cloudRepository.getFlowViewConfiguration(this.$flow.getId(), this.$viewConfigurationId).getData();
            this.L$0 = null;
            this.label = 1;
            if (a90.emit(data, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
