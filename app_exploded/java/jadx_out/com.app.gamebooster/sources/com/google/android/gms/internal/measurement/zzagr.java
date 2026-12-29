package com.google.android.gms.internal.measurement;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzagr {
    private static final zzph zza;
    private static final zzom zzb;
    private static volatile String zzc;
    private static final zzog zzd;

    static {
        zzpj zzpjVar = new zzpj(zzagq.zza);
        zzpjVar.zza();
        zzph zzb2 = zzpjVar.zzb();
        zza = zzb2;
        zzog zzogVar = new zzog("com.google.android.gms.measurement", zzb2);
        zzd = zzogVar;
        zzb = zzogVar.zzd("__phenotype_server_token", "");
        zzc = null;
    }

    private zzagr() {
    }

    public static String zza() {
        return (String) zzb.get();
    }

    public static String zzb(Context context) {
        String str;
        String str2 = zzc;
        if (str2 != null) {
            return str2;
        }
        synchronized (zzagr.class) {
            try {
                str = zzc;
                if (str == null) {
                    str = zzlg.zzb(context, "com.google.android.gms.measurement", false);
                    zzc = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static zzog zzc() {
        return zzd;
    }
}
