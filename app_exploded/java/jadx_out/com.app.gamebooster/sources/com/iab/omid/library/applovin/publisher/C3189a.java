package com.iab.omid.library.applovin.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.iab.omid.library.applovin.webviewclient.C3214a;

/* renamed from: com.iab.omid.library.applovin.publisher.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3189a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C3189a(String str, WebView webView) {
        super(str);
        if (webView != null) {
            C3214a.m17152a(webView);
        }
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m17001a(webView);
    }
}
