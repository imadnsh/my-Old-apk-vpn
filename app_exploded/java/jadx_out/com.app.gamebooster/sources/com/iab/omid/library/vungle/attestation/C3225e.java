package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import com.iab.omid.library.vungle.utils.C3264d;

/* renamed from: com.iab.omid.library.vungle.attestation.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3225e {

    /* renamed from: a */
    private static final C3224d f27789a = new C3224d();

    /* renamed from: a */
    public static void m17186a(Context context, String str, C3221a c3221a) {
        String concat;
        String str2;
        if (context == null) {
            str2 = "Attestation failed: Application Context cannot be null";
        } else {
            if (str != null) {
                try {
                    if (!str.trim().isEmpty()) {
                        if (c3221a != null) {
                            if (C3223c.m17180a(context).m17183a(str)) {
                                InterfaceC3222b m17185a = f27789a.m17185a(str, context);
                                if (m17185a != null) {
                                    m17185a.mo17177a(c3221a);
                                    return;
                                }
                                concat = "Failed to create mechanism: ".concat(str);
                            } else {
                                concat = "Mechanism not supported on this device: ".concat(str);
                            }
                            C3264d.m17394d(concat);
                            return;
                        }
                        str2 = "Attestation failed: Attestation arguments cannot be null";
                    }
                } catch (Exception e) {
                    C3264d.m17391a("Error during attestation with mechanism: " + str, e);
                    return;
                }
            }
            str2 = "Attestation failed: Mechanism name cannot be null or empty";
        }
        C3264d.m17392b(str2);
    }
}
