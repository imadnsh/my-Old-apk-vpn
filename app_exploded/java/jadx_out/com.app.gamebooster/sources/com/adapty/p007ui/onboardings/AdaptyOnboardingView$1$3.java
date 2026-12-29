package com.adapty.p007ui.onboardings;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"com/adapty/ui/onboardings/AdaptyOnboardingView$1$3", "Landroid/webkit/WebChromeClient;", "", "url", "LTi2;", "openExternalUrl", "(Ljava/lang/String;)V", "Landroid/webkit/WebView;", AdaptyUiEventListener.VIEW, "", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$1$3 extends WebChromeClient {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdaptyOnboardingView this$0;

    public AdaptyOnboardingView$1$3(Context context, AdaptyOnboardingView adaptyOnboardingView) {
        this.$context = context;
        this.this$0 = adaptyOnboardingView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openExternalUrl(String url) {
        Object m34972o;
        try {
            m34972o = Uri.parse(url);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Uri uri = (Uri) m34972o;
        if (uri == null) {
            UtilsKt.log(AdaptyLogLevel.WARN, new AdaptyOnboardingView$1$3$openExternalUrl$uri$2$1(url));
        } else {
            AdaptyOnboardingView adaptyOnboardingView = this.this$0;
            adaptyOnboardingView.runOnceWhenAttached(new C2331x6844aea9(adaptyOnboardingView, adaptyOnboardingView, this.$context, uri));
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(final WebView view, boolean isDialog, final boolean isUserGesture, Message resultMsg) {
        WebView.HitTestResult hitTestResult;
        if (isUserGesture) {
            String extra = (view == null || (hitTestResult = view.getHitTestResult()) == null) ? null : hitTestResult.getExtra();
            if (extra != null) {
                if (AbstractC13814x12.m35631y0(extra, "://", false)) {
                    openExternalUrl(extra);
                    return false;
                }
                view.loadUrl(extra);
                return false;
            }
        }
        Object obj = resultMsg != null ? resultMsg.obj : null;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        WebView webView = new WebView(this.$context);
        webView.setWebViewClient(new WebViewClient() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view2, WebResourceRequest request) {
                Uri url;
                String uri = (request == null || (url = request.getUrl()) == null) ? null : url.toString();
                if (uri != null) {
                    if (isUserGesture && AbstractC13814x12.m35631y0(uri, "://", false)) {
                        this.openExternalUrl(uri);
                    } else {
                        WebView webView2 = view;
                        if (webView2 != null) {
                            webView2.loadUrl(uri);
                        }
                    }
                }
                if (view2 == null) {
                    return true;
                }
                view2.destroy();
                return true;
            }
        });
        webViewTransport.setWebView(webView);
        resultMsg.sendToTarget();
        return true;
    }
}
