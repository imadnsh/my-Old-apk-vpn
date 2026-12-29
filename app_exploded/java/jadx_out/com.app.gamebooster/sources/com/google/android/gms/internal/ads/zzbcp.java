package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbcp implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbcr zzb;

    public zzbcp(zzbcr zzbcrVar, int i, boolean z) {
        this.zza = i;
        Objects.requireNonNull(zzbcrVar);
        this.zzb = zzbcrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzazk zzazkVar;
        int i = this.zza;
        zzbcr zzbcrVar = this.zzb;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzbcrVar.zza;
            zzazkVar = zzgae.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzazkVar = null;
        }
        zzbcr zzbcrVar2 = this.zzb;
        zzbcrVar2.zzs(zzazkVar);
        int i2 = this.zza;
        if (i2 < 4) {
            if (zzazkVar != null && zzazkVar.zzc() && !zzazkVar.zzd().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzazkVar.zzi() && zzazkVar.zzj().zza() && zzazkVar.zzj().zzb() != -2) {
                return;
            }
            zzbcrVar2.zzp(i2 + 1, true);
        }
    }
}
