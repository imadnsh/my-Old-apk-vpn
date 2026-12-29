package com.iab.omid.library.vungle.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.iab.omid.library.vungle.webviewclient.C3284a;

/* renamed from: com.iab.omid.library.vungle.publisher.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3259a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C3259a(String str, WebView webView) {
        super(str);
        if (webView != null) {
            C3284a.m17477a(webView);
        }
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m17317a(webView);
    }
}
