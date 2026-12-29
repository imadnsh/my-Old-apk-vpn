package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2633l0;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2755s8;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2861y4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2551c8;
import com.applovin.impl.C2809t;
import com.applovin.impl.C2827u7;
import com.applovin.impl.C2855x7;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p000.AbstractC13186t92;
import p000.ViewOnLongClickListenerC6390cp;
import p000.ViewOnTouchListenerC10375bx2;

/* renamed from: com.applovin.impl.adview.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2513b extends AbstractC2633l0 {

    /* renamed from: j */
    private static final Set f23270j = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: k */
    private static final Object f23271k = new Object();

    /* renamed from: c */
    private final C2803p f23272c;

    /* renamed from: d */
    private final C2782l f23273d;

    /* renamed from: e */
    private AbstractC2770b f23274e;

    /* renamed from: f */
    private boolean f23275f;

    /* renamed from: g */
    private boolean f23276g;

    /* renamed from: h */
    private final List f23277h;

    /* renamed from: i */
    private final Object f23278i;

    /* renamed from: com.applovin.impl.adview.b$a */
    public class a extends AbstractC2861y4 {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC2861y4
        /* renamed from: a */
        public Map mo11708a() {
            return CollectionUtils.hashMap("name", "AdWebView");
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
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, view, url, shouldOverrideUrlLoading);
            return shouldOverrideUrlLoading;
        }
    }

    public C2513b(C2514c c2514c, C2782l c2782l, Context context) {
        super(context);
        this.f23277h = new ArrayList();
        this.f23278i = new Object();
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f23273d = c2782l;
        this.f23272c = c2782l.m14635Q();
        Integer num = (Integer) c2782l.m14652a(C2548c5.f23533N6);
        if (num.intValue() > 0) {
            synchronized (f23271k) {
                Set set = f23270j;
                set.add(this);
                AbstractC2817t7.m15173a("AdWebView", set.size(), num.intValue(), c2782l.m14617E());
            }
        }
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(c2514c != null ? c2514c : new a());
        setWebChromeClient(new C2809t(c2514c != null ? c2514c.m11748d() : null, c2782l));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (AbstractC2710p0.m13664f() && ((Boolean) c2782l.m14652a(C2548c5.f23716j6)).booleanValue()) {
            setWebViewRenderProcessClient(new C2515d(c2782l).m11752a());
        }
        setOnTouchListener(new ViewOnTouchListenerC10375bx2(0));
        setOnLongClickListener(new ViewOnLongClickListenerC6390cp(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m11729a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f23275f = true;
        this.f23276g = false;
        super.destroy();
    }

    @Override // com.applovin.impl.AbstractC2633l0, com.applovin.impl.adview.AppLovinWebViewBase, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public AbstractC2770b getCurrentAd() {
        return this.f23274e;
    }

    @Override // com.applovin.impl.AbstractC2633l0, com.applovin.impl.adview.AppLovinWebViewBase, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
    }

    public void setAdHtmlLoaded(boolean z) {
        this.f23276g = z;
        if (z && ((Boolean) this.f23273d.m14652a(C2548c5.f23469F6)).booleanValue()) {
            m11730b();
        }
    }

    /* renamed from: b */
    private void m11730b() {
        synchronized (this.f23278i) {
            try {
                Iterator it = this.f23277h.iterator();
                while (it.hasNext()) {
                    AbstractC2755s8.m14141a(this, (String) it.next(), "AdWebView", this.f23273d);
                }
                this.f23277h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m11728a(View view) {
        if (!C2803p.m15039a()) {
            return true;
        }
        this.f23272c.m15050a("AdWebView", "Received a LongClick event.");
        return true;
    }

    /* renamed from: a */
    public void m11733a(AbstractC2770b abstractC2770b) {
        String str;
        if (!this.f23275f) {
            this.f23274e = abstractC2770b;
            try {
                applySettings(abstractC2770b);
                if (AbstractC2817t7.m15186a(abstractC2770b.getSize())) {
                    setVisibility(0);
                }
                abstractC2770b.m14350a(SystemClock.elapsedRealtime());
                if (abstractC2770b instanceof C2769a) {
                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, abstractC2770b.m14381l(), ((C2769a) abstractC2770b).m14245h1(), "text/html", null, "");
                    if (C2803p.m15039a()) {
                        this.f23272c.m15050a("AdWebView", "AppLovinAd rendered");
                        return;
                    }
                    return;
                }
                if (abstractC2770b instanceof C2827u7) {
                    C2827u7 c2827u7 = (C2827u7) abstractC2770b;
                    C2855x7 m15312g1 = c2827u7.m15312g1();
                    if (m15312g1 != null) {
                        C2551c8 m15691e = m15312g1.m15691e();
                        Uri m12012c = m15691e.m12012c();
                        if (m12012c != null) {
                            str = m12012c.toString();
                        } else {
                            str = "";
                        }
                        String m12011b = m15691e.m12011b();
                        String m15313i1 = c2827u7.m15313i1();
                        if (!StringUtils.isValidString(str) && !StringUtils.isValidString(m12011b)) {
                            if (C2803p.m15039a()) {
                                this.f23272c.m15053b("AdWebView", "Unable to load companion ad. No resources provided.");
                                return;
                            }
                            return;
                        }
                        if (m15691e.m12013d() == C2551c8.a.STATIC) {
                            if (C2803p.m15039a()) {
                                this.f23272c.m15050a("AdWebView", "Rendering WebView for static VAST ad");
                            }
                            String m11726a = m11726a((String) this.f23273d.m14652a(C2548c5.f23611X4), str);
                            if (c2827u7.m15326x1() && c2827u7.isOpenMeasurementEnabled() && c2827u7.m15327y1()) {
                                m11726a = this.f23273d.m14684g0().m13602a(m11726a, AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
                            }
                            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, abstractC2770b.m14381l(), m11726a, "text/html", null, "");
                            return;
                        }
                        if (m15691e.m12013d() == C2551c8.a.HTML) {
                            if (StringUtils.isValidString(m12011b)) {
                                String m11726a2 = m11726a(m15313i1, m12011b);
                                String str2 = StringUtils.isValidString(m11726a2) ? m11726a2 : m12011b;
                                if (C2803p.m15039a()) {
                                    this.f23272c.m15050a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + str2);
                                }
                                AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, abstractC2770b.m14381l(), str2, "text/html", null, "");
                                return;
                            }
                            if (StringUtils.isValidString(str)) {
                                if (C2803p.m15039a()) {
                                    this.f23272c.m15050a("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                                }
                                m11727a(str, abstractC2770b.m14381l(), m15313i1, this.f23273d, c2827u7);
                                return;
                            }
                            return;
                        }
                        String str3 = str;
                        if (m15691e.m12013d() == C2551c8.a.IFRAME) {
                            if (StringUtils.isValidString(str3)) {
                                if (C2803p.m15039a()) {
                                    this.f23272c.m15050a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                                }
                                m11727a(str3, abstractC2770b.m14381l(), m15313i1, this.f23273d, c2827u7);
                                return;
                            } else {
                                if (StringUtils.isValidString(m12011b)) {
                                    String m11726a3 = m11726a(m15313i1, m12011b);
                                    String str4 = StringUtils.isValidString(m11726a3) ? m11726a3 : m12011b;
                                    if (C2803p.m15039a()) {
                                        this.f23272c.m15050a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + str4);
                                    }
                                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, abstractC2770b.m14381l(), str4, "text/html", null, "");
                                    return;
                                }
                                return;
                            }
                        }
                        if (C2803p.m15039a()) {
                            this.f23272c.m15053b("AdWebView", "Failed to render VAST companion ad of invalid type");
                            return;
                        }
                        return;
                    }
                    if (C2803p.m15039a()) {
                        this.f23272c.m15050a("AdWebView", "No companion ad provided.");
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                throw new RuntimeException("Unable to render AppLovin ad (" + (abstractC2770b != null ? String.valueOf(abstractC2770b.getAdIdNumber()) : "null") + ") - " + th);
            }
        }
        C2803p.m15046h("AdWebView", "Ad can not be loaded in a destroyed webview");
    }

    /* renamed from: a */
    public void m11734a(String str) {
        if (((Boolean) this.f23273d.m14652a(C2548c5.f23469F6)).booleanValue()) {
            if (this.f23276g) {
                AbstractC2755s8.m14141a(this, str, "AdWebView", this.f23273d);
                return;
            }
            synchronized (this.f23277h) {
                this.f23277h.add(str);
            }
            return;
        }
        AbstractC2755s8.m14141a(this, str, "AdWebView", this.f23273d);
    }

    /* renamed from: a */
    private void m11727a(String str, String str2, String str3, C2782l c2782l, C2827u7 c2827u7) {
        String m11726a = m11726a(str3, str);
        if (StringUtils.isValidString(m11726a)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Rendering webview for VAST ad with resourceContents : ", m11726a, this.f23272c, "AdWebView");
            }
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, str2, m11726a, "text/html", null, "");
            return;
        }
        String m11726a2 = m11726a((String) c2782l.m14652a(C2548c5.f23619Y4), str);
        if (StringUtils.isValidString(m11726a2)) {
            if (c2827u7.m15326x1() && c2827u7.isOpenMeasurementEnabled()) {
                m11726a2 = c2782l.m14684g0().m13602a(m11726a2, AbstractC2615j2.m12719a((AppLovinAdImpl) c2827u7));
            }
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Rendering webview for VAST ad with resourceContents : ", m11726a2, this.f23272c, "AdWebView");
            }
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, str2, m11726a2, "text/html", null, "");
            return;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Rendering webview for VAST ad with resourceURL : ", str, this.f23272c, "AdWebView");
        }
        AppLovinNetworkBridge.webviewLoadUrl(this, str);
    }

    /* renamed from: a */
    private String m11726a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }
}
