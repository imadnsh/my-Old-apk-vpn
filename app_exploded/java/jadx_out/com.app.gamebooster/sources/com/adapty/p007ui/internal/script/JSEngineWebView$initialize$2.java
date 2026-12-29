package com.adapty.p007ui.internal.script;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ironsource.C3597R5;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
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

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineWebView$initialize$2", m28806f = "JSEngineWebView.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineWebView$initialize$2 extends P32 implements Function2 {
    int label;
    final /* synthetic */ JSEngineWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineWebView$initialize$2(JSEngineWebView jSEngineWebView, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jSEngineWebView;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JSEngineWebView$initialize$2(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JSEngineWebView$initialize$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Context context;
        JSEngineWebView$createWebViewClient$1 createWebViewClient;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        JSEngineWebView jSEngineWebView = this.this$0;
        context = this.this$0.context;
        WebView webView = new WebView(context);
        JSEngineWebView jSEngineWebView2 = this.this$0;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setDomStorageEnabled(false);
        settings.setDatabaseEnabled(false);
        settings.setSupportMultipleWindows(false);
        settings.setMixedContentMode(1);
        settings.setSaveFormData(false);
        WebView.setWebContentsDebuggingEnabled(false);
        createWebViewClient = jSEngineWebView2.createWebViewClient();
        webView.setWebViewClient(createWebViewClient);
        jSEngineWebView2.pageLoaded = C90.m1075a();
        webView.loadDataWithBaseURL(AndroidWebViewClient.BLANK_PAGE, "<html><body></body></html>", "text/html", C3597R5.f29671O, null);
        jSEngineWebView.webView = webView;
        return Ti2.f14964a;
    }
}
