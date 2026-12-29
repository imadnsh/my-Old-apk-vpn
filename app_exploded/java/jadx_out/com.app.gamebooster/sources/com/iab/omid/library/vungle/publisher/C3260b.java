package com.iab.omid.library.vungle.publisher;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.attestation.C3223c;
import com.iab.omid.library.vungle.attestation.C3227g;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.internal.C3247h;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3266f;
import com.iab.omid.library.vungle.webviewclient.C3284a;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.publisher.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3260b extends AdSessionStatePublisher {

    /* renamed from: g */
    private WebView f27875g;

    /* renamed from: h */
    private Long f27876h;

    /* renamed from: i */
    private final Map<String, VerificationScriptResource> f27877i;

    /* renamed from: j */
    private final String f27878j;

    /* renamed from: com.iab.omid.library.vungle.publisher.b$a */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.iab.omid.library", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted("com.iab.omid.library", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError("com.iab.omid.library", view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return C3260b.this.m17343a(webView, renderProcessGoneDetail);
        }

        /* renamed from: safedk_b$a_shouldOverrideUrlLoading_23e20beeb8da9865951a616c4d797217 */
        public boolean m17350x9cbe6ce0(WebView p0, WebResourceRequest p1) {
            return C3284a.m17478a(p1.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.iab.omid.library", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/publisher/b$a;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
            boolean m17350x9cbe6ce0 = m17350x9cbe6ce0(webView, webResourceRequest);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, webResourceRequest, m17350x9cbe6ce0);
            return m17350x9cbe6ce0;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/publisher/b$a;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m17351x2169f5c8 = m17351x2169f5c8(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, str, m17351x2169f5c8);
            return m17351x2169f5c8;
        }

        /* renamed from: safedk_b$a_shouldOverrideUrlLoading_aebe09a7c286c9c1b86c181941fcca54 */
        public boolean m17351x2169f5c8(WebView p0, String p1) {
            return C3284a.m17478a(p1);
        }
    }

    /* renamed from: com.iab.omid.library.vungle.publisher.b$b */
    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.iab.omid.library", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted("com.iab.omid.library", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError("com.iab.omid.library", view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return C3260b.this.m17343a(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.iab.omid.library", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", view, url, shouldOverrideUrlLoading);
            return shouldOverrideUrlLoading;
        }
    }

    /* renamed from: com.iab.omid.library.vungle.publisher.b$c */
    public class c implements Runnable {

        /* renamed from: a */
        private final WebView f27881a;

        public c() {
            this.f27881a = C3260b.this.f27875g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27881a.destroy();
        }
    }

    public C3260b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f27876h = null;
        this.f27877i = map;
        this.f27878j = str2;
    }

    /* renamed from: c */
    private WebViewClient m17346c(boolean z) {
        return z ? m17348k() : m17347j();
    }

    /* renamed from: j */
    private WebViewClient m17347j() {
        return new b();
    }

    /* renamed from: k */
    private WebViewClient m17348k() {
        return new a();
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo17329b() {
        super.mo17329b();
        new Handler().postDelayed(new c(), Math.max(4000 - (this.f27876h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C3266f.m17398b() - this.f27876h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f27875g = null;
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo17340i() {
        super.mo17340i();
        m17349l();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: l */
    public void m17349l() {
        Context m17261a = C3246g.m17260b().m17261a();
        WebView webView = new WebView(m17261a);
        this.f27875g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f27875g.getSettings().setAllowContentAccess(false);
        this.f27875g.getSettings().setAllowFileAccess(false);
        this.f27875g.setWebViewClient(m17346c(m17345a(C3227g.m17189a(this.f27875g), m17261a)));
        m17317a(this.f27875g);
        C3247h.m17263a().m17280c(this.f27875g, this.f27878j);
        for (String str : this.f27877i.keySet()) {
            C3247h.m17263a().m17281d(this.f27875g, this.f27877i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f27876h = Long.valueOf(C3266f.m17398b());
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo17321a(C3220a c3220a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C3263c.m17371a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m17322a(c3220a, adSessionContext, jSONObject);
    }

    /* renamed from: a */
    private boolean m17345a(boolean z, Context context) {
        return !z && C3223c.m17180a(context).m17184b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m17343a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        StringBuilder m17298a = AbstractC3251l.m17298a("WebView renderer gone: ");
        m17298a.append(renderProcessGoneDetail.toString());
        m17298a.append(" for WebView: ");
        m17298a.append(webView);
        Log.w("NativeBridge", m17298a.toString());
        if (getWebView() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            m17317a((WebView) null);
        }
        if (webView == null) {
            return true;
        }
        webView.destroy();
        return true;
    }
}
