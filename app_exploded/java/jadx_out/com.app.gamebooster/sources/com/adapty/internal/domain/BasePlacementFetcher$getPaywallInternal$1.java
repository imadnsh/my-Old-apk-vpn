package com.adapty.internal.domain;

import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.models.Variation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallInternal$1", m28806f = "BasePlacementFetcher.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/internal/data/models/Variation;", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "Ly90;", "<anonymous>", "(Lcom/adapty/internal/data/models/Variation;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallInternal$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC13254te0 $fetchFromCloud;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallInternal$1(InterfaceC13254te0 interfaceC13254te0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$fetchFromCloud = interfaceC13254te0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        BasePlacementFetcher$getPaywallInternal$1 basePlacementFetcher$getPaywallInternal$1 = new BasePlacementFetcher$getPaywallInternal$1(this.$fetchFromCloud, interfaceC8489yF);
        basePlacementFetcher$getPaywallInternal$1.L$0 = obj;
        return basePlacementFetcher$getPaywallInternal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Variation variation, InterfaceC8489yF interfaceC8489yF) {
        return ((BasePlacementFetcher$getPaywallInternal$1) create(variation, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Variation variation = (Variation) this.L$0;
        return variation != null ? new C6556fK(variation, 1) : (InterfaceC13999y90) this.$fetchFromCloud.invoke();
    }
}
