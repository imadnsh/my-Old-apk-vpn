package com.ironsource.adqualitysdk.sdk.p016i;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.W0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3819W0 extends WebViewClient {

    /* renamed from: ﻛ */
    public final /* synthetic */ C3823Y0 f30670;

    /* renamed from: ﾒ */
    public boolean f30673 = false;

    /* renamed from: ﾇ */
    public boolean f30672 = false;

    /* renamed from: ｋ */
    public String f30671 = null;

    public C3819W0(C3823Y0 c3823y0) {
        this.f30670 = c3823y0;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(C5666h.f41167f, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f30670.mo20470(webView);
        this.f30673 = false;
        this.f30672 = true;
        if (this.f30671 == null) {
            this.f30671 = webView.getOriginalUrl();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/W0;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, webView, str);
        safedk_W0_onPageStarted_1914729f1dd9e2c5e0ca1e6a649a8aa3(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, view, errorCode, description, failingUrl);
    }

    public void safedk_W0_onPageStarted_1914729f1dd9e2c5e0ca1e6a649a8aa3(WebView p0, String p1, Bitmap p2) {
        this.f30670.mo20470(p0);
        this.f30673 = true;
    }

    /* renamed from: safedk_W0_shouldOverrideUrlLoading_135adbf1232fb4394e9b6ab04eaa7e47 */
    public boolean m20489x6827c91(WebView p0, WebResourceRequest p1) {
        return shouldOverrideUrlLoading(p0, p1.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/W0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m20489x6827c91 = m20489x6827c91(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, webResourceRequest, m20489x6827c91);
        return m20489x6827c91;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/W0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m20490x70921a42 = m20490x70921a42(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m20490x70921a42);
        return m20490x70921a42;
    }

    /* renamed from: safedk_W0_shouldOverrideUrlLoading_177fbb1dae0829279520ec97f63e1f96 */
    public boolean m20490x70921a42(WebView p0, String p1) {
        if (p1.startsWith(this.f30670.f30748)) {
            this.f30671 = p0.getOriginalUrl();
            String p12 = p1.substring(this.f30670.f30748.length());
            C3823Y0 c3823y0 = this.f30670;
            c3823y0.mo20472(p0, c3823y0.f30748, p12);
            return true;
        }
        if (this.f30671 == null) {
            this.f30671 = p0.getOriginalUrl();
        }
        this.f30670.mo20473(p0, p1, (this.f30673 && this.f30672) || !(p0.getOriginalUrl() == null || this.f30671 == null || p0.getOriginalUrl().equals(this.f30671)));
        this.f30672 = true;
        this.f30673 = false;
        return false;
    }
}
