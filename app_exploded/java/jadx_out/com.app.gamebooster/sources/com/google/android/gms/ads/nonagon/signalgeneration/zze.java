package com.google.android.gms.ads.nonagon.signalgeneration;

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
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzblx;
import com.google.android.gms.internal.ads.zzbrq;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzher;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zze extends zzbrq {
    private final zza zza;
    private final Executor zzb;
    private final Object zzc = new Object();
    private Future zzd;
    private WebViewClient zze;
    private WebView zzf;

    public zze(WebView webView, zza zzaVar, zzher zzherVar) {
        this.zzf = webView;
        this.zza = zzaVar;
        this.zzb = zzherVar;
    }

    private final void zzd() {
        synchronized (this.zzc) {
            try {
                WebView webView = this.zzf;
                if (webView == null) {
                    return;
                }
                webView.evaluateJavascript(String.format(Locale.getDefault(), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlA), this.zza.zzb()), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean zze() {
        if (!((Boolean) zzblx.zza.zze()).booleanValue()) {
            return false;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null || !allStackTraces.containsKey(Thread.currentThread())) {
            return true;
        }
        boolean z = false;
        boolean z2 = false;
        for (StackTraceElement stackTraceElement : allStackTraces.get(Thread.currentThread())) {
            if (stackTraceElement.getClassName().contains(zze.class.getName())) {
                if (z && z2) {
                    return true;
                }
                z = true;
            } else if (z) {
                z2 = true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (zze()) {
            return;
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq
    public final WebViewClient getDelegate() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        if (zze()) {
            return;
        }
        super.onFormResubmission(webView, message, message2);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41169h, webView, str);
        safedk_zze_onLoadResource_f4722f9fe0b2142ed6aa089c82b259cb(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        if (zze()) {
            return;
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (zze()) {
            return;
        }
        zzd();
        super.onPageFinished(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, webView, str);
        safedk_zze_onPageStarted_33185888fa278770355e6f95cb8ab86f(webView, str, bitmap);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        if (zze()) {
            return;
        }
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, i, str, str2);
        safedk_zze_onReceivedError_fd1fa16d565ff6e229772dfef04eb7a8(webView, i, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41169h, webView, webResourceRequest, webResourceError);
        safedk_zze_onReceivedError_e05b900f3c640425cedda24f0a4f029a(webView, webResourceRequest, webResourceError);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        if (zze()) {
            return;
        }
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (zze()) {
            return;
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (zze()) {
            return;
        }
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (zze()) {
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (!zze()) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        synchronized (this.zzc) {
            try {
                WebView webView2 = this.zzf;
                if (webView2 != null) {
                    webView2.setWebViewClient(new WebViewClient());
                    this.zzf = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Future future = this.zzd;
        if (future == null) {
            return true;
        }
        future.cancel(false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        if (zze()) {
            return;
        }
        super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        if (zze()) {
            return;
        }
        super.onScaleChanged(webView, f, f2);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        if (zze()) {
            return;
        }
        super.onTooManyRedirects(webView, message, message2);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (zze()) {
            return;
        }
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    public void safedk_zze_onLoadResource_f4722f9fe0b2142ed6aa089c82b259cb(WebView p0, String p1) {
        if (zze()) {
            return;
        }
        super.onLoadResource(p0, p1);
    }

    public void safedk_zze_onPageStarted_33185888fa278770355e6f95cb8ab86f(WebView p0, String p1, Bitmap p2) {
        if (zze()) {
            return;
        }
        zzd();
        super.onPageStarted(p0, p1, p2);
    }

    public void safedk_zze_onReceivedError_fd1fa16d565ff6e229772dfef04eb7a8(WebView p0, int p1, String p2, String p3) {
        if (zze()) {
            return;
        }
        super.onReceivedError(p0, p1, p2, p3);
    }

    /* renamed from: safedk_zze_shouldInterceptRequest_e4d730c43b5dda1bc53fbbef5c192fd7 */
    public WebResourceResponse m16307xf3cd8379(WebView p0, WebResourceRequest p1) {
        if (zze()) {
            return null;
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_zze_shouldOverrideUrlLoading_22078e21054be8ff0690a065258629b9 */
    public boolean m16308x29385e51(WebView p0, WebResourceRequest p1) {
        if (zze()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41169h, webView, webResourceRequest, m16307xf3cd8379(webView, webResourceRequest));
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(C5666h.f41169h, webView, str, m16306x1f30499f(webView, str));
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (zze()) {
            return false;
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m16308x29385e51 = m16308x29385e51(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, webResourceRequest, m16308x29385e51);
        return m16308x29385e51;
    }

    @Override // com.google.android.gms.internal.ads.zzbrq, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AdMob|SafeDK: Execution> Lcom/google/android/gms/ads/nonagon/signalgeneration/zze;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m16309xd16f04ac = m16309xd16f04ac(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41169h, webView, str, m16309xd16f04ac);
        return m16309xd16f04ac;
    }

    public final void zza() {
        this.zzd = zzcgv.zzd.scheduleWithFixedDelay(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zze.this.zzb();
            }
        }, 0L, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlz)).intValue(), TimeUnit.MILLISECONDS);
    }

    public final void zzb() {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zze.this.zzc();
            }
        });
    }

    public final void zzc() {
        synchronized (this.zzc) {
            WebView webView = this.zzf;
            if (webView == null) {
                return;
            }
            try {
                com.google.android.gms.ads.internal.zzt.zzc();
                WebViewClient webViewClient = webView.getWebViewClient();
                if (webViewClient == this) {
                    return;
                }
                if (webViewClient != null) {
                    this.zze = webViewClient;
                }
                webView.setWebViewClient(this);
                zzd();
            } catch (IllegalStateException unused) {
            }
        }
    }

    public void safedk_zze_onReceivedError_e05b900f3c640425cedda24f0a4f029a(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        if (zze()) {
            return;
        }
        super.onReceivedError(p0, p1, p2);
    }

    /* renamed from: safedk_zze_shouldInterceptRequest_d2b5ecb9c148c2b38763420852f2fcd9 */
    public WebResourceResponse m16306x1f30499f(WebView p0, String p1) {
        if (zze()) {
            return null;
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_zze_shouldOverrideUrlLoading_2c27a103af04a068722d79e2fcf33c16 */
    public boolean m16309xd16f04ac(WebView p0, String p1) {
        if (zze()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }
}
