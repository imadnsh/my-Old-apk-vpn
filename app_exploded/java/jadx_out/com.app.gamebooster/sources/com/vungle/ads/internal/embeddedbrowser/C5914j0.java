package com.vungle.ads.internal.embeddedbrowser;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5914j0 extends WebViewClient {

    /* renamed from: a */
    public final C5928x f41750a;

    /* renamed from: b */
    public final InterfaceC5912i0 f41751b;

    /* renamed from: c */
    public final InterfaceC13254te0 f41752c;

    /* renamed from: d */
    public Long f41753d;

    /* renamed from: e */
    public boolean f41754e;

    /* renamed from: f */
    public String f41755f;

    /* renamed from: g */
    public String f41756g;

    public /* synthetic */ C5914j0(C5928x c5928x, InterfaceC5912i0 interfaceC5912i0) {
        this(c5928x, interfaceC5912i0, C5910h0.f41742a);
    }

    /* renamed from: a */
    public final void m27737a() {
        this.f41753d = (Long) this.f41752c.invoke();
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (webView == null) {
            return;
        }
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[page] committed ");
        m17298a.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
        ((EmbeddedBrowserActivity) this.f41751b).m27695a(str);
        ((EmbeddedBrowserActivity) this.f41751b).m27697a(webView.canGoBack(), webView.canGoForward());
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(C5666h.f41165d, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[page] visible ");
        m17298a.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
        ((EmbeddedBrowserActivity) this.f41751b).m27695a(str);
        EmbeddedBrowserActivity embeddedBrowserActivity = (EmbeddedBrowserActivity) this.f41751b;
        if (embeddedBrowserActivity.f41707k) {
            return;
        }
        embeddedBrowserActivity.f41700d = true;
        embeddedBrowserActivity.m27702c();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[page] finished ");
        m17298a.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
        ((EmbeddedBrowserActivity) this.f41751b).m27700b(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41165d, webView, str);
        safedk_j0_onPageStarted_92125b1739cbb6c1d4556d72b0e98639(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41165d, webView, i, str, str2);
        safedk_j0_onReceivedError_47997cd10cc0842db5330baf096a4e3a(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41165d, webView, webResourceRequest, webResourceError);
        safedk_j0_onReceivedError_9811ca1c274363644fb389af8ab3d6bb(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        String url = sslError != null ? sslError.getUrl() : null;
        if (url != null && url.equals(this.f41755f)) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("[page] main-frame ssl error primary=");
            m17298a.append(sslError.getPrimaryError());
            m17298a.append(" url=");
            m17298a.append(C5925u.m27760d(url));
            AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
            this.f41756g = url;
            ((EmbeddedBrowserActivity) this.f41751b).m27696a(url, (Integer) (-11));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28589c("EmbeddedBrowser", "render process gone");
        EmbeddedBrowserActivity embeddedBrowserActivity = (EmbeddedBrowserActivity) this.f41751b;
        C5911i c5911i = embeddedBrowserActivity.f41697a;
        if (c5911i != null) {
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.EMBEDDED_BROWSER_NAVIGATION_FAILED;
            EnumC5906f0 enumC5906f0 = c5911i.f41746d;
            C6362u c6362u = c5911i.f41745c;
            StringBuilder m17298a = AbstractC3251l.m17298a("reason=render_process_gone;first_page=");
            m17298a.append(!embeddedBrowserActivity.f41713q);
            AbstractC5908g0.m27727a(reason, enumC5906f0, c6362u, m17298a.toString());
        }
        embeddedBrowserActivity.f41715s = "render_process_gone";
        embeddedBrowserActivity.finish();
        return true;
    }

    public void safedk_j0_onPageStarted_92125b1739cbb6c1d4556d72b0e98639(WebView p0, String p1, Bitmap p2) {
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("[page] started ");
        m17298a.append(C5925u.m27760d(p1));
        AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
        ((EmbeddedBrowserActivity) this.f41751b).f41707k = false;
    }

    public void safedk_j0_onReceivedError_47997cd10cc0842db5330baf096a4e3a(WebView p0, int p1, String p2, String p3) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
    
        if (r9.f41754e != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* renamed from: safedk_j0_shouldOverrideUrlLoading_3b19226d01488eb1ff38d9d40c7681c5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m27740x49653452(android.webkit.WebView r10, android.webkit.WebResourceRequest r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            java.lang.String r10 = "request"
            p000.AbstractC10379bz0.m10865q(r11, r10)
            android.net.Uri r10 = r11.getUrl()
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "request.url.toString()"
            p000.AbstractC10379bz0.m10864p(r10, r0)
            boolean r0 = r11.isForMainFrame()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L71
            boolean r0 = r9.f41754e
            java.lang.String r3 = "EmbeddedBrowser"
            if (r0 == 0) goto L41
            boolean r0 = com.vungle.ads.internal.embeddedbrowser.AbstractC5905f.m27714a(r10)
            if (r0 == 0) goto L41
            com.vungle.ads.internal.embeddedbrowser.i0 r0 = r9.f41751b
            boolean r4 = r11.hasGesture()
            com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity r0 = (com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity) r0
            boolean r0 = r0.m27699a(r4, r10)
            if (r0 == 0) goto L41
            boolean r10 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r10 = "[nav] SUBFRAME custom scheme opened the advertiser app"
            com.vungle.ads.internal.util.AbstractC6363v.m28583a(r3, r10)
            return r2
        L41:
            boolean r0 = com.vungle.ads.internal.embeddedbrowser.AbstractC5905f.m27714a(r10)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "custom scheme not opened"
            goto L4c
        L4a:
            java.lang.String r0 = "loaded in the frame"
        L4c:
            boolean r2 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r2 = "[nav] SUBFRAME "
            java.lang.String r4 = " gesture="
            java.lang.StringBuilder r0 = p000.AbstractC0804Lz.m4597n(r2, r0, r4)
            boolean r11 = r11.hasGesture()
            r0.append(r11)
            java.lang.String r11 = " url="
            r0.append(r11)
            java.lang.String r10 = com.vungle.ads.internal.embeddedbrowser.C5925u.m27760d(r10)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.vungle.ads.internal.util.AbstractC6363v.m28583a(r3, r10)
            return r1
        L71:
            boolean r0 = r11.isRedirect()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r3 = p000.AbstractC10379bz0.m10859k(r0, r3)
            r4 = 0
            if (r3 == 0) goto L8b
            com.vungle.ads.internal.embeddedbrowser.e r3 = com.vungle.ads.internal.embeddedbrowser.EnumC5903e.REDIRECT
            boolean r5 = r9.f41754e
            if (r5 == 0) goto L89
            goto Lb4
        L89:
            r3 = r4
            goto Lb4
        L8b:
            boolean r3 = r11.hasGesture()
            java.lang.Long r5 = r9.f41753d
            if (r5 == 0) goto Lb1
            long r5 = r5.longValue()
            if (r3 == 0) goto Lb1
            te0 r3 = r9.f41752c
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            long r7 = r3.longValue()
            long r7 = r7 - r5
            r5 = 1000(0x3e8, double:4.94E-321)
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 > 0) goto Lb1
            com.vungle.ads.internal.embeddedbrowser.e r3 = com.vungle.ads.internal.embeddedbrowser.EnumC5903e.USER_TAP
            r9.f41754e = r2
            goto Lb4
        Lb1:
            r9.f41754e = r1
            goto L89
        Lb4:
            java.lang.String r5 = "mainFrame gesture="
            java.lang.StringBuilder r5 = com.iab.omid.library.vungle.internal.AbstractC3251l.m17298a(r5)
            boolean r6 = r11.hasGesture()
            r5.append(r6)
            java.lang.String r6 = " redirect="
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = " app_check="
            r5.append(r0)
            if (r3 == 0) goto Ld1
            r1 = r2
        Ld1:
            r5.append(r1)
            java.lang.String r0 = r5.toString()
            boolean r11 = r11.hasGesture()
            boolean r11 = r9.m27739a(r10, r0, r3, r11)
            if (r11 != 0) goto Le6
            r9.f41755f = r10
            r9.f41756g = r4
        Le6:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.embeddedbrowser.C5914j0.m27740x49653452(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41165d, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m27740x49653452 = m27740x49653452(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41165d, webView, webResourceRequest, m27740x49653452);
        return m27740x49653452;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m27741x2244a049 = m27741x2244a049(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41165d, webView, str, m27741x2244a049);
        return m27741x2244a049;
    }

    /* renamed from: a */
    public final void m27738a(String str) {
        this.f41754e = true;
        this.f41755f = str;
        this.f41756g = null;
    }

    public void safedk_j0_onReceivedError_9811ca1c274363644fb389af8ab3d6bb(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        if (p1 == null || !p1.isForMainFrame() || AbstractC10379bz0.m10859k(p1.getUrl().toString(), this.f41756g)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p2 != null ? Integer.valueOf(p2.getErrorCode()) : null);
        sb.append(": ");
        sb.append((Object) (p2 != null ? p2.getDescription() : null));
        String sb2 = sb.toString();
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m4597n = AbstractC0804Lz.m4597n("[page] main-frame error ", sb2, " url=");
        m4597n.append(C5925u.m27760d(p1.getUrl().toString()));
        AbstractC6363v.m28583a("EmbeddedBrowser", m4597n.toString());
        ((EmbeddedBrowserActivity) this.f41751b).m27696a(p1.getUrl().toString(), p2 != null ? Integer.valueOf(p2.getErrorCode()) : null);
    }

    public C5914j0(C5928x c5928x, InterfaceC5912i0 interfaceC5912i0, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(c5928x, "policy");
        AbstractC10379bz0.m10865q(interfaceC5912i0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(interfaceC13254te0, "clock");
        this.f41750a = c5928x;
        this.f41751b = interfaceC5912i0;
        this.f41752c = interfaceC13254te0;
        this.f41754e = true;
    }

    /* renamed from: a */
    public final boolean m27739a(String str, String str2, EnumC5903e enumC5903e, boolean z) {
        AbstractC5923s m27755a = C5925u.m27755a(str, this.f41750a);
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m4597n = AbstractC0804Lz.m4597n("[nav] ", str2, " decision=");
        m4597n.append(m27755a.getClass().getSimpleName());
        m4597n.append(" url=");
        m4597n.append(C5925u.m27760d(str));
        AbstractC6363v.m28583a("EmbeddedBrowser", m4597n.toString());
        if (m27755a instanceof C5920p) {
            if (enumC5903e == null || !((EmbeddedBrowserActivity) this.f41751b).m27698a(str, enumC5903e)) {
                return false;
            }
        } else if (m27755a instanceof C5921q) {
            if (((EmbeddedBrowserActivity) this.f41751b).getF41700d()) {
                return ((EmbeddedBrowserActivity) this.f41751b).m27703c(str);
            }
            if (enumC5903e == null || !((EmbeddedBrowserActivity) this.f41751b).m27698a(str, enumC5903e)) {
                return false;
            }
        } else {
            if (m27755a instanceof C5922r) {
                if (this.f41754e && AbstractC5905f.m27714a(str)) {
                    ((EmbeddedBrowserActivity) this.f41751b).m27699a(z, str);
                }
                AbstractC6363v.m28583a("EmbeddedBrowser", "non-http(s) navigation cancelled");
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    /* renamed from: safedk_j0_shouldOverrideUrlLoading_750041e41c60896b6831f55d42488cc9 */
    public boolean m27741x2244a049(WebView p0, String p1) {
        if (p1 == null) {
            return false;
        }
        return m27739a(p1, "legacy", null, false);
    }
}
