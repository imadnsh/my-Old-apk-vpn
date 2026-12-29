package com.ironsource;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.InterfaceC3708X8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.A8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3295A8 extends WebViewClient {

    /* renamed from: b */
    private static final String f27990b = "A8";

    /* renamed from: a */
    private final InterfaceC3708X8.a f27991a;

    public C3295A8(InterfaceC3708X8.a aVar) {
        this.f27991a = aVar;
    }

    /* renamed from: a */
    private String m17599a(String str, String str2) {
        return AbstractC9327Mm1.m4812s("ISNAdViewWebClient | External Adunit failed to load.", str, " Status code: ", str2);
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
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/A8;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, i, str, str2);
        safedk_A8_onReceivedError_be270ed48f4043fa096d6865c7054f5f(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/A8;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, webResourceRequest, webResourceError);
        safedk_A8_onReceivedError_ac995ae52a710f6f3c62166e89f6434b(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f27991a.mo17827a(m17599a("onReceivedHttpError", String.valueOf(webResourceResponse.getStatusCode())));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.ironsource.sdk.utils.Logger.m24167e(f27990b, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            this.f27991a.mo17828b(renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system");
            return true;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return true;
        }
    }

    public void safedk_A8_onReceivedError_be270ed48f4043fa096d6865c7054f5f(WebView p0, int p1, String p2, String p3) {
        try {
            this.f27991a.mo17827a(m17599a("onReceivedError", String.valueOf(p1)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        super.onReceivedError(p0, p1, p2, p3);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, view, url, shouldOverrideUrlLoading);
        return shouldOverrideUrlLoading;
    }

    @TargetApi(23)
    public void safedk_A8_onReceivedError_ac995ae52a710f6f3c62166e89f6434b(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        try {
            this.f27991a.mo17827a(m17599a("onReceivedErrorM", String.valueOf(p2.getErrorCode())));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        super.onReceivedError(p0, p1, p2);
    }
}
