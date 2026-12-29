package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: com.applovin.impl.adview.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C2515d {

    /* renamed from: a */
    private final C2782l f23286a;

    /* renamed from: b */
    private final WebViewRenderProcessClient f23287b = new a();

    /* renamed from: com.applovin.impl.adview.d$a */
    public class a extends WebViewRenderProcessClient {
        public a() {
        }

        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        }

        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            if (webView instanceof C2513b) {
                AbstractC2770b currentAd = ((C2513b) webView).getCurrentAd();
                C2515d.this.f23286a.m14635Q();
                if (C2803p.m15039a()) {
                    C2515d.this.f23286a.m14635Q().m15053b("AdWebViewRenderProcessClient", "WebView render process unresponsive for ad: " + currentAd);
                }
            }
        }
    }

    public C2515d(C2782l c2782l) {
        this.f23286a = c2782l;
    }

    /* renamed from: a */
    public WebViewRenderProcessClient m11752a() {
        return this.f23287b;
    }
}
