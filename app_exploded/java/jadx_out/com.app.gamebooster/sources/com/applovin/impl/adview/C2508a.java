package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adjust.sdk.Constants;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC2582g;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.AbstractC2746s;
import com.applovin.impl.AbstractC2755s8;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractC2861y4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2585g2;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2647m4;
import com.applovin.impl.C2854x6;
import com.applovin.impl.C2868z2;
import com.applovin.impl.InterfaceC2701o1;
import com.applovin.impl.InterfaceC2712p2;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2780j;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C1155RI;
import p000.DialogInterfaceOnDismissListenerC12329nw2;
import p000.RunnableC0042Ae;
import p000.RunnableC11336hr2;
import p000.RunnableC11677jw2;
import p000.RunnableC11840kw2;
import p000.RunnableC12808qs1;
import p000.RunnableC7710n;

/* renamed from: com.applovin.impl.adview.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2508a implements AppLovinCommunicatorSubscriber, AppLovinBroadcastManager.Receiver {

    /* renamed from: A */
    private volatile AppLovinAdLoadListener f23214A;

    /* renamed from: B */
    private volatile AppLovinAdDisplayListener f23215B;

    /* renamed from: C */
    private volatile AppLovinAdViewEventListener f23216C;

    /* renamed from: D */
    private volatile AppLovinAdClickListener f23217D;

    /* renamed from: a */
    private Context f23218a;

    /* renamed from: b */
    private ViewGroup f23219b;

    /* renamed from: c */
    private C2782l f23220c;

    /* renamed from: d */
    private AppLovinAdServiceImpl f23221d;

    /* renamed from: e */
    private C2803p f23222e;

    /* renamed from: f */
    private AppLovinCommunicator f23223f;

    /* renamed from: g */
    private b f23224g;

    /* renamed from: i */
    private AppLovinAdSize f23226i;

    /* renamed from: j */
    private String f23227j;

    /* renamed from: k */
    private C1155RI f23228k;

    /* renamed from: l */
    private C2514c f23229l;

    /* renamed from: m */
    private e f23230m;

    /* renamed from: n */
    private C2513b f23231n;

    /* renamed from: o */
    private WebView f23232o;

    /* renamed from: p */
    private C2522k f23233p;

    /* renamed from: q */
    private Runnable f23234q;

    /* renamed from: r */
    private Runnable f23235r;

    /* renamed from: h */
    private final Map f23225h = AbstractC8432xM.m35727m();

    /* renamed from: s */
    private volatile AbstractC2770b f23236s = null;

    /* renamed from: t */
    private volatile AppLovinAd f23237t = null;

    /* renamed from: u */
    private DialogC2517f f23238u = null;

    /* renamed from: v */
    private DialogC2517f f23239v = null;

    /* renamed from: w */
    private final AtomicReference f23240w = new AtomicReference();

    /* renamed from: x */
    private final AtomicBoolean f23241x = new AtomicBoolean();

    /* renamed from: y */
    private volatile boolean f23242y = false;

    /* renamed from: z */
    private volatile boolean f23243z = false;

    /* renamed from: com.applovin.impl.adview.a$a */
    public class a extends AbstractC2861y4 {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC2861y4
        /* renamed from: a */
        public Map mo11708a() {
            return CollectionUtils.hashMap("name", "AdViewController:GAWebView");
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

    /* renamed from: com.applovin.impl.adview.a$b */
    public interface b {
        /* renamed from: a */
        void mo11709a(C2508a c2508a);
    }

    /* renamed from: com.applovin.impl.adview.a$c */
    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2508a.this.f23231n != null) {
                C2508a.this.f23231n.setVisibility(8);
            }
        }

        public /* synthetic */ c(C2508a c2508a, a aVar) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.adview.a$d */
    public class d implements Runnable {

        /* renamed from: com.applovin.impl.adview.a$d$a */
        public class a implements C2522k.a {
            public a() {
            }

            @Override // com.applovin.impl.adview.C2522k.a
            /* renamed from: a */
            public void mo11710a() {
                C2508a.this.f23231n.addView(C2508a.this.f23233p, new ViewGroup.LayoutParams(-1, -1));
            }

            @Override // com.applovin.impl.adview.C2522k.a
            /* renamed from: b */
            public void mo11711b() {
                C2803p unused = C2508a.this.f23222e;
                if (C2803p.m15039a()) {
                    C2508a.this.f23222e.m15053b("AppLovinAdView", "Watermark failed to render.");
                }
            }
        }

        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2508a.this.f23236s != null) {
                if (C2508a.this.f23231n == null) {
                    C2803p.m15046h("AppLovinAdView", "Unable to render advertisement for ad #" + C2508a.this.f23236s.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                    AbstractC2850x2.m15537a(C2508a.this.f23216C, C2508a.this.f23236s, (AppLovinAdView) null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
                    HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "renderTask");
                    CollectionUtils.putStringIfValid("error_message", "Ad view failed to render due to null adView", hashMap);
                    C2508a.this.f23220c.m14683g().m12183a(C2595h2.f24250I, C2508a.this.f23236s, hashMap);
                    return;
                }
                C2508a.this.m11666u();
                C2803p unused = C2508a.this.f23222e;
                if (C2803p.m15039a()) {
                    C2508a.this.f23222e.m15050a("AppLovinAdView", "Rendering advertisement ad for #" + C2508a.this.f23236s.getAdIdNumber() + "...");
                }
                C2508a.m11629b(C2508a.this.f23231n, C2508a.this.f23236s.getSize());
                if (C2508a.this.f23233p != null) {
                    AbstractC2621j8.m12762c(C2508a.this.f23233p);
                    C2508a.this.f23233p = null;
                }
                C2585g2 c2585g2 = new C2585g2(C2508a.this.f23225h, C2508a.this.f23220c);
                if (c2585g2.m12341c()) {
                    C2508a.this.f23233p = new C2522k(c2585g2, C2508a.this.f23218a);
                    C2508a.this.f23233p.m11777a(new a());
                }
                C2508a.this.f23231n.setAdHtmlLoaded(false);
                C2508a.this.f23231n.m11733a(C2508a.this.f23236s);
                if (C2508a.this.f23236s.getSize() == AppLovinAdSize.INTERSTITIAL || C2508a.this.f23243z) {
                    return;
                }
                C2508a.this.f23236s.setHasShown(true);
            }
        }

        public /* synthetic */ d(C2508a c2508a, a aVar) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.adview.a$e */
    public static class e implements AppLovinAdLoadListener {

        /* renamed from: a */
        private final C2508a f23248a;

        public e(C2508a c2508a, C2782l c2782l) {
            if (c2508a == null) {
                throw new IllegalArgumentException("No view specified");
            }
            if (c2782l == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f23248a = c2508a;
        }

        /* renamed from: a */
        private C2508a m11712a() {
            return this.f23248a;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            C2508a m11712a = m11712a();
            if (m11712a != null) {
                m11712a.m11690b(appLovinAd);
            } else {
                C2803p.m15046h("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i) {
            C2508a m11712a = m11712a();
            if (m11712a != null) {
                m11712a.m11627b(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m11666u() {
        AbstractC2770b abstractC2770b = this.f23236s;
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15838a().m15842a(abstractC2770b).m15840a(m11700i());
        if (!AbstractC2817t7.m15186a(abstractC2770b.getSize())) {
            c2868z2.m15838a().m15844a("Fullscreen Ad Properties").m15847b(abstractC2770b);
        }
        c2868z2.m15843a(this.f23220c);
        c2868z2.m15838a();
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", c2868z2.toString());
        }
    }

    /* renamed from: w */
    private void m11667w() {
        if (this.f23236s.m14327P0()) {
            int m14542c = this.f23220c.m14701q().m14542c();
            if (C2780j.m14534a(m14542c)) {
                this.f23231n.m11734a("javascript:al_muteSwitchOn();");
            } else if (m14542c == 2) {
                this.f23231n.m11734a("javascript:al_muteSwitchOff();");
            }
        }
    }

    /* renamed from: x */
    private void m11668x() {
        if (AbstractC2817t7.m15186a(this.f23226i)) {
            if (((Boolean) this.f23220c.m14652a(C2548c5.f23496J1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
            if (((Boolean) this.f23220c.m14652a(C2548c5.f23504K1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
            }
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
            if (((Boolean) this.f23220c.m14652a(C2548c5.f23512L1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
            }
            if (((Boolean) this.f23220c.m14652a(C2548c5.f23520M1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
            }
        }
    }

    /* renamed from: A */
    public void m11669A() {
        m11668x();
        if (this.f23236s != null) {
            AbstractC2582g.m12303a(this.f23231n, this.f23220c);
        }
        m11632b("javascript:al_onAttachedToWindow();");
    }

    /* renamed from: B */
    public void m11670B() {
        if (this.f23242y) {
            if (this.f23236s == null || !this.f23236s.m14347Z0()) {
                AbstractC2850x2.m15590b(this.f23215B, this.f23236s);
            }
            if (this.f23236s != null && this.f23236s.isOpenMeasurementEnabled() && AbstractC2817t7.m15186a(this.f23236s.getSize())) {
                this.f23236s.getAdEventTracker().m12820f();
            }
            if (this.f23231n != null && this.f23238u != null) {
                if (C2803p.m15039a()) {
                    this.f23222e.m15050a("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                }
                m11635c();
            } else if (C2803p.m15039a()) {
                this.f23222e.m15050a("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
            }
            m11632b("javascript:al_onDetachedFromWindow();");
        }
    }

    /* renamed from: C */
    public void m11671C() {
        if (!this.f23242y || this.f23243z) {
            return;
        }
        this.f23243z = true;
    }

    /* renamed from: D */
    public void m11672D() {
        if (this.f23242y) {
            AppLovinAd appLovinAd = (AppLovinAd) this.f23240w.getAndSet(null);
            if (appLovinAd != null) {
                m11694c(appLovinAd);
            }
            this.f23243z = false;
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "a";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals(appLovinCommunicatorMessage.getTopic())) {
            m11622a(new RunnableC11840kw2(this, 2));
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action) {
            case "com.applovin.custom_intent_launch_failure":
            case "com.applovin.custom_intent_launch_success":
                m11625a(action, map);
                break;
            case "com.applovin.external_redirect_success":
            case "com.applovin.external_redirect_failure":
                m11636c(action, map);
                break;
            case "com.applovin.custom_tabs_failure":
            case "com.applovin.custom_tabs_hidden":
            case "com.applovin.custom_tabs_shown":
                m11633b(action, map);
                break;
            case "com.applovin.application_paused":
                m11651m();
                break;
            case "com.applovin.application_resumed":
                m11653n();
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                m11641d(action, map);
                break;
        }
    }

    /* renamed from: v */
    public void m11705v() {
        if ((this.f23218a instanceof InterfaceC2701o1) && this.f23236s != null && this.f23236s.m14320M() == AbstractC2770b.b.DISMISS) {
            ((InterfaceC2701o1) this.f23218a).dismiss("postitial_click");
        }
    }

    /* renamed from: y */
    public void m11706y() {
        if (this.f23238u != null || this.f23239v != null) {
            m11673a();
            return;
        }
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "Ad: " + this.f23236s + " closed.");
        }
        m11622a(this.f23235r);
        AbstractC2850x2.m15590b(this.f23215B, this.f23236s);
        this.f23236s = null;
    }

    /* renamed from: z */
    public void m11707z() {
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "AdView fully watched...");
        }
        b bVar = this.f23224g;
        if (bVar != null) {
            bVar.mo11709a(this);
        }
    }

    /* renamed from: c */
    private void m11635c() {
        m11622a(new RunnableC11840kw2(this, 1));
    }

    /* renamed from: m */
    private void m11651m() {
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "handleApplicationPaused()");
        }
        m11632b("javascript:al_onAppPaused();");
    }

    /* renamed from: n */
    private void m11653n() {
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "handleApplicationResumed()");
        }
        m11632b("javascript:al_onAppResumed();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m11655o() {
        AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this.f23231n, "/", "<html></html>", "text/html", null, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ void m11657p() {
        C2513b c2513b;
        m11639d();
        if (this.f23219b == null || (c2513b = this.f23231n) == null || c2513b.getParent() != null) {
            return;
        }
        this.f23219b.addView(this.f23231n);
        m11629b(this.f23231n, this.f23236s.getSize());
        if (this.f23236s.isOpenMeasurementEnabled()) {
            this.f23236s.getAdEventTracker().m12813a((View) this.f23231n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void m11659q() {
        if (this.f23238u != null) {
            if (C2803p.m15039a()) {
                this.f23222e.m15050a("AppLovinAdView", "Detaching expanded ad: " + this.f23238u.m11772b());
            }
            this.f23239v = this.f23238u;
            this.f23238u = null;
            m11685a(this.f23226i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m11661r() {
        C2769a m11772b;
        DialogC2517f dialogC2517f = this.f23239v;
        if (dialogC2517f == null && this.f23238u == null) {
            return;
        }
        if (dialogC2517f != null) {
            m11772b = dialogC2517f.m11772b();
            this.f23239v.dismiss();
            this.f23239v = null;
        } else {
            m11772b = this.f23238u.m11772b();
            this.f23238u.dismiss();
            this.f23238u = null;
        }
        AbstractC2850x2.m15536a(this.f23216C, m11772b, (AppLovinAdView) this.f23219b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public /* synthetic */ void m11663s() {
        AppLovinNetworkBridge.webviewLoadUrl(m11697f(), "chrome://crash");
    }

    /* renamed from: e */
    public AppLovinAdViewEventListener m11696e() {
        return this.f23216C;
    }

    /* renamed from: f */
    public C2513b m11697f() {
        return this.f23231n;
    }

    /* renamed from: g */
    public AbstractC2770b m11698g() {
        return this.f23236s;
    }

    /* renamed from: h */
    public C1155RI m11699h() {
        return this.f23228k;
    }

    /* renamed from: i */
    public AppLovinAdView m11700i() {
        return (AppLovinAdView) this.f23219b;
    }

    /* renamed from: j */
    public C2782l m11701j() {
        return this.f23220c;
    }

    /* renamed from: k */
    public AppLovinAdSize m11702k() {
        return this.f23226i;
    }

    /* renamed from: l */
    public String m11703l() {
        return this.f23227j;
    }

    /* renamed from: t */
    public void m11704t() {
        if (this.f23220c == null || this.f23230m == null || this.f23218a == null || !this.f23242y) {
            C2803p.m15047i("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        } else {
            this.f23221d.loadNextAd(this.f23227j, this.f23226i, this.f23230m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m11629b(View view, AppLovinAdSize appLovinAdSize) {
        int i;
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        AppLovinAdSize appLovinAdSize2 = AppLovinAdSize.INTERSTITIAL;
        int i2 = -1;
        if (appLovinAdSize == appLovinAdSize2 || appLovinAdSize == AppLovinAdSize.BANNER) {
            i = -1;
        } else if (appLovinAdSize.getWidth() == -1) {
            i = displayMetrics.widthPixels;
        } else {
            i = (int) TypedValue.applyDimension(1, appLovinAdSize.getWidth(), displayMetrics);
        }
        if (appLovinAdSize != appLovinAdSize2 && appLovinAdSize != AppLovinAdSize.BANNER) {
            if (appLovinAdSize.getHeight() == -1) {
                i2 = displayMetrics.heightPixels;
            } else {
                i2 = (int) TypedValue.applyDimension(1, appLovinAdSize.getHeight(), displayMetrics);
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
        }
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    private void m11642d(boolean z) {
        if (this.f23222e != null && C2803p.m15039a() && C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "Destroying...");
        }
        AbstractC2755s8.m14145b(this.f23231n, z);
        this.f23231n = null;
        AbstractC2755s8.m14145b(this.f23232o, z);
        this.f23232o = null;
        this.f23228k = null;
        this.f23214A = null;
        this.f23215B = null;
        this.f23217D = null;
        this.f23216C = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f23243z = true;
    }

    /* renamed from: c */
    public void m11695c(boolean z) {
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "onWindowFocusChanged( " + z + " )");
        }
        m11632b("javascript:al_onWindowFocusChanged( " + z + " );");
    }

    /* renamed from: c */
    public void m11691c(int i) {
        String m12749a = AbstractC2621j8.m12749a(i);
        if (C2803p.m15039a()) {
            this.f23222e.m15050a("AppLovinAdView", "onWindowVisibilityChanged( " + m12749a + " )");
        }
        m11632b(AbstractC8323vk.m35203n("javascript:al_onWindowVisibilityChanged( ", m12749a, " );"));
    }

    /* renamed from: a */
    public void m11684a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f23214A = appLovinAdLoadListener;
    }

    /* renamed from: a */
    public void m11683a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f23215B = appLovinAdDisplayListener;
    }

    /* renamed from: a */
    public void m11678a(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.f23216C = appLovinAdViewEventListener;
    }

    /* renamed from: a */
    public void m11682a(AppLovinAdClickListener appLovinAdClickListener) {
        this.f23217D = appLovinAdClickListener;
    }

    /* renamed from: a */
    private void m11618a(AppLovinAdView appLovinAdView, C2782l c2782l, AppLovinAdSize appLovinAdSize, String str, Context context) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (appLovinAdSize != null) {
            this.f23220c = c2782l;
            this.f23221d = c2782l.m14693l();
            this.f23222e = c2782l.m14635Q();
            this.f23223f = AppLovinCommunicator.getInstance(context);
            this.f23226i = appLovinAdSize;
            this.f23227j = str;
            if (!(context instanceof AppLovinFullscreenActivity)) {
                context = context.getApplicationContext();
            }
            this.f23218a = context;
            this.f23219b = appLovinAdView;
            this.f23229l = new C2514c(this, c2782l);
            a aVar = null;
            this.f23235r = new c(this, aVar);
            this.f23234q = new d(this, aVar);
            this.f23230m = new e(this, c2782l);
            m11685a(appLovinAdSize);
            return;
        }
        throw new IllegalArgumentException("No ad size specified");
    }

    /* renamed from: d */
    private void m11639d() {
        m11622a(new RunnableC11840kw2(this, 4));
    }

    /* renamed from: c */
    public void m11694c(AppLovinAd appLovinAd) {
        m11681a(appLovinAd, (String) null);
    }

    /* renamed from: d */
    private void m11641d(String str, Map map) {
        m11623a(AbstractC2755s8.m14148d(str, map));
    }

    /* renamed from: c */
    public void m11693c(WebView webView) {
        m11676a(webView, (String) null);
    }

    /* renamed from: c */
    private void m11636c(String str, Map map) {
        m11623a(AbstractC2755s8.m14146c(str, map));
    }

    /* renamed from: c */
    public void m11692c(Uri uri) {
        if (this.f23236s != null && this.f23236s.m14405x0() && this.f23232o == null) {
            String queryParameter = uri.getQueryParameter("tracking_id");
            if (TextUtils.isEmpty(queryParameter)) {
                this.f23220c.m14635Q();
                if (C2803p.m15039a()) {
                    this.f23220c.m14635Q().m15053b("AppLovinAdView", "Invalid tracking id. Cannot initialize GA");
                    return;
                }
                return;
            }
            WebView webView = new WebView(this.f23218a);
            this.f23232o = webView;
            webView.setWebViewClient(new a());
            this.f23232o.getSettings().setJavaScriptEnabled(true);
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this.f23232o, (String) this.f23220c.m14652a(C2548c5.f23816u7), "<html><head><link rel=\"icon\" href=\"data:,\"><G-SCRIPT_TAG></head><body></body></html>".replace("<G-SCRIPT_TAG>", "<script src='https://www.googletagmanager.com/gtag/js?id=<G-TRACKING_ID>'></script><script>window.dataLayer = window.dataLayer || [];function gtag(){dataLayer.push(arguments);}gtag('js', new Date());gtag('config', '<G-TRACKING_ID>')</script>".replace("<G-TRACKING_ID>", queryParameter)), "text/html", Constants.ENCODING, null);
        }
    }

    /* renamed from: b */
    public void m11688b() {
        m11687a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11634b(boolean z) {
        if (this.f23231n != null && this.f23238u != null) {
            m11673a();
        }
        m11642d(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11630b(WebView webView) {
        this.f23236s.getAdEventTracker().m12818c(webView);
        C2522k c2522k = this.f23233p;
        if (c2522k != null && c2522k.m11778a()) {
            AbstractC2627k4 adEventTracker = this.f23236s.getAdEventTracker();
            C2522k c2522k2 = this.f23233p;
            adEventTracker.m12815b(webView, Collections.singletonList(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier())));
        } else {
            this.f23236s.getAdEventTracker().m12813a((View) webView);
        }
        this.f23236s.getAdEventTracker().mo12822h();
        this.f23236s.getAdEventTracker().m12821g();
    }

    /* renamed from: a */
    public void m11685a(AppLovinAdSize appLovinAdSize) {
        try {
            C2513b c2513b = new C2513b(this.f23229l, this.f23220c, this.f23218a);
            this.f23231n = c2513b;
            c2513b.setBackgroundColor(0);
            this.f23231n.setWillNotCacheDrawing(false);
            this.f23219b.setBackgroundColor(0);
            this.f23219b.addView(this.f23231n);
            m11629b(this.f23231n, appLovinAdSize);
            if (!this.f23242y) {
                m11622a(this.f23235r);
            }
            m11622a(new RunnableC11840kw2(this, 3));
            this.f23242y = true;
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinAdView", "Failed to initialize AdWebView", th);
            this.f23220c.m14617E().m14049a("AppLovinAdView", "initAdWebView", th);
            this.f23241x.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11628b(MotionEvent motionEvent) {
        C2508a c2508a;
        if (this.f23238u == null && (this.f23236s instanceof C2769a) && this.f23231n != null) {
            C2769a c2769a = (C2769a) this.f23236s;
            Context context = this.f23218a;
            Activity m12757b = context instanceof Activity ? (Activity) context : AbstractC2621j8.m12757b(this.f23231n, this.f23220c);
            if (m12757b != null && !m12757b.isFinishing()) {
                ViewGroup viewGroup = this.f23219b;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f23231n);
                }
                DialogC2517f dialogC2517f = new DialogC2517f(c2769a, this.f23231n, m12757b, this.f23220c);
                this.f23238u = dialogC2517f;
                dialogC2517f.setOnDismissListener(new DialogInterfaceOnDismissListenerC12329nw2(this, 0));
                this.f23238u.show();
                AbstractC2850x2.m15604c(this.f23216C, this.f23236s, (AppLovinAdView) this.f23219b);
                if (this.f23236s.isOpenMeasurementEnabled()) {
                    this.f23236s.getAdEventTracker().m12813a((View) this.f23238u.m11773c());
                    return;
                }
                return;
            }
            C2803p.m15046h("AppLovinAdView", "Unable to expand ad. No Activity found.");
            Uri m14243f1 = c2769a.m14243f1();
            if (m14243f1 != null) {
                c2508a = this;
                this.f23221d.trackAndLaunchClick(c2769a, m11700i(), c2508a, m14243f1, motionEvent);
            } else {
                c2508a = this;
            }
            c2508a.f23231n.m11734a("javascript:al_onFailedExpand();");
        }
    }

    /* renamed from: a */
    public void m11677a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (context == null) {
            C2803p.m15046h("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
            return;
        }
        if (appLovinAdSize == null && (appLovinAdSize = AbstractC2746s.m14022a(attributeSet)) == null) {
            appLovinAdSize = AppLovinAdSize.BANNER;
        }
        AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        if (appLovinSdk != null) {
            m11618a(appLovinAdView, appLovinSdk.m15979a(), appLovinAdSize2, str, context);
            if (AbstractC2746s.m14027b(attributeSet)) {
                m11704t();
            }
        }
    }

    /* renamed from: a */
    public void m11687a(boolean z) {
        m11622a(new RunnableC7710n(this, z, 11));
    }

    /* renamed from: a */
    public void m11686a(String str, Object obj) {
        this.f23225h.put(str, obj);
    }

    /* renamed from: a */
    public void m11681a(AppLovinAd appLovinAd, String str) {
        if (appLovinAd != null) {
            AbstractC2817t7.m15201b(appLovinAd, this.f23220c);
            if (this.f23242y) {
                if (appLovinAd.getSize() != AppLovinAdSize.INTERSTITIAL) {
                    Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "renderAd", m12719a);
                    this.f23220c.m14683g().m12568d(C2595h2.f24244F, m12719a);
                }
                AbstractC2770b abstractC2770b = (AbstractC2770b) AbstractC2817t7.m15147a(appLovinAd, this.f23220c);
                if (abstractC2770b == null) {
                    C2803p.m15046h("AppLovinAdView", "Unable to retrieve the loaded ad: " + appLovinAd);
                    AbstractC2850x2.m15560a(this.f23215B, "Unable to retrieve the loaded ad");
                    Map m12719a2 = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "noAdToRender", m12719a2);
                    CollectionUtils.putStringIfValid("error_message", "Unable to retrieve the loaded ad", m12719a2);
                    this.f23220c.m14683g().m12568d(C2595h2.f24250I, m12719a2);
                    return;
                }
                if (abstractC2770b == this.f23236s) {
                    C2803p.m15046h("AppLovinAdView", "Attempting to show ad again: " + abstractC2770b);
                    if (((Boolean) this.f23220c.m14652a(C2548c5.f23528N1)).booleanValue()) {
                        if (this.f23215B instanceof InterfaceC2712p2) {
                            AbstractC2850x2.m15560a(this.f23215B, "Attempting to show ad again");
                        } else if (!AbstractC2817t7.m15214c(this.f23220c)) {
                            this.f23220c.m14683g().m12183a(C2595h2.f24298e1, abstractC2770b, CollectionUtils.hashMap("source", "attemptingAdReRender"));
                        } else {
                            throw new IllegalStateException("Attempting to show ad again");
                        }
                    }
                    HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "attemptingAdReRender");
                    CollectionUtils.putStringIfValid("error_message", "Attempting to show ad again", hashMap);
                    this.f23220c.m14683g().m12183a(C2595h2.f24250I, abstractC2770b, hashMap);
                    return;
                }
                if (C2803p.m15039a()) {
                    this.f23222e.m15050a("AppLovinAdView", "Rendering ad #" + abstractC2770b.getAdIdNumber() + " (" + abstractC2770b.getSize() + ")");
                }
                AbstractC2850x2.m15590b(this.f23215B, this.f23236s);
                if (this.f23236s != null && this.f23236s.isOpenMeasurementEnabled()) {
                    this.f23236s.getAdEventTracker().m12820f();
                }
                this.f23240w.set(null);
                this.f23237t = null;
                this.f23236s = abstractC2770b;
                if (this.f23236s.isCustomTabsEnabled()) {
                    this.f23228k = this.f23220c.m14610A().m12332a(this);
                    this.f23220c.m14610A().m12337b(this.f23236s.getCustomTabsWarmupUrls(), this.f23228k);
                }
                if (!this.f23243z && AbstractC2817t7.m15186a(this.f23226i)) {
                    this.f23220c.m14693l().trackImpression(abstractC2770b);
                }
                if (this.f23238u != null) {
                    m11635c();
                }
                m11622a(this.f23234q);
                return;
            }
            C2803p.m15047i("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
            return;
        }
        throw new IllegalArgumentException("No ad specified");
    }

    /* renamed from: b */
    public void m11690b(AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            if (!this.f23243z) {
                m11694c(appLovinAd);
            } else {
                this.f23240w.set(appLovinAd);
                if (C2803p.m15039a()) {
                    this.f23222e.m15050a("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            }
            m11622a(new RunnableC11336hr2(12, this, appLovinAd));
            return;
        }
        if (C2803p.m15039a()) {
            this.f23222e.m15053b("AppLovinAdView", "No provided when to the view controller");
        }
        m11627b(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11627b(int i) {
        if (!this.f23243z) {
            m11622a(this.f23235r);
        }
        m11622a(new RunnableC0042Ae(this, i, 14));
    }

    /* renamed from: b */
    private void m11632b(String str) {
        if (((Boolean) this.f23220c.m14652a(C2548c5.f23496J1)).booleanValue()) {
            m11623a(str);
        }
    }

    /* renamed from: b */
    private void m11633b(String str, Map map) {
        m11623a(AbstractC2755s8.m14143b(str, map));
    }

    /* renamed from: b */
    public void m11689b(Uri uri) {
        if (this.f23236s == null || !this.f23236s.m14405x0()) {
            return;
        }
        if (this.f23232o == null) {
            this.f23220c.m14635Q();
            if (C2803p.m15039a()) {
                this.f23220c.m14635Q().m15050a("AppLovinAdView", "GA is not initialized. Cannot fire GA event");
                return;
            }
            return;
        }
        String queryParameter = uri.getQueryParameter(AnalyticsEventTypeAdapter.EVENT_NAME);
        String queryParameter2 = uri.getQueryParameter("event_params_json");
        if (TextUtils.isEmpty(queryParameter)) {
            this.f23220c.m14635Q();
            if (C2803p.m15039a()) {
                this.f23220c.m14635Q().m15050a("AppLovinAdView", "Invalid GA event name. Cannot fire GA event");
                return;
            }
            return;
        }
        m11622a(new RunnableC12808qs1(this, queryParameter2, queryParameter, 12));
    }

    /* renamed from: a */
    public void m11676a(WebView webView, String str) {
        if (this.f23236s == null) {
            return;
        }
        m11622a(new RunnableC11677jw2(webView, 0));
        if (((Boolean) this.f23220c.m14652a(C2548c5.f23469F6)).booleanValue()) {
            String m14381l = this.f23236s.m14381l();
            if (str == null || m14381l == null || !str.startsWith(m14381l)) {
                return;
            }
        }
        try {
            if (this.f23236s != this.f23237t) {
                this.f23237t = this.f23236s;
                m11667w();
                this.f23231n.setAdHtmlLoaded(true);
                if (this.f23215B != null) {
                    this.f23220c.m14719z().m12224d(this.f23236s);
                    if (this.f23236s.m14397t0()) {
                        this.f23220c.m14683g().m12183a(C2595h2.f24248H, this.f23236s, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, AbstractC2615j2.m12723b(this.f23236s)));
                    } else {
                        this.f23220c.m14683g().m12183a(C2595h2.f24246G, this.f23236s, CollectionUtils.hashMap("duration_ms", String.valueOf(SystemClock.elapsedRealtime() - this.f23236s.m14300A())));
                        AbstractC2850x2.m15559a(this.f23215B, this.f23236s);
                    }
                    if (this.f23236s.m14329Q0()) {
                        String str2 = (String) this.f23220c.m14704r0().m12277a(C2568e5.f24008V, "");
                        JSONObject jSONObject = new JSONObject();
                        JsonUtils.putString(jSONObject, "template_browser_package_name", str2);
                        this.f23231n.m11734a("javascript:al_onAdViewRendered(" + jSONObject + ");");
                    } else {
                        this.f23231n.m11734a("javascript:al_onAdViewRendered();");
                    }
                    if (this.f23236s.m14397t0()) {
                        this.f23231n.m11734a("javascript:al_onAdRestored( '" + this.f23236s.m14355a0() + "' );");
                    }
                }
                if ((this.f23236s instanceof C2769a) && this.f23236s.isOpenMeasurementEnabled()) {
                    this.f23220c.m14706s0().m12643a(new C2854x6(this.f23220c, "StartOMSDK", new RunnableC11336hr2(11, this, webView)), C2609i6.b.OTHER, 500L);
                }
            }
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinAdView", "Exception while notifying ad display listener", th);
            C2782l c2782l = this.f23220c;
            if (c2782l != null) {
                c2782l.m14617E().m14049a("AppLovinAdView", "onAdHtmlLoaded", th);
            }
        }
    }

    /* renamed from: a */
    public void m11675a(MotionEvent motionEvent) {
        m11622a(new RunnableC11336hr2(10, this, motionEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11615a(DialogInterface dialogInterface) {
        m11673a();
    }

    /* renamed from: a */
    public void m11673a() {
        m11622a(new RunnableC11840kw2(this, 0));
    }

    /* renamed from: a */
    public void m11674a(Uri uri) {
        Context context = this.f23218a;
        Activity m12757b = context instanceof Activity ? (Activity) context : AbstractC2621j8.m12757b(this.f23231n, this.f23220c);
        if (m12757b instanceof AppLovinFullscreenActivity) {
            AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) m12757b;
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("hide_status_bar", appLovinFullscreenActivity.isHidingStatusBar());
            boolean booleanQueryParameter2 = uri.getBooleanQueryParameter("hide_navigation_bar", appLovinFullscreenActivity.isHidingNavigationBar());
            appLovinFullscreenActivity.configureSystemUiBars(booleanQueryParameter, booleanQueryParameter2, uri.getBooleanQueryParameter("hide_no_bar", (booleanQueryParameter || booleanQueryParameter2) ? false : true), uri.getBooleanQueryParameter("allow_ad_rendering_within_display_cutout", appLovinFullscreenActivity.isAllowingAdRenderingWithinDisplayCutout()));
        }
    }

    /* renamed from: a */
    public void m11680a(AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, Uri uri, MotionEvent motionEvent) {
        C2508a c2508a;
        AbstractC2770b abstractC2770b2;
        if (appLovinAdView != null) {
            c2508a = this;
            abstractC2770b2 = abstractC2770b;
            this.f23221d.trackAndLaunchClick(abstractC2770b2, appLovinAdView, c2508a, uri, motionEvent);
        } else {
            c2508a = this;
            abstractC2770b2 = abstractC2770b;
            if (C2803p.m15039a()) {
                c2508a.f23222e.m15053b("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
            }
        }
        AbstractC2850x2.m15558a(c2508a.f23217D, abstractC2770b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11621a(AppLovinAd appLovinAd) {
        if (this.f23241x.compareAndSet(true, false)) {
            m11685a(this.f23226i);
        }
        try {
            if (this.f23214A != null) {
                this.f23214A.adReceived(appLovinAd);
            }
        } catch (Throwable th) {
            C2803p.m15046h("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
            C2782l c2782l = this.f23220c;
            if (c2782l != null) {
                c2782l.m14617E().m14049a("AppLovinAdView", "notifyAdLoadedCallback", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11614a(int i) {
        try {
            if (this.f23214A != null) {
                this.f23214A.failedToReceiveAd(i);
            }
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinAdView", "Exception while running app load callback", th);
            C2782l c2782l = this.f23220c;
            if (c2782l != null) {
                c2782l.m14617E().m14049a("AppLovinAdView", "notifyAdLoadFailedCallback", th);
            }
        }
    }

    /* renamed from: a */
    private void m11622a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    /* renamed from: a */
    public void m11679a(b bVar) {
        this.f23224g = bVar;
    }

    /* renamed from: a */
    private void m11625a(String str, Map map) {
        m11623a(AbstractC2755s8.m14136a(str, map));
    }

    /* renamed from: a */
    private void m11623a(String str) {
        if (this.f23236s == null || this.f23231n == null || !AbstractC2817t7.m15186a(this.f23236s.getSize()) || !StringUtils.isValidString(str)) {
            return;
        }
        this.f23231n.m11734a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11624a(String str, String str2) {
        String m35203n;
        if (StringUtils.isValidString(str)) {
            m35203n = AbstractC0804Lz.m4594k("gtag('event', '", str2, "', ", str, ");");
        } else {
            m35203n = AbstractC8323vk.m35203n("gtag('event', '", str2, "')");
        }
        AbstractC2755s8.m14134a(this.f23232o, m35203n, this.f23220c);
    }
}
