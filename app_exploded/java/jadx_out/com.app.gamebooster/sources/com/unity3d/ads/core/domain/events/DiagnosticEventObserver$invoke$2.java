package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C11037g02;
import p000.C7740nT;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2", m28806f = "DiagnosticEventObserver.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DiagnosticEventObserver$invoke$2 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DiagnosticEventObserver this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2", m28806f = "DiagnosticEventObserver.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.BLACK_SCREEN_IS_DETECTED_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"", "LnT;", "currentDiagnosticEventRequest", "LTi2;", "<anonymous>", "(Ljava/util/List;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2 */
    public static final class C57852 extends P32 implements Function2 {
        final /* synthetic */ InterfaceC1218SG $$this$withContext;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DiagnosticEventObserver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57852(DiagnosticEventObserver diagnosticEventObserver, InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = diagnosticEventObserver;
            this.$$this$withContext = interfaceC1218SG;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C57852 c57852 = new C57852(this.this$0, this.$$this$withContext, interfaceC8489yF);
            c57852.L$0 = obj;
            return c57852;
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0076, code lost:
        
            if (r11 == r0) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2.C57852.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<C7740nT> list, InterfaceC8489yF interfaceC8489yF) {
            return ((C57852) create(list, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticEventObserver$invoke$2(DiagnosticEventObserver diagnosticEventObserver, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = diagnosticEventObserver;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DiagnosticEventObserver$invoke$2 diagnosticEventObserver$invoke$2 = new DiagnosticEventObserver$invoke$2(this.this$0, interfaceC8489yF);
        diagnosticEventObserver$invoke$2.L$0 = obj;
        return diagnosticEventObserver$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DiagnosticEventObserver$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        W31 w31;
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        DiagnosticEventRepository diagnosticEventRepository;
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
        diagnosticEventRepository = this.this$0.diagnosticEventRepository;
        W90 w90 = new W90(diagnosticEventRepository.getDiagnosticEvents(), new C57852(this.this$0, interfaceC1218SG2, null), 2);
        interfaceC1218SG = this.this$0.scope;
        C90.m1066R(w90, interfaceC1218SG);
        return ti2;
    }
}
