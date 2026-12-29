package com.iab.omid.library.applovin.attestation;

import android.content.Context;
import com.iab.omid.library.applovin.utils.C3194d;

/* renamed from: com.iab.omid.library.applovin.attestation.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3157e {

    /* renamed from: a */
    private static final C3156d f27621a = new C3156d();

    /* renamed from: a */
    public static void m16874a(Context context, String str, C3153a c3153a) {
        String concat;
        String str2;
        if (context == null) {
            str2 = "Attestation failed: Application Context cannot be null";
        } else {
            if (str != null) {
                try {
                    if (!str.trim().isEmpty()) {
                        if (c3153a != null) {
                            if (C3155c.m16868a(context).m16871a(str)) {
                                InterfaceC3154b m16873a = f27621a.m16873a(str, context);
                                if (m16873a != null) {
                                    m16873a.mo16865a(c3153a);
                                    return;
                                }
                                concat = "Failed to create mechanism: ".concat(str);
                            } else {
                                concat = "Mechanism not supported on this device: ".concat(str);
                            }
                            C3194d.m17069d(concat);
                            return;
                        }
                        str2 = "Attestation failed: Attestation arguments cannot be null";
                    }
                } catch (Exception e) {
                    C3194d.m17066a("Error during attestation with mechanism: " + str, e);
                    return;
                }
            }
            str2 = "Attestation failed: Mechanism name cannot be null or empty";
        }
        C3194d.m17067b(str2);
    }
}
