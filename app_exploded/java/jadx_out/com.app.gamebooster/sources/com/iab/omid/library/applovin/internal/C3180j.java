package com.iab.omid.library.applovin.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.iab.omid.library.applovin.attestation.C3153a;
import com.iab.omid.library.applovin.attestation.C3157e;
import com.iab.omid.library.applovin.utils.C3194d;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.iab.omid.library.applovin.internal.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3180j {
    /* renamed from: a */
    private static Map<String, String> m16974a(Uri uri) {
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            hashMap.put(str, uri.getQueryParameter(str));
        }
        return hashMap;
    }

    /* renamed from: b */
    public static void m16976b(Uri uri) {
        String concat;
        try {
            String queryParameter = uri.getQueryParameter("method");
            if (TextUtils.isEmpty(queryParameter)) {
                concat = "OmidNativeUrlHandler failed to handle url [" + uri.toString() + "] as 'method' not available";
            } else {
                if (queryParameter.hashCode() == -1407254715 && queryParameter.equals("attest")) {
                    m16975a(m16974a(uri));
                    return;
                }
                concat = "Unknown method in OmidNativeUrlHandler.handle :".concat(queryParameter);
            }
            C3194d.m17067b(concat);
        } catch (Exception e) {
            C3194d.m17066a("OmidNativeUrlHandler failed to handle url [" + uri.toString() + C5126m4.j.f36039e, e);
        }
    }

    /* renamed from: a */
    private static void m16975a(Map<String, String> map) {
        try {
            C3157e.m16874a(C3177g.m16946b().m16947a().getApplicationContext(), map.get("mechanism"), new C3153a(map));
        } catch (Exception e) {
            C3194d.m17066a("Error processing attestation request in OmidNativeUrlHandler", e);
        }
    }
}
