package com.applovin.sdk;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2861y4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinWebViewActivity extends Activity {
    public static final String EVENT_DISMISSED_VIA_BACK_BUTTON = "dismissed_via_back_button";
    public static final String INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON = "immersive_mode_on";
    public static final String INTENT_EXTRA_KEY_LOAD_URL = "load_url";
    public static final String INTENT_EXTRA_KEY_SDK_KEY = "sdk_key";
    public static final String URI_PATH_WEBVIEW_EVENT = "webview_event";

    /* renamed from: a */
    private final AtomicBoolean f26555a = new AtomicBoolean();

    /* renamed from: b */
    private String f26556b;

    /* renamed from: c */
    private WebView f26557c;

    /* renamed from: d */
    private EventListener f26558d;

    public interface EventListener {
        void onReceivedEvent(String str);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    public void loadUrl(String str, EventListener eventListener) {
        this.f26558d = eventListener;
        this.f26556b = str;
        this.f26555a.set(false);
        WebView webView = this.f26557c;
        if (webView != null) {
            AppLovinNetworkBridge.webviewLoadUrl(webView, str);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        EventListener eventListener = this.f26558d;
        if (eventListener != null) {
            eventListener.onReceivedEvent(EVENT_DISMISSED_VIA_BACK_BUTTON);
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (TextUtils.isEmpty(getIntent().getStringExtra("sdk_key"))) {
            C2803p.m15046h("AppLovinWebViewActivity", "No SDK key specified");
            finish();
            return;
        }
        C2782l m15979a = AppLovinSdk.getInstance(getApplicationContext()).m15979a();
        AbstractC2621j8.m12752a(findViewById(android.R.id.content), m15979a);
        m15986a(m15979a);
        if (getIntent().getBooleanExtra(INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON, false)) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
        String stringExtra = getIntent().getStringExtra(INTENT_EXTRA_KEY_LOAD_URL);
        if (StringUtils.isValidString(stringExtra)) {
            this.f26556b = stringExtra;
        }
        if (StringUtils.isValidString(this.f26556b)) {
            this.f26557c.loadUrl(this.f26556b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15986a(C2782l c2782l) {
        WebView m15196b = AbstractC2817t7.m15196b(this, "WebView Activity");
        this.f26557c = m15196b;
        if (m15196b == null) {
            finish();
            return;
        }
        setContentView(m15196b);
        WebSettings settings = this.f26557c.getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        this.f26557c.setVerticalScrollBarEnabled(true);
        this.f26557c.setHorizontalScrollBarEnabled(true);
        this.f26557c.setScrollBarStyle(33554432);
        this.f26557c.setWebViewClient(new C2911a(c2782l));
    }

    /* renamed from: com.applovin.sdk.AppLovinWebViewActivity$a */
    public class C2911a extends AbstractC2861y4 {

        /* renamed from: a */
        final /* synthetic */ C2782l f26559a;

        public C2911a(C2782l c2782l) {
            this.f26559a = c2782l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m15991a(C2782l c2782l) {
            if (!((Boolean) c2782l.m14652a(C2548c5.f23662d6)).booleanValue() || !AppLovinWebViewActivity.this.f26555a.compareAndSet(false, true)) {
                AppLovinWebViewActivity.this.finish();
                return;
            }
            AppLovinWebViewActivity.this.m15986a(c2782l);
            if (StringUtils.isValidString(AppLovinWebViewActivity.this.f26556b)) {
                AppLovinNetworkBridge.webviewLoadUrl(AppLovinWebViewActivity.this.f26557c, AppLovinWebViewActivity.this.f26556b);
            }
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41162a, view, url);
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
            if (AppLovinWebViewActivity.this.f26557c == webView) {
                AppLovinWebViewActivity.this.f26557c.destroy();
                AppLovinWebViewActivity.this.f26557c = null;
                AppLovinWebViewActivity appLovinWebViewActivity = AppLovinWebViewActivity.this;
                final C2782l c2782l = this.f26559a;
                appLovinWebViewActivity.runOnUiThread(new Runnable() { // from class: com.applovin.sdk.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppLovinWebViewActivity.C2911a.this.m15991a(c2782l);
                    }
                });
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        /* renamed from: safedk_AppLovinWebViewActivity$a_shouldOverrideUrlLoading_3b7a72572afa404b133fbd6043a20e05 */
        public boolean m15993x1780133c(WebView p0, String p1) {
            Uri parse = Uri.parse(p1);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            String path = parse.getPath();
            this.f26559a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Handling url load: ", p1, this.f26559a.m14635Q(), "AppLovinWebViewActivity");
            }
            if (!"applovin".equalsIgnoreCase(scheme) || !"com.applovin.sdk".equalsIgnoreCase(host) || AppLovinWebViewActivity.this.f26558d == null) {
                return super.shouldOverrideUrlLoading(p0, p1);
            }
            if (!path.endsWith(AppLovinWebViewActivity.URI_PATH_WEBVIEW_EVENT)) {
                return true;
            }
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            String str = queryParameterNames.isEmpty() ? "" : (String) queryParameterNames.toArray()[0];
            if (!StringUtils.isValidString(str)) {
                this.f26559a.m14635Q();
                if (!C2803p.m15039a()) {
                    return true;
                }
                this.f26559a.m14635Q().m15053b("AppLovinWebViewActivity", "Failed to parse WebView event parameter");
                return true;
            }
            String p12 = parse.getQueryParameter(str);
            this.f26559a.m14635Q();
            if (C2803p.m15039a()) {
                this.f26559a.m14635Q().m15050a("AppLovinWebViewActivity", AbstractC9327Mm1.m4812s("Parsed WebView event parameter name: ", str, " and value: ", p12));
            }
            AppLovinWebViewActivity.this.f26558d.onReceivedEvent(p12);
            return true;
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinWebViewActivity$a;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m15993x1780133c = m15993x1780133c(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, webView, str, m15993x1780133c);
            return m15993x1780133c;
        }

        @Override // com.applovin.impl.AbstractC2861y4
        /* renamed from: a */
        public Map mo11708a() {
            return CollectionUtils.hashMap("name", "AppLovinWebViewActivity");
        }
    }
}
