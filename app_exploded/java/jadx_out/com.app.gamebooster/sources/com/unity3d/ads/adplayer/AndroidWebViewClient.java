package com.unity3d.ads.adplayer;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.media3.common.MimeTypes;
import androidx.webkit.WebViewClientCompat;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ViewExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.C1079QA;
import p000.C11037g02;
import p000.C11411iI1;
import p000.C12209nB0;
import p000.C12994s00;
import p000.C13157t00;
import p000.C13360uD1;
import p000.C90;
import p000.InterfaceC1012PA;
import p000.InterfaceC10711e02;
import p000.InterfaceC8235uQ;
import p000.W31;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001f¨\u0006/"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "Landroidx/webkit/WebViewClientCompat;", "Lcom/unity3d/ads/core/domain/GetCachedAsset;", "getCachedAsset", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Lcom/unity3d/ads/core/domain/GetCachedAsset;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "Landroid/webkit/WebView;", AdaptyUiEventListener.VIEW, "", "url", "LTi2;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "", "onRenderProcessGone", "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z", "Lcom/unity3d/ads/core/domain/GetCachedAsset;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LW31;", "", "Lcom/unity3d/ads/adplayer/model/WebViewClientError;", "loadErrors", "LW31;", "LPA;", "_onLoadFinished", "LPA;", "LuQ;", "onLoadFinished", "LuQ;", "getOnLoadFinished", "()LuQ;", "_isRenderProcessGone", "Le02;", "isRenderProcessGone", "Le02;", "()Le02;", "webviewType", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidWebViewClient extends WebViewClientCompat {
    public static final String BLANK_PAGE = "about:blank";
    private final W31 _isRenderProcessGone;
    private final InterfaceC1012PA _onLoadFinished;
    private final GetCachedAsset getCachedAsset;
    private final InterfaceC10711e02 isRenderProcessGone;
    private final W31 loadErrors;
    private final InterfaceC8235uQ onLoadFinished;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final W31 webviewType;

    public AndroidWebViewClient(GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        AbstractC10379bz0.m10865q(getCachedAsset, "getCachedAsset");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.loadErrors = AbstractC8978Ga2.m2690d(C12994s00.f56619a);
        C1079QA m1075a = C90.m1075a();
        this._onLoadFinished = m1075a;
        this.onLoadFinished = m1075a;
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(Boolean.FALSE);
        this._isRenderProcessGone = m2690d;
        this.isRenderProcessGone = new C13360uD1(m2690d);
        this.webviewType = AbstractC8978Ga2.m2690d("");
    }

    public final InterfaceC8235uQ getOnLoadFinished() {
        return this.onLoadFinished;
    }

    /* renamed from: isRenderProcessGone, reason: from getter */
    public final InterfaceC10711e02 getIsRenderProcessGone() {
        return this.isRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.unity3d.ads", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        String str;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(url, "url");
        if (url.equals(BLANK_PAGE)) {
            W31 w31 = this.loadErrors;
            while (true) {
                C11037g02 c11037g02 = (C11037g02) w31;
                Object value = c11037g02.getValue();
                str = url;
                if (c11037g02.m29680i(value, AbstractC8207tz.m34811g1((List) value, new WebViewClientError(str, ErrorReason.REASON_WEB_BLANK, null, 4, null)))) {
                    break;
                } else {
                    url = str;
                }
            }
        } else {
            str = url;
        }
        super.onPageFinished(view, str);
        ((C1079QA) this._onLoadFinished).m32623T(((C11037g02) this.loadErrors).getValue());
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted("com.unity3d.ads", view, url);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(detail, "detail");
        ViewExtensionsKt.removeViewFromParent(view);
        view.destroy();
        W31 w31 = this._isRenderProcessGone;
        Boolean bool = Boolean.TRUE;
        C11037g02 c11037g022 = (C11037g02) w31;
        c11037g022.getClass();
        c11037g022.m29682k(null, bool);
        if (((C12209nB0) this._onLoadFinished).m32621R()) {
            return true;
        }
        W31 w312 = this.loadErrors;
        do {
            c11037g02 = (C11037g02) w312;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, AbstractC8207tz.m34811g1((List) value, new WebViewClientError(String.valueOf(view.getUrl()), ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null))));
        ((C1079QA) this._onLoadFinished).m32623T(((C11037g02) this.loadErrors).getValue());
        return true;
    }

    /* renamed from: safedk_AndroidWebViewClient_shouldInterceptRequest_1bf4791435f30a5bff2fd7f264c747a0 */
    public WebResourceResponse m27128x76233b68(WebView p0, WebResourceRequest p1) {
        Object m34972o;
        AbstractC10379bz0.m10865q(p0, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(p1, "request");
        Uri url = p1.getUrl();
        if (url == null) {
            return super.shouldInterceptRequest(p0, p1);
        }
        try {
            try {
                m34972o = url.getQueryParameter("webviewType");
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            String str = (String) m34972o;
            if (str != null && !AbstractC13814x12.m35599K0(str)) {
                C11037g02 c11037g02 = (C11037g02) this.webviewType;
                c11037g02.getClass();
                c11037g02.m29682k(null, str);
            }
            if (AbstractC10379bz0.m10859k(url.getLastPathSegment(), "favicon.ico")) {
                return new WebResourceResponse(MimeTypes.IMAGE_PNG, null, null);
            }
            GetCachedAsset getCachedAsset = this.getCachedAsset;
            Uri url2 = p1.getUrl();
            AbstractC10379bz0.m10864p(url2, "getUrl(...)");
            return getCachedAsset.invoke(url2, (String) ((C11037g02) this.webviewType).getValue());
        } catch (Throwable th2) {
            String message = th2.getMessage();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "webview_could_not_handle_intercepted_url", (Double) null, message != null ? AbstractC0804Lz.m4599p("reason", message) : C13157t00.f57499a, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
            return super.shouldInterceptRequest(p0, p1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Logger.m26786d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.unity3d.ads", view, request, m27128x76233b68(view, request));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.unity3d.ads", view, url, shouldOverrideUrlLoading);
        return shouldOverrideUrlLoading;
    }
}
