package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdi {
    private static Executor zza;

    public static synchronized Executor zza() {
        Executor executor;
        synchronized (zzdi.class) {
            try {
                if (zza == null) {
                    zza = zzfq.zzg("ExoPlayer:BackgroundExecutor");
                }
                executor = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executor;
    }
}
