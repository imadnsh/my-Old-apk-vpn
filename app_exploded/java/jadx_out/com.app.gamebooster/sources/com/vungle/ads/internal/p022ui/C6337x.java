package com.vungle.ads.internal.p022ui;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.load.C5988f;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.omsdk.C6190e;
import com.vungle.ads.internal.omsdk.InterfaceC6191f;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.view.InterfaceC6334n;
import com.vungle.ads.internal.p022ui.view.InterfaceC6335o;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6351j;
import com.vungle.ads.internal.util.InterfaceC6365x;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC11723kC0;
import p000.AbstractC13019s81;
import p000.AbstractC8432xM;
import p000.AbstractC9028Gz0;
import p000.C10908fC0;
import p000.C12493ow0;
import p000.C13132sr2;
import p000.E12;
import p000.FA2;
import p000.QB0;
import p000.RA2;
import p000.RunnableC8319vg;

/* renamed from: com.vungle.ads.internal.ui.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6337x extends WebViewClient implements InterfaceC6365x {

    /* renamed from: a */
    public final C6071m0 f42724a;

    /* renamed from: b */
    public final C6124w3 f42725b;

    /* renamed from: c */
    public final ExecutorService f42726c;

    /* renamed from: d */
    public final InterfaceC6202f f42727d;

    /* renamed from: e */
    public final C5988f f42728e;

    /* renamed from: f */
    public final Long f42729f;

    /* renamed from: g */
    public final Lazy f42730g;

    /* renamed from: h */
    public boolean f42731h;

    /* renamed from: i */
    public String f42732i;

    /* renamed from: j */
    public String f42733j;

    /* renamed from: k */
    public String f42734k;

    /* renamed from: l */
    public String f42735l;

    /* renamed from: m */
    public WebView f42736m;

    /* renamed from: n */
    public boolean f42737n;

    /* renamed from: o */
    public InterfaceC6334n f42738o;

    /* renamed from: p */
    public InterfaceC6335o f42739p;

    /* renamed from: q */
    public InterfaceC6191f f42740q;

    /* renamed from: r */
    public Boolean f42741r;

    public /* synthetic */ C6337x(C6071m0 c6071m0, C6124w3 c6124w3, ExecutorService executorService, InterfaceC6202f interfaceC6202f) {
        this(c6071m0, c6124w3, executorService, interfaceC6202f, null, null);
    }

    /* renamed from: b */
    public static final void m28472b(C6337x c6337x, WebView webView) {
        AbstractC10379bz0.m10865q(c6337x, "this$0");
        C5988f c5988f = c6337x.f42728e;
        if (c5988f != null) {
            c5988f.m27832b();
        }
        c6337x.m28478a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    /* renamed from: c */
    public static final void m28473c(C6337x c6337x, WebView webView) {
        AbstractC10379bz0.m10865q(c6337x, "this$0");
        C5988f c5988f = c6337x.f42728e;
        if (c5988f != null) {
            c5988f.m27831a();
        }
        c6337x.m28478a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(C5666h.f41165d, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("VungleWebClient", C6317s.f42658a);
        if (webView == null) {
            return;
        }
        this.f42736m = webView;
        webView.setVisibility(0);
        m28474a();
        if (Build.VERSION.SDK_INT >= 29) {
            webView.setWebViewRenderProcessClient(new C6313o(this.f42739p));
        }
        InterfaceC6191f interfaceC6191f = this.f42740q;
        if (interfaceC6191f != null) {
            ((C6190e) interfaceC6191f).m28182a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41165d, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/ui/x;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41165d, webView, i, str, str2);
        safedk_x_onReceivedError_94021fc7ca54459e8f1f69d888df0e28(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/ui/x;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41165d, webView, webResourceRequest, webResourceError);
        safedk_x_onReceivedError_a76df87d9620e9c195ca619c0badebdb(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        String valueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        String valueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("VungleWebClient", "Http Error desc " + valueOf + ' ' + z2 + " for URL " + valueOf2);
        if ((valueOf2.length() > 0 ? this.f42724a.m27947a(valueOf2) : false) && z2) {
            z = true;
        }
        String str = valueOf2 + ' ' + valueOf;
        InterfaceC6335o interfaceC6335o = this.f42739p;
        if (interfaceC6335o != null) {
            ((C6235u) interfaceC6335o).m28271a(z, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f42736m = null;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("VungleWebClient", new C6319u(webView, renderProcessGoneDetail));
        InterfaceC6335o interfaceC6335o = this.f42739p;
        if (interfaceC6335o != null) {
            Boolean valueOf = renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null;
            C6235u c6235u = (C6235u) interfaceC6335o;
            boolean booleanValue = valueOf != null ? valueOf.booleanValue() : true;
            c6235u.m28263a(new WebViewRenderingProcessGone("didCrash=" + booleanValue), booleanValue, (String) null);
        }
        return true;
    }

    public void safedk_x_onReceivedError_94021fc7ca54459e8f1f69d888df0e28(WebView p0, int p1, String p2, String p3) {
        AbstractC10379bz0.m10865q(p2, "description");
        AbstractC10379bz0.m10865q(p3, "failingUrl");
        super.onReceivedError(p0, p1, p2, p3);
    }

    /* renamed from: safedk_x_shouldOverrideUrlLoading_b1ce05df79a8dcccb16cfd2920efee4a */
    public boolean m28488x7c70d67e(WebView p0, String p1) {
        return m28485a(p0, p1, true);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41165d, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/ui/x;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m28489x4010b878 = m28489x4010b878(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41165d, webView, webResourceRequest, m28489x4010b878);
        return m28489x4010b878;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/ui/x;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m28488x7c70d67e = m28488x7c70d67e(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41165d, webView, str, m28488x7c70d67e);
        return m28488x7c70d67e;
    }

    public C6337x(C6071m0 c6071m0, C6124w3 c6124w3, ExecutorService executorService, InterfaceC6202f interfaceC6202f, C5988f c5988f, Long l) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        AbstractC10379bz0.m10865q(executorService, "offloadExecutor");
        this.f42724a = c6071m0;
        this.f42725b = c6124w3;
        this.f42726c = executorService;
        this.f42727d = interfaceC6202f;
        this.f42728e = c5988f;
        this.f42729f = l;
        this.f42730g = AbstractC13019s81.m34078U(C6314p.f42655a);
    }

    /* renamed from: a */
    public final void m28475a(int i) {
        ((C6351j) this.f42730g.getValue()).m28531a(this.f42736m, i, new C6315q(this));
    }

    public void safedk_x_onReceivedError_a76df87d9620e9c195ca619c0badebdb(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        super.onReceivedError(p0, p1, p2);
        String valueOf = String.valueOf(p2 != null ? p2.getDescription() : null);
        String valueOf2 = String.valueOf(p1 != null ? p1.getUrl() : null);
        boolean z = false;
        boolean z2 = p1 != null && p1.isForMainFrame();
        boolean z3 = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("VungleWebClient", "Error desc " + valueOf + ' ' + z2 + " for URL " + valueOf2);
        if ((valueOf2.length() > 0 ? this.f42724a.m27947a(valueOf2) : false) && z2) {
            z = true;
        }
        String str = valueOf2 + ' ' + valueOf;
        InterfaceC6335o interfaceC6335o = this.f42739p;
        if (interfaceC6335o != null) {
            ((C6235u) interfaceC6335o).m28271a(z, str);
        }
    }

    /* renamed from: safedk_x_shouldOverrideUrlLoading_d259e078f790d7a26969e92f812a5f06 */
    public boolean m28489x4010b878(WebView p0, WebResourceRequest p1) {
        Uri url;
        return m28485a(p0, (p1 == null || (url = p1.getUrl()) == null) ? null : url.toString(), p1 != null ? p1.isForMainFrame() : true);
    }

    /* renamed from: b */
    public final void m28487b(boolean z) {
        this.f42741r = Boolean.valueOf(z);
        WebView webView = this.f42736m;
        if (webView != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean valueOf = Boolean.valueOf(z);
            C12493ow0 c12493ow0 = QB0.f12289a;
            m28478a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + new C10908fC0(linkedHashMap) + ')');
        }
    }

    /* renamed from: a */
    public final void m28483a(boolean z, String str, String str2, String str3, String str4) {
        this.f42731h = z;
        this.f42732i = str;
        this.f42733j = str2;
        this.f42734k = str3;
        this.f42735l = str4;
    }

    /* renamed from: a */
    public final void m28480a(InterfaceC6334n interfaceC6334n) {
        this.f42738o = interfaceC6334n;
    }

    /* renamed from: a */
    public final boolean m28485a(WebView webView, String str, boolean z) {
        boolean m28486a;
        String str2;
        try {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("VungleWebClient", "MRAID Command " + str + " mainFrame=" + z);
            if (str != null && str.length() != 0) {
                Uri parse = Uri.parse(str);
                AbstractC10379bz0.m10864p(parse, "parse(this)");
                String scheme = parse.getScheme();
                if (scheme != null && scheme.length() != 0) {
                    if (!z) {
                        if (AbstractC10379bz0.m10859k(scheme, CreativeInfo.f40194w)) {
                            str2 = parse.getHost();
                        } else {
                            if (!E12.m1726m0(scheme, C5614g.f40092e, true) && !E12.m1726m0(scheme, "https", true)) {
                                str2 = "unknownScheme";
                            }
                            str2 = "openNonMraid";
                        }
                        if (str2 != null) {
                            InterfaceC6334n interfaceC6334n = this.f42738o;
                            if (interfaceC6334n != null) {
                                ((C6235u) interfaceC6334n).m28269a(str2, str);
                            }
                            return true;
                        }
                    }
                    if (AbstractC10379bz0.m10859k(scheme, CreativeInfo.f40194w)) {
                        m28486a = m28484a(webView, parse);
                    } else {
                        if (!E12.m1726m0(scheme, C5614g.f40092e, true) && !E12.m1726m0(scheme, "https", true)) {
                            m28486a = false;
                        }
                        m28486a = m28486a(str);
                    }
                    if (m28486a) {
                        return true;
                    }
                    AbstractC6363v.m28586a("VungleWebClient", new C6316r(str));
                }
                return false;
            }
            AbstractC6363v.m28588b("VungleWebClient", "Invalid URL ");
            return false;
        } catch (Throwable th) {
            if (th instanceof OutOfMemoryError) {
                new OutOfMemory(AbstractC3234d.m17210a("mraid:", str)).logErrorNoReturnValue$vungle_ads_release();
            }
            return false;
        }
    }

    /* renamed from: a */
    public static final void m28468a(InterfaceC6334n interfaceC6334n, String str) {
        AbstractC10379bz0.m10865q(interfaceC6334n, "$mraidDelegateSnapshot");
        AbstractC10379bz0.m10865q(str, "$url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC11723kC0 m5934b = QB0.m5934b(str);
        AbstractC10379bz0.m10865q(m5934b, "element");
        ((C6235u) interfaceC6334n).m28268a("openNonMraid", new C10908fC0(linkedHashMap));
    }

    /* renamed from: a */
    public static final void m28469a(InterfaceC6334n interfaceC6334n, String str, C6337x c6337x, WebView webView, Uri uri) {
        AbstractC10379bz0.m10865q(interfaceC6334n, "$mraidDelegateSnapshot");
        AbstractC10379bz0.m10865q(str, "$command");
        AbstractC10379bz0.m10865q(c6337x, "this$0");
        AbstractC10379bz0.m10865q(uri, "$uri");
        try {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : uri.getQueryParameterNames()) {
                    AbstractC10379bz0.m10864p(str2, "param");
                    AbstractC11723kC0 m5934b = QB0.m5934b(uri.getQueryParameter(str2));
                    AbstractC10379bz0.m10865q(m5934b, "element");
                }
                ((C6235u) interfaceC6334n).m28268a(str, new C10908fC0(linkedHashMap));
            } catch (Exception e) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("VungleWebClient", "MRAID command failed", e);
            }
            c6337x.m28478a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        } catch (Throwable th) {
            c6337x.m28478a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
            throw th;
        }
    }

    /* renamed from: a */
    public final boolean m28484a(final WebView webView, Uri uri) {
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        int hashCode = host.hashCode();
        if (hashCode != -1943542072) {
            if (hashCode != 88409791) {
                if (hashCode == 119543762 && host.equals("readyToPlay")) {
                    final int i = 0;
                    this.f42726c.execute(new Runnable(this) { // from class: QA2

                        /* renamed from: b */
                        public final /* synthetic */ C6337x f12286b;

                        {
                            this.f12286b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    C6337x.m28472b(this.f12286b, webView);
                                    break;
                                case 1:
                                    C6337x.m28473c(this.f12286b, webView);
                                    break;
                                default:
                                    C6337x.m28470a(this.f12286b, webView);
                                    break;
                            }
                        }
                    });
                    return true;
                }
            } else if (host.equals("failToLoad")) {
                final int i2 = 1;
                this.f42726c.execute(new Runnable(this) { // from class: QA2

                    /* renamed from: b */
                    public final /* synthetic */ C6337x f12286b;

                    {
                        this.f12286b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                C6337x.m28472b(this.f12286b, webView);
                                break;
                            case 1:
                                C6337x.m28473c(this.f12286b, webView);
                                break;
                            default:
                                C6337x.m28470a(this.f12286b, webView);
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (host.equals("propertiesChangeCompleted")) {
            if (!this.f42737n) {
                this.f42737n = true;
                final int i3 = 2;
                this.f42726c.execute(new Runnable(this) { // from class: QA2

                    /* renamed from: b */
                    public final /* synthetic */ C6337x f12286b;

                    {
                        this.f12286b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                C6337x.m28472b(this.f12286b, webView);
                                break;
                            case 1:
                                C6337x.m28473c(this.f12286b, webView);
                                break;
                            default:
                                C6337x.m28470a(this.f12286b, webView);
                                break;
                        }
                    }
                });
            }
            return true;
        }
        m28477a(webView, uri, host);
        return true;
    }

    /* renamed from: a */
    public static final void m28470a(C6337x c6337x, WebView webView) {
        AbstractC10379bz0.m10865q(c6337x, "this$0");
        c6337x.m28478a(webView, "window.vungle.mraidBridge.notifyReadyEvent(" + c6337x.f42724a.m27954g() + ')');
    }

    /* renamed from: a */
    public final void m28477a(WebView webView, Uri uri, String str) {
        InterfaceC6334n interfaceC6334n = this.f42738o;
        if (interfaceC6334n == null) {
            m28478a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        } else {
            this.f42726c.execute(new RunnableC8319vg(interfaceC6334n, str, this, webView, uri));
        }
    }

    /* renamed from: a */
    public final boolean m28486a(String str) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("VungleWebClient", "Open URL" + str);
        InterfaceC6334n interfaceC6334n = this.f42738o;
        if (interfaceC6334n == null) {
            return true;
        }
        this.f42726c.execute(new FA2(22, interfaceC6334n, str));
        return true;
    }

    /* renamed from: a */
    public final void m28474a() {
        this.f42726c.execute(new RA2(this, 0));
    }

    /* renamed from: a */
    public final void m28476a(long j, long j2) {
        WebView webView = this.f42736m;
        if (webView != null) {
            StringBuilder sb = new StringBuilder("window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(");
            sb.append(j);
            sb.append('+');
            m28478a(webView, AbstractC8432xM.m35721g(sb, j2, ')'));
        }
    }

    /* renamed from: a */
    public final void m28482a(String str, int i) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        WebView webView = this.f42736m;
        if (webView != null) {
            m28478a(webView, "window.vungle.mraidBridgeExt.notifyBlackScreenResult(" + i + ')');
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("VungleWebClient", "Returning black screen result: " + i + '%');
        if (i >= 0) {
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.BLACK_SCREEN_IS_DETECTED, i, this.f42724a.m27964q(), null, 8);
        } else {
            AnalyticsClient.INSTANCE.m27574c(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR, str, this.f42724a.m27964q());
        }
    }

    @Override // com.vungle.ads.internal.util.InterfaceC6365x
    /* renamed from: a */
    public final void mo28465a(boolean z) {
        WebView webView = this.f42736m;
        if (webView != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean valueOf = Boolean.valueOf(z);
            C12493ow0 c12493ow0 = QB0.f12289a;
            m28478a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + new C10908fC0(linkedHashMap) + ')');
        }
    }

    /* renamed from: a */
    public final void m28481a(InterfaceC6335o interfaceC6335o) {
        AbstractC10379bz0.m10865q(interfaceC6335o, "errorHandler");
        this.f42739p = interfaceC6335o;
    }

    /* renamed from: a */
    public final void m28479a(C6190e c6190e) {
        this.f42740q = c6190e;
    }

    /* renamed from: a */
    public final void m28478a(WebView webView, String str) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("VungleWebClient", new C6320v(str));
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C6336w(this, webView, str));
    }

    /* renamed from: a */
    public static final void m28471a(boolean z, C6337x c6337x) {
        AbstractC10379bz0.m10865q(c6337x, "this$0");
        C13132sr2 c13132sr2 = new C13132sr2(19);
        AbstractC9028Gz0.m2864V(c13132sr2, "placementType", c6337x.f42724a.m27938D());
        Boolean bool = c6337x.f42741r;
        if (bool != null) {
            AbstractC9028Gz0.m2863U(c13132sr2, C5126m4.i.f35981o, bool);
        }
        AbstractC9028Gz0.m2864V(c13132sr2, C4933c7.f34616F, "android");
        AbstractC9028Gz0.m2864V(c13132sr2, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        AbstractC9028Gz0.m2863U(c13132sr2, "incentivized", Boolean.valueOf(c6337x.f42725b.m28055j()));
        InterfaceC6202f interfaceC6202f = c6337x.f42727d;
        if (interfaceC6202f != null) {
            AbstractC9028Gz0.m2863U(c13132sr2, "isSilent", Boolean.valueOf(((C6199c) interfaceC6202f).m28212n()));
        }
        Long l = c6337x.f42729f;
        if (l != null) {
            c13132sr2.m34444U("timeLoaded", QB0.m5933a(l));
        }
        if (c6337x.f42731h) {
            AbstractC9028Gz0.m2863U(c13132sr2, "consentRequired", Boolean.TRUE);
            AbstractC9028Gz0.m2864V(c13132sr2, "consentTitleText", c6337x.f42732i);
            AbstractC9028Gz0.m2864V(c13132sr2, "consentBodyText", c6337x.f42733j);
            AbstractC9028Gz0.m2864V(c13132sr2, "consentAcceptButtonText", c6337x.f42734k);
            AbstractC9028Gz0.m2864V(c13132sr2, "consentDenyButtonText", c6337x.f42735l);
        } else {
            AbstractC9028Gz0.m2863U(c13132sr2, "consentRequired", Boolean.FALSE);
        }
        AbstractC9028Gz0.m2864V(c13132sr2, "sdkVersion", BuildConfig.VERSION_NAME);
        String str = "window.vungle.mraidBridge.notifyPropertiesChange(" + new C10908fC0((LinkedHashMap) c13132sr2.f57279b) + ',' + z + ')';
        WebView webView = c6337x.f42736m;
        if (webView != null) {
            c6337x.m28478a(webView, str);
        }
    }
}
