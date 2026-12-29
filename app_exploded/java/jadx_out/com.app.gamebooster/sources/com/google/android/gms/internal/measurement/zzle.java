package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p000.C10456cU1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzle {
    private final C10456cU1 zza;

    public zzle(C10456cU1 c10456cU1) {
        this.zza = c10456cU1;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C10456cU1 c10456cU1 = uri != null ? (C10456cU1) this.zza.get(uri.toString()) : null;
        if (c10456cU1 == null) {
            return null;
        }
        return (String) c10456cU1.get(str3);
    }
}
