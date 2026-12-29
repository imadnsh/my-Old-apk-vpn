package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p000.AbstractC13295tr2;
import p000.C11381i62;
import p000.C13458ur2;
import p000.LV1;
import p000.Or2;
import p000.Rr2;
import p000.Sr2;
import p000.VK1;
import p000.WK1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        C13458ur2 c13458ur2 = new C13458ur2();
        c13458ur2.f58683b = (WebResourceErrorBoundaryInterface) LV1.m4389k(WebResourceErrorBoundaryInterface.class, invocationHandler);
        onReceivedError(webView, webResourceRequest, c13458ur2);
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, InvocationHandler invocationHandler) {
        WK1 wk1 = new WK1();
        wk1.f16853b = (SafeBrowsingResponseBoundaryInterface) LV1.m4389k(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        onSafeBrowsingHit(webView, webResourceRequest, i, wk1);
    }

    public boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C13458ur2 c13458ur2 = new C13458ur2();
        c13458ur2.f58682a = webResourceError;
        onReceivedError(webView, webResourceRequest, c13458ur2);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        WK1 wk1 = new WK1();
        wk1.f16852a = safeBrowsingResponse;
        onSafeBrowsingHit(webView, webResourceRequest, i, wk1);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, AbstractC13295tr2 abstractC13295tr2) {
        if (Or2.m5410b("WEB_RESOURCE_ERROR_GET_CODE") && Or2.m5410b("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && webResourceRequest.isForMainFrame()) {
            C13458ur2 c13458ur2 = (C13458ur2) abstractC13295tr2;
            c13458ur2.getClass();
            Rr2.f13399b.getClass();
            if (c13458ur2.f58682a == null) {
                C11381i62 c11381i62 = Sr2.f14171a;
                c13458ur2.f58682a = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) c11381i62.f46919a).convertWebResourceError(Proxy.getInvocationHandler(c13458ur2.f58683b));
            }
            int errorCode = c13458ur2.f58682a.getErrorCode();
            Rr2.f13398a.getClass();
            if (c13458ur2.f58682a == null) {
                C11381i62 c11381i622 = Sr2.f14171a;
                c13458ur2.f58682a = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) c11381i622.f46919a).convertWebResourceError(Proxy.getInvocationHandler(c13458ur2.f58683b));
            }
            onReceivedError(webView, errorCode, c13458ur2.f58682a.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, VK1 vk1) {
        if (Or2.m5410b("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            WK1 wk1 = (WK1) vk1;
            wk1.getClass();
            Rr2.f13400c.getClass();
            if (wk1.f16852a == null) {
                C11381i62 c11381i62 = Sr2.f14171a;
                wk1.f16852a = (SafeBrowsingResponse) ((WebkitToCompatConverterBoundaryInterface) c11381i62.f46919a).convertSafeBrowsingResponse(Proxy.getInvocationHandler(wk1.f16853b));
            }
            wk1.f16852a.showInterstitial(true);
            return;
        }
        throw Rr2.m6480a();
    }
}
