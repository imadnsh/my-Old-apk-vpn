package com.iab.omid.library.vungle.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.iab.omid.library.vungle.attestation.C3221a;
import com.iab.omid.library.vungle.attestation.C3225e;
import com.iab.omid.library.vungle.utils.C3264d;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.iab.omid.library.vungle.internal.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3249j {
    /* renamed from: a */
    private static Map<String, String> m17289a(Uri uri) {
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            hashMap.put(str, uri.getQueryParameter(str));
        }
        return hashMap;
    }

    /* renamed from: b */
    public static void m17291b(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("method");
            if (TextUtils.isEmpty(queryParameter)) {
                C3264d.m17392b("OmidNativeUrlHandler failed to handle url [" + uri.toString() + "] as 'method' not available");
                return;
            }
            if (queryParameter.hashCode() == -1407254715 && queryParameter.equals("attest")) {
                m17290a(m17289a(uri));
                return;
            }
            C3264d.m17392b("Unknown method in OmidNativeUrlHandler.handle :".concat(queryParameter));
        } catch (Exception e) {
            StringBuilder m17298a = AbstractC3251l.m17298a("OmidNativeUrlHandler failed to handle url [");
            m17298a.append(uri.toString());
            m17298a.append(C5126m4.j.f36039e);
            C3264d.m17391a(m17298a.toString(), e);
        }
    }

    /* renamed from: a */
    private static void m17290a(Map<String, String> map) {
        try {
            C3225e.m17186a(C3246g.m17260b().m17261a().getApplicationContext(), map.get("mechanism"), new C3221a(map));
        } catch (Exception e) {
            C3264d.m17391a("Error processing attestation request in OmidNativeUrlHandler", e);
        }
    }
}
