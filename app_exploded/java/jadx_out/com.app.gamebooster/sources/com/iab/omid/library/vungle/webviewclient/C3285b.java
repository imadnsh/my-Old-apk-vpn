package com.iab.omid.library.vungle.webviewclient;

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
import com.safedk.android.utils.Logger;

/* renamed from: com.iab.omid.library.vungle.webviewclient.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3285b extends WebViewClient {

    /* renamed from: a */
    private final WebViewClient f27936a;

    public C3285b(WebViewClient webViewClient) {
        this.f27936a = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.f27936a.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f27936a.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.iab.omid.library", webView, str);
        safedk_b_onLoadResource_7a2a01130b701b8bd5d3af0a9815c8d0(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.f27936a.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f27936a.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted("com.iab.omid.library", webView, str);
        safedk_b_onPageStarted_e376dfa4ee10710f709b168d023eb19e(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f27936a.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError("com.iab.omid.library", webView, i, str, str2);
        safedk_b_onReceivedError_9b9c4d2d5110c6d688a96b359ad7f4b1(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError("com.iab.omid.library", webView, webResourceRequest, webResourceError);
        safedk_b_onReceivedError_59ced227ab167d1800dfe42125aba8d3(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f27936a.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f27936a.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f27936a.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f27936a.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.f27936a.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        this.f27936a.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        this.f27936a.onScaleChanged(webView, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f27936a.onUnhandledKeyEvent(webView, keyEvent);
    }

    public void safedk_b_onLoadResource_7a2a01130b701b8bd5d3af0a9815c8d0(WebView p0, String p1) {
        this.f27936a.onLoadResource(p0, p1);
    }

    public void safedk_b_onPageStarted_e376dfa4ee10710f709b168d023eb19e(WebView p0, String p1, Bitmap p2) {
        this.f27936a.onPageStarted(p0, p1, p2);
    }

    public void safedk_b_onReceivedError_9b9c4d2d5110c6d688a96b359ad7f4b1(WebView p0, int p1, String p2, String p3) {
        this.f27936a.onReceivedError(p0, p1, p2, p3);
    }

    public WebResourceResponse safedk_b_shouldInterceptRequest_66a90770d40300403441470174d2d1a4(WebView p0, WebResourceRequest p1) {
        return this.f27936a.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_b_shouldOverrideUrlLoading_d086b1e5a52b58772a3cef8e14f9e1da */
    public boolean m17479xade95ee7(WebView p0, WebResourceRequest p1) {
        if (C3284a.m17478a(p1.getUrl().toString())) {
            return true;
        }
        return this.f27936a.shouldOverrideUrlLoading(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.iab.omid.library", webView, webResourceRequest, safedk_b_shouldInterceptRequest_66a90770d40300403441470174d2d1a4(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.iab.omid.library", webView, str, safedk_b_shouldInterceptRequest_1c7b0918d7ed52d4364869a16469828a(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return this.f27936a.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m17479xade95ee7 = m17479xade95ee7(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, webResourceRequest, m17479xade95ee7);
        return m17479xade95ee7;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("OpenMeasurement|SafeDK: Execution> Lcom/iab/omid/library/vungle/webviewclient/b;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m17480xce6256fc = m17480xce6256fc(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.iab.omid.library", webView, str, m17480xce6256fc);
        return m17480xce6256fc;
    }

    public void safedk_b_onReceivedError_59ced227ab167d1800dfe42125aba8d3(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        this.f27936a.onReceivedError(p0, p1, p2);
    }

    public WebResourceResponse safedk_b_shouldInterceptRequest_1c7b0918d7ed52d4364869a16469828a(WebView p0, String p1) {
        return this.f27936a.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_b_shouldOverrideUrlLoading_e0b393905702aaf29214957d5387d776 */
    public boolean m17480xce6256fc(WebView p0, String p1) {
        if (C3284a.m17478a(p1)) {
            return true;
        }
        return this.f27936a.shouldOverrideUrlLoading(p0, p1);
    }
}
