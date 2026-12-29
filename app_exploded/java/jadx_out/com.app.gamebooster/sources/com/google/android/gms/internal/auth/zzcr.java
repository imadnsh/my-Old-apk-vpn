package com.google.android.gms.internal.auth;

import android.net.Uri;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcr {
    private static final C1969bi zza = new C1969bi(0);

    public static synchronized Uri zza(String str) {
        synchronized (zzcr.class) {
            C1969bi c1969bi = zza;
            Uri uri = (Uri) c1969bi.get("com.google.android.gms.auth_account");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
            c1969bi.put("com.google.android.gms.auth_account", parse);
            return parse;
        }
    }
}
