package com.ironsource.adqualitysdk.sdk.p016i;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.P0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3806P0 extends WebViewClient implements InterfaceC3808Q0, InterfaceC4189 {

    /* renamed from: ﾇ */
    public final WebViewClient f30643;

    /* renamed from: ﾒ */
    public final WebViewClient f30644;

    /* renamed from: ｋ */
    public static final String f30642 = StringFog.decrypt("KSrfF5E8hoISJtgvjB2UohE93DWXKw==\n", "fk+9QfhZ8cE=\n");

    /* renamed from: ﻛ */
    public static final String f30641 = StringFog.decrypt("KRyo7g8vR9UrHYvcHxhewDk6sNAYIEM=\n", "TnncuX1ON6U=\n");

    /* renamed from: ﻐ */
    public static final String f30640 = StringFog.decrypt("6rYcm/PnKdPbug240twl1OOn\n", "jdNoz5GwTLE=\n");

    public C3806P0(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f30644 = webViewClient;
        this.f30643 = webViewClient2;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        try {
            this.f30643.doUpdateVisitedHistory(webView, str, z);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("E2rZ+026xYF2df/2c/PfmzN2zuYf/sO6JnzK4FrMxZw/bM7wd/Pfmzlq0g==\n", "VhirlD+arO8=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.doUpdateVisitedHistory(webView, str, z);
        } else {
            super.doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        try {
            this.f30643.onFormResubmission(webView, message, message2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("YqhFh8Xe7/IHt2OK+5f16EK0UpqXkejaSKhautKN8/5Ks0Sb3pHo\n", "J9o36Lf+hpw=\n"), th, false);
        }
        try {
            WebViewClient webViewClient = this.f30644;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                super.onFormResubmission(webView, message, message2);
            }
        } catch (Error e) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("L96rSTJKuLhKw7dgLxi8hA/frEQtA6KlA8O3\n", "aqzZJkBq0dY=\n"), (Throwable) e, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41167f, webView, str);
        safedk_P0_onLoadResource_09eebcf5f7385c540d7bde2c1ee1d507(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        try {
            this.f30643.onPageCommitVisible(webView, str);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("GLbGUX15t+p9qeBcQzCt8Diq0UwvNrDUPKPRbXs4rPA4oA==\n", "XcS0Pg9Z3oQ=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onPageCommitVisible(webView, str);
        } else {
            super.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
            this.f30643.onPageFinished(webView, str);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("lnGFBAPEK4TzbqMJPY0xnrZtkhlRiyy6smSSLRiKK5m7ZpM=\n", "0wP3a3HkQuo=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        } else {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, webView, str);
        safedk_P0_onPageStarted_8a9ef8d8b97792c38eb9a3f09716d638(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        try {
            this.f30643.onReceivedClientCertRequest(webView, clientCertRequest);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("tXvydjH1KpzQZNR7D7wwhpVn5Wtjui2glWrlcDWwJ7GcYOV3N5YmgIRb5Wg2sDCG\n", "8AmAGUPVQ/I=\n"), th, false);
        }
        try {
            WebViewClient webViewClient = this.f30644;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            } else {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        } catch (Throwable th2) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("3k2RwGy8/Hy7XILDcvX7dbtQkcZ59fsy9FGxyn35/GT+W6DDd/n7ZthakdtM+eRn/kyX\n", "mz/jrx6clRI=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, i, str, str2);
        safedk_P0_onReceivedError_3f11e7b06009fc14209cdbb99b4f40d9(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, webResourceRequest, webResourceError);
        safedk_P0_onReceivedError_941890905bfb3493d74c7464a6381d6c(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        try {
            this.f30643.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("Lr23TreSj3VLopFDiduVbw6hoFPl3YhJDqygSLPXglMfu7VgsMaOSQ6+sES2xg==\n", "a8/FIcWy5hs=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f30643.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("me/bwWFywsP88P3MXzvY2bnzzNwzPcX/uf7Mx2U3z+Wo6dnrYSDE3w==\n", "3J2prhNSq60=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        try {
            this.f30643.onReceivedLoginRequest(webView, str, str2, str3);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("7mm81VknBNiLdprYZ24ews51q8gLaAPkznir011iCfrEfKfUeWIcw85oug==\n", "qxvOuisHbbY=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
        } else {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            this.f30643.onReceivedSslError(webView, sslErrorHandler, sslError);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("4aDF5PNebRCEv+PpzRd3CsG80vmhEWoswbHS4vcbYC3XvvL58xF2\n", "pNK3i4F+BH4=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            this.f30643.onRenderProcessGone(webView, renderProcessGoneDetail);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("D6LmxrdFiYpqvcDLiQyTkC++8dvlCo62L77wzLc1kosptefaggqOgQ==\n", "StCUqcVl4OQ=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            return webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        try {
            this.f30643.onScaleChanged(webView, f, f2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("6PiR3XK9RS6N57fQTPRfNMjkhsAg8kITzuuP10P1TS7K74c=\n", "rYrjsgCdLEA=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onScaleChanged(webView, f, f2);
        } else {
            super.onScaleChanged(webView, f, f2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        try {
            this.f30643.onTooManyRedirects(webView, message, message2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("BWX697Pqeqtgetz6jaNgsSV57erhpX2RL3jF+a+zQaAkfvr9or5g\n", "QBeImMHKE8U=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onTooManyRedirects(webView, message, message2);
        } else {
            super.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f30643.onUnhandledKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("SFMOMHJQ5DYtTCg9TBn+LGhPGS0gH+MNY0kdMWQc6DxGRAUadhXjLA==\n", "DSF8XwBwjVg=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
        } else {
            super.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    public void safedk_P0_onLoadResource_09eebcf5f7385c540d7bde2c1ee1d507(WebView p0, String p1) {
        try {
            this.f30643.onLoadResource(p0, p1);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("oQDWXjYh/YDEH/BTCGjnmoEcwUNkbvqiixPAYyFy+5uWEcE=\n", "5HKkMUQBlO4=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onLoadResource(p0, p1);
        } else {
            super.onLoadResource(p0, p1);
        }
    }

    public void safedk_P0_onPageStarted_8a9ef8d8b97792c38eb9a3f09716d638(WebView p0, String p1, Bitmap p2) {
        try {
            this.f30643.onPageStarted(p0, p1, p2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("DUwr2Jl3lLFoUw3Vpz6Oqy1QPMXLOJOPKVk85J82j6stWg==\n", "SD5Zt+tX/d8=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onPageStarted(p0, p1, p2);
        } else {
            super.onPageStarted(p0, p1, p2);
        }
    }

    public void safedk_P0_onReceivedError_3f11e7b06009fc14209cdbb99b4f40d9(WebView p0, int p1, String p2, String p3) {
        try {
            this.f30643.onReceivedError(p0, p1, p2, p3);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("RDzziA7pVFkhI9WFMKBOQ2Qg5JVcplNlZC3kjgqsWXJzPO6V\n", "AU6B53zJPTc=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedError(p0, p1, p2, p3);
        } else {
            super.onReceivedError(p0, p1, p2, p3);
        }
    }

    /* renamed from: safedk_P0_shouldInterceptRequest_8d176f1d5502adb033ebc6cd0d7c8d8c */
    public WebResourceResponse m20483xe130a59b(WebView p0, String p1) {
        try {
            this.f30643.shouldInterceptRequest(p0, p1);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("8gBQhKmhcUKXH3aJl+hrWNIcR5n78nBDwh5GorX1fV7UF1KfieRpWdIBVg==\n", "t3Ii69uBGCw=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        return webViewClient != null ? webViewClient.shouldInterceptRequest(p0, p1) : super.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: safedk_P0_shouldOverrideUrlLoading_b2b52b921d3ec5fbe8253e99d0b15be5 */
    public boolean m20485xa07f4f3e(WebView p0, String p1) {
        return m20487(p0, p1, false);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, webView, webResourceRequest, m20482x5cacf714(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(C5666h.f41167f, webView, str, m20483xe130a59b(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f30643.shouldOverrideKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("yuqNN8EqxIiv9as6/2Pekur2miqTecWJ+vSbF8Vv35Tm/JoT1nPokOr2iw==\n", "j5j/WLMKreY=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m20484x6e35019 = m20484x6e35019(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, webResourceRequest, m20484x6e35019);
        return m20484x6e35019;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/P0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m20485xa07f4f3e = m20485xa07f4f3e(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m20485xa07f4f3e);
        return m20485xa07f4f3e;
    }

    /* renamed from: ﾒ */
    public final boolean m20487(WebView webView, String str, boolean z) {
        try {
            if (this.f30643.shouldOverrideUrlLoading(webView, str) || z) {
                WebViewClient webViewClient = this.f30644;
                if (webViewClient instanceof C3806P0) {
                    ((C3806P0) webViewClient).m20487(webView, str, true);
                }
                return true;
            }
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("9wrpBL+vpPKSFc8Jgea+6NcW/hnt/KXzxxT/JLvqv+7bHP4+v+OB89Mc8gWqp7ju3lE=\n", "sniba82PzZw=\n"), th, false);
        }
        WebViewClient webViewClient2 = this.f30644;
        if (webViewClient2 != null && !webViewClient2.getClass().equals(WebViewClient.class)) {
            try {
                return this.f30644.shouldOverrideUrlLoading(webView, str);
            } catch (Throwable th2) {
                AbstractC4831.m21035(f30642, StringFog.decrypt("GyaEPX+4dKx+ObkgZP90rB04nzdj7D2xNjuDPmnXa6csJp82aM1vrhI7lzZk9nrqKyaaew==\n", "XlT2Ug2YHcI=\n"), th2, false);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* renamed from: safedk_P0_shouldOverrideUrlLoading_30444fadca974d48971a5d18851b6a94 */
    public boolean m20484x6e35019(WebView p0, WebResourceRequest p1) {
        return m20486(p0, p1, false);
    }

    public void safedk_P0_onReceivedError_941890905bfb3493d74c7464a6381d6c(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        try {
            this.f30643.onReceivedError(p0, p1, p2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("ZftVkCXm00UA5HOdG6/JX0XnQo13qdR5RepCliGj3m5S+0iN\n", "IIkn/1fGuis=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            webViewClient.onReceivedError(p0, p1, p2);
        } else {
            super.onReceivedError(p0, p1, p2);
        }
    }

    /* renamed from: safedk_P0_shouldInterceptRequest_07e90ac2fbf34cfa8b57119e0bfebbd6 */
    public WebResourceResponse m20482x5cacf714(WebView p0, WebResourceRequest p1) {
        try {
            this.f30643.shouldInterceptRequest(p0, p1);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("IgFvLHTdgbtHHkkhSpSboQIdeDEmjoC6Eh95CmiJjacEFm03VJiZoAIAaQ==\n", "Z3MdQwb96NU=\n"), th, false);
        }
        WebViewClient webViewClient = this.f30644;
        if (webViewClient != null) {
            return webViewClient.shouldInterceptRequest(p0, p1);
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    /* renamed from: ﾒ */
    public final boolean m20486(WebView webView, WebResourceRequest webResourceRequest, boolean z) {
        try {
            if (this.f30643.shouldOverrideUrlLoading(webView, webResourceRequest) || z) {
                WebViewClient webViewClient = this.f30644;
                if (webViewClient instanceof C3806P0) {
                    ((C3806P0) webViewClient).m20486(webView, webResourceRequest, true);
                }
                return true;
            }
        } catch (Throwable th) {
            AbstractC4831.m21035(f30642, StringFog.decrypt("/4GxTwF42A2anpdCPzHCF9+dplJTK9kMz5+nbwU9wxHTl6Z1ATT9DNuXqk4UcMMGy4amUwdx\n", "uvPDIHNYsWM=\n"), th, false);
        }
        WebViewClient webViewClient2 = this.f30644;
        if (webViewClient2 != null) {
            try {
                return webViewClient2.shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (Throwable th2) {
                AbstractC4831.m21035(f30642, StringFog.decrypt("ihRnJiQGMeTvC1o7P0Ex5IwKfCw4Unj5pwlgJTJpLu+9FHwtM3Mq5oMJdC0/SD+ivQNkPDNVLKM=\n", "z2YVSVYmWIo=\n"), th2, false);
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[Catch: Exception -> 0x001b, TRY_LEAVE, TryCatch #0 {Exception -> 0x001b, blocks: (B:3:0x0001, B:11:0x002c, B:14:0x003b, B:16:0x003e, B:18:0x0011, B:21:0x001d), top: B:2:0x0001 }] */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4189
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo20468(com.ironsource.adqualitysdk.sdk.p016i.C4740 r3, java.lang.String r4, java.util.ArrayList r5, com.ironsource.adqualitysdk.sdk.p016i.C4293 r6, com.ironsource.adqualitysdk.sdk.p016i.C4431 r7) {
        /*
            r2 = this;
            r5 = 0
            int r6 = r4.hashCode()     // Catch: java.lang.Exception -> L1b
            r0 = 368095040(0x15f0af40, float:9.7211724E-26)
            r1 = 1
            if (r6 == r0) goto L1d
            r0 = 381550901(0x16be0135, float:3.0696917E-25)
            if (r6 == r0) goto L11
            goto L27
        L11:
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.p016i.C3806P0.f30641     // Catch: java.lang.Exception -> L1b
            boolean r6 = r4.equals(r6)     // Catch: java.lang.Exception -> L1b
            if (r6 == 0) goto L27
            r6 = 0
            goto L28
        L1b:
            r6 = move-exception
            goto L41
        L1d:
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.p016i.C3806P0.f30640     // Catch: java.lang.Exception -> L1b
            boolean r6 = r4.equals(r6)     // Catch: java.lang.Exception -> L1b
            if (r6 == 0) goto L27
            r6 = r1
            goto L28
        L27:
            r6 = -1
        L28:
            if (r6 == 0) goto L3e
            if (r6 == r1) goto L3b
            com.ironsource.adqualitysdk.sdk.i.c0 r6 = new com.ironsource.adqualitysdk.sdk.i.c0     // Catch: java.lang.Exception -> L1b
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.p016i.C3806P0.f30642     // Catch: java.lang.Exception -> L1b
            r6.<init>(r3, r7, r0, r4)     // Catch: java.lang.Exception -> L1b
            java.lang.String r7 = r3.m21007()     // Catch: java.lang.Exception -> L1b
            r6.m20744(r7)     // Catch: java.lang.Exception -> L1b
            goto L5e
        L3b:
            android.webkit.WebViewClient r3 = r2.f30643     // Catch: java.lang.Exception -> L1b
            return r3
        L3e:
            android.webkit.WebViewClient r3 = r2.f30644     // Catch: java.lang.Exception -> L1b
            return r3
        L41:
            java.lang.String r3 = r3.m21007()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "y0h2UHmBnZ7nVmEfbtmPlftObVFsgb2T7GxtWnzihp/rVHB7bsKFhO9Oa00rz4uC50xhH2bEnp7h\nXiQY\n"
            java.lang.String r1 = "jjoEPwuh6vY=\n"
            java.lang.StringBuilder r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4229.m20707(r0, r1, r7, r4)
            java.lang.String r7 = "aQ==\n"
            java.lang.String r0 = "TnKX/IK3skE=\n"
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4697.m20998(r7, r0, r4)
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4455.m20810(r3, r4, r6, r5)
        L5e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C3806P0.mo20468(com.ironsource.adqualitysdk.sdk.i.ﭔ, java.lang.String, java.util.ArrayList, com.ironsource.adqualitysdk.sdk.i.า, com.ironsource.adqualitysdk.sdk.i.ᔋ):java.lang.Object");
    }
}
