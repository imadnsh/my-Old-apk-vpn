package com.vungle.ads.internal.p022ui;

import android.webkit.WebView;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.vungle.ads.EvaluateJsError;
import com.vungle.ads.internal.model.C6071m0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ui.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6336w extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6337x f42721a;

    /* renamed from: b */
    public final /* synthetic */ WebView f42722b;

    /* renamed from: c */
    public final /* synthetic */ String f42723c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6336w(C6337x c6337x, WebView webView, String str) {
        super(0);
        this.f42721a = c6337x;
        this.f42722b = webView;
        this.f42723c = str;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Object m34972o;
        C6071m0 c6071m0;
        WebView webView = this.f42722b;
        String str = this.f42723c;
        Ti2 ti2 = Ti2.f14964a;
        Ti2 ti22 = null;
        if (webView != null) {
            try {
                LiftoffMonetizeNetworkBridge.webViewEvaluateJavaScript(webView, str, null);
                ti22 = ti2;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
        }
        m34972o = ti22;
        C6337x c6337x = this.f42721a;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            StringBuilder m17298a = AbstractC3251l.m17298a("Evaluate js failed ");
            m17298a.append(m31478a.getLocalizedMessage());
            EvaluateJsError evaluateJsError = new EvaluateJsError(m17298a.toString());
            c6071m0 = c6337x.f42724a;
            evaluateJsError.setLogEntry$vungle_ads_release(c6071m0.m27964q()).logErrorNoReturnValue$vungle_ads_release();
        }
        return ti2;
    }
}
