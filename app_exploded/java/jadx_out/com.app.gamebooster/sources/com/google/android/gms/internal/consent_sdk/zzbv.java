package com.google.android.gms.internal.consent_sdk;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbv extends WebViewClient {
    final /* synthetic */ zzbx zza;

    public /* synthetic */ zzbv(zzbx zzbxVar, zzbw zzbwVar) {
        Objects.requireNonNull(zzbxVar);
        this.zza = zzbxVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/consent_sdk/zzbv;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, webView, str);
        safedk_zzbv_onLoadResource_7cc938fa51001196d269296558e10711(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        boolean z;
        zzbx zzbxVar = this.zza;
        z = zzbxVar.zzc;
        if (z) {
            return;
        }
        Log.d("UserMessagingPlatform", "Wall html loaded.");
        zzbxVar.zzc = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/consent_sdk/zzbv;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, i, str, str2);
        safedk_zzbv_onReceivedError_1a496a61b325a528c0a8a8150c197428(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == null) {
            return true;
        }
        String str = true != renderProcessGoneDetail.didCrash() ? "was stopped by system" : "crashed";
        AbstractC6925S.m30769z("UserMessagingPlatform", "WebView render process " + str + ". Renderer priority at exit: " + renderProcessGoneDetail.rendererPriorityAtExit());
        ViewGroup viewGroup = (ViewGroup) webView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.destroy();
        return true;
    }

    public void safedk_zzbv_onLoadResource_7cc938fa51001196d269296558e10711(WebView p0, String p1) {
        zzcd zzcdVar;
        zzbx zzbxVar = this.zza;
        if (zzbx.zzf(zzbxVar, p1)) {
            zzcdVar = zzbxVar.zzb;
            zzcdVar.zze(p1);
        }
    }

    public void safedk_zzbv_onReceivedError_1a496a61b325a528c0a8a8150c197428(WebView p0, int p1, String p2, String p3) {
        zzcd zzcdVar;
        zzcdVar = this.zza.zzb;
        zzcdVar.zzf(p1, p2, p3);
    }

    /* renamed from: safedk_zzbv_shouldOverrideUrlLoading_e3bc2984008052afa600fb51189cbb3f */
    public boolean m16358x6e0e2030(WebView p0, WebResourceRequest p1) {
        zzcd zzcdVar;
        String uri = p1.getUrl().toString();
        zzbx zzbxVar = this.zza;
        if (!zzbx.zzf(zzbxVar, uri)) {
            return false;
        }
        zzcdVar = zzbxVar.zzb;
        zzcdVar.zze(uri);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/consent_sdk/zzbv;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m16358x6e0e2030 = m16358x6e0e2030(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, webResourceRequest, m16358x6e0e2030);
        return m16358x6e0e2030;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/consent_sdk/zzbv;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16357xff52c1a9 = m16357xff52c1a9(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16357xff52c1a9);
        return m16357xff52c1a9;
    }

    /* renamed from: safedk_zzbv_shouldOverrideUrlLoading_7d983c5bb13e789a549837f9a3506678 */
    public boolean m16357xff52c1a9(WebView p0, String p1) {
        zzcd zzcdVar;
        zzbx zzbxVar = this.zza;
        if (!zzbx.zzf(zzbxVar, p1)) {
            return false;
        }
        zzcdVar = zzbxVar.zzb;
        zzcdVar.zze(p1);
        return true;
    }
}
