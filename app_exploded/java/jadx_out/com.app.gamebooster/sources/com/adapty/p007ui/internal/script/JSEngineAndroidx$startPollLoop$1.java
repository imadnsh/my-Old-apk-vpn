package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C13676wA0;
import p000.C9696Ti0;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1", m28806f = "JSEngineAndroidx.kt", m28807l = {148, FTPReply.FILE_STATUS_OK, 163, 167}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$startPollLoop$1 extends P32 implements Function2 {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ JSEngineAndroidx this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$1", m28806f = "JSEngineAndroidx.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$1 */
    public static final class C22121 extends P32 implements Function2 {
        final /* synthetic */ String $msg;
        int label;
        final /* synthetic */ JSEngineAndroidx this$0;

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"", "promiseId", "", "result", "error", "LTi2;", "invoke", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends EI0 implements InterfaceC9040He0 {
            final /* synthetic */ JSEngineAndroidx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(JSEngineAndroidx jSEngineAndroidx) {
                super(3);
                this.this$0 = jSEngineAndroidx;
            }

            @Override // p000.InterfaceC9040He0
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, obj2, (String) obj3);
                return Ti2.f14964a;
            }

            public final void invoke(String str, Object obj, String str2) {
                C9696Ti0 c9696Ti0;
                String m4594k;
                C13676wA0 c13676wA0;
                C9696Ti0 c9696Ti02;
                AbstractC10379bz0.m10865q(str, "promiseId");
                if (str2 != null) {
                    c9696Ti02 = this.this$0.gson;
                    m4594k = AbstractC0804Lz.m4594k("_resolveJsPromise('", str, "', null, ", c9696Ti02.m7080j(str2), ");");
                } else {
                    c9696Ti0 = this.this$0.gson;
                    m4594k = AbstractC0804Lz.m4594k("_resolveJsPromise('", str, "', ", c9696Ti0.m7080j(obj), ", null);");
                }
                c13676wA0 = this.this$0.jsIsolate;
                if (c13676wA0 != null) {
                    c13676wA0.m35329g(m4594k);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22121(JSEngineAndroidx jSEngineAndroidx, String str, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = jSEngineAndroidx;
            this.$msg = str;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C22121(this.this$0, this.$msg, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22121) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            JSActionBridge jSActionBridge;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            jSActionBridge = this.this$0.jsActionBridge;
            jSActionBridge.handleRpc(this.$msg, new AnonymousClass1(this.this$0));
            return Ti2.f14964a;
        }
    }

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$2 */
    public static final class C22132 extends EI0 implements InterfaceC13254te0 {

        /* renamed from: $e */
        final /* synthetic */ Exception f22844$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22132(Exception exc) {
            super(0);
            this.f22844$e = exc;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC8323vk.m35202m("UI v4.0.2: Sandbox died during polling, re-initializing…: ", this.f22844$e.getLocalizedMessage());
        }
    }

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$3 */
    public static final class C22143 extends EI0 implements InterfaceC13254te0 {

        /* renamed from: $e */
        final /* synthetic */ Exception f22845$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22143(Exception exc) {
            super(0);
            this.f22845$e = exc;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC8323vk.m35202m("UI v4.0.2 error: Error during RPC poll: ", this.f22845$e.getLocalizedMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$startPollLoop$1(JSEngineAndroidx jSEngineAndroidx, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jSEngineAndroidx;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        JSEngineAndroidx$startPollLoop$1 jSEngineAndroidx$startPollLoop$1 = new JSEngineAndroidx$startPollLoop$1(this.this$0, interfaceC8489yF);
        jSEngineAndroidx$startPollLoop$1.L$0 = obj;
        return jSEngineAndroidx$startPollLoop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JSEngineAndroidx$startPollLoop$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r10, r11, r13) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        if (0 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cf, code lost:
    
        if (p000.FB1.m2152Y(50, r13) == r0) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x0054, B:15:0x005c, B:18:0x0064, B:23:0x0071, B:25:0x0077, B:28:0x007e, B:30:0x0086, B:42:0x002f, B:44:0x003c), top: B:2:0x000b }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4, types: [SG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:9:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0084 -> B:9:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009b -> B:9:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00cf -> B:9:0x0048). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r13.label
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L40
            if (r1 == r6) goto L36
            if (r1 == r5) goto L29
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1d
            java.lang.Object r1 = r13.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r14)
            goto L48
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            p000.AbstractC13426uh0.m34954S(r14)
            return r2
        L29:
            long r8 = r13.J$0
            java.lang.Object r1 = r13.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r14)     // Catch: java.lang.Exception -> L33
            goto L48
        L33:
            r14 = move-exception
            goto L9e
        L36:
            long r8 = r13.J$0
            java.lang.Object r1 = r13.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r14)     // Catch: java.lang.Exception -> L33
            goto L71
        L40:
            p000.AbstractC13426uh0.m34954S(r14)
            java.lang.Object r14 = r13.L$0
            SG r14 = (p000.InterfaceC1218SG) r14
            r1 = r14
        L48:
            boolean r14 = p000.AbstractC1676ZI.m8906F(r1)
            if (r14 == 0) goto Ld2
            com.adapty.ui.internal.script.JSEngineAndroidx r14 = r13.this$0
            long r8 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSandboxGeneration$p(r14)
            com.adapty.ui.internal.script.JSEngineAndroidx r14 = r13.this$0     // Catch: java.lang.Exception -> L33
            wA0 r14 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getJsIsolate$p(r14)     // Catch: java.lang.Exception -> L33
            if (r14 == 0) goto L74
            java.lang.String r10 = "__nextRpc()"
            com.google.common.util.concurrent.ListenableFuture r14 = r14.m35329g(r10)     // Catch: java.lang.Exception -> L33
            if (r14 == 0) goto L74
            r13.L$0 = r1     // Catch: java.lang.Exception -> L33
            r13.J$0 = r8     // Catch: java.lang.Exception -> L33
            r13.label = r6     // Catch: java.lang.Exception -> L33
            java.lang.Object r14 = com.adapty.p007ui.internal.script.ListenableFutureAwaitKt.await(r14, r13)     // Catch: java.lang.Exception -> L33
            if (r14 != r0) goto L71
            goto Ld1
        L71:
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L33
            goto L75
        L74:
            r14 = r7
        L75:
            if (r14 == 0) goto L48
            int r10 = r14.length()     // Catch: java.lang.Exception -> L33
            if (r10 != 0) goto L7e
            goto L48
        L7e:
            java.lang.String r10 = "null"
            boolean r10 = r14.equals(r10)     // Catch: java.lang.Exception -> L33
            if (r10 != 0) goto L48
            AP r10 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Exception -> L33
            qj0 r10 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Exception -> L33
            com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$1 r11 = new com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$1     // Catch: java.lang.Exception -> L33
            com.adapty.ui.internal.script.JSEngineAndroidx r12 = r13.this$0     // Catch: java.lang.Exception -> L33
            r11.<init>(r12, r14, r7)     // Catch: java.lang.Exception -> L33
            r13.L$0 = r1     // Catch: java.lang.Exception -> L33
            r13.J$0 = r8     // Catch: java.lang.Exception -> L33
            r13.label = r5     // Catch: java.lang.Exception -> L33
            java.lang.Object r14 = p000.AbstractC13263th0.m34711c0(r10, r11, r13)     // Catch: java.lang.Exception -> L33
            if (r14 != r0) goto L48
            goto Ld1
        L9e:
            boolean r10 = com.adapty.p007ui.internal.script.JSEngineAndroidxKt.isSandboxDead(r14)
            if (r10 == 0) goto Lbb
            com.adapty.utils.AdaptyLogLevel r1 = com.adapty.utils.AdaptyLogLevel.WARN
            com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$2 r3 = new com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$2
            r3.<init>(r14)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r1, r3)
            com.adapty.ui.internal.script.JSEngineAndroidx r14 = r13.this$0
            r13.L$0 = r7
            r13.label = r4
            java.lang.Object r14 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$reinitializeSandbox(r14, r8, r13)
            if (r14 != r0) goto Ld2
            goto Ld1
        Lbb:
            com.adapty.utils.AdaptyLogLevel r8 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$3 r9 = new com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1$3
            r9.<init>(r14)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r8, r9)
            r13.L$0 = r1
            r13.label = r3
            r8 = 50
            java.lang.Object r14 = p000.FB1.m2152Y(r8, r13)
            if (r14 != r0) goto L48
        Ld1:
            return r0
        Ld2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx$startPollLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
