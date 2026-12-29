package com.ironsource.sdk.controller;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.C3327C4;
import com.ironsource.C3373Ee;
import com.ironsource.C3483Kg;
import com.ironsource.C3721Y3;
import com.ironsource.C5039hf;
import com.ironsource.C5053ia;
import com.ironsource.C5126m4;
import com.ironsource.C5404wa;
import com.ironsource.InterfaceC5023h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class OpenUrlActivity extends Activity {

    /* renamed from: k */
    private static final String f37327k = "OpenUrlActivity";

    /* renamed from: l */
    private static final int f37328l = SDKUtils.generateViewId();

    /* renamed from: m */
    private static final int f37329m = SDKUtils.generateViewId();

    /* renamed from: b */
    private C5328v f37331b;

    /* renamed from: c */
    private ProgressBar f37332c;

    /* renamed from: d */
    boolean f37333d;

    /* renamed from: e */
    private RelativeLayout f37334e;

    /* renamed from: f */
    private String f37335f;

    /* renamed from: a */
    private WebView f37330a = null;

    /* renamed from: g */
    private final Handler f37336g = new Handler(Looper.getMainLooper());

    /* renamed from: h */
    private boolean f37337h = false;

    /* renamed from: i */
    private final C3373Ee f37338i = new C3373Ee();

    /* renamed from: j */
    private final Runnable f37339j = new RunnableC5303b();

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$a */
    public class ViewOnSystemUiVisibilityChangeListenerC5302a implements View.OnSystemUiVisibilityChangeListener {
        public ViewOnSystemUiVisibilityChangeListenerC5302a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            if ((i & 4098) == 0) {
                OpenUrlActivity openUrlActivity = OpenUrlActivity.this;
                openUrlActivity.f37336g.removeCallbacks(openUrlActivity.f37339j);
                OpenUrlActivity openUrlActivity2 = OpenUrlActivity.this;
                openUrlActivity2.f37336g.postDelayed(openUrlActivity2.f37339j, 500L);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$b */
    public class RunnableC5303b implements Runnable {
        public RunnableC5303b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.f37337h));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$c */
    public class C5304c extends WebViewClient {
        public /* synthetic */ C5304c(OpenUrlActivity openUrlActivity, int i) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.f37332c.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity$c;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, webView, str);
            m23755x69819635(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity$c;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, i, str, str2);
            m23756xaa6101cd(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            com.ironsource.sdk.utils.Logger.m24167e(OpenUrlActivity.f37327k, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            OpenUrlActivity.this.finish();
            return true;
        }

        /* renamed from: safedk_OpenUrlActivity$c_onPageStarted_c4b32d45bcee73f84e3034882f9b4fe5 */
        public void m23755x69819635(WebView p0, String p1, Bitmap p2) {
            super.onPageStarted(p0, p1, p2);
            OpenUrlActivity.this.f37332c.setVisibility(0);
        }

        /* renamed from: safedk_OpenUrlActivity$c_onReceivedError_bd764cf9b7792911f2a6b9a9b2c60c80 */
        public void m23756xaa6101cd(WebView p0, int p1, String p2, String p3) {
            C5328v c5328v;
            super.onReceivedError(p0, p1, p2, p3);
            try {
                C3721Y3 featureFlagCatchUrlError = FeaturesManager.getInstance().getFeatureFlagCatchUrlError();
                if (featureFlagCatchUrlError.mo20242b()) {
                    if (featureFlagCatchUrlError.m20244e() && (c5328v = OpenUrlActivity.this.f37331b) != null) {
                        c5328v.m24085d(p2, p3);
                    }
                    if (featureFlagCatchUrlError.m20243d()) {
                        OpenUrlActivity.this.finish();
                    }
                }
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
            }
        }

        /* renamed from: safedk_OpenUrlActivity$c_shouldOverrideUrlLoading_40992ed28c4c47c03c78f7969ca723df */
        public boolean m23757xcfeb95c5(WebView p0, String p1) {
            if (!new C5039hf(p1, C5404wa.m24577e().m24585d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().mo20242b()).m21932a()) {
                return super.shouldOverrideUrlLoading(p0, p1);
            }
            try {
                C3483Kg.m18897a(OpenUrlActivity.this, p1);
                OpenUrlActivity.this.f37331b.m24050A();
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                StringBuilder sb = new StringBuilder();
                if (e instanceof ActivityNotFoundException) {
                    sb.append(C5126m4.c.f35816x);
                } else {
                    sb.append(C5126m4.c.f35817y);
                }
                C5328v c5328v = OpenUrlActivity.this.f37331b;
                if (c5328v != null) {
                    c5328v.m24085d(sb.toString(), p1);
                }
            }
            OpenUrlActivity.this.finish();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity$c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m23757xcfeb95c5 = m23757xcfeb95c5(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m23757xcfeb95c5);
            return m23757xcfeb95c5;
        }

        private C5304c() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$d */
    public static class C5305d {

        /* renamed from: a */
        static final String f37343a = "is_store";

        /* renamed from: b */
        static final String f37344b = "external_url";

        /* renamed from: c */
        static final String f37345c = "secondary_web_view";

        /* renamed from: d */
        static final String f37346d = "immersive";

        /* renamed from: e */
        static final String f37347e = "no activity to handle url";

        /* renamed from: f */
        static final String f37348f = "activity failed to open with unspecified reason";

        private C5305d() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.OpenUrlActivity$e */
    public static class C5306e {

        /* renamed from: a */
        private final InterfaceC5023h f37349a;

        /* renamed from: b */
        private int f37350b;

        /* renamed from: c */
        private String f37351c;

        /* renamed from: d */
        private boolean f37352d = false;

        /* renamed from: e */
        private boolean f37353e = false;

        /* renamed from: f */
        private boolean f37354f = false;

        public C5306e(InterfaceC5023h interfaceC5023h) {
            this.f37349a = interfaceC5023h;
        }

        /* renamed from: a */
        public C5306e m23759a(int i) {
            this.f37350b = i;
            return this;
        }

        /* renamed from: b */
        public C5306e m23762b(boolean z) {
            this.f37352d = z;
            return this;
        }

        /* renamed from: c */
        public C5306e m23763c(boolean z) {
            this.f37353e = z;
            return this;
        }

        /* renamed from: a */
        public C5306e m23760a(String str) {
            this.f37351c = str;
            return this;
        }

        /* renamed from: a */
        public C5306e m23761a(boolean z) {
            this.f37354f = z;
            return this;
        }

        /* renamed from: a */
        public Intent m23758a(Context context) {
            Intent mo21850a = this.f37349a.mo21850a(context);
            mo21850a.putExtra("external_url", this.f37351c);
            mo21850a.putExtra("secondary_web_view", this.f37352d);
            mo21850a.putExtra("is_store", this.f37353e);
            mo21850a.putExtra(C5126m4.i.f36001y, this.f37354f);
            if (!(context instanceof Activity)) {
                mo21850a.setFlags(this.f37350b);
            }
            return mo21850a;
        }
    }

    /* renamed from: f */
    private void m23753f() {
        getWindow().setFlags(1024, 1024);
    }

    /* renamed from: g */
    private void m23754g() {
        ViewGroup viewGroup;
        C5328v c5328v = this.f37331b;
        if (c5328v != null) {
            c5328v.m24081b(false, "secondary");
            if (this.f37334e == null || (viewGroup = (ViewGroup) this.f37330a.getParent()) == null) {
                return;
            }
            if (viewGroup.findViewById(f37328l) != null) {
                viewGroup.removeView(this.f37330a);
            }
            if (viewGroup.findViewById(f37329m) != null) {
                viewGroup.removeView(this.f37332c);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41167f, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void finish() {
        C5328v c5328v;
        if (this.f37333d && (c5328v = this.f37331b) != null) {
            c5328v.m24083c(C5126m4.i.f35971j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.f37330a.stopLoading();
        this.f37330a.clearHistory();
        try {
            IronSourceNetworkBridge.webviewLoadUrl(this.f37330a, str);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            com.ironsource.sdk.utils.Logger.m24167e(f37327k, "OpenUrlActivity:: loadUrl: " + th.toString());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f37330a.canGoBack()) {
            this.f37330a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ironsource.sdk.utils.Logger.m24169i(f37327k, "onCreate()");
        try {
            this.f37331b = (C5328v) C5053ia.m22031b((Context) this).mo22040a().m23852k();
            m23752e();
            m23753f();
            Bundle extras = getIntent().getExtras();
            this.f37335f = extras.getString("external_url");
            this.f37333d = extras.getBoolean("secondary_web_view");
            boolean booleanExtra = getIntent().getBooleanExtra(C5126m4.i.f36001y, false);
            this.f37337h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC5302a());
                runOnUiThread(this.f37339j);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f37334e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
            this.f37338i.m18241a((View) this.f37334e, (Integer) (-16777216));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f37338i.m18242b(this.f37334e);
        m23748c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f37337h && (i == 25 || i == 24)) {
            this.f37336g.postDelayed(this.f37339j, 500L);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m23754g();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m23746b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f37337h && z) {
            runOnUiThread(this.f37339j);
        }
    }

    /* renamed from: a */
    private void m23744a() {
        if (this.f37332c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, R.style.Theme.Holo.Light.Dialog));
            this.f37332c = progressBar;
            progressBar.setId(f37329m);
        }
        if (findViewById(f37329m) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f37332c.setLayoutParams(layoutParams);
            this.f37332c.setVisibility(4);
            this.f37334e.addView(this.f37332c);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: b */
    private void m23746b() {
        if (this.f37330a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.f37330a = webView;
            webView.setId(f37328l);
            this.f37330a.getSettings().setJavaScriptEnabled(true);
            this.f37330a.setWebViewClient(new C5304c(this, 0));
            loadUrl(this.f37335f);
        }
        if (findViewById(f37328l) == null) {
            this.f37334e.addView(this.f37330a, new RelativeLayout.LayoutParams(-1, -1));
        }
        m23744a();
        C5328v c5328v = this.f37331b;
        if (c5328v != null) {
            c5328v.m24081b(true, "secondary");
        }
    }

    /* renamed from: c */
    private void m23748c() {
        WebView webView = this.f37330a;
        if (webView != null) {
            webView.destroy();
        }
    }

    /* renamed from: d */
    private void m23749d() {
        getWindow().addFlags(16);
    }

    /* renamed from: e */
    private void m23752e() {
        requestWindowFeature(1);
    }
}
