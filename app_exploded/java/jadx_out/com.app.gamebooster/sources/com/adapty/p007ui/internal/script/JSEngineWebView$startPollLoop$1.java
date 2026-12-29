package com.adapty.p007ui.internal.script;

import android.webkit.WebView;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC11925lV0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C0027AP;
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

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1", m28806f = "JSEngineWebView.kt", m28807l = {109, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 139, 142}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineWebView$startPollLoop$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ JSEngineWebView this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1", m28806f = "JSEngineWebView.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1 */
    public static final class C22171 extends P32 implements Function2 {
        final /* synthetic */ String $cleaned;
        int label;
        final /* synthetic */ JSEngineWebView this$0;

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"", "promiseId", "", "result", "error", "LTi2;", "invoke", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends EI0 implements InterfaceC9040He0 {
            final /* synthetic */ JSEngineWebView this$0;

            @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1$1$1", m28806f = "JSEngineWebView.kt", m28807l = {}, m28808m = "invokeSuspend")
            @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C86051 extends P32 implements Function2 {
                final /* synthetic */ String $script;
                int label;
                final /* synthetic */ JSEngineWebView this$0;

                @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1$1$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends EI0 implements InterfaceC13254te0 {

                    /* renamed from: $e */
                    final /* synthetic */ Exception f22853$e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Exception exc) {
                        super(0);
                        this.f22853$e = exc;
                    }

                    @Override // p000.InterfaceC13254te0
                    public final String invoke() {
                        return AbstractC8323vk.m35202m("UI v4.0.2 error: Error resolving js promise: ", this.f22853$e.getLocalizedMessage());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C86051(JSEngineWebView jSEngineWebView, String str, InterfaceC8489yF interfaceC8489yF) {
                    super(2, interfaceC8489yF);
                    this.this$0 = jSEngineWebView;
                    this.$script = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0(String str) {
                }

                @Override // p000.AbstractC7556km
                public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                    return new C86051(this.this$0, this.$script, interfaceC8489yF);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
                    return ((C86051) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
                }

                @Override // p000.AbstractC7556km
                public final Object invokeSuspend(Object obj) {
                    WebView webView;
                    EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    try {
                        webView = this.this$0.webView;
                        if (webView != null) {
                            webView.evaluateJavascript(this.$script, new C2227b(1));
                        }
                    } catch (Exception e) {
                        UtilsKt.log(AdaptyLogLevel.ERROR, new AnonymousClass2(e));
                    }
                    return Ti2.f14964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(JSEngineWebView jSEngineWebView) {
                super(3);
                this.this$0 = jSEngineWebView;
            }

            @Override // p000.InterfaceC9040He0
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, obj2, (String) obj3);
                return Ti2.f14964a;
            }

            public final void invoke(String str, Object obj, String str2) {
                C9696Ti0 c9696Ti0;
                C9696Ti0 c9696Ti02;
                C9696Ti0 c9696Ti03;
                AbstractC10379bz0.m10865q(str, "promiseId");
                JSEngineWebView jSEngineWebView = this.this$0;
                StringBuilder sb = new StringBuilder("_resolveJsPromise(");
                c9696Ti0 = jSEngineWebView.gson;
                sb.append(c9696Ti0.m7080j(str));
                sb.append(", ");
                if (str2 != null) {
                    c9696Ti03 = jSEngineWebView.gson;
                    sb.append("null, " + c9696Ti03.m7080j(str2));
                } else {
                    c9696Ti02 = jSEngineWebView.gson;
                    sb.append(c9696Ti02.m7080j(obj) + ", null");
                }
                sb.append(");");
                String sb2 = sb.toString();
                AbstractC10379bz0.m10864p(sb2, "toString(...)");
                C0027AP c0027ap = AbstractC0624JU.f7176a;
                AbstractC13263th0.m34699T(AbstractC11925lV0.f51611a, new C86051(this.this$0, sb2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22171(JSEngineWebView jSEngineWebView, String str, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = jSEngineWebView;
            this.$cleaned = str;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C22171(this.this$0, this.$cleaned, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22171) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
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
            jSActionBridge.handleRpc(this.$cleaned, new AnonymousClass1(this.this$0));
            return Ti2.f14964a;
        }
    }

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$2 */
    public static final class C22182 extends EI0 implements InterfaceC13254te0 {

        /* renamed from: $t */
        final /* synthetic */ Throwable f22854$t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22182(Throwable th) {
            super(0);
            this.f22854$t = th;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC8323vk.m35202m("UI v4.0.2 error: Polling error: ", this.f22854$t.getLocalizedMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineWebView$startPollLoop$1(JSEngineWebView jSEngineWebView, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jSEngineWebView;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        JSEngineWebView$startPollLoop$1 jSEngineWebView$startPollLoop$1 = new JSEngineWebView$startPollLoop$1(this.this$0, interfaceC8489yF);
        jSEngineWebView$startPollLoop$1.L$0 = obj;
        return jSEngineWebView$startPollLoop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JSEngineWebView$startPollLoop$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (p000.FB1.m2152Y(50, r11) == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        if (p000.FB1.m2152Y(250, r11) == r0) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069 A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:19:0x0065, B:21:0x0069, B:24:0x0070, B:26:0x0078, B:29:0x0094, B:41:0x0027, B:43:0x0033, B:45:0x003b), top: B:2:0x0009 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009e -> B:9:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b9 -> B:9:0x002a). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.label
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L3f
            if (r1 == r6) goto L37
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r1 = r11.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r12)
            goto L2a
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L23:
            java.lang.Object r1 = r11.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L2c
        L2a:
            r12 = r1
            goto L46
        L2c:
            r12 = move-exception
            goto La5
        L2f:
            java.lang.Object r1 = r11.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L2c
            goto L94
        L37:
            java.lang.Object r1 = r11.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L2c
            goto L65
        L3f:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Object r12 = r11.L$0
            SG r12 = (p000.InterfaceC1218SG) r12
        L46:
            boolean r1 = p000.AbstractC1676ZI.m8906F(r12)
            if (r1 == 0) goto Lbc
            AP r1 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Throwable -> La1
            qj0 r1 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Throwable -> La1
            com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$msg$1 r7 = new com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$msg$1     // Catch: java.lang.Throwable -> La1
            com.adapty.ui.internal.script.JSEngineWebView r8 = r11.this$0     // Catch: java.lang.Throwable -> La1
            r7.<init>(r8, r2)     // Catch: java.lang.Throwable -> La1
            r11.L$0 = r12     // Catch: java.lang.Throwable -> La1
            r11.label = r6     // Catch: java.lang.Throwable -> La1
            java.lang.Object r1 = p000.AbstractC13263th0.m34711c0(r1, r7, r11)     // Catch: java.lang.Throwable -> La1
            if (r1 != r0) goto L62
            goto Lbb
        L62:
            r10 = r1
            r1 = r12
            r12 = r10
        L65:
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L2c
            if (r12 == 0) goto L94
            int r7 = r12.length()     // Catch: java.lang.Throwable -> L2c
            if (r7 != 0) goto L70
            goto L94
        L70:
            java.lang.String r7 = "null"
            boolean r7 = r12.equals(r7)     // Catch: java.lang.Throwable -> L2c
            if (r7 != 0) goto L94
            com.adapty.ui.internal.script.JSEngineWebView r7 = r11.this$0     // Catch: java.lang.Throwable -> L2c
            java.lang.String r12 = com.adapty.p007ui.internal.script.JSEngineWebView.access$stripJsResult(r7, r12)     // Catch: java.lang.Throwable -> L2c
            AP r7 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Throwable -> L2c
            qj0 r7 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Throwable -> L2c
            com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1 r8 = new com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$1     // Catch: java.lang.Throwable -> L2c
            com.adapty.ui.internal.script.JSEngineWebView r9 = r11.this$0     // Catch: java.lang.Throwable -> L2c
            r8.<init>(r9, r12, r2)     // Catch: java.lang.Throwable -> L2c
            r11.L$0 = r1     // Catch: java.lang.Throwable -> L2c
            r11.label = r5     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r12 = p000.AbstractC13263th0.m34711c0(r7, r8, r11)     // Catch: java.lang.Throwable -> L2c
            if (r12 != r0) goto L94
            goto Lbb
        L94:
            r11.L$0 = r1     // Catch: java.lang.Throwable -> L2c
            r11.label = r4     // Catch: java.lang.Throwable -> L2c
            r7 = 50
            java.lang.Object r12 = p000.FB1.m2152Y(r7, r11)     // Catch: java.lang.Throwable -> L2c
            if (r12 != r0) goto L2a
            goto Lbb
        La1:
            r1 = move-exception
            r10 = r1
            r1 = r12
            r12 = r10
        La5:
            com.adapty.utils.AdaptyLogLevel r7 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$2 r8 = new com.adapty.ui.internal.script.JSEngineWebView$startPollLoop$1$2
            r8.<init>(r12)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r7, r8)
            r11.L$0 = r1
            r11.label = r3
            r7 = 250(0xfa, double:1.235E-321)
            java.lang.Object r12 = p000.FB1.m2152Y(r7, r11)
            if (r12 != r0) goto L2a
        Lbb:
            return r0
        Lbc:
            Ti2 r12 = p000.Ti2.f14964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineWebView$startPollLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
