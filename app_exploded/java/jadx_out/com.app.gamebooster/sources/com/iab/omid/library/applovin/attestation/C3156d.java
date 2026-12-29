package com.iab.omid.library.applovin.attestation;

import android.content.Context;
import com.iab.omid.library.applovin.utils.C3194d;

/* renamed from: com.iab.omid.library.applovin.attestation.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3156d {
    /* renamed from: a */
    public InterfaceC3154b m16873a(String str, Context context) {
        try {
            if (str == null) {
                C3194d.m17067b("Cannot create mechanism: Mechanism name cannot be null");
                return null;
            }
            if (context == null) {
                C3194d.m17067b("Cannot create mechanism: Context cannot be null");
                return null;
            }
            if ("FireTVFOSDAT".equals(str)) {
                return new C3161i(context);
            }
            return null;
        } catch (Exception e) {
            C3194d.m17066a("Error creating attestation mechanism: " + str, e);
            return null;
        }
    }
}
