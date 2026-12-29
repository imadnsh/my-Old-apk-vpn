package com.vungle.ads.internal.p022ui;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.ui.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6312n extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ WebView f42652a;

    /* renamed from: b */
    public final /* synthetic */ WebViewRenderProcess f42653b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6312n(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        super(0);
        this.f42652a = webView;
        this.f42653b = webViewRenderProcess;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("onRenderProcessUnresponsive(Title = ");
        m17298a.append(this.f42652a.getTitle());
        m17298a.append(", URL = ");
        m17298a.append(this.f42652a.getOriginalUrl());
        m17298a.append(", (webViewRenderProcess != null) = ");
        m17298a.append(this.f42653b != null);
        return m17298a.toString();
    }
}
