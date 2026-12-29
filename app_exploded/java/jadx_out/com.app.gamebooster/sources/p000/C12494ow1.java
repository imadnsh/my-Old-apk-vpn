package p000;

import android.webkit.JavascriptInterface;

/* renamed from: ow1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12494ow1 {

    /* renamed from: a */
    public C12657pw1 f54433a;

    @JavascriptInterface
    public void postMessage(String str) {
        C12657pw1 c12657pw1 = this.f54433a;
        if (c12657pw1.getMessagingEnabled()) {
            c12657pw1.post(new RunnableC10383c01(20, this, str));
        } else {
            AbstractC13498v50.m35073s("RNCWebViewBridge", "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
        }
    }
}
