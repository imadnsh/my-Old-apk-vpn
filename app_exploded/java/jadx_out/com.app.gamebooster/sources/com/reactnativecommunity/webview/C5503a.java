package com.reactnativecommunity.webview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC13498v50;
import p000.C10861ew1;
import p000.C12657pw1;
import p000.C13152sy1;
import p000.C14285zw1;
import p000.C8699Aw1;
import p000.CU1;
import p000.EnumC14123yw1;
import p000.LV1;

/* renamed from: com.reactnativecommunity.webview.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5503a extends WebViewClient {

    /* renamed from: a */
    public boolean f38528a;

    /* renamed from: b */
    public CU1 f38529b;

    /* renamed from: c */
    public C10861ew1 f38530c;

    /* renamed from: a */
    public final WritableMap m25042a(WebView webView, String str) {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("target", C8699Aw1.m391a(webView));
        createMap.putString("url", str);
        createMap.putBoolean("loading", (this.f38528a || webView.getProgress() == 100) ? false : true);
        createMap.putString(C5126m4.i.f35925G0, webView.getTitle());
        createMap.putBoolean("canGoBack", webView.canGoBack());
        createMap.putBoolean("canGoForward", webView.canGoForward());
        return createMap;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        ((C12657pw1) webView).m33450a(webView, new C13152sy1(LV1.m4350F(webView), C8699Aw1.m391a(webView), m25042a(webView, str), 7, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String str2;
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.f38528a) {
            return;
        }
        C12657pw1 c12657pw1 = (C12657pw1) webView;
        if (c12657pw1.getSettings().getJavaScriptEnabled() && (str2 = c12657pw1.f55211a) != null && !TextUtils.isEmpty(str2)) {
            c12657pw1.evaluateJavascript("(function() {\n" + c12657pw1.f55211a + ";\n})();", null);
            c12657pw1.m33451b();
        }
        int m391a = C8699Aw1.m391a(webView);
        LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a(webView, str), 5, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        super.onPageStarted(webView, str, bitmap);
        this.f38528a = false;
        C12657pw1 c12657pw1 = (C12657pw1) webView;
        if (!c12657pw1.getSettings().getJavaScriptEnabled() || (str2 = c12657pw1.f55212b) == null || TextUtils.isEmpty(str2)) {
            return;
        }
        c12657pw1.evaluateJavascript("(function() {\n" + c12657pw1.f55212b + ";\n})();", null);
        c12657pw1.m33451b();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.f38528a = true;
        int m391a = C8699Aw1.m391a(webView);
        LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a(webView, str2), 5, false));
        WritableMap m25042a = m25042a(webView, str2);
        m25042a.putDouble(BackendInternalErrorDeserializer.CODE, i);
        m25042a.putString("description", str);
        int m391a2 = C8699Aw1.m391a(webView);
        LV1.m4412z((ReactContext) webView.getContext(), m391a2).mo85g(new C13152sy1(LV1.m4350F(webView), m391a2, m25042a, 4, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        C10861ew1 c10861ew1 = this.f38530c;
        if (c10861ew1 != null) {
            httpAuthHandler.proceed(c10861ew1.f44485a, c10861ew1.f44486b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap m25042a = m25042a(webView, webResourceRequest.getUrl().toString());
            m25042a.putInt("statusCode", webResourceResponse.getStatusCode());
            m25042a.putString("description", webResourceResponse.getReasonPhrase());
            int m391a = C8699Aw1.m391a(webView);
            LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a, 3, false));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        String concat = "SSL error: ".concat(primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred" : "The date of the certificate is invalid" : "The certificate authority is not trusted" : "Hostname mismatch" : "The certificate has expired" : "The certificate is not yet valid");
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, concat, url2);
            return;
        }
        AbstractC6925S.m30769z("RNCWebViewClient", "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        WritableMap m25042a = m25042a(webView, url2);
        m25042a.putDouble(BackendInternalErrorDeserializer.CODE, (double) primaryError);
        m25042a.putString("description", concat);
        int m391a = C8699Aw1.m391a(webView);
        LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a, 1, false));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            AbstractC6925S.m30751h("RNCWebViewClient", "The WebView rendering process crashed.");
        } else {
            AbstractC6925S.m30769z("RNCWebViewClient", "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap m25042a = m25042a(webView, webView.getUrl());
        m25042a.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        int m391a = C8699Aw1.m391a(webView);
        LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a, 10, false));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        double d;
        AtomicReference atomicReference;
        Double valueOf;
        C12657pw1 c12657pw1 = (C12657pw1) webView;
        if (c12657pw1.getReactApplicationContext().getJavaScriptContextHolder().getContext() == 0 || c12657pw1.f55217g == null) {
            AbstractC13498v50.m35073s("RNCWebViewClient", "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.f38529b.f1940a = true;
            int m391a = C8699Aw1.m391a(webView);
            LV1.m4412z((ReactContext) webView.getContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, m25042a(webView, str), 11));
            return true;
        }
        C14285zw1 c14285zw1 = RNCWebViewModule.shouldOverrideUrlLoadingLock;
        synchronized (c14285zw1) {
            d = c14285zw1.f62134a;
            c14285zw1.f62134a = 1.0d + d;
            atomicReference = new AtomicReference(EnumC14123yw1.f61508a);
            c14285zw1.f62135b.put(Double.valueOf(d), atomicReference);
            valueOf = Double.valueOf(d);
        }
        WritableMap m25042a = m25042a(webView, str);
        m25042a.putDouble("lockIdentifier", d);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", m25042a);
        writableNativeMap.putString("messagingModuleName", c12657pw1.f55216f);
        c12657pw1.f55217g.onShouldStartLoadWithRequest(writableNativeMap);
        try {
            synchronized (atomicReference) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                while (atomicReference.get() == EnumC14123yw1.f61508a) {
                    if (SystemClock.elapsedRealtime() - elapsedRealtime > 250) {
                        AbstractC13498v50.m35073s("RNCWebViewClient", "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                        C14285zw1 c14285zw12 = RNCWebViewModule.shouldOverrideUrlLoadingLock;
                        synchronized (c14285zw12) {
                            c14285zw12.f62135b.remove(valueOf);
                        }
                        return false;
                    }
                    atomicReference.wait(250L);
                }
                boolean z = atomicReference.get() == EnumC14123yw1.f61509b;
                C14285zw1 c14285zw13 = RNCWebViewModule.shouldOverrideUrlLoadingLock;
                synchronized (c14285zw13) {
                    c14285zw13.f62135b.remove(valueOf);
                }
                return z;
            }
        } catch (InterruptedException e) {
            AbstractC13498v50.m35063i("RNCWebViewClient", "shouldOverrideUrlLoading was interrupted while waiting for result.", e);
            C14285zw1 c14285zw14 = RNCWebViewModule.shouldOverrideUrlLoadingLock;
            synchronized (c14285zw14) {
                c14285zw14.f62135b.remove(valueOf);
                return false;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
