package com.applovin.impl.adview;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.media3.common.MimeTypes;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC2591g8;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2861y4;
import com.applovin.impl.C2547c4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2827u7;
import com.applovin.impl.C2855x7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.ironsource.C3597R5;
import com.ironsource.InterfaceC5284s1;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.adview.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2514c extends AbstractC2861y4 {

    /* renamed from: a */
    private final C2782l f23280a;

    /* renamed from: b */
    private final C2803p f23281b;

    /* renamed from: c */
    private final C2508a f23282c;

    public C2514c(C2508a c2508a, C2782l c2782l) {
        this.f23280a = c2782l;
        this.f23281b = c2782l.m14635Q();
        this.f23282c = c2508a;
    }

    /* renamed from: b */
    private void m11744b() {
        this.f23282c.m11706y();
    }

    /* renamed from: c */
    private void m11745c() {
        this.f23282c.m11673a();
    }

    /* renamed from: e */
    private WebResourceResponse m11746e() {
        return new WebResourceResponse("text/plain", C3597R5.f29671O, InterfaceC5284s1.a.b.f37199d, "Not Found", AbstractC13186t92.m34594l("Access-Control-Allow-Origin", "*"), new ByteArrayInputStream(new byte[0]));
    }

    @Override // com.applovin.impl.AbstractC2861y4
    /* renamed from: a */
    public Map mo11708a() {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("name", "AdWebViewClient");
        hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23282c.m11698g()));
        return hashMap;
    }

    /* renamed from: d */
    public C2508a m11748d() {
        return this.f23282c;
    }

    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(C5666h.f41162a, webView, str);
        safedk_c_onLoadResource_1af43fc902fb6865fb0a01b3cce96a24(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (C2803p.m15039a()) {
            this.f23281b.m15054d("AdWebView", "Loaded URL: " + str);
        }
        this.f23282c.m11676a(webView, str);
    }

    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41162a, view, url);
    }

    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41162a, webView, i, str, str2);
        safedk_c_onReceivedError_8e544adb9beea31f39e1655c605c306d(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(C5666h.f41162a, webView, webResourceRequest, webResourceError);
        safedk_c_onReceivedError_3e062ec97139c0570b7d2cb7765ff835(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        AbstractC2770b m11698g = this.f23282c.m11698g();
        if (C2803p.m15039a()) {
            this.f23281b.m15053b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + m11698g);
        }
        if (AbstractC2817t7.m15188a(webResourceRequest.getUrl().toString(), this.f23280a)) {
            this.f23280a.m14617E().m14051a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        AbstractC2770b m11698g = this.f23282c.m11698g();
        String str = "Received SSL error: " + sslError;
        if (C2803p.m15039a()) {
            this.f23281b.m15053b("AdWebView", str + " for ad: " + m11698g);
        }
    }

    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        AbstractC2770b m11698g = this.f23282c.m11698g();
        C2803p.m15046h("AdWebView", "Render process gone for ad: " + m11698g + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        boolean onRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (((Boolean) this.f23280a.m14652a(C2548c5.f23653c6)).booleanValue()) {
            m11740a(webView, renderProcessGoneDetail, m11698g);
        }
        return onRenderProcessGone;
    }

    public void safedk_c_onLoadResource_1af43fc902fb6865fb0a01b3cce96a24(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
        if (C2803p.m15039a()) {
            this.f23281b.m15054d("AdWebView", "Loaded resource: " + p1);
        }
    }

    public void safedk_c_onReceivedError_3e062ec97139c0570b7d2cb7765ff835(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        super.onReceivedError(p0, p1, p2);
        onReceivedError(p0, p2.getErrorCode(), p2.getDescription().toString(), p1.getUrl().toString());
    }

    public WebResourceResponse safedk_c_shouldInterceptRequest_a23133b3df931c83640589cc521a9899(WebView p0, WebResourceRequest p1) {
        C2547c4 m14246i1;
        String replace;
        byte[] m11981a;
        Uri url = p1.getUrl();
        if (url == null || !"sdk".equals(url.getScheme())) {
            return super.shouldInterceptRequest(p0, p1);
        }
        AbstractC2770b m11698g = this.f23282c.m11698g();
        if ((m11698g instanceof C2769a) && (m14246i1 = ((C2769a) m11698g).m14246i1()) != null) {
            C2784n m14624I = this.f23280a.m14624I();
            String uri = url.toString();
            if (uri.equals(m14246i1.m11986e())) {
                byte[] m11985d = m14246i1.m11985d();
                return m11985d == null ? m11746e() : new WebResourceResponse(MimeTypes.APPLICATION_MPD, C3597R5.f29671O, 200, "OK", AbstractC13186t92.m34594l("Access-Control-Allow-Origin", "*"), new ByteArrayInputStream(m11985d));
            }
            String replace2 = uri.replace("sdk://", AbstractC5606d.f39678u);
            String str = p1.getRequestHeaders().get("Range");
            if (str != null && (m11981a = m14246i1.m11981a(replace2, (replace = str.replace("bytes=", "")))) != null) {
                InputStream m11735a = m11735a(m11981a, replace);
                String m14841a = m14624I.m14841a(replace2);
                HashMap hashMap = new HashMap();
                hashMap.put("Content-Range", "bytes " + replace + "/*");
                hashMap.put("Accept-Ranges", "bytes");
                hashMap.put("Access-Control-Allow-Origin", "*");
                return new WebResourceResponse(m14841a, null, 206, "Partial Content", hashMap, m11735a);
            }
            return m11746e();
        }
        return m11746e();
    }

    /* renamed from: safedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba */
    public boolean m11750x52f8f5e0(WebView p0, WebResourceRequest p1) {
        Uri url = p1.getUrl();
        if (url != null) {
            return m11747a(p0, url.toString());
        }
        if (!C2803p.m15039a()) {
            return false;
        }
        this.f23281b.m15053b("AdWebView", "No url found for request");
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, webView, webResourceRequest, safedk_c_shouldInterceptRequest_a23133b3df931c83640589cc521a9899(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean m11750x52f8f5e0 = m11750x52f8f5e0(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, webView, webResourceRequest, m11750x52f8f5e0);
        return m11750x52f8f5e0;
    }

    @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean m11749x59694cc6 = m11749x59694cc6(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, webView, str, m11749x59694cc6);
        return m11749x59694cc6;
    }

    public void safedk_c_onReceivedError_8e544adb9beea31f39e1655c605c306d(WebView p0, int p1, String p2, String p3) {
        super.onReceivedError(p0, p1, p2, p3);
        AbstractC2770b m11698g = this.f23282c.m11698g();
        String str = "Received error with error code: " + p1 + " with description \\'" + p2 + "\\' for URL: " + p3;
        if (C2803p.m15039a()) {
            this.f23281b.m15053b("AdWebView", str + " for ad: " + m11698g);
        }
        if (AbstractC2817t7.m15188a(p3, this.f23280a)) {
            this.f23280a.m14617E().m14051a("adWebViewReceivedError", p3, p1, p2);
        }
    }

    /* renamed from: a */
    public boolean m11747a(WebView webView, String str) {
        boolean z;
        if (this.f23282c == null) {
            return true;
        }
        if (C2803p.m15039a()) {
            this.f23281b.m15054d("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof C2513b)) {
            Uri parse = Uri.parse(str);
            C2513b c2513b = (C2513b) webView;
            String scheme = parse.getScheme();
            String host = parse.getHost();
            String path = parse.getPath();
            AbstractC2770b m11698g = this.f23282c.m11698g();
            if (m11698g == null) {
                if (C2803p.m15039a()) {
                    this.f23281b.m15053b("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean m12876a = c2513b.m12876a();
            if ("applovin".equals(scheme) && "com.applovin.sdk".equals(host)) {
                if ("/vibrate".equals(path)) {
                    long parseLong = StringUtils.parseLong(parse.getQueryParameter("duration_ms"), 0L);
                    if (parseLong > 0) {
                        AbstractC2817t7.m15166a(StringUtils.parseFloat(parse.getQueryParameter("intensity"), 0.5f), parseLong, this.f23280a);
                    }
                } else if ("/adservice/close_ad".equals(path)) {
                    m11744b();
                } else if ("/adservice/expand_ad".equals(path)) {
                    if (m11743a(m12876a, m11698g, parse)) {
                        if (C2803p.m15039a()) {
                            this.f23281b.m15053b("AdWebView", "Skipping expand command without user interaction");
                        }
                        return true;
                    }
                    m11739a(c2513b.getLastClickEvent());
                } else if ("/adservice/contract_ad".equals(path)) {
                    m11745c();
                } else {
                    if ("/adservice/no_op".equals(path)) {
                        return true;
                    }
                    if ("/adservice/load_url".equals(path)) {
                        if (m11743a(m12876a, m11698g, parse)) {
                            if (C2803p.m15039a()) {
                                this.f23281b.m15053b("AdWebView", "Skipping URL load command without user interaction");
                            }
                            return true;
                        }
                        AbstractC2734q7.m13862a(parse, this.f23282c, this.f23280a);
                    } else if ("/adservice/track_click_now".equals(path)) {
                        if (m11743a(m12876a, m11698g, parse)) {
                            if (C2803p.m15039a()) {
                                this.f23281b.m15053b("AdWebView", "Skipping click tracking command without user interaction");
                            }
                            return true;
                        }
                        if (m11698g instanceof C2827u7) {
                            m11742a((C2827u7) m11698g, c2513b);
                        } else {
                            m11741a(c2513b, Uri.parse("/adservice/track_click_now"));
                        }
                    } else if ("/adservice/deeplink".equals(path)) {
                        if (m11743a(m12876a, m11698g, parse)) {
                            if (C2803p.m15039a()) {
                                this.f23281b.m15053b("AdWebView", "Skipping deep link plus command without user interaction");
                            }
                            return true;
                        }
                        if (m11698g instanceof C2827u7) {
                            C2827u7 c2827u7 = (C2827u7) m11698g;
                            if (c2827u7.m15325w1()) {
                                m11742a(c2827u7, c2513b);
                            }
                        }
                        m11741a(c2513b, parse);
                    } else if ("/adservice/postback".equals(path)) {
                        AbstractC2734q7.m13865a(parse, m11698g, this.f23280a);
                    } else if ("/ga_init".equals(path)) {
                        this.f23282c.m11692c(parse);
                    } else if ("/ga_event".equals(path)) {
                        this.f23282c.m11689b(parse);
                    } else if ("/playable_event".equals(path)) {
                        m11737a(parse);
                    } else if ("/save_template_state".equals(path)) {
                        m11698g.m14358b(parse.getQueryParameter("state"));
                    } else if ("/template_error".equals(path)) {
                        AbstractC2734q7.m13876c(parse, m11698g, this.f23280a);
                    } else if ("/adservice/fully_watched".equals(path)) {
                        this.f23282c.m11707z();
                    } else if ("/adservice/preload".equals(path)) {
                        AbstractC2734q7.m13873b(parse, m11698g, this.f23280a);
                    } else if ("/adservice/custom_intent".equals(path)) {
                        AbstractC2734q7.m13864a(parse, m11698g, this.f23282c.m11700i(), this.f23280a);
                    } else if ("/config_system_bars".equals(path)) {
                        this.f23282c.m11674a(parse);
                    } else if ("/save_template_stage_info".equals(path)) {
                        m11698g.m14363c(parse.getQueryParameter("stage_info"));
                    } else {
                        if (C2803p.m15039a()) {
                            this.f23281b.m15057k("AdWebView", "Unknown URL: ".concat(str));
                        }
                        if (C2803p.m15039a()) {
                            this.f23281b.m15057k("AdWebView", "Path: " + path);
                        }
                    }
                }
            } else {
                Iterator it = m11698g.m14344Y().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    String str2 = (String) it.next();
                    if (StringUtils.isValidString(path) && path.contains(str2)) {
                        z = false;
                        break;
                    }
                }
                if (!m12876a) {
                    boolean m14343X0 = m11698g.m14343X0();
                    boolean z2 = m14343X0 ? false : z;
                    m11738a(parse, m14343X0, m11698g, this.f23280a);
                    z = z2;
                }
                if (z) {
                    List m14393r0 = m11698g.m14393r0();
                    List m14391q0 = m11698g.m14391q0();
                    if ((!m14393r0.isEmpty() && !m14393r0.contains(scheme)) || (!m14391q0.isEmpty() && !m14391q0.contains(host))) {
                        if (C2803p.m15039a()) {
                            this.f23281b.m15053b("AdWebView", "URL is not whitelisted - bypassing click");
                        }
                    } else {
                        if (m11698g instanceof C2827u7) {
                            C2827u7 c2827u72 = (C2827u7) m11698g;
                            if (c2827u72.m15325w1()) {
                                m11742a(c2827u72, c2513b);
                            }
                        }
                        m11741a(c2513b, parse);
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: safedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10 */
    public boolean m11749x59694cc6(WebView p0, String p1) {
        return m11747a(p0, p1);
    }

    /* renamed from: com.applovin.impl.adview.c$a */
    public static class a extends InputStream {

        /* renamed from: a */
        final int f23283a;

        /* renamed from: b */
        final byte[] f23284b;

        /* renamed from: c */
        int f23285c = 0;

        public a(int i, byte[] bArr) {
            this.f23283a = i;
            this.f23284b = bArr;
        }

        @Override // java.io.InputStream
        public int available() {
            return (this.f23283a + this.f23284b.length) - this.f23285c;
        }

        @Override // java.io.InputStream
        public int read() {
            int i = this.f23285c;
            int i2 = this.f23283a;
            if (i < i2) {
                this.f23285c = i + 1;
                return 0;
            }
            int i3 = i - i2;
            byte[] bArr = this.f23284b;
            if (i3 >= bArr.length) {
                return -1;
            }
            this.f23285c = i + 1;
            return bArr[i3] & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            int i5 = 0;
            if (i2 == 0) {
                return 0;
            }
            int i6 = this.f23283a;
            int length = this.f23284b.length + i6;
            int i7 = this.f23285c;
            if (i7 >= length) {
                return -1;
            }
            if (i7 < i6) {
                int min = Math.min(i2, i6 - i7);
                for (int i8 = 0; i8 < min; i8++) {
                    bArr[i + i8] = 0;
                }
                this.f23285c += min;
                i5 = min;
            }
            int i9 = i2 - i5;
            if (i9 > 0 && (i3 = this.f23285c) >= (i4 = this.f23283a)) {
                int i10 = i3 - i4;
                int min2 = Math.min(i9, this.f23284b.length - i10);
                if (min2 > 0) {
                    System.arraycopy(this.f23284b, i10, bArr, i + i5, min2);
                    this.f23285c += min2;
                    i5 += min2;
                }
            }
            if (i5 > 0) {
                return i5;
            }
            return -1;
        }
    }

    /* renamed from: a */
    private void m11740a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, AbstractC2770b abstractC2770b) {
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.f23280a.m14652a(C2548c5.f23707i6)).booleanValue()) {
            throw new RuntimeException(AbstractC8323vk.m35202m("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: ", abstractC2770b != null ? String.valueOf(abstractC2770b.getAdIdNumber()) : "null"));
        }
        if (webView == null || !webView.equals(this.f23282c.m11697f())) {
            return;
        }
        this.f23282c.m11687a(((Boolean) this.f23280a.m14652a(C2548c5.f23690g7)).booleanValue());
        AppLovinAdSize m11702k = this.f23282c.m11702k();
        if (AbstractC2817t7.m15186a(m11702k)) {
            this.f23282c.m11685a(m11702k);
            this.f23282c.m11672D();
        }
    }

    /* renamed from: a */
    private boolean m11743a(boolean z, AbstractC2770b abstractC2770b, Uri uri) {
        if (z) {
            return false;
        }
        boolean m14345Y0 = abstractC2770b.m14345Y0();
        m11738a(uri, m14345Y0, abstractC2770b, this.f23280a);
        return m14345Y0;
    }

    /* renamed from: a */
    private static void m11738a(Uri uri, boolean z, AbstractC2770b abstractC2770b, C2782l c2782l) {
        if (c2782l.m14674c(C2548c5.f23621Y6).contains(uri.getScheme())) {
            return;
        }
        c2782l.m14617E().m12568d(C2595h2.f24277V0, m11736a(abstractC2770b, uri, z));
    }

    /* renamed from: a */
    private static Map m11736a(AbstractC2770b abstractC2770b, Uri uri, boolean z) {
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b);
        CollectionUtils.putStringIfValid("url", uri.toString(), m12719a);
        CollectionUtils.putStringIfValid("is_blocked_auto_redirect", String.valueOf(z), m12719a);
        return m12719a;
    }

    /* renamed from: a */
    private void m11739a(MotionEvent motionEvent) {
        this.f23282c.m11675a(motionEvent);
    }

    /* renamed from: a */
    private void m11742a(C2827u7 c2827u7, C2513b c2513b) {
        C2855x7 m15312g1 = c2827u7.m15312g1();
        if (m15312g1 != null) {
            AbstractC2591g8.m12450a(m15312g1.m15688b(), this.f23282c.m11701j());
            m11741a(c2513b, m15312g1.m15689c());
        }
    }

    /* renamed from: a */
    private void m11741a(C2513b c2513b, Uri uri) {
        AbstractC2770b currentAd = c2513b.getCurrentAd();
        AppLovinAdView m11700i = this.f23282c.m11700i();
        if (m11700i != null && currentAd != null) {
            if (currentAd instanceof C2827u7) {
                ((C2827u7) currentAd).getAdEventTracker().m13829v();
            }
            this.f23282c.m11680a(currentAd, m11700i, uri, c2513b.getAndClearLastClickEvent());
        } else if (C2803p.m15039a()) {
            this.f23281b.m15053b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    /* renamed from: a */
    private void m11737a(Uri uri) {
        String m35202m;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            m35202m = AbstractC8323vk.m35202m("Tracked event: ", queryParameter);
        } else {
            m35202m = AbstractC8323vk.m35202m("Failed to track event: ", queryParameter);
        }
        AbstractC2817t7.m15174a(m35202m, C2782l.m14609p());
    }

    /* renamed from: a */
    private InputStream m11735a(byte[] bArr, String str) {
        if (((Boolean) this.f23280a.m14652a(C2548c5.f23441C2)).booleanValue()) {
            int i = 0;
            try {
                i = Integer.parseInt(str.split("-")[0]);
            } catch (NumberFormatException unused) {
            }
            return new a(i, bArr);
        }
        return new ByteArrayInputStream(bArr);
    }
}
