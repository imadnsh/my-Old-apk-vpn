package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C11037g02;
import p000.C13098sg1;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2", m28806f = "OperativeEventObserver.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OperativeEventObserver$invoke$2 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OperativeEventObserver this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2", m28806f = "OperativeEventObserver.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_REWARD_USER_VALUE, 62, Sdk.SDKMetric.SDKMetricType.AD_VISIBLE_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lsg1;", "operativeEventRequest", "LTi2;", "<anonymous>", "(Lsg1;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2 */
    public static final class C57872 extends P32 implements Function2 {
        final /* synthetic */ InterfaceC1218SG $$this$withContext;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OperativeEventObserver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57872(OperativeEventObserver operativeEventObserver, InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = operativeEventObserver;
            this.$$this$withContext = interfaceC1218SG;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C57872 c57872 = new C57872(this.this$0, this.$$this$withContext, interfaceC8489yF);
            c57872.L$0 = obj;
            return c57872;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C13098sg1 c13098sg1, InterfaceC8489yF interfaceC8489yF) {
            return ((C57872) create(c13098sg1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x0076, code lost:
        
            if (r0 == r2) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x011f  */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2.C57872.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperativeEventObserver$invoke$2(OperativeEventObserver operativeEventObserver, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = operativeEventObserver;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        OperativeEventObserver$invoke$2 operativeEventObserver$invoke$2 = new OperativeEventObserver$invoke$2(this.this$0, interfaceC8489yF);
        operativeEventObserver$invoke$2.L$0 = obj;
        return operativeEventObserver$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((OperativeEventObserver$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        W31 w31;
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        OperativeEventRepository operativeEventRepository;
        InterfaceC1218SG interfaceC1218SG;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG2 = (InterfaceC1218SG) this.L$0;
        w31 = this.this$0.isRunning;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.TRUE));
        boolean booleanValue = bool.booleanValue();
        Ti2 ti2 = Ti2.f14964a;
        if (booleanValue) {
            return ti2;
        }
        operativeEventRepository = this.this$0.operativeEventRepository;
        W90 w90 = new W90(operativeEventRepository.getOperativeEvents(), new C57872(this.this$0, interfaceC1218SG2, null), 2);
        interfaceC1218SG = this.this$0.scope;
        C90.m1066R(w90, interfaceC1218SG);
        return ti2;
    }
}
