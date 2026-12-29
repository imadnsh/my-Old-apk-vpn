package com.iab.omid.library.applovin.webviewclient;

import android.net.Uri;
import android.webkit.WebView;
import com.iab.omid.library.applovin.attestation.C3155c;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.internal.C3180j;

/* renamed from: com.iab.omid.library.applovin.webviewclient.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3214a {
    /* renamed from: a */
    public static void m17152a(WebView webView) {
        if (C3155c.m16868a(C3177g.m16946b().m16947a()).m16872b()) {
            webView.setWebViewClient(new C3215b(webView.getWebViewClient()));
        }
    }

    /* renamed from: a */
    public static boolean m17153a(String str) {
        if (str != null && str.startsWith("omid-native")) {
            try {
                Uri parse = Uri.parse(str);
                if ("omid-native".equals(parse.getScheme())) {
                    C3180j.m16976b(parse);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
