package com.adapty.internal.domain;

import com.adapty.models.AdaptyFlowPaywall;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.AbstractC8539yz;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PaywallInteractor$getPaywallProducts$1", m28806f = "PaywallInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "", "Lcom/adapty/internal/domain/models/BackendProduct;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PaywallInteractor$getPaywallProducts$1 extends P32 implements Function2 {
    final /* synthetic */ Iterable<AdaptyFlowPaywall> $paywalls;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallInteractor$getPaywallProducts$1(Iterable<AdaptyFlowPaywall> iterable, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$paywalls = iterable;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PaywallInteractor$getPaywallProducts$1 paywallInteractor$getPaywallProducts$1 = new PaywallInteractor$getPaywallProducts$1(this.$paywalls, interfaceC8489yF);
        paywallInteractor$getPaywallProducts$1.L$0 = obj;
        return paywallInteractor$getPaywallProducts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((PaywallInteractor$getPaywallProducts$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            Iterable<AdaptyFlowPaywall> iterable = this.$paywalls;
            ArrayList arrayList = new ArrayList();
            Iterator<AdaptyFlowPaywall> it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC8539yz.m36252x0(it.next().getProducts(), arrayList);
            }
            this.label = 1;
            if (a90.emit(arrayList, this) == enumC1281TG) {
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
