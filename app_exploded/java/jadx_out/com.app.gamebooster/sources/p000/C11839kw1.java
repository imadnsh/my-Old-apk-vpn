package p000;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.app.gamebooster.turbomodule.webview.NativeWebViewModule;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.safedk.android.utils.Logger;
import com.speedchecker.android.sdk.Public.EDebug;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: kw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11839kw1 extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ int f51271a;

    /* renamed from: b */
    public final /* synthetic */ Object f51272b;

    public /* synthetic */ C11839kw1(Object obj, int i) {
        this.f51271a = i;
        this.f51272b = obj;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                EDebug.m27038l("ProbeWebView::doUpdateVisitedHistory:" + str);
                c10708dz2.f43727b += ((Object) ("<URL>" + str));
                super.doUpdateVisitedHistory(webView, str, z);
                break;
            default:
                super.doUpdateVisitedHistory(webView, str, z);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                super.onLoadResource(webView, str);
                EDebug.m27038l("ProbeWebView::onLoadResource:" + str);
                c10708dz2.f43729d.add(str);
                c10708dz2.f43728c.add(Uri.parse(str).getHost());
                break;
            default:
                super.onLoadResource(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        switch (this.f51271a) {
            case 1:
                AbstractC10379bz0.m10865q(webView, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(str, "url");
                Ir2 ir2 = ((WebViewActivity) this.f51272b).f26652h;
                if (ir2 != null) {
                    ir2.f6656b = str;
                }
                WebViewActivity.m16084e((WebViewActivity) this.f51272b, webView);
                WebViewActivity webViewActivity = (WebViewActivity) this.f51272b;
                C11665js2 c11665js2 = webViewActivity.f26647c;
                if (c11665js2 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                if (c11665js2.f50442s) {
                    RQ1 rq1 = webViewActivity.f26648d;
                    if (rq1 == null) {
                        AbstractC10379bz0.m10851d0("policy");
                        throw null;
                    }
                    if (RQ1.m6382n(str, (ArrayList) rq1.f13111c) || !((WebViewActivity) this.f51272b).f26655k.compareAndSet(false, true)) {
                        return;
                    }
                    webView.clearHistory();
                    return;
                }
                return;
            default:
                super.onPageCommitVisible(webView, str);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.f51271a) {
            case 1:
                AbstractC10379bz0.m10865q(webView, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(str, "url");
                Ir2 ir2 = ((WebViewActivity) this.f51272b).f26652h;
                if (ir2 != null) {
                    ir2.f6656b = str;
                }
                WebViewActivity.m16084e((WebViewActivity) this.f51272b, webView);
                String m16088h = ((WebViewActivity) this.f51272b).m16088h();
                boolean canGoBack = webView.canGoBack();
                WeakReference weakReference = Nr2.f10493a;
                NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
                if (nativeWebViewModule != null) {
                    nativeWebViewModule.dispatchNavigation$app_productionRelease(m16088h, str, false, canGoBack);
                    break;
                } else {
                    Log.d("NativeWebView", "emit navigation: module is gone, event dropped");
                    break;
                }
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                c10708dz2.getClass();
                super.onPageFinished(webView, str);
                EDebug.m27038l("ProbeWebView::onPageFinished:" + str);
                if (c10708dz2.f43727b.contains(str)) {
                    webView.loadUrl("javascript:" + AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j("(function() {if (!('performance' in window) || !('timing' in window.performance) || !('navigation' in window.performance)) return '|ERROR:Performance API is not supported';var result = '';var timing = window.performance.timing;", "try{ var PNT = performance.getEntriesByType('navigation')[0].toJSON(); result += '|PNT=[PNT_START]' + JSON.stringify(PNT) + '[PNT_END]'; }catch{}"), "if ((timing.domainLookupEnd-timing.domainLookupStart>5)) result += '|dnsLookup='+(timing.domainLookupEnd-timing.domainLookupStart);"), "if ((timing.connectStart != 0) && (timing.connectEnd != 0)) result += '|initialConnection='+(timing.connectEnd-timing.connectStart);"), "if ((timing.secureConnectionStart != 0) && (timing.connectEnd != 0)) result += '|sslNegotiation='+(timing.connectEnd-timing.secureConnectionStart);"), "if (timing.responseStart != 0) result += '|TTFB='+(timing.responseStart-timing.navigationStart);"), "if ((timing.responseStart != 0) && (timing.responseEnd != 0)) result += '|contentDownload='+(timing.responseEnd-timing.responseStart);"), "if (timing.domContentLoadedEventStart != 0) result += '|domContentLoadedStart='+(timing.domContentLoadedEventStart-timing.navigationStart);"), "if (timing.domContentLoadedEventEnd != 0) result += '|domContentLoadedEnd='+(timing.domContentLoadedEventEnd-timing.navigationStart);"), "if (timing.loadEventStart != 0) result += '|loadEventStart='+(timing.loadEventStart-timing.navigationStart);"), "if (timing.loadEventEnd != 0) result += '|loadEventEnd='+(timing.loadEventEnd-timing.navigationStart);"), "if (timing.domComplete != 0) result += '|documentComplete='+(timing.domComplete-timing.navigationStart);"), "if ((timing.domContentLoadedEventEnd != 0) || (timing.loadEventEnd != 0)) window.SPEEDCHECKEROBJECT.SetResult(result);"), "return result;"), "})();void(0);"));
                    break;
                }
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f51271a) {
            case 1:
                AbstractC10379bz0.m10865q(webView, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(str, "url");
                Ir2 ir2 = ((WebViewActivity) this.f51272b).f26652h;
                if (ir2 != null) {
                    ir2.f6656b = str;
                }
                String m16088h = ((WebViewActivity) this.f51272b).m16088h();
                boolean canGoBack = webView.canGoBack();
                WeakReference weakReference = Nr2.f10493a;
                NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
                if (nativeWebViewModule != null) {
                    nativeWebViewModule.dispatchNavigation$app_productionRelease(m16088h, str, true, canGoBack);
                    break;
                } else {
                    Log.d("NativeWebView", "emit navigation: module is gone, event dropped");
                    break;
                }
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                super.onPageStarted(webView, str, bitmap);
                c10708dz2.f43727b += ((Object) AbstractC8323vk.m35202m("<URL>", str));
                EDebug.m27038l("ProbeWebView::onPageStarted:" + str);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.f51271a) {
            case 1:
                WebViewActivity webViewActivity = (WebViewActivity) this.f51272b;
                AbstractC10379bz0.m10865q(webView, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(webResourceRequest, "request");
                AbstractC10379bz0.m10865q(webResourceError, "error");
                if (webResourceRequest.isForMainFrame()) {
                    String uri = webResourceRequest.getUrl().toString();
                    AbstractC10379bz0.m10864p(uri, "toString(...)");
                    RQ1 rq1 = webViewActivity.f26648d;
                    if (rq1 == null) {
                        AbstractC10379bz0.m10851d0("policy");
                        throw null;
                    }
                    if (RQ1.m6382n(uri, (ArrayList) rq1.f13111c) && webViewActivity.f26654j.get()) {
                        return;
                    }
                    CharSequence description = webResourceError.getDescription();
                    String obj = description != null ? description.toString() : null;
                    if (obj == null) {
                        obj = "";
                    }
                    if (!webViewActivity.f26656l) {
                        if (obj.length() == 0) {
                            obj = "The page failed to load.";
                        }
                        webViewActivity.m16086f("WEBVIEW_INITIAL_LOAD_FAILED", obj);
                        return;
                    }
                    String m16088h = webViewActivity.m16088h();
                    int errorCode = webResourceError.getErrorCode();
                    WeakReference weakReference = Nr2.f10493a;
                    NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
                    if (nativeWebViewModule == null) {
                        Log.d("NativeWebView", "emit error: module is gone, event dropped");
                        return;
                    } else {
                        nativeWebViewModule.dispatchError$app_productionRelease(m16088h, uri, errorCode, obj);
                        return;
                    }
                }
                return;
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                c10708dz2.f43730e.add(webResourceRequest.getUrl().toString() + "#" + ((Object) webResourceError.getDescription()));
                return;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                c10708dz2.f43730e.add(webResourceRequest.getUrl().toString() + "#" + webResourceResponse.getStatusCode());
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f51271a) {
            case 2:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                C11843kx2 c11843kx2 = (C11843kx2) this.f51272b;
                if (c11843kx2.m3422h() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    c11843kx2.f6184e = new C11825kr2(null);
                }
                webView.destroy();
                return true;
            case 3:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                Ax2 ax2 = (Ax2) this.f51272b;
                if (ax2.m3422h() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    ax2.f6184e = new C11825kr2(null);
                }
                webView.destroy();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                c10708dz2.getClass();
                break;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f51271a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                createMap.putString("targetUrl", str);
                WebView webView2 = (WebView) this.f51272b;
                ((C12657pw1) webView2).m33450a(webView2, new C13152sy1(LV1.m4350F(webView2), C8699Aw1.m391a(webView2), createMap, 9, false));
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                c10708dz2.getClass();
                break;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Object m34972o;
        switch (this.f51271a) {
            case 1:
                AbstractC10379bz0.m10865q(webView, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(webResourceRequest, "request");
                String uri = webResourceRequest.getUrl().toString();
                AbstractC10379bz0.m10864p(uri, "toString(...)");
                WebViewActivity webViewActivity = (WebViewActivity) this.f51272b;
                RQ1 rq1 = webViewActivity.f26648d;
                Object obj = null;
                if (rq1 != null) {
                    if (RQ1.m6382n(uri, (ArrayList) rq1.f13109a)) {
                        return true;
                    }
                    RQ1 rq12 = webViewActivity.f26648d;
                    if (rq12 != null) {
                        if (RQ1.m6382n(uri, (ArrayList) rq12.f13110b)) {
                            try {
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(webViewActivity, new Intent("android.intent.action.VIEW", Uri.parse(uri)));
                                m34972o = Ti2.f14964a;
                            } catch (Throwable th) {
                                m34972o = AbstractC13426uh0.m34972o(th);
                            }
                            Throwable m31478a = C11574jI1.m31478a(m34972o);
                            if (m31478a == null) {
                                return true;
                            }
                            AbstractC6925S.m30742A("NativeWebView", "Failed to open a URL externally", m31478a);
                            return true;
                        }
                        RQ1 rq13 = webViewActivity.f26648d;
                        if (rq13 != null) {
                            if (RQ1.m6382n(uri, (ArrayList) rq13.f13111c)) {
                                if (webViewActivity.f26654j.getAndSet(true)) {
                                    Log.d("NativeWebView", "Blocked a duplicate single-load navigation");
                                    return true;
                                }
                            } else {
                                RQ1 rq14 = webViewActivity.f26648d;
                                if (rq14 != null) {
                                    String lowerCase = uri.toLowerCase(Locale.ROOT);
                                    AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
                                    Iterator it = ((ArrayList) rq14.f13112d).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            if (AbstractC13814x12.m35631y0(lowerCase, (String) next, false)) {
                                                obj = next;
                                            }
                                        }
                                    }
                                    String str = (String) obj;
                                    if (str != null) {
                                        webViewActivity.m16087g("closePatternMatched", uri, str);
                                        return true;
                                    }
                                } else {
                                    AbstractC10379bz0.m10851d0("policy");
                                    throw null;
                                }
                            }
                            return false;
                        }
                        AbstractC10379bz0.m10851d0("policy");
                        throw null;
                    }
                    AbstractC10379bz0.m10851d0("policy");
                    throw null;
                }
                AbstractC10379bz0.m10851d0("policy");
                throw null;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        switch (this.f51271a) {
            case 4:
                C10708dz2 c10708dz2 = (C10708dz2) this.f51272b;
                System.currentTimeMillis();
                c10708dz2.getClass();
                super.onReceivedError(webView, i, str, str2);
                break;
            default:
                super.onReceivedError(webView, i, str, str2);
                break;
        }
    }
}
