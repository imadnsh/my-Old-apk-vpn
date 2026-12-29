package com.vungle.ads.internal.p022ui;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.ui.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6319u extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ WebView f42660a;

    /* renamed from: b */
    public final /* synthetic */ RenderProcessGoneDetail f42661b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6319u(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super(0);
        this.f42660a = webView;
        this.f42661b = renderProcessGoneDetail;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("onRenderProcessGone url: ");
        WebView webView = this.f42660a;
        m17298a.append(webView != null ? webView.getUrl() : null);
        m17298a.append(", did crash: ");
        RenderProcessGoneDetail renderProcessGoneDetail = this.f42661b;
        m17298a.append(renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null);
        return m17298a.toString();
    }
}
