package com.applovin.impl;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.applovin.impl.C2852x4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2801e;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import io.sentry.android.core.RunnableC7022t;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p000.AbstractC8323vk;
import p000.C1531X5;
import p000.FA2;
import p000.RunnableC11393iA2;
import p000.RunnableC11677jw2;

/* renamed from: com.applovin.impl.q8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2735q8 {

    /* renamed from: a */
    private final C2782l f25333a;

    /* renamed from: b */
    private final C2803p f25334b;

    /* renamed from: c */
    private WebView f25335c;

    /* renamed from: d */
    private boolean f25336d;

    /* renamed from: e */
    private final Set f25337e = Collections.synchronizedSet(new HashSet());

    /* renamed from: com.applovin.impl.q8$a */
    public class a extends AbstractC2861y4 {

        /* renamed from: a */
        private final boolean f25338a;

        public a(boolean z) {
            this.f25338a = z;
        }

        @Override // com.applovin.impl.AbstractC2861y4
        /* renamed from: a */
        public Map mo11708a() {
            return CollectionUtils.hashMap("name", "WebTrackerManagerWebViewClient");
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41162a, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (this.f25338a) {
                C2803p unused = C2735q8.this.f25334b;
                if (C2803p.m15039a()) {
                    C2735q8.this.f25334b.m15050a("WebTrackerManager", "Successfully initialized web view for postbacks");
                }
                C2735q8.this.f25336d = true;
            }
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41162a, view, url);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41162a, view, errorCode, description, failingUrl);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == C2735q8.this.f25335c) {
                AppLovinSdkUtils.runOnUiThread(new RunnableC2495D(this, 0));
            } else {
                C2735q8.this.m13887b(webView);
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, view, url, shouldOverrideUrlLoading);
            return shouldOverrideUrlLoading;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m13899b() {
            C2735q8.this.f25335c.destroy();
            C2735q8.this.f25335c = null;
        }
    }

    public C2735q8(C2782l c2782l) {
        this.f25333a = c2782l;
        this.f25334b = c2782l.m14635Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13891c(String str) {
        WebView m13878a = m13878a(str);
        if (m13878a != null) {
            this.f25337e.add(m13878a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new FA2(5, this, m13878a), ((Integer) this.f25333a.m14652a(C2548c5.f23569S2)).intValue());
        } else if (C2803p.m15039a()) {
            this.f25334b.m15053b("WebTrackerManager", "Failed to fire tracker since web view could not be created");
        }
    }

    /* renamed from: b */
    public void m13897b() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC7022t(this, 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13889b(C2801e c2801e, AppLovinPostbackListener appLovinPostbackListener) {
        String appendQueryParameters = StringUtils.appendQueryParameters(c2801e.m14898f(), c2801e.m14901i(), ((Boolean) this.f25333a.m14652a(C2548c5.f23776q3)).booleanValue());
        if (this.f25335c == null) {
            WebView m13879a = m13879a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
            this.f25335c = m13879a;
            if (m13879a == null) {
                if (C2803p.m15039a()) {
                    this.f25334b.m15053b("WebTrackerManager", "Failed to fire postback since web view could not be created");
                }
                appLovinPostbackListener.onPostbackFailure(appendQueryParameters, -1);
                return;
            }
        }
        if (m13892c() && !this.f25336d) {
            if (C2803p.m15039a()) {
                this.f25334b.m15053b("WebTrackerManager", "Failed to fire postback since web view was not initialized in time");
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("top_main_method", "firePostback");
            hashMap.put("source", "webViewNotInitialized");
            hashMap.put("url", appendQueryParameters);
            this.f25333a.m14617E().m12568d(C2595h2.f24325n1, hashMap);
            appLovinPostbackListener.onPostbackFailure(appendQueryParameters, -1);
            return;
        }
        AbstractC2755s8.m14134a(this.f25335c, AbstractC8323vk.m35203n("al_firePostback('", appendQueryParameters, "')"), this.f25333a).m15673a(this.f25333a.m14706s0().m12638a("evaluateJavascriptPromise"), (C2852x4.b) new C1531X5(this, appLovinPostbackListener, appendQueryParameters, 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13881a() {
        WebView m13879a = m13879a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
        this.f25335c = m13879a;
        if (m13879a == null && C2803p.m15039a()) {
            this.f25334b.m15053b("WebTrackerManager", "Failed to preload postback web view");
        }
    }

    /* renamed from: a */
    public void m13896a(C2801e c2801e, AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC11393iA2(this, c2801e, appLovinPostbackListener, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13884a(AppLovinPostbackListener appLovinPostbackListener, String str, boolean z, String str2, String str3) {
        if (z) {
            appLovinPostbackListener.onPostbackSuccess(str);
            return;
        }
        appLovinPostbackListener.onPostbackFailure(str, -1);
        Map map = CollectionUtils.map("top_main_method", "firePostback");
        map.put("source", "evaluateJavascriptFailed");
        map.put("url", str);
        CollectionUtils.putStringIfValid("error_message", str3, map);
        this.f25333a.m14617E().m12568d(C2595h2.f24325n1, map);
    }

    /* renamed from: c */
    private boolean m13892c() {
        return ((Boolean) this.f25333a.m14652a(C2548c5.f23609X2)).booleanValue();
    }

    /* renamed from: a */
    private WebView m13878a(String str) {
        return m13879a(str, false);
    }

    /* renamed from: a */
    private WebView m13879a(String str, boolean z) {
        AbstractC2817t7.m15200b();
        WebView m15196b = AbstractC2817t7.m15196b(C2782l.m14609p(), "web tracker");
        if (m15196b == null) {
            return null;
        }
        m15196b.getSettings().setJavaScriptEnabled(true);
        m15196b.setWebViewClient(new a(z && m13892c()));
        AppLovinNetworkBridge.webviewLoadData(m15196b, "<html><head><link rel=\"icon\" href=\"data:,\">" + str + "</head><body></body></html>", "text/html", Constants.ENCODING);
        return m15196b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m13887b(WebView webView) {
        if (webView == null || !this.f25337e.remove(webView)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC11677jw2(webView, 1));
    }

    /* renamed from: b */
    public void m13898b(String str) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            if (C2803p.m15039a()) {
                this.f25334b.m15053b("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
        } else {
            if (!str.startsWith("<script")) {
                if (C2803p.m15039a()) {
                    this.f25334b.m15053b("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
                    return;
                }
                return;
            }
            AppLovinSdkUtils.runOnUiThread(new FA2(4, this, str));
        }
    }
}
