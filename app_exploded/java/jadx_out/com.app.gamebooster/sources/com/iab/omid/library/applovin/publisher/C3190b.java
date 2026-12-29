package com.iab.omid.library.applovin.publisher;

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
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.attestation.C3155c;
import com.iab.omid.library.applovin.attestation.C3159g;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.internal.C3178h;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3196f;
import com.iab.omid.library.applovin.webviewclient.C3214a;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.publisher.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3190b extends AdSessionStatePublisher {

    /* renamed from: g */
    private WebView f27707g;

    /* renamed from: h */
    private Long f27708h;

    /* renamed from: i */
    private final Map<String, VerificationScriptResource> f27709i;

    /* renamed from: j */
    private final String f27710j;

    /* renamed from: com.iab.omid.library.applovin.publisher.b$a */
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
            return C3190b.this.m17027a(webView, renderProcessGoneDetail);
        }

        /* renamed from: safedk_b$a_shouldOverrideUrlLoading_8410e7498a1e688a80381dcf181ed073 */
        public boolean m17035xfb78a3b8(WebView p0, WebResourceRequest p1) {
            return C3214a.m17153a(p1.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.iab.omid.library", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/applovin/publisher/b$a;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
            boolean m17035xfb78a3b8 = m17035xfb78a3b8(webView, webResourceRequest);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, webResourceRequest, m17035xfb78a3b8);
            return m17035xfb78a3b8;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/applovin/publisher/b$a;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m17034x9701ffa8 = m17034x9701ffa8(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, str, m17034x9701ffa8);
            return m17034x9701ffa8;
        }

        /* renamed from: safedk_b$a_shouldOverrideUrlLoading_266503c4e3bb3f9f29bb76d7af8ce7cc */
        public boolean m17034x9701ffa8(WebView p0, String p1) {
            return C3214a.m17153a(p1);
        }
    }

    /* renamed from: com.iab.omid.library.applovin.publisher.b$b */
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
            return C3190b.this.m17027a(webView, renderProcessGoneDetail);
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

    /* renamed from: com.iab.omid.library.applovin.publisher.b$c */
    public class c implements Runnable {

        /* renamed from: a */
        private final WebView f27713a;

        public c() {
            this.f27713a = C3190b.this.f27707g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27713a.destroy();
        }
    }

    public C3190b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f27708h = null;
        this.f27709i = map;
        this.f27710j = str2;
    }

    /* renamed from: c */
    private WebViewClient m17030c(boolean z) {
        return z ? m17032k() : m17031j();
    }

    /* renamed from: j */
    private WebViewClient m17031j() {
        return new b();
    }

    /* renamed from: k */
    private WebViewClient m17032k() {
        return new a();
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo17013b() {
        super.mo17013b();
        new Handler().postDelayed(new c(), Math.max(4000 - (this.f27708h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C3196f.m17073b() - this.f27708h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f27707g = null;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo17024i() {
        super.mo17024i();
        m17033l();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: l */
    public void m17033l() {
        Context m16947a = C3177g.m16946b().m16947a();
        WebView webView = new WebView(m16947a);
        this.f27707g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f27707g.getSettings().setAllowContentAccess(false);
        this.f27707g.getSettings().setAllowFileAccess(false);
        this.f27707g.setWebViewClient(m17030c(m17029a(C3159g.m16877a(this.f27707g), m16947a)));
        m17001a(this.f27707g);
        C3178h.m16949a().m16966c(this.f27707g, this.f27710j);
        for (String str : this.f27709i.keySet()) {
            C3178h.m16949a().m16967d(this.f27707g, this.f27709i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f27708h = Long.valueOf(C3196f.m17073b());
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo17005a(C3152a c3152a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C3193c.m17050a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m17006a(c3152a, adSessionContext, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m17027a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + " for WebView: " + webView);
        if (getWebView() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            m17001a((WebView) null);
        }
        if (webView == null) {
            return true;
        }
        webView.destroy();
        return true;
    }

    /* renamed from: a */
    private boolean m17029a(boolean z, Context context) {
        return !z && C3155c.m16868a(context).m16872b();
    }
}
