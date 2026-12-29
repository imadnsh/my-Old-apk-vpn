package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.p014h5.H5AdsRequestHandler;
import com.google.android.gms.ads.p014h5.OnH5AdsEventListener;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbsd extends zzbrq {
    public static final /* synthetic */ int zza = 0;
    private WebViewClient zzb;
    private final H5AdsRequestHandler zzc;
    private final WebView zzd;

    public zzbsd(Context context, final WebView webView) {
        context.getClass();
        webView.getClass();
        zzgvz.zzb(webView.getSettings().getJavaScriptEnabled(), "JavaScript must be enabled on the WebView.");
        this.zzd = webView;
        this.zzc = new H5AdsRequestHandler(context, new OnH5AdsEventListener() { // from class: com.google.android.gms.internal.ads.zzbsc
            @Override // com.google.android.gms.ads.p014h5.OnH5AdsEventListener
            public final /* synthetic */ void onH5AdsEvent(String str) {
                int i = zzbsd.zza;
                webView.evaluateJavascript(str, null);
            }
        });
    }

    private final boolean zzc(WebView webView) {
        if (this.zzd.equals(webView)) {
            return true;
        }
        com.google.android.gms.ads.internal.util.client.zzo.zzf("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq
    public final WebViewClient getDelegate() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbsd;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, webView, str);
        safedk_zzbsd_onLoadResource_3052704edeb564537846caa07a85c8ba(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, view, errorCode, description, failingUrl);
    }

    public void safedk_zzbsd_onLoadResource_3052704edeb564537846caa07a85c8ba(WebView p0, String p1) {
        if (zzc(p0) && !this.zzc.handleH5AdsRequest(p1)) {
            super.onLoadResource(p0, p1);
        }
    }

    /* renamed from: safedk_zzbsd_shouldOverrideUrlLoading_2e79b57258cda121e275511e989d097e */
    public boolean m16342xd9cb090e(WebView p0, WebResourceRequest p1) {
        if (!zzc(p0)) {
            return false;
        }
        if (this.zzc.handleH5AdsRequest(p1.getUrl().toString())) {
            return true;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbsd;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m16342xd9cb090e = m16342xd9cb090e(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, webResourceRequest, m16342xd9cb090e);
        return m16342xd9cb090e;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbsd;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16343xc9fa0eff = m16343xc9fa0eff(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16343xc9fa0eff);
        return m16343xc9fa0eff;
    }

    public final void zza() {
        this.zzc.clearAdObjects();
    }

    public final void zzb(WebViewClient webViewClient) {
        zzgvz.zzb(webViewClient != this, "Delegate cannot be itself.");
        this.zzb = webViewClient;
    }

    /* renamed from: safedk_zzbsd_shouldOverrideUrlLoading_e3060887692c66f51654ce7017fd3412 */
    public boolean m16343xc9fa0eff(WebView p0, String p1) {
        if (!zzc(p0)) {
            return false;
        }
        if (this.zzc.handleH5AdsRequest(p1)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }
}
