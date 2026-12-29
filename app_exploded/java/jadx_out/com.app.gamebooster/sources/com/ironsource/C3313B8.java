package com.ironsource;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3708X8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.InterfaceC5317k;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.B8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3313B8 implements InterfaceC3708X8 {

    /* renamed from: g */
    private static final String f28119g = "loadWithUrl | webView is not null";

    /* renamed from: h */
    private static final String f28120h = "B8";

    /* renamed from: i */
    private static final String f28121i = "file://";

    /* renamed from: a */
    private final String f28122a;

    /* renamed from: b */
    private String f28123b;

    /* renamed from: c */
    private WebView f28124c;

    /* renamed from: d */
    private C5457z8 f28125d;

    /* renamed from: e */
    private C5364u8 f28126e;

    /* renamed from: f */
    private Context f28127f;

    /* renamed from: com.ironsource.B8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f28128a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f28129b;

        /* renamed from: c */
        final /* synthetic */ String f28130c;

        public a(String str, JSONObject jSONObject, String str2) {
            this.f28128a = str;
            this.f28129b = jSONObject;
            this.f28130c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3313B8.this.f28124c != null) {
                C3511M8.m19033a(C3319Be.f28173q, new C3421H8().m18526a(C3597R5.f29657A, C3313B8.f28119g).m18527a());
            }
            try {
                C3313B8.this.m17806b(this.f28128a);
                IronSourceNetworkBridge.webviewLoadUrl(C3313B8.this.f28124c, C3313B8.this.m17804a(this.f28129b.getString("urlForWebView")));
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                jsonObjectInit.put("adViewId", C3313B8.this.f28122a);
                C3313B8.this.f28125d.m24945a(this.f28130c, jsonObjectInit);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                C3313B8.this.m17822b(this.f28128a, e.getMessage());
                C3511M8.m19033a(C3319Be.f28173q, new C3421H8().m18526a(C3597R5.f29657A, e.getMessage()).m18527a());
            }
        }
    }

    /* renamed from: com.ironsource.B8$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f28132a;

        /* renamed from: b */
        final /* synthetic */ String f28133b;

        public b(String str, String str2) {
            this.f28132a = str;
            this.f28133b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = C3313B8.this.f28124c;
                if (webView != null) {
                    webView.destroy();
                }
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                jsonObjectInit.put("adViewId", C3313B8.this.f28122a);
                C5457z8 c5457z8 = C3313B8.this.f28125d;
                if (c5457z8 != null) {
                    c5457z8.m24945a(this.f28132a, jsonObjectInit);
                    C3313B8.this.f28125d.m24948b();
                }
                C3313B8 c3313b8 = C3313B8.this;
                c3313b8.f28125d = null;
                c3313b8.f28127f = null;
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                Log.e(C3313B8.f28120h, "performCleanup | could not destroy ISNAdView webView ID: " + C3313B8.this.f28122a);
                C3511M8.m19033a(C3319Be.f28174r, new C3421H8().m18526a(C3597R5.f29657A, e.getMessage()).m18527a());
                C3313B8.this.m17822b(this.f28133b, e.getMessage());
            }
        }
    }

    /* renamed from: com.ironsource.B8$c */
    public class c implements InterfaceC3708X8.a {

        /* renamed from: a */
        final /* synthetic */ String f28135a;

        public c(String str) {
            this.f28135a = str;
        }

        @Override // com.ironsource.InterfaceC3708X8.a
        /* renamed from: a */
        public void mo17827a(String str) {
            Logger.m24169i(C3313B8.f28120h, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            C3313B8.this.m17822b(this.f28135a, str);
        }

        @Override // com.ironsource.InterfaceC3708X8.a
        /* renamed from: b */
        public void mo17828b(String str) {
            Logger.m24169i(C3313B8.f28120h, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) C3313B8.this.f28124c.getParent()).removeView(C3313B8.this.f28124c);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            C3313B8.this.m17810d();
        }
    }

    /* renamed from: com.ironsource.B8$d */
    public class d extends WebChromeClient {
        public /* synthetic */ d(C3313B8 c3313b8, int i) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/B8$d;->onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z");
            boolean safedk_B8$d_onCreateWindow_c2592f1e3ad06f54193b3b9b09626044 = safedk_B8$d_onCreateWindow_c2592f1e3ad06f54193b3b9b09626044(webView, z, z2, message);
            BrandSafetyUtils.onWebChromeClientCreateWindow(C5666h.f41167f, webView, message, safedk_B8$d_onCreateWindow_c2592f1e3ad06f54193b3b9b09626044);
            return safedk_B8$d_onCreateWindow_c2592f1e3ad06f54193b3b9b09626044;
        }

        public boolean safedk_B8$d_onCreateWindow_c2592f1e3ad06f54193b3b9b09626044(WebView p0, boolean p1, boolean p2, Message p3) {
            WebView webView = new WebView(p0.getContext());
            webView.setWebChromeClient(C3313B8.this.new d());
            webView.setWebViewClient(new e(C3313B8.this, 0));
            ((WebView.WebViewTransport) p3.obj).setWebView(webView);
            p3.sendToTarget();
            Logger.m24169i("onCreateWindow", "onCreateWindow");
            return true;
        }

        private d() {
        }
    }

    /* renamed from: com.ironsource.B8$e */
    public class e extends WebViewClient {
        public /* synthetic */ e(C3313B8 c3313b8, int i) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            com.safedk.android.utils.Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
            p0.startActivity(p1);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m24167e(C3313B8.f28120h, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        /* renamed from: safedk_B8$e_shouldOverrideUrlLoading_320d339e791e030c927100cac70c8f04 */
        public boolean m17829x3aa00f6b(WebView p0, String p1) {
            Context context = p0.getContext();
            Intent m23758a = new OpenUrlActivity.C5306e(new InterfaceC5317k.c()).m23760a(p1).m23762b(false).m23758a(context);
            m23758a.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, m23758a);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/B8$e;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m17829x3aa00f6b = m17829x3aa00f6b(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m17829x3aa00f6b);
            return m17829x3aa00f6b;
        }

        private e() {
        }
    }

    public C3313B8(InterfaceC5421x8 interfaceC5421x8, Context context, String str, C5364u8 c5364u8) {
        this.f28127f = context;
        C5457z8 c5457z8 = new C5457z8();
        this.f28125d = c5457z8;
        c5457z8.m24954g(str);
        this.f28122a = str;
        this.f28125d.m24941a(interfaceC5421x8);
        this.f28126e = c5364u8;
    }

    @Override // com.ironsource.InterfaceC3708X8
    public WebView getPresentingView() {
        return this.f28124c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f28125d.m24950c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m17810d() {
        mo17818a("", "");
    }

    /* renamed from: a */
    public String m17817a() {
        return this.f28122a;
    }

    /* renamed from: b */
    public C5457z8 m17821b() {
        return this.f28125d;
    }

    /* renamed from: c */
    public C5364u8 m17824c() {
        return this.f28126e;
    }

    /* renamed from: e */
    public void m17826e(String str) {
        this.f28123b = str;
    }

    /* renamed from: d */
    private String m17809d(String str) {
        String substring = str.substring(str.indexOf("/") + 1);
        return substring.substring(substring.indexOf("/"));
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public void mo17820a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f28125d.m24952e(str);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            Logger.m24169i(f28120h, "sendHandleGetViewVisibility fail with reason: " + e2.getMessage());
        }
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: b */
    public void mo17823b(JSONObject jSONObject, String str, String str2) {
        C5032h8.f35160a.m21895d(new a(str2, jSONObject, str));
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: c */
    public void mo17825c(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            this.f28125d.m24944a(jSONObject.getString("params"), str, str2);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            Logger.m24169i(f28120h, "sendMessageToAd fail message: " + e2.getMessage());
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"AddJavascriptInterface"})
    /* renamed from: b */
    public void m17806b(String str) {
        Logger.m24169i(f28120h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f28127f);
        this.f28124c = webView;
        IronSourceNetworkBridge.webviewAddJavascriptInterface(webView, new C5439y8(this), C5383v8.f38071e);
        this.f28124c.setWebViewClient(new C3295A8(new c(str)));
        this.f28124c.setWebChromeClient(new d(this, 0));
        C5392vh.m24539a(this.f28124c);
        this.f28125d.m24940a(this.f28124c);
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public synchronized void mo17818a(String str, String str2) {
        if (this.f28127f == null) {
            return;
        }
        Logger.m24169i(f28120h, "performCleanup");
        C5032h8.f35160a.m21895d(new b(str, str2));
    }

    /* renamed from: c */
    private boolean m17808c(String str) {
        return str.startsWith(".");
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public void mo17819a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            m17822b(str3, C5126m4.c.f35790D);
            return;
        }
        Logger.m24169i(f28120h, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(C5126m4.i.f35998w0)) {
                this.f28124c.onPause();
                this.f28125d.m24953f(str2);
            } else if (str.equals(C5126m4.i.f36000x0)) {
                this.f28124c.onResume();
                this.f28125d.m24953f(str2);
            } else {
                m17822b(str3, C5126m4.c.f35789C);
            }
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            m17822b(str3, C5126m4.c.f35791E);
        }
    }

    /* renamed from: b */
    public void m17822b(String str, String str2) {
        C5457z8 c5457z8 = this.f28125d;
        if (c5457z8 != null) {
            c5457z8.m24943a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m17804a(String str) {
        if (!m17808c(str)) {
            return str;
        }
        return f28121i + this.f28123b + m17809d(str);
    }
}
