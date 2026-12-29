package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhcz;
import com.ironsource.C5126m4;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhew extends zzhcz.zzf implements Runnable {
    private final Runnable zza;

    public zzhew(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        String obj = this.zza.toString();
        return GD0.m2530l("task=[", obj, new StringBuilder(obj.length() + 7), C5126m4.j.f36039e);
    }
}
