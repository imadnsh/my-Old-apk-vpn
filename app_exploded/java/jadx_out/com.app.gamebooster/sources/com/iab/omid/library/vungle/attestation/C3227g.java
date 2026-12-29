package com.iab.omid.library.vungle.attestation;

import android.webkit.WebView;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.utils.C3264d;
import p000.Or2;

/* renamed from: com.iab.omid.library.vungle.attestation.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3227g {
    /* renamed from: a */
    public static boolean m17189a(WebView webView) {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER") || !C3223c.m17180a(C3246g.m17260b().m17261a()).m17184b()) {
                return false;
            }
            C3226f.m17187a(webView);
            return true;
        } catch (Exception e) {
            C3264d.m17391a("Error during initialization of AttestationMessageListener", e);
            return false;
        } catch (NoClassDefFoundError unused) {
            C3264d.m17390a("androidx.webkit not available, skipping attestation listener initialization");
            return false;
        }
    }
}
