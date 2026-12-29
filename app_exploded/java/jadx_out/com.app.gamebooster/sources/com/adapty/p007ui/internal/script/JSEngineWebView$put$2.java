package com.adapty.p007ui.internal.script;

import android.webkit.WebView;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineWebView$put$2", m28806f = "JSEngineWebView.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineWebView$put$2 extends P32 implements Function2 {
    final /* synthetic */ String $name;
    final /* synthetic */ String $script;
    int label;
    final /* synthetic */ JSEngineWebView this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSEngineWebView$put$2$2 */
    public static final class C22162 extends EI0 implements InterfaceC13254te0 {

        /* renamed from: $e */
        final /* synthetic */ Exception f22852$e;
        final /* synthetic */ String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22162(String str, Exception exc) {
            super(0);
            this.$name = str;
            this.f22852$e = exc;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC9327Mm1.m4812s("UI v4.0.2 error: Error in put('", this.$name, "'): ", this.f22852$e.getLocalizedMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineWebView$put$2(JSEngineWebView jSEngineWebView, String str, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jSEngineWebView;
        this.$script = str;
        this.$name = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(String str) {
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JSEngineWebView$put$2(this.this$0, this.$script, this.$name, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JSEngineWebView$put$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        Ti2 ti2 = Ti2.f14964a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        try {
            webView = this.this$0.webView;
            if (webView == null) {
                return null;
            }
            webView.evaluateJavascript(this.$script, new C2227b(0));
            return ti2;
        } catch (Exception e) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new C22162(this.$name, e));
            return ti2;
        }
    }
}
