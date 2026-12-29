package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import com.iab.omid.library.vungle.utils.C3264d;

/* renamed from: com.iab.omid.library.vungle.attestation.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3224d {
    /* renamed from: a */
    public InterfaceC3222b m17185a(String str, Context context) {
        try {
            if (str == null) {
                C3264d.m17392b("Cannot create mechanism: Mechanism name cannot be null");
                return null;
            }
            if (context == null) {
                C3264d.m17392b("Cannot create mechanism: Context cannot be null");
                return null;
            }
            if ("FireTVFOSDAT".equals(str)) {
                return new C3229i(context);
            }
            return null;
        } catch (Exception e) {
            C3264d.m17391a("Error creating attestation mechanism: " + str, e);
            return null;
        }
    }
}
