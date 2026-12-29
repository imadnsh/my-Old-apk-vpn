package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$completed$1", m28806f = "CleanUpWhenOpportunityExpires.kt", m28807l = {42}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/AdObjectState;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/AdObjectState;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CleanUpWhenOpportunityExpires$invoke$job$1$completed$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    int label;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$completed$1$1", m28806f = "CleanUpWhenOpportunityExpires.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m32050d2 = {"<anonymous>", "", "it", "Lcom/unity3d/ads/core/data/model/AdObjectState;"}, m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$completed$1$1 */
    public static final class C57751 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public C57751(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C57751 c57751 = new C57751(interfaceC8489yF);
            c57751.L$0 = obj;
            return c57751;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AdObjectState adObjectState, InterfaceC8489yF interfaceC8489yF) {
            return ((C57751) create(adObjectState, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Boolean.valueOf(((AdObjectState) this.L$0) == AdObjectState.COMPLETED);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1$completed$1(AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$adObject = adObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1$completed$1(this.$adObject, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1$completed$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        W31 state = this.$adObject.getState();
        C57751 c57751 = new C57751(null);
        this.label = 1;
        Object m1052D = C90.m1052D(state, c57751, this);
        return m1052D == enumC1281TG ? enumC1281TG : m1052D;
    }
}
