package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzal {
    public static final /* synthetic */ int zza = 0;
    private static final HashSet zzb = new HashSet();
    private static String zzc = "media3.common";

    public static synchronized String zza() {
        String str;
        synchronized (zzal.class) {
            str = zzc;
        }
        return str;
    }

    public static synchronized void zzb(String str) {
        synchronized (zzal.class) {
            if (zzb.add(str)) {
                String str2 = zzc;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                zzc = sb.toString();
            }
        }
    }
}
