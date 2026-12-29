package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import p000.AbstractC8924Fa2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzxh {
    private static final AbstractC8924Fa2 zza;

    static {
        AbstractC8924Fa2 zzxgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            zzxgVar = new zzxf();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            zzxgVar = new zzxg();
        }
        zza = zzxgVar;
    }

    public static AbstractC8924Fa2 zza() {
        return zza;
    }
}
