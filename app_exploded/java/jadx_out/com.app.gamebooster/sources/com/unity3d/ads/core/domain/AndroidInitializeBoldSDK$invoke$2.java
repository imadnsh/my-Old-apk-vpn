package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9248La2;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2", m28806f = "AndroidInitializeBoldSDK.kt", m28807l = {81, Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE, 108}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidInitializeBoldSDK$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC9248La2 $publicApiEntry;
    final /* synthetic */ String $source;
    int I$0;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ AndroidInitializeBoldSDK this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1", m28806f = "AndroidInitializeBoldSDK.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_APP_OPENED_VALUE, Sdk.SDKMetric.SDKMetricType.AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE, 96, 97}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1 */
    public static final class C57661 extends P32 implements Function2 {
        final /* synthetic */ boolean $isRetry;
        final /* synthetic */ String $source;
        long J$0;
        int label;
        final /* synthetic */ AndroidInitializeBoldSDK this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57661(AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, boolean z, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = androidInitializeBoldSDK;
            this.$source = str;
            this.$isRetry = z;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C57661(this.this$0, this.$source, this.$isRetry, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57661) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00c7, code lost:
        
            if (r1.invoke((p000.C12945rj2) r0, r23) == r9) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
        
            if (r0 != r9) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
        
            if (r0 == r9) goto L26;
         */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                r23 = this;
                r6 = r23
                TG r9 = p000.EnumC1281TG.f14601a
                int r0 = r6.label
                r10 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L34
                if (r0 == r3) goto L30
                if (r0 == r2) goto L28
                if (r0 == r1) goto L21
                if (r0 != r10) goto L19
                p000.AbstractC13426uh0.m34954S(r24)
                goto Lca
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                p000.AbstractC13426uh0.m34954S(r24)
                r0 = r24
                goto Lb9
            L28:
                long r2 = r6.J$0
                p000.AbstractC13426uh0.m34954S(r24)
                r0 = r24
                goto L70
            L30:
                p000.AbstractC13426uh0.m34954S(r24)
                goto L47
            L34:
                p000.AbstractC13426uh0.m34954S(r24)
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r0 = r6.this$0
                java.lang.String r4 = r6.$source
                boolean r5 = r6.$isRetry
                r6.label = r3
                java.lang.Object r0 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$initializationStart(r0, r4, r5, r6)
                if (r0 != r9) goto L47
                goto Lc9
            L47:
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r0 = r6.this$0
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$checkCanInitialize(r0)
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r0 = r6.this$0
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$warmStaticDeviceInfo(r0)
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r0 = r6.this$0
                com.unity3d.ads.core.domain.WarmNonInitSignals r0 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getWarmNonInitSignals$p(r0)
                r0.invoke()
                long r3 = p000.P11.m5486a()
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r0 = r6.this$0
                com.unity3d.ads.core.domain.GetInitializationRequest r0 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getGetInitializeRequest$p(r0)
                r6.J$0 = r3
                r6.label = r2
                java.lang.Object r0 = r0.invoke(r6)
                if (r0 != r9) goto L6f
                goto Lc9
            L6f:
                r2 = r3
            L70:
                nj2 r0 = (p000.C12290nj2) r0
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r4 = r6.this$0
                com.unity3d.ads.core.domain.SendDiagnosticEvent r11 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getSendDiagnosticEvent$p(r4)
                double r2 = p000.AbstractC0804Lz.m4585b(r2)
                java.lang.Double r13 = new java.lang.Double
                r13.<init>(r2)
                r20 = 252(0xfc, float:3.53E-43)
                r21 = 0
                java.lang.String r12 = "native_init_payload_build_time"
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r2 = r6.this$0
                com.unity3d.ads.core.domain.GetRequestPolicy r2 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getGetRequestPolicy$p(r2)
                com.unity3d.ads.gatewayclient.RequestPolicy r3 = r2.invoke()
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r2 = r6.this$0
                com.unity3d.ads.gatewayclient.GatewayClient r2 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getGatewayClient$p(r2)
                com.unity3d.ads.core.data.model.OperationType r4 = com.unity3d.ads.core.data.model.OperationType.INITIALIZATION
                r6.label = r1
                r1 = 0
                r5 = 0
                r7 = 17
                r8 = 0
                r22 = r2
                r2 = r0
                r0 = r22
                java.lang.Object r0 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                if (r0 != r9) goto Lb9
                goto Lc9
            Lb9:
                rj2 r0 = (p000.C12945rj2) r0
                com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r1 = r6.this$0
                com.unity3d.ads.core.domain.HandleGatewayInitializationResponse r1 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getHandleGatewayInitializationResponse$p(r1)
                r6.label = r10
                java.lang.Object r0 = r1.invoke(r0, r6)
                if (r0 != r9) goto Lca
            Lc9:
                return r9
            Lca:
                Ti2 r0 = p000.Ti2.f14964a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2.C57661.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidInitializeBoldSDK$invoke$2(InterfaceC9248La2 interfaceC9248La2, AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$publicApiEntry = interfaceC9248La2;
        this.this$0 = androidInitializeBoldSDK;
        this.$source = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidInitializeBoldSDK$invoke$2(this.$publicApiEntry, this.this$0, this.$source, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidInitializeBoldSDK$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7, types: [La2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [La2] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
