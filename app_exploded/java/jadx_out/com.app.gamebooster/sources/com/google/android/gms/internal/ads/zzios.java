package com.google.android.gms.internal.ads;

import android.util.Log;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzios extends zziox {
    final String zza;

    public zzios(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zziox
    public final void zza(String str) {
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(MA2.m4657f(MA2.m4657f(1, str2), str));
        sb.append(str2);
        sb.append(":");
        sb.append(str);
        Log.d("isoparser", sb.toString());
    }
}
