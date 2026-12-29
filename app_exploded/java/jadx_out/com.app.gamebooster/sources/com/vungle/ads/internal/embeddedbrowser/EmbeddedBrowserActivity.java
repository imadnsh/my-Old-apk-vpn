package com.vungle.ads.internal.embeddedbrowser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.C5844R;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;
import com.vungle.ads.internal.presenter.C6210d;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6355n;
import com.vungle.ads.internal.util.C6362u;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10853et2;
import p000.AbstractC1139R2;
import p000.AbstractC12631pn2;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC1675ZH;
import p000.AbstractC7626li;
import p000.AbstractC9327Mm1;
import p000.C11411iI1;
import p000.C14213zX1;
import p000.C6643gf;
import p000.C8513yZ;
import p000.C9670Sw0;
import p000.InterfaceC13254te0;
import p000.Qt2;
import p000.Rt2;
import p000.Ti2;
import p000.Tt2;
import p000.Ut2;
import p000.ViewOnClickListenerC7924pv;
import p000.ViewOnTouchListenerC0438Gb;
import p000.Vt2;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;", "Landroid/app/Activity;", "Lcom/vungle/ads/internal/embeddedbrowser/i0;", "<init>", "()V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EmbeddedBrowserActivity extends Activity implements InterfaceC5912i0 {

    /* renamed from: u */
    public static C5895a f41695u = C5895a.f41717a;

    /* renamed from: v */
    public static final Set f41696v = AbstractC7626li.m32280R0(new Integer[]{66, 23, 160});

    /* renamed from: a */
    public C5911i f41697a;

    /* renamed from: b */
    public WebView f41698b;

    /* renamed from: c */
    public C5914j0 f41699c;

    /* renamed from: d */
    public boolean f41700d;

    /* renamed from: e */
    public ImageView f41701e;

    /* renamed from: f */
    public ImageView f41702f;

    /* renamed from: g */
    public TextView f41703g;

    /* renamed from: h */
    public LinearLayout f41704h;

    /* renamed from: i */
    public TextView f41705i;

    /* renamed from: j */
    public String f41706j;

    /* renamed from: k */
    public boolean f41707k;

    /* renamed from: l */
    public String f41708l;

    /* renamed from: m */
    public boolean f41709m;

    /* renamed from: n */
    public String f41710n;

    /* renamed from: o */
    public final C6143n2 f41711o = new C6143n2(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_SESSION_DURATION_MS);

    /* renamed from: p */
    public boolean f41712p;

    /* renamed from: q */
    public boolean f41713q;

    /* renamed from: r */
    public boolean f41714r;

    /* renamed from: s */
    public String f41715s;

    /* renamed from: t */
    public Object f41716t;

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m27689xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public final void m27694a(LinearLayout linearLayout) {
        int i = 0;
        AbstractC10853et2.m29216b(getWindow(), false);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(-394759);
        getWindow().setNavigationBarColor(0);
        Window window = getWindow();
        C14213zX1 c14213zX1 = new C14213zX1((View) linearLayout);
        int i2 = Build.VERSION.SDK_INT;
        Vt2 ut2 = i2 >= 35 ? new Ut2(window, c14213zX1) : i2 >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1);
        ut2.mo6492m(true);
        ut2.mo6491l(true);
        C8513yZ c8513yZ = new C8513yZ(i);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(linearLayout, c8513yZ);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF41700d() {
        return this.f41700d;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bd  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m27703c(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "url"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            boolean r0 = r8.isFinishing()
            r1 = 1
            if (r0 == 0) goto Ld
            return r1
        Ld:
            com.vungle.ads.internal.embeddedbrowser.i r0 = r8.f41697a
            if (r0 != 0) goto L13
            goto L91
        L13:
            com.vungle.ads.internal.embeddedbrowser.x r2 = r0.m27733c()
            java.lang.String r2 = r2.m27766b()
            if (r2 != 0) goto L1e
            goto L91
        L1e:
            android.content.Intent r2 = com.vungle.ads.internal.presenter.C6210d.m28240a(r8, r2)
            boolean r3 = com.vungle.ads.internal.presenter.C6210d.m28243a(r8, r2)
            java.lang.String r4 = "inline_install"
            r5 = 2
            if (r3 != 0) goto L3b
            com.vungle.ads.internal.util.u r2 = r0.m27731a()
            java.lang.String r3 = "message: play store not installed"
            com.vungle.ads.internal.presenter.C6210d.m28241a(r5, r2, r3)
            java.lang.String r2 = "play_not_installed"
            m27685a(r0, r2, r4)
            goto L91
        L3b:
            r3 = 2001(0x7d1, float:2.804E-42)
            m27689xcc933c3a(r8, r2, r3)     // Catch: java.lang.Throwable -> L43
            Ti2 r2 = p000.Ti2.f14964a     // Catch: java.lang.Throwable -> L43
            goto L48
        L43:
            r2 = move-exception
            iI1 r2 = p000.AbstractC13426uh0.m34972o(r2)
        L48:
            java.lang.Throwable r3 = p000.C11574jI1.m31478a(r2)
            if (r3 != 0) goto L70
            Ti2 r2 = (p000.Ti2) r2
            com.vungle.ads.internal.util.u r2 = r0.m27731a()
            com.vungle.ads.internal.presenter.C6210d.m28242a(r2)
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r2 = com.vungle.ads.internal.protos.Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_STORE_PRESENTED
            com.vungle.ads.internal.embeddedbrowser.f0 r3 = r0.m27735e()
            com.vungle.ads.internal.util.u r4 = r0.m27731a()
            java.lang.String r5 = "mode=inline_install"
            com.vungle.ads.internal.embeddedbrowser.AbstractC5908g0.m27728a(r2, r3, r4, r5)
            te0 r0 = r0.m27732b()
            if (r0 == 0) goto L97
            r0.invoke()
            goto L97
        L70:
            com.vungle.ads.internal.util.u r2 = r0.m27731a()
            java.lang.String r7 = "message: "
            java.lang.StringBuilder r7 = com.iab.omid.library.vungle.internal.AbstractC3251l.m17298a(r7)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            com.vungle.ads.internal.presenter.C6210d.m28241a(r5, r2, r3)
            java.lang.String r2 = "launch_failed"
            m27685a(r0, r2, r4)
        L91:
            boolean r0 = r8.m27705d(r9)
            if (r0 == 0) goto L99
        L97:
            r0 = r1
            goto L9a
        L99:
            r0 = 0
        L9a:
            boolean r2 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[store] match handled="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = " url="
            r2.append(r3)
            java.lang.String r3 = com.vungle.ads.internal.embeddedbrowser.C5925u.m27760d(r9)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "EmbeddedBrowser"
            com.vungle.ads.internal.util.AbstractC6363v.m28583a(r3, r2)
            if (r0 == 0) goto Lc4
            r8.f41708l = r9
            r8.f41709m = r1
            r9 = 0
            r8.f41710n = r9
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity.m27703c(java.lang.String):boolean");
    }

    /* renamed from: d */
    public final boolean m27705d(String str) {
        C5928x m27733c;
        Object m34972o;
        InterfaceC13254te0 m27732b;
        C5911i c5911i;
        Set set = AbstractC5905f.f41731a;
        C5911i c5911i2 = this.f41697a;
        if (c5911i2 != null && (m27733c = c5911i2.m27733c()) != null) {
            if (!AbstractC5905f.m27715a(str, m27733c)) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("EmbeddedBrowser", "[store] matched URL is not a store URL, loading it in the browser");
                return false;
            }
            Intent m28240a = C6210d.m28240a(this, str);
            if (C6210d.m28243a(this, m28240a)) {
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, m28240a);
                    m34972o = Ti2.f14964a;
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                boolean z2 = m34972o instanceof C11411iI1;
                boolean z3 = !z2;
                boolean z4 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("EmbeddedBrowser", "[store] fallback to the Google Play App opened=" + z3);
                if (z2 && (c5911i = this.f41697a) != null) {
                    m27685a(c5911i, "launch_failed", "app_store");
                }
                if (!z2) {
                    C5911i c5911i3 = this.f41697a;
                    if (c5911i3 != null) {
                        AbstractC5908g0.m27723a(c5911i3.m27735e(), c5911i3.m27731a(), EnumC5903e.STORE_FALLBACK, EnumC5907g.STORE, this.f41700d);
                    }
                    C5911i c5911i4 = this.f41697a;
                    if (c5911i4 != null && (m27732b = c5911i4.m27732b()) != null) {
                        m27732b.invoke();
                    }
                }
                return z3;
            }
            C5911i c5911i5 = this.f41697a;
            if (c5911i5 != null) {
                m27685a(c5911i5, "play_not_installed", "app_store");
                return false;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41165d, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public final void finish() {
        String str = this.f41715s;
        if (str == null) {
            str = "user";
        }
        C5911i c5911i = this.f41697a;
        if (c5911i != null && !this.f41714r && this.f41712p) {
            this.f41714r = true;
            this.f41711o.mo28076d();
            AbstractC5908g0.m27726a(this.f41711o, c5911i.f41746d, c5911i.f41745c, "reason=".concat(str));
        }
        super.finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2001) {
            C5911i c5911i = this.f41697a;
            C6362u c6362u = c5911i != null ? c5911i.f41745c : null;
            String m4805l = AbstractC9327Mm1.m4805l(i2, "onActivityResultCode=");
            C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
            c6003m2.f41936c = 3L;
            AnalyticsClient.INSTANCE.m27570a(c6003m2, c6362u, m4805l);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        WebView webView = this.f41698b;
        if (webView == null || !webView.canGoBack()) {
            super.onBackPressed();
        } else {
            webView.goBack();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        InterfaceC13254te0 m27732b;
        Object m34972o;
        Uri uri;
        String str;
        super.onCreate(bundle);
        C5911i m27748b = C5919o.m27748b();
        if (m27748b == null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("EmbeddedBrowser", "no pending request, finishing");
            finish();
            return;
        }
        this.f41697a = m27748b;
        C5919o.m27747a(this);
        setRequestedOrientation(m27748b.m27734d());
        try {
            WebView webView = (WebView) f41695u.invoke(this);
            this.f41698b = webView;
            webView.setTag("VungleEmbeddedBrowserWebView");
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccess(false);
            C5914j0 c5914j0 = new C5914j0(m27748b.m27733c(), this);
            this.f41699c = c5914j0;
            webView.setWebViewClient(c5914j0);
            webView.setWebChromeClient(new WebChromeClient());
            m27693a(webView);
            webView.setDownloadListener(new DownloadListener() { // from class: wZ
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                    EmbeddedBrowserActivity.m27684a(EmbeddedBrowserActivity.this, str2, str3, str4, str5, j);
                }
            });
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setBackgroundColor(-394759);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setBackgroundColor(-394759);
            linearLayout2.setTag("VungleEmbeddedBrowserNavigationBar");
            ImageView m27691a = m27691a(C5844R.drawable.liftoff_eb_ic_close, "Close", new C5901d(this));
            this.f41701e = m27691a(C5844R.drawable.liftoff_eb_ic_back, "Back", new C5897b(webView));
            this.f41702f = m27691a(C5844R.drawable.liftoff_eb_ic_forward, "Forward", new C5899c(webView));
            TextView textView = new TextView(this);
            textView.setGravity(8388627);
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextSize(2, 16.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView.setTextColor(-16777216);
            textView.setTag("VungleEmbeddedBrowserDomain");
            this.f41703g = textView;
            linearLayout2.addView(m27691a, m27690a(48), m27690a(48));
            TextView textView2 = this.f41703g;
            if (textView2 == null) {
                AbstractC10379bz0.m10851d0("domainLabel");
                throw null;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, m27690a(48), 1.0f);
            layoutParams.setMarginStart(m27690a(4));
            linearLayout2.addView(textView2, layoutParams);
            ImageView imageView = this.f41701e;
            if (imageView == null) {
                AbstractC10379bz0.m10851d0("backButton");
                throw null;
            }
            linearLayout2.addView(imageView, m27690a(48), m27690a(48));
            ImageView imageView2 = this.f41702f;
            if (imageView2 == null) {
                AbstractC10379bz0.m10851d0("forwardButton");
                throw null;
            }
            linearLayout2.addView(imageView2, m27690a(48), m27690a(48));
            this.f41704h = m27692a();
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(-1);
            frameLayout.addView(webView, -1, -1);
            LinearLayout linearLayout3 = this.f41704h;
            if (linearLayout3 == null) {
                AbstractC10379bz0.m10851d0("errorView");
                throw null;
            }
            frameLayout.addView(linearLayout3, -1, -1);
            linearLayout.addView(linearLayout2, -1, m27690a(50));
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            setContentView(linearLayout);
            if (Build.VERSION.SDK_INT >= 33) {
                m27704d();
            }
            m27694a(linearLayout);
            String m27736f = m27748b.m27736f();
            if (m27736f != null) {
                try {
                    m34972o = Uri.parse(m27736f);
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = null;
                }
                uri = (Uri) m34972o;
            } else {
                uri = null;
            }
            TextView textView3 = this.f41703g;
            if (textView3 == null) {
                AbstractC10379bz0.m10851d0("domainLabel");
                throw null;
            }
            if (uri == null || (str = uri.getHost()) == null) {
                str = "";
            }
            textView3.setText(str);
            m27697a(false, false);
            C5914j0 c5914j02 = this.f41699c;
            if (c5914j02 != null) {
                c5914j02.m27738a(m27748b.m27736f());
            }
            webView.loadUrl(m27748b.m27736f());
        } catch (Throwable th2) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("EmbeddedBrowser", "WebView unavailable", th2);
            AbstractC5908g0.m27727a(Sdk.SDKError.Reason.EMBEDDED_BROWSER_PRESENTATION_FAILED, m27748b.m27735e(), m27748b.m27731a(), "reason=webview_unavailable");
            AbstractC5908g0.m27724a(m27748b.m27735e(), m27748b.m27731a(), "presentation_failed");
            if (C6355n.m28538a(null, m27748b.m27736f(), this, m27748b.m27731a(), null, true, 16) && (m27732b = m27748b.m27732b()) != null) {
                m27732b.invoke();
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            Object obj = this.f41716t;
            OnBackInvokedCallback m6181l = AbstractC1675ZH.m8894t(obj) ? AbstractC1139R2.m6181l(obj) : null;
            if (m6181l != null) {
                onBackInvokedDispatcher = getOnBackInvokedDispatcher();
                onBackInvokedDispatcher.unregisterOnBackInvokedCallback(m6181l);
            }
            this.f41716t = null;
        }
        C5919o.m27749b(this);
        WebView webView = this.f41698b;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
        }
        this.f41698b = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        WebView webView = this.f41698b;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        WebView webView = this.f41698b;
        if (webView != null) {
            webView.onResume();
        }
        if (this.f41709m && !isFinishing()) {
            WebView webView2 = this.f41698b;
            String url = webView2 != null ? webView2.getUrl() : null;
            if (url == null || url.length() == 0 || C5925u.m27758b(url)) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("EmbeddedBrowser", "[close] blank page after the store, closing");
                this.f41715s = "blank_after_store";
                finish();
                return;
            }
            this.f41710n = url;
        }
        C5911i c5911i = this.f41697a;
        if (c5911i == null || this.f41698b == null || this.f41712p) {
            return;
        }
        this.f41712p = true;
        this.f41711o.mo28077e();
        AbstractC5908g0.m27728a(Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_PRESENTED, c5911i.f41746d, c5911i.f41745c, (String) null);
    }

    /* renamed from: b */
    public final void m27700b(String str) {
        if (this.f41710n != null && str != null && !isFinishing() && C5925u.m27758b(str)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "[close] blank page after the store, closing");
            this.f41715s = "blank_after_store";
            finish();
            return;
        }
        WebView webView = this.f41698b;
        if (webView != null) {
            m27697a(webView.canGoBack(), webView.canGoForward());
        }
        TextView textView = this.f41705i;
        if (textView == null) {
            AbstractC10379bz0.m10851d0("tryAgainButton");
            throw null;
        }
        textView.setEnabled(true);
        C5911i c5911i = this.f41697a;
        if (c5911i == null) {
            return;
        }
        if (C5925u.m27757a(str, this.f41708l)) {
            this.f41708l = null;
        } else {
            if (this.f41713q || this.f41707k || isFinishing()) {
                return;
            }
            this.f41713q = true;
            AbstractC5908g0.m27722a(c5911i.m27735e(), c5911i.m27731a(), this.f41711o.m28075c());
        }
    }

    /* renamed from: d */
    public final void m27704d() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        C6643gf c6643gf = new C6643gf(this, 2);
        this.f41716t = c6643gf;
        onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, c6643gf);
    }

    /* renamed from: a */
    public final LinearLayout m27692a() {
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(C5844R.drawable.liftoff_eb_ic_error);
        imageView.setTag("VungleEmbeddedBrowserErrorIcon");
        imageView.setImportantForAccessibility(2);
        TextView textView = new TextView(this);
        textView.setText("Page not loading");
        textView.setGravity(17);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(-16777216);
        textView.setTag("VungleEmbeddedBrowserErrorTitle");
        TextView textView2 = new TextView(this);
        textView2.setText("Try again");
        textView2.setContentDescription("Try again");
        textView2.setGravity(17);
        textView2.setClickable(true);
        textView2.setFocusable(true);
        textView2.setMaxLines(1);
        textView2.setTextSize(2, 14.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView2.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-10006364);
        gradientDrawable.setStroke(m27690a(1), -16777216);
        gradientDrawable.setCornerRadius(m27690a(4));
        textView2.setBackground(gradientDrawable);
        textView2.setTag("VungleEmbeddedBrowserTryAgain");
        textView2.setOnClickListener(new ViewOnClickListenerC7924pv(this, 5));
        this.f41705i = textView2;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setClickable(true);
        linearLayout.setTag("VungleEmbeddedBrowserErrorView");
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(m27690a(34), m27690a(34)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = m27690a(7);
        linearLayout.addView(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, m27690a(32));
        layoutParams2.topMargin = m27690a(14);
        linearLayout.addView(textView2, layoutParams2);
        textView2.setMinWidth(m27690a(83));
        textView2.setPadding(m27690a(12), 0, m27690a(12), 0);
        return linearLayout;
    }

    /* renamed from: c */
    public final void m27702c() {
        LinearLayout linearLayout = this.f41704h;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
            TextView textView = this.f41705i;
            if (textView != null) {
                textView.setEnabled(true);
                return;
            } else {
                AbstractC10379bz0.m10851d0("tryAgainButton");
                throw null;
            }
        }
        AbstractC10379bz0.m10851d0("errorView");
        throw null;
    }

    /* renamed from: a */
    public static final void m27683a(EmbeddedBrowserActivity embeddedBrowserActivity, View view) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "this$0");
        String str = embeddedBrowserActivity.f41706j;
        if (str == null) {
            C5911i c5911i = embeddedBrowserActivity.f41697a;
            str = c5911i != null ? c5911i.m27736f() : null;
            if (str == null) {
                return;
            }
        }
        TextView textView = embeddedBrowserActivity.f41705i;
        if (textView != null) {
            textView.setEnabled(false);
            C5914j0 c5914j0 = embeddedBrowserActivity.f41699c;
            if (c5914j0 != null) {
                c5914j0.m27738a(str);
            }
            WebView webView = embeddedBrowserActivity.f41698b;
            if (webView != null) {
                LiftoffMonetizeNetworkBridge.webviewLoadUrl(webView, str);
                return;
            }
            return;
        }
        AbstractC10379bz0.m10851d0("tryAgainButton");
        throw null;
    }

    /* renamed from: a */
    public final ImageView m27691a(int i, String str, InterfaceC13254te0 interfaceC13254te0) {
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(str);
        imageView.setTag("VungleEmbeddedBrowser" + str);
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setOnClickListener(new ViewOnClickListenerC7924pv(interfaceC13254te0, 6));
        return imageView;
    }

    /* renamed from: a */
    public static final void m27686a(InterfaceC13254te0 interfaceC13254te0, View view) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$onClick");
        interfaceC13254te0.invoke();
    }

    /* renamed from: a */
    public final void m27695a(String str) {
        Object m34972o;
        Uri uri;
        String str2;
        if (str != null) {
            try {
                m34972o = Uri.parse(str);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            uri = (Uri) m34972o;
        } else {
            uri = null;
        }
        TextView textView = this.f41703g;
        if (textView != null) {
            if (uri == null || (str2 = uri.getHost()) == null) {
                str2 = "";
            }
            textView.setText(str2);
            String str3 = this.f41710n;
            if (str3 == null || str == null || C5925u.m27758b(str) || C5925u.m27757a(str, str3)) {
                return;
            }
            this.f41709m = false;
            this.f41710n = null;
            return;
        }
        AbstractC10379bz0.m10851d0("domainLabel");
        throw null;
    }

    /* renamed from: a */
    public static final Qt2 m27681a(View view, Qt2 qt2) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(qt2, "insets");
        C9670Sw0 mo2445g = qt2.f12764a.mo2445g(655);
        AbstractC10379bz0.m10864p(mo2445g, "insets.getInsets(\n      ….Type.ime()\n            )");
        view.setPadding(mo2445g.f14252a, mo2445g.f14253b, mo2445g.f14254c, mo2445g.f14255d);
        return Qt2.f12763b;
    }

    /* renamed from: a */
    public final int m27690a(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    /* renamed from: a */
    public static void m27685a(C5911i c5911i, String str, String str2) {
        AbstractC5908g0.m27727a(Sdk.SDKError.Reason.EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED, c5911i.f41746d, c5911i.f41745c, AbstractC9327Mm1.m4812s("mode=", str2, ";reason=", str));
    }

    /* renamed from: a */
    public static final void m27684a(EmbeddedBrowserActivity embeddedBrowserActivity, String str, String str2, String str3, String str4, long j) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "this$0");
        C5911i c5911i = embeddedBrowserActivity.f41697a;
        if (c5911i == null) {
            return;
        }
        AbstractC5908g0.m27721a(c5911i.f41746d, c5911i.f41745c);
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[download] blocked url=");
        m17298a.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
    }

    /* renamed from: a */
    public final boolean m27698a(String str, EnumC5903e enumC5903e) {
        boolean z;
        EnumC5907g enumC5907g;
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(enumC5903e, "trigger");
        C5911i c5911i = this.f41697a;
        if (c5911i == null) {
            return false;
        }
        if (this.f41700d) {
            Set set = AbstractC5905f.f41731a;
            z = AbstractC5905f.m27712a(this, str, c5911i.m27733c());
        } else {
            z = C5925u.m27759c(str) && AbstractC5905f.m27711a(this, str);
        }
        if (!z) {
            return false;
        }
        Set set2 = AbstractC5905f.f41731a;
        if (AbstractC5905f.m27715a(str, c5911i.m27733c())) {
            enumC5907g = EnumC5907g.STORE;
        } else {
            enumC5907g = EnumC5907g.ADVERTISER;
        }
        AbstractC5908g0.m27723a(c5911i.m27735e(), c5911i.m27731a(), enumC5903e, enumC5907g, this.f41700d);
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[app] opened from the browser pageShown=");
        m17298a.append(this.f41700d);
        m17298a.append(" url=");
        m17298a.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
        InterfaceC13254te0 m27732b = c5911i.m27732b();
        if (m27732b != null) {
            m27732b.invoke();
        }
        if (!this.f41700d) {
            this.f41715s = "app_opened";
            finish();
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m27699a(boolean z, String str) {
        AbstractC10379bz0.m10865q(str, "url");
        C5911i c5911i = this.f41697a;
        if (c5911i == null) {
            return false;
        }
        Set set = AbstractC5905f.f41731a;
        if (!AbstractC5905f.m27713a(this, str, c5911i.m27733c().m27767c())) {
            return false;
        }
        AbstractC5908g0.m27723a(c5911i.m27735e(), c5911i.m27731a(), EnumC5903e.CUSTOM_SCHEME, EnumC5907g.ADVERTISER, this.f41700d);
        boolean z2 = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("EmbeddedBrowser", "[app] custom scheme opened an installed app userTap=" + z + " pageShown=" + this.f41700d);
        InterfaceC13254te0 m27732b = c5911i.m27732b();
        if (m27732b != null) {
            m27732b.invoke();
        }
        if (z && this.f41700d) {
            return true;
        }
        this.f41715s = "app_opened";
        finish();
        return true;
    }

    /* renamed from: a */
    public final void m27693a(WebView webView) {
        webView.setOnTouchListener(new ViewOnTouchListenerC0438Gb(this, 2));
        webView.setOnKeyListener(new View.OnKeyListener() { // from class: xZ
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return EmbeddedBrowserActivity.m27687a(EmbeddedBrowserActivity.this, view, i, keyEvent);
            }
        });
    }

    /* renamed from: a */
    public static final boolean m27688a(EmbeddedBrowserActivity embeddedBrowserActivity, View view, MotionEvent motionEvent) {
        C5914j0 c5914j0;
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "this$0");
        if (motionEvent.getActionMasked() != 1 || (c5914j0 = embeddedBrowserActivity.f41699c) == null) {
            return false;
        }
        c5914j0.m27737a();
        return false;
    }

    /* renamed from: a */
    public static final boolean m27687a(EmbeddedBrowserActivity embeddedBrowserActivity, View view, int i, KeyEvent keyEvent) {
        C5914j0 c5914j0;
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "this$0");
        if (keyEvent.getAction() != 1 || !f41696v.contains(Integer.valueOf(i)) || (c5914j0 = embeddedBrowserActivity.f41699c) == null) {
            return false;
        }
        c5914j0.m27737a();
        return false;
    }

    /* renamed from: a */
    public final void m27696a(String str, Integer num) {
        String str2;
        this.f41706j = str;
        this.f41707k = true;
        LinearLayout linearLayout = this.f41704h;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            TextView textView = this.f41705i;
            if (textView != null) {
                textView.setEnabled(true);
                C5911i c5911i = this.f41697a;
                if (c5911i != null) {
                    Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.EMBEDDED_BROWSER_NAVIGATION_FAILED;
                    EnumC5906f0 m27735e = c5911i.m27735e();
                    C6362u m27731a = c5911i.m27731a();
                    StringBuilder m17298a = AbstractC3251l.m17298a("phase=main_frame");
                    if (num == null || (str2 = AbstractC9327Mm1.m4805l(num.intValue(), ";error_code=")) == null) {
                        str2 = "";
                    }
                    m17298a.append(str2);
                    m17298a.append(";first_page=");
                    m17298a.append(true ^ this.f41713q);
                    AbstractC5908g0.m27727a(reason, m27735e, m27731a, m17298a.toString());
                    return;
                }
                return;
            }
            AbstractC10379bz0.m10851d0("tryAgainButton");
            throw null;
        }
        AbstractC10379bz0.m10851d0("errorView");
        throw null;
    }

    /* renamed from: a */
    public final void m27697a(boolean z, boolean z2) {
        ImageView imageView = this.f41701e;
        if (imageView != null) {
            imageView.setEnabled(z);
            ImageView imageView2 = this.f41701e;
            if (imageView2 != null) {
                imageView2.setAlpha(z ? 1.0f : 0.3f);
                ImageView imageView3 = this.f41702f;
                if (imageView3 != null) {
                    imageView3.setEnabled(z2);
                    ImageView imageView4 = this.f41702f;
                    if (imageView4 != null) {
                        imageView4.setAlpha(z2 ? 1.0f : 0.3f);
                        return;
                    } else {
                        AbstractC10379bz0.m10851d0("forwardButton");
                        throw null;
                    }
                }
                AbstractC10379bz0.m10851d0("forwardButton");
                throw null;
            }
            AbstractC10379bz0.m10851d0("backButton");
            throw null;
        }
        AbstractC10379bz0.m10851d0("backButton");
        throw null;
    }

    /* renamed from: a */
    public static final void m27682a(EmbeddedBrowserActivity embeddedBrowserActivity) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "this$0");
        WebView webView = embeddedBrowserActivity.f41698b;
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            embeddedBrowserActivity.finish();
        }
    }
}
