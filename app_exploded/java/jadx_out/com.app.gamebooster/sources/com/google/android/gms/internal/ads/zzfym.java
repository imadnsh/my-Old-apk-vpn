package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfym extends WebViewClient {
    final /* synthetic */ zzfyp zza;

    public zzfym(zzfyp zzfypVar) {
        Objects.requireNonNull(zzfypVar);
        this.zza = zzfypVar;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, view, errorCode, description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.zza.zzq(webView, renderProcessGoneDetail);
        return true;
    }

    /* renamed from: safedk_zzfym_shouldOverrideUrlLoading_8f4e57f0ce80deb140d51634f7e0bff2 */
    public boolean m16351x471beb37(WebView p0, WebResourceRequest p1) {
        return zzfzq.zza(p1.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfym;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m16351x471beb37 = m16351x471beb37(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, webResourceRequest, m16351x471beb37);
        return m16351x471beb37;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfym;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16352xfa5ec705 = m16352xfa5ec705(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16352xfa5ec705);
        return m16352xfa5ec705;
    }

    /* renamed from: safedk_zzfym_shouldOverrideUrlLoading_d13c03b095b0088ec75275a9aba70e79 */
    public boolean m16352xfa5ec705(WebView p0, String p1) {
        return zzfzq.zza(p1);
    }
}
