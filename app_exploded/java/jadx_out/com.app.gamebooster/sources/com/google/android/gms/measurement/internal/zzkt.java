package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzkt implements Runnable {
    final /* synthetic */ zzba zza;
    final /* synthetic */ zzlj zzb;

    public zzkt(zzlj zzljVar, zzba zzbaVar) {
        this.zza = zzbaVar;
        Objects.requireNonNull(zzljVar);
        this.zzb = zzljVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlj zzljVar = this.zzb;
        zzic zzicVar = zzljVar.zzu;
        zzhh zzd = zzicVar.zzd();
        zzic zzicVar2 = zzd.zzu;
        zzd.zzg();
        zzba zzj = zzd.zzj();
        zzba zzbaVar = this.zza;
        if (!zzjl.zzu(zzbaVar.zzb(), zzj.zzb())) {
            zzicVar.zzaW().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzbaVar.zzb()));
            return;
        }
        SharedPreferences.Editor edit = zzd.zzd().edit();
        edit.putString("dma_consent_settings", zzbaVar.zze());
        edit.apply();
        zzicVar.zzaW().zzk().zzb("Setting DMA consent(FE)", zzbaVar);
        zzic zzicVar3 = zzljVar.zzu;
        if (zzicVar3.zzt().zzP()) {
            zzicVar3.zzt().zzl();
        } else {
            zzicVar3.zzt().zzj(false);
        }
    }
}
