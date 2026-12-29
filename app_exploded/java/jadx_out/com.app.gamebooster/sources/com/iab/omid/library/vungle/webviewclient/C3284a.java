package com.iab.omid.library.vungle.webviewclient;

import android.net.Uri;
import android.webkit.WebView;
import com.iab.omid.library.vungle.attestation.C3223c;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.internal.C3249j;

/* renamed from: com.iab.omid.library.vungle.webviewclient.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3284a {
    /* renamed from: a */
    public static void m17477a(WebView webView) {
        if (C3223c.m17180a(C3246g.m17260b().m17261a()).m17184b()) {
            webView.setWebViewClient(new C3285b(webView.getWebViewClient()));
        }
    }

    /* renamed from: a */
    public static boolean m17478a(String str) {
        if (str != null && str.startsWith("omid-native")) {
            try {
                Uri parse = Uri.parse(str);
                if ("omid-native".equals(parse.getScheme())) {
                    C3249j.m17291b(parse);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
