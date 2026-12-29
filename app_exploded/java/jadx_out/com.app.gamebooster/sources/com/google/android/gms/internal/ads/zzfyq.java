package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfyq {
    private static Context zza;
    private static volatile zzfwp zzb;

    public static void zza(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            zza = applicationContext;
            if (applicationContext == null) {
                zza = context;
            }
        }
        zzb = null;
    }

    public static zzfwp zzb() {
        if (zzb == null && zza != null) {
            zzc();
        }
        return zzb == null ? zzfwp.OTHER : zzb;
    }

    private static synchronized void zzc() {
        synchronized (zzfyq.class) {
            try {
                if (zza == null || zzb != null) {
                    return;
                }
                try {
                    int i = zza.getResources().getConfiguration().uiMode & 15;
                    zzb = i != 1 ? i != 4 ? zzfwp.OTHER : zzfwp.CTV : zzfwp.MOBILE;
                } catch (RuntimeException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
