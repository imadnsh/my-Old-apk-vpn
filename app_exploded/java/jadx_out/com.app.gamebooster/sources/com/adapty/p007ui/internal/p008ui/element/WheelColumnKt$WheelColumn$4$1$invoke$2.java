package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC11248hI1;
import p000.C13866xM0;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC7978ql;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.ZA0;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2", m28806f = "WheelColumn.kt", m28807l = {149, 154}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$4$1$invoke$2 extends AbstractC11248hI1 implements Function2 {
    final /* synthetic */ InterfaceC10548d02 $centeredIndex$delegate;
    final /* synthetic */ InterfaceC1218SG $coroutineScope;
    final /* synthetic */ InterfaceC10548d02 $labelsLastIndexState;
    final /* synthetic */ C13866xM0 $listState;
    private /* synthetic */ Object L$0;
    int label;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$1", m28806f = "WheelColumn.kt", m28807l = {157, 160}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$1 */
    public static final class C23171 extends P32 implements Function2 {
        final /* synthetic */ InterfaceC10548d02 $centeredIndex$delegate;
        final /* synthetic */ InterfaceC10548d02 $labelsLastIndexState;
        final /* synthetic */ C13866xM0 $listState;
        final /* synthetic */ ZA0 $stopJob;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23171(ZA0 za0, InterfaceC10548d02 interfaceC10548d02, C13866xM0 c13866xM0, InterfaceC10548d02 interfaceC10548d022, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$stopJob = za0;
            this.$labelsLastIndexState = interfaceC10548d02;
            this.$listState = c13866xM0;
            this.$centeredIndex$delegate = interfaceC10548d022;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23171(this.$stopJob, this.$labelsLastIndexState, this.$listState, this.$centeredIndex$delegate, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23171) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
        
            if (p000.C13866xM0.m35740f(r1, r5, r4) == r0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
        
            if (r5.mo8850C(r4) == r0) goto L15;
         */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                TG r0 = p000.EnumC1281TG.f14601a
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p000.AbstractC13426uh0.m34954S(r5)
                goto L4c
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L18:
                p000.AbstractC13426uh0.m34954S(r5)
                goto L2a
            L1c:
                p000.AbstractC13426uh0.m34954S(r5)
                ZA0 r5 = r4.$stopJob
                r4.label = r3
                java.lang.Object r5 = r5.mo8850C(r4)
                if (r5 != r0) goto L2a
                goto L4b
            L2a:
                d02 r5 = r4.$centeredIndex$delegate
                int r5 = com.adapty.p007ui.internal.p008ui.element.WheelColumnKt.access$WheelColumn_VED5Zb4$lambda$3(r5)
                d02 r1 = r4.$labelsLastIndexState
                java.lang.Object r1 = r1.getValue()
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r3 = 0
                int r5 = p000.C10987fk0.m29587r(r5, r3, r1)
                xM0 r1 = r4.$listState
                r4.label = r2
                java.lang.Object r5 = p000.C13866xM0.m35740f(r1, r5, r4)
                if (r5 != r0) goto L4c
            L4b:
                return r0
            L4c:
                Ti2 r5 = p000.Ti2.f14964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2.C23171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$4$1$invoke$2(C13866xM0 c13866xM0, InterfaceC1218SG interfaceC1218SG, InterfaceC10548d02 interfaceC10548d02, InterfaceC10548d02 interfaceC10548d022, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listState = c13866xM0;
        this.$coroutineScope = interfaceC1218SG;
        this.$labelsLastIndexState = interfaceC10548d02;
        this.$centeredIndex$delegate = interfaceC10548d022;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        WheelColumnKt$WheelColumn$4$1$invoke$2 wheelColumnKt$WheelColumn$4$1$invoke$2 = new WheelColumnKt$WheelColumn$4$1$invoke$2(this.$listState, this.$coroutineScope, this.$labelsLastIndexState, this.$centeredIndex$delegate, interfaceC8489yF);
        wheelColumnKt$WheelColumn$4$1$invoke$2.L$0 = obj;
        return wheelColumnKt$WheelColumn$4$1$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC7978ql interfaceC7978ql, InterfaceC8489yF interfaceC8489yF) {
        return ((WheelColumnKt$WheelColumn$4$1$invoke$2) create(interfaceC7978ql, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        if (r13 == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [ZA0] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r0 = r12.L$0
            ZA0 r0 = (p000.ZA0) r0
            p000.AbstractC13426uh0.m34954S(r13)
            r7 = r0
            goto L64
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1f:
            java.lang.Object r1 = r12.L$0
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r13)
            goto L3a
        L27:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.L$0
            r1 = r13
            ql r1 = (p000.InterfaceC7978ql) r1
            r12.L$0 = r1
            r12.label = r4
            java.lang.Object r13 = p000.AbstractC10402c62.m10986c(r1, r12, r3)
            if (r13 != r0) goto L3a
            goto L61
        L3a:
            xM0 r13 = r12.$listState
            FP r13 = r13.f60308i
            boolean r13 = r13.mo2271a()
            if (r13 == 0) goto L52
            SG r13 = r12.$coroutineScope
            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1 r4 = new com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1
            xM0 r6 = r12.$listState
            r4.<init>(r6, r5)
            zZ1 r13 = p000.AbstractC13263th0.m34687G(r13, r5, r5, r4, r2)
            goto L53
        L52:
            r13 = r5
        L53:
            r12.L$0 = r13
            r12.label = r3
            uW r3 = p000.AbstractC10402c62.f22264a
            Np1 r3 = p000.EnumC9387Np1.f10456b
            java.lang.Object r1 = p000.AbstractC10402c62.m10991h(r1, r3, r12)
            if (r1 != r0) goto L62
        L61:
            return r0
        L62:
            r7 = r13
            r13 = r1
        L64:
            Up1 r13 = (p000.C9765Up1) r13
            if (r13 == 0) goto L7b
            if (r7 == 0) goto L7b
            SG r13 = r12.$coroutineScope
            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$1 r6 = new com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$1
            d02 r8 = r12.$labelsLastIndexState
            xM0 r9 = r12.$listState
            d02 r10 = r12.$centeredIndex$delegate
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            p000.AbstractC13263th0.m34687G(r13, r5, r5, r6, r2)
        L7b:
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
