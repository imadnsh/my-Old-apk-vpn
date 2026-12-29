package com.iab.omid.library.applovin.attestation;

import android.webkit.WebView;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.utils.C3194d;
import p000.Or2;

/* renamed from: com.iab.omid.library.applovin.attestation.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3159g {
    /* renamed from: a */
    public static boolean m16877a(WebView webView) {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER") || !C3155c.m16868a(C3177g.m16946b().m16947a()).m16872b()) {
                return false;
            }
            C3158f.m16875a(webView);
            return true;
        } catch (Exception e) {
            C3194d.m17066a("Error during initialization of AttestationMessageListener", e);
            return false;
        } catch (NoClassDefFoundError unused) {
            C3194d.m17065a("androidx.webkit not available, skipping attestation listener initialization");
            return false;
        }
    }
}
