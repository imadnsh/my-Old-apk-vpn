package com.google.android.gms.internal.auth;

import android.net.Uri;
import p000.C10456cU1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzci {
    private final C10456cU1 zza;

    public zzci(C10456cU1 c10456cU1) {
        this.zza = c10456cU1;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C10456cU1 c10456cU1;
        if (uri != null) {
            c10456cU1 = (C10456cU1) this.zza.get(uri.toString());
        } else {
            c10456cU1 = null;
        }
        if (c10456cU1 == null) {
            return null;
        }
        return (String) c10456cU1.get("".concat(str3));
    }
}
