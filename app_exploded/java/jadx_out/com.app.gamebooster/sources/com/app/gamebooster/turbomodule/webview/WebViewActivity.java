package com.app.gamebooster.turbomodule.webview;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.ComponentActivity;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC12631pn2;
import p000.AbstractC13100sh0;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.C11411iI1;
import p000.C11441iX1;
import p000.C11665js2;
import p000.C11839kw1;
import p000.C12994s00;
import p000.C13157t00;
import p000.InterfaceC9255Ld1;
import p000.Ir2;
import p000.Jr2;
import p000.Kr2;
import p000.Nr2;
import p000.RQ1;
import p000.ViewOnClickListenerC7924pv;
import p000.Zn2;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Dr2", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WebViewActivity extends ComponentActivity {

    /* renamed from: o */
    public static final /* synthetic */ int f26645o = 0;

    /* renamed from: b */
    public String f26646b;

    /* renamed from: c */
    public C11665js2 f26647c;

    /* renamed from: d */
    public RQ1 f26648d;

    /* renamed from: e */
    public FrameLayout f26649e;

    /* renamed from: f */
    public WebView f26650f;

    /* renamed from: g */
    public ProgressBar f26651g;

    /* renamed from: h */
    public Ir2 f26652h;

    /* renamed from: l */
    public boolean f26656l;

    /* renamed from: m */
    public long f26657m;

    /* renamed from: i */
    public final AtomicBoolean f26653i = new AtomicBoolean(false);

    /* renamed from: j */
    public final AtomicBoolean f26654j = new AtomicBoolean(false);

    /* renamed from: k */
    public final AtomicBoolean f26655k = new AtomicBoolean(false);

    /* renamed from: n */
    public final Zn2 f26658n = new Zn2(this, 3);

    /* renamed from: e */
    public static final void m16084e(WebViewActivity webViewActivity, WebView webView) {
        if (webViewActivity.f26656l) {
            return;
        }
        webViewActivity.f26656l = true;
        FrameLayout frameLayout = webViewActivity.f26649e;
        if (frameLayout == null) {
            AbstractC10379bz0.m10851d0("container");
            throw null;
        }
        frameLayout.removeCallbacks(webViewActivity.f26658n);
        ProgressBar progressBar = webViewActivity.f26651g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        webView.animate().alpha(1.0f).setDuration(150L).start();
    }

    /* renamed from: i */
    public static int m16085i(int i, String str) {
        Object m34972o;
        try {
            m34972o = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object valueOf = Integer.valueOf(i);
        if (m34972o instanceof C11411iI1) {
            m34972o = valueOf;
        }
        return ((Number) m34972o).intValue();
    }

    /* renamed from: f */
    public final void m16086f(String str, String str2) {
        if (this.f26653i.compareAndSet(false, true)) {
            Intent intent = new Intent();
            intent.putExtra("instanceId", m16088h());
            intent.putExtra("errorCode", str);
            intent.putExtra("errorMessage", str2);
            setResult(-1, intent);
            finish();
            String m16088h = m16088h();
            AbstractC10379bz0.m10865q(str2, "errorMessage");
            WeakReference weakReference = Nr2.f10493a;
            NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
            if (nativeWebViewModule == null) {
                Log.d("NativeWebView", "emit failure: module is gone, event dropped");
            } else {
                nativeWebViewModule.dispatchFailure$app_productionRelease(m16088h, str, str2);
            }
        }
    }

    /* renamed from: g */
    public final void m16087g(String str, String str2, String str3) {
        if (this.f26653i.compareAndSet(false, true)) {
            long currentTimeMillis = System.currentTimeMillis() - this.f26657m;
            Intent intent = new Intent();
            intent.putExtra("instanceId", m16088h());
            intent.putExtra("reason", str);
            intent.putExtra("url", str2);
            intent.putExtra("matchedPattern", str3);
            intent.putExtra("durationMs", currentTimeMillis);
            setResult(-1, intent);
            finish();
            String m16088h = m16088h();
            WeakReference weakReference = Nr2.f10493a;
            NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
            if (nativeWebViewModule == null) {
                Log.d("NativeWebView", "emit outcome: module is gone, event dropped");
            } else {
                nativeWebViewModule.dispatchOutcome$app_productionRelease(m16088h, str, str2, str3, currentTimeMillis);
            }
        }
    }

    /* renamed from: h */
    public final String m16088h() {
        String str = this.f26646b;
        if (str != null) {
            return str;
        }
        AbstractC10379bz0.m10851d0("instanceId");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: j */
    public final void m16089j(int i) {
        WebView webView = new WebView(this);
        this.f26650f = webView;
        WebSettings settings = webView.getSettings();
        C11665js2 c11665js2 = this.f26647c;
        if (c11665js2 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        settings.setJavaScriptEnabled(c11665js2.f50432i);
        C11665js2 c11665js22 = this.f26647c;
        if (c11665js22 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        settings.setDomStorageEnabled(c11665js22.f50433j);
        C11665js2 c11665js23 = this.f26647c;
        if (c11665js23 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        settings.setCacheMode(c11665js23.f50434k ? -1 : 2);
        settings.setMixedContentMode(2);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        WebView webView2 = this.f26650f;
        if (webView2 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView2.setLayerType(2, null);
        WebView webView3 = this.f26650f;
        if (webView3 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView3.setBackgroundColor(i);
        WebView webView4 = this.f26650f;
        if (webView4 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView4.setOverScrollMode(2);
        WebView webView5 = this.f26650f;
        if (webView5 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView5.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        WebView webView6 = this.f26650f;
        if (webView6 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        if (this.f26647c == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        cookieManager.setAcceptThirdPartyCookies(webView6, !r5.f50435l);
        C11665js2 c11665js24 = this.f26647c;
        if (c11665js24 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        if (c11665js24.f50435l) {
            WebView webView7 = this.f26650f;
            if (webView7 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView7.clearCache(true);
            WebStorage.getInstance().deleteAllData();
        }
        C11665js2 c11665js25 = this.f26647c;
        if (c11665js25 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        if (c11665js25.f50443t.length() > 0) {
            String m16088h = m16088h();
            C11665js2 c11665js26 = this.f26647c;
            if (c11665js26 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            Ir2 ir2 = new Ir2(m16088h, c11665js26.f50425b, c11665js26.f50444u);
            this.f26652h = ir2;
            WebView webView8 = this.f26650f;
            if (webView8 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            C11665js2 c11665js27 = this.f26647c;
            if (c11665js27 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            webView8.addJavascriptInterface(ir2, c11665js27.f50443t);
        }
        WebView webView9 = this.f26650f;
        if (webView9 == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView9.setWebViewClient(new C11839kw1(this, 1));
        FrameLayout frameLayout = this.f26649e;
        if (frameLayout == null) {
            AbstractC10379bz0.m10851d0("container");
            throw null;
        }
        WebView webView10 = this.f26650f;
        if (webView10 != null) {
            frameLayout.addView(webView10, new FrameLayout.LayoutParams(-1, -1));
        } else {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.List] */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map map;
        Set<String> keySet;
        super.onCreate(bundle);
        Bundle bundleExtra = getIntent().getBundleExtra("com.app.gamebooster.webview.OPTIONS");
        if (bundleExtra == null) {
            setResult(0);
            finish();
            return;
        }
        Bundle bundle2 = bundleExtra.getBundle("headers");
        if (bundle2 == null || (keySet = bundle2.keySet()) == null) {
            map = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str : keySet) {
                String string = bundle2.getString(str);
                Pair pair = string != null ? new Pair(str, string) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            map = AbstractC10949fW0.m29447t0(arrayList);
        }
        if (map == null) {
            map = C13157t00.f57499a;
        }
        Map map2 = map;
        String string2 = bundleExtra.getString("instanceId");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundleExtra.getString("url");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = bundleExtra.getString("backgroundColor");
        if (string4 == null) {
            string4 = "";
        }
        boolean z = bundleExtra.getBoolean("showCloseButton");
        String string5 = bundleExtra.getString("closeButtonPosition");
        if (string5 == null) {
            string5 = "";
        }
        boolean z2 = bundleExtra.getBoolean("showLoadingIndicator");
        String string6 = bundleExtra.getString("loadingIndicatorColor");
        if (string6 == null) {
            string6 = "";
        }
        boolean z3 = bundleExtra.getBoolean("javaScriptEnabled");
        boolean z4 = bundleExtra.getBoolean("domStorageEnabled");
        boolean z5 = bundleExtra.getBoolean("cacheEnabled");
        boolean z6 = bundleExtra.getBoolean("incognito");
        boolean z7 = bundleExtra.getBoolean("sharedCookiesEnabled");
        boolean z8 = bundleExtra.getBoolean("androidBackGoesBack");
        List stringArrayList = bundleExtra.getStringArrayList("closeOnUrlPatterns");
        List list = C12994s00.f56619a;
        if (stringArrayList == null) {
            stringArrayList = list;
        }
        String str2 = string2;
        ArrayList<String> stringArrayList2 = bundleExtra.getStringArrayList("blockedUrlPatterns");
        List list2 = stringArrayList2 == null ? list : stringArrayList2;
        ArrayList<String> stringArrayList3 = bundleExtra.getStringArrayList("externalUrlPatterns");
        List list3 = stringArrayList3 == null ? list : stringArrayList3;
        ArrayList<String> stringArrayList4 = bundleExtra.getStringArrayList("singleLoadUrlPatterns");
        List list4 = stringArrayList4 == null ? list : stringArrayList4;
        boolean z9 = bundleExtra.getBoolean("clearHistoryAfterFirstNonSingleLoad");
        String string7 = bundleExtra.getString("messageHandlerName");
        String str3 = string7 != null ? string7 : "";
        ArrayList<String> stringArrayList5 = bundleExtra.getStringArrayList("messageAllowedOrigins");
        this.f26647c = new C11665js2(str2, string3, map2, string4, z, string5, z2, string6, z3, z4, z5, z6, z7, z8, stringArrayList, list2, list3, list4, z9, str3, stringArrayList5 == null ? list : stringArrayList5, bundleExtra.getLong("initialLoadTimeoutMs"));
        this.f26646b = str2;
        this.f26657m = System.currentTimeMillis();
        if (bundle != null) {
            m16086f("WEBVIEW_HOST_DESTROYED", "The web view was recreated before it could report an outcome.");
            return;
        }
        C11665js2 c11665js2 = this.f26647c;
        if (c11665js2 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        this.f26648d = new RQ1((List) c11665js2.f50439p, (List) c11665js2.f50440q, (List) c11665js2.f50441r, (List) c11665js2.f50438o);
        C11665js2 c11665js22 = this.f26647c;
        if (c11665js22 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        int m16085i = m16085i(-16777216, c11665js22.f50427d);
        getWindow().getDecorView().setBackgroundColor(m16085i);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(m16085i);
        this.f26649e = frameLayout;
        setContentView(frameLayout);
        try {
            m16089j(m16085i);
            C11665js2 c11665js23 = this.f26647c;
            if (c11665js23 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (c11665js23.f50430g) {
                ProgressBar progressBar = new ProgressBar(this);
                progressBar.setIndeterminate(true);
                C11665js2 c11665js24 = this.f26647c;
                if (c11665js24 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                progressBar.setIndeterminateTintList(ColorStateList.valueOf(m16085i(-1, c11665js24.f50431h)));
                this.f26651g = progressBar;
                FrameLayout frameLayout2 = this.f26649e;
                if (frameLayout2 == null) {
                    AbstractC10379bz0.m10851d0("container");
                    throw null;
                }
                frameLayout2.addView(progressBar, new FrameLayout.LayoutParams(-2, -2, 17));
            }
            C11665js2 c11665js25 = this.f26647c;
            if (c11665js25 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (c11665js25.f50428e) {
                Jr2 jr2 = new Jr2(this);
                int i = (int) (42 * getResources().getDisplayMetrics().density);
                final int i2 = (int) (16 * getResources().getDisplayMetrics().density);
                C11665js2 c11665js26 = this.f26647c;
                if (c11665js26 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                int i3 = c11665js26.f50429f.equals("topLeft") ? 8388611 : 8388613;
                jr2.setOnClickListener(new ViewOnClickListenerC7924pv(this, 20));
                FrameLayout frameLayout3 = this.f26649e;
                if (frameLayout3 == null) {
                    AbstractC10379bz0.m10851d0("container");
                    throw null;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i, i3 | 48);
                layoutParams.topMargin = i2;
                layoutParams.setMarginStart(i2);
                layoutParams.setMarginEnd(i2);
                frameLayout3.addView(jr2, layoutParams);
                InterfaceC9255Ld1 interfaceC9255Ld1 = new InterfaceC9255Ld1() { // from class: Cr2
                    @Override // p000.InterfaceC9255Ld1
                    /* renamed from: j */
                    public final Qt2 mo1405j(View view, Qt2 qt2) {
                        int i4 = WebViewActivity.f26645o;
                        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                        C9670Sw0 mo2445g = qt2.f12764a.mo2445g(519);
                        AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        AbstractC10379bz0.m10863o(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        ((FrameLayout.LayoutParams) layoutParams2).topMargin = i2 + mo2445g.f14253b;
                        view.requestLayout();
                        return qt2;
                    }
                };
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(jr2, interfaceC9255Ld1);
            }
            AbstractC13100sh0.m34365m(getOnBackPressedDispatcher(), this, new C11441iX1(this, 13));
            Kr2.f8238a = new WeakReference(this);
            RQ1 rq1 = this.f26648d;
            if (rq1 == null) {
                AbstractC10379bz0.m10851d0("policy");
                throw null;
            }
            C11665js2 c11665js27 = this.f26647c;
            if (c11665js27 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (RQ1.m6382n(c11665js27.f50425b, (ArrayList) rq1.f13111c)) {
                this.f26654j.set(true);
            }
            C11665js2 c11665js28 = this.f26647c;
            if (c11665js28 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (c11665js28.f50436m && !c11665js28.f50435l) {
                CookieManager.getInstance().flush();
            }
            WebView webView = this.f26650f;
            if (webView == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            C11665js2 c11665js29 = this.f26647c;
            if (c11665js29 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            webView.loadUrl(c11665js29.f50425b, c11665js29.f50426c);
            C11665js2 c11665js210 = this.f26647c;
            if (c11665js210 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            long j = c11665js210.f50445v;
            if (j > 0) {
                FrameLayout frameLayout4 = this.f26649e;
                if (frameLayout4 == null) {
                    AbstractC10379bz0.m10851d0("container");
                    throw null;
                }
                frameLayout4.postDelayed(this.f26658n, j);
            }
        } catch (RuntimeException e) {
            AbstractC6925S.m30742A("NativeWebView", "Failed to initialize the web view", e);
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to initialize the web view.";
            }
            m16086f("WEBVIEW_PRESENTATION_FAILED", message);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (this.f26646b != null && this.f26653i.compareAndSet(false, true)) {
            String m16088h = m16088h();
            WeakReference weakReference = Nr2.f10493a;
            NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
            if (nativeWebViewModule == null) {
                Log.d("NativeWebView", "emit failure: module is gone, event dropped");
            } else {
                nativeWebViewModule.dispatchFailure$app_productionRelease(m16088h, "WEBVIEW_HOST_DESTROYED", "The web view was destroyed before it could report an outcome.");
            }
        }
        FrameLayout frameLayout = this.f26649e;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.f26658n);
        }
        WeakReference weakReference2 = Kr2.f8238a;
        if ((weakReference2 != null ? (WebViewActivity) weakReference2.get() : null) == this) {
            Kr2.f8238a = null;
        }
        if (this.f26650f != null) {
            C11665js2 c11665js2 = this.f26647c;
            if (c11665js2 == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (c11665js2.f50443t.length() > 0) {
                WebView webView = this.f26650f;
                if (webView == null) {
                    AbstractC10379bz0.m10851d0("webView");
                    throw null;
                }
                C11665js2 c11665js22 = this.f26647c;
                if (c11665js22 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                webView.removeJavascriptInterface(c11665js22.f50443t);
            }
            WebView webView2 = this.f26650f;
            if (webView2 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView2.stopLoading();
            WebView webView3 = this.f26650f;
            if (webView3 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView3.setWebChromeClient(null);
            WebView webView4 = this.f26650f;
            if (webView4 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView4.setWebViewClient(new WebViewClient());
            WebView webView5 = this.f26650f;
            if (webView5 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView5.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            WebView webView6 = this.f26650f;
            if (webView6 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView6.clearHistory();
            WebView webView7 = this.f26650f;
            if (webView7 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            ViewParent parent = webView7.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                WebView webView8 = this.f26650f;
                if (webView8 == null) {
                    AbstractC10379bz0.m10851d0("webView");
                    throw null;
                }
                viewGroup.removeView(webView8);
            }
            WebView webView9 = this.f26650f;
            if (webView9 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView9.removeAllViews();
            WebView webView10 = this.f26650f;
            if (webView10 == null) {
                AbstractC10379bz0.m10851d0("webView");
                throw null;
            }
            webView10.destroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        WebView webView = this.f26650f;
        if (webView == null) {
            return;
        }
        if (webView == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView.onPause();
        WebView webView2 = this.f26650f;
        if (webView2 != null) {
            webView2.pauseTimers();
        } else {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        WebView webView = this.f26650f;
        if (webView == null) {
            return;
        }
        if (webView == null) {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
        webView.onResume();
        WebView webView2 = this.f26650f;
        if (webView2 != null) {
            webView2.resumeTimers();
        } else {
            AbstractC10379bz0.m10851d0("webView");
            throw null;
        }
    }
}
