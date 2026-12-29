package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzcnn extends zzcnm {
    public zzcnn(zzcly zzclyVar, zzbiq zzbiqVar, boolean z, zzemc zzemcVar) {
        super(zzclyVar, zzbiqVar, z, zzemcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcnm, com.google.android.gms.internal.ads.zzcmj, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    /* renamed from: safedk_zzcnn_shouldInterceptRequest_3162071631a25bd0089aedb800c2a57e */
    public WebResourceResponse m16349xf690c0fc(WebView p0, WebResourceRequest p1) {
        if (p1 == null || p1.getUrl() == null) {
            return null;
        }
        return zzac(p0, p1.getUrl().toString(), p1.getRequestHeaders());
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcnn;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, webView, webResourceRequest, m16349xf690c0fc(webView, webResourceRequest));
    }
}
