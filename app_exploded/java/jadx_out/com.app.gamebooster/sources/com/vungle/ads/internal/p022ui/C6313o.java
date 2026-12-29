package com.vungle.ads.internal.p022ui;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.vungle.ads.internal.p022ui.view.InterfaceC6335o;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.ui.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6313o extends WebViewRenderProcessClient {

    /* renamed from: a */
    public InterfaceC6335o f42654a;

    public C6313o(InterfaceC6335o interfaceC6335o) {
        this.f42654a = interfaceC6335o;
    }

    public final void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        AbstractC10379bz0.m10865q(webView, "webView");
    }

    public final void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        AbstractC10379bz0.m10865q(webView, "webView");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("VungleWebClient", new C6312n(webView, webViewRenderProcess));
        InterfaceC6335o interfaceC6335o = this.f42654a;
        if (interfaceC6335o != null) {
            ((C6235u) interfaceC6335o).m28277g();
        }
    }
}
