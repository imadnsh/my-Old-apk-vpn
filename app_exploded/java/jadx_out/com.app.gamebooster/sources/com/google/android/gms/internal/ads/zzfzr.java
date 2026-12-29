package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfzr extends WebViewClient {
    private final WebViewClient zza;

    public zzfzr(WebViewClient webViewClient) {
        this.zza = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.zza.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.zza.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, webView, str);
        safedk_zzfzr_onLoadResource_6d9d1f8f95e256a9e74ae5e9ea25b627(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.zza.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.zza.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, webView, str);
        safedk_zzfzr_onPageStarted_138b9bc10a86e9959312c67521caf2a9(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.zza.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, i, str, str2);
        safedk_zzfzr_onReceivedError_42301dadc51c146f176f8bbdbf198d66(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, webResourceRequest, webResourceError);
        safedk_zzfzr_onReceivedError_0753d82ee064fcb6f9b2282c0b7968a1(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.zza.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.zza.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.zza.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.zza.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zza.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        this.zza.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        this.zza.onScaleChanged(webView, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.zza.onUnhandledKeyEvent(webView, keyEvent);
    }

    public void safedk_zzfzr_onLoadResource_6d9d1f8f95e256a9e74ae5e9ea25b627(WebView p0, String p1) {
        this.zza.onLoadResource(p0, p1);
    }

    public void safedk_zzfzr_onPageStarted_138b9bc10a86e9959312c67521caf2a9(WebView p0, String p1, Bitmap p2) {
        this.zza.onPageStarted(p0, p1, p2);
    }

    public void safedk_zzfzr_onReceivedError_42301dadc51c146f176f8bbdbf198d66(WebView p0, int p1, String p2, String p3) {
        this.zza.onReceivedError(p0, p1, p2, p3);
    }

    /* renamed from: safedk_zzfzr_shouldInterceptRequest_59f0ad944977ae49e754651537c57ea1 */
    public WebResourceResponse m16353xfa4f2d5(WebView p0, WebResourceRequest p1) {
        return this.zza.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_zzfzr_shouldOverrideUrlLoading_0a64c6bd549eafe559319a7f24f2813d */
    public boolean m16355xa0736d5c(WebView p0, WebResourceRequest p1) {
        if (zzfzq.zza(p1.getUrl().toString())) {
            return true;
        }
        return this.zza.shouldOverrideUrlLoading(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, webView, webResourceRequest, m16353xfa4f2d5(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(C5666h.f41169h, webView, str, m16354xdb37c3a5(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return this.zza.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m16355xa0736d5c = m16355xa0736d5c(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, webResourceRequest, m16355xa0736d5c);
        return m16355xa0736d5c;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzfzr;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16356x3792f6a3 = m16356x3792f6a3(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16356x3792f6a3);
        return m16356x3792f6a3;
    }

    public void safedk_zzfzr_onReceivedError_0753d82ee064fcb6f9b2282c0b7968a1(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        this.zza.onReceivedError(p0, p1, p2);
    }

    /* renamed from: safedk_zzfzr_shouldInterceptRequest_ea6eaab3ee4067caa3e1782f5d7b6c12 */
    public WebResourceResponse m16354xdb37c3a5(WebView p0, String p1) {
        return this.zza.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_zzfzr_shouldOverrideUrlLoading_1f3257ee04a6ccf92076492e4051f564 */
    public boolean m16356x3792f6a3(WebView p0, String p1) {
        if (zzfzq.zza(p1)) {
            return true;
        }
        return this.zza.shouldOverrideUrlLoading(p0, p1);
    }
}
