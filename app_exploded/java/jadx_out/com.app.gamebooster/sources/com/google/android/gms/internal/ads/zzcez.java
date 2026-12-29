package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcez extends zzcfe {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    final zzipo zzh;
    private final Clock zzj;

    public zzcez(Context context, Clock clock, com.google.android.gms.ads.internal.util.zzg zzgVar, zzcfd zzcfdVar) {
        this.zzj = clock;
        zzipf zza = zzipg.zza(context);
        this.zza = zza;
        zzipf zza2 = zzipg.zza(zzgVar);
        this.zzb = zza2;
        this.zzc = zzipe.zza(zzcet.zza(zza, zza2));
        zzipf zza3 = zzipg.zza(clock);
        this.zzd = zza3;
        zzipf zza4 = zzipg.zza(zzcfdVar);
        this.zze = zza4;
        zzipo zza5 = zzipe.zza(zzcev.zza(zza3, zza2, zza4));
        this.zzf = zza5;
        zzcex zzc = zzcex.zzc(zza3, zza5);
        this.zzg = zzc;
        this.zzh = zzipe.zza(zzcfk.zza(zza, zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final zzcew zza() {
        return new zzcew(this.zzj, (zzceu) this.zzf.zzb());
    }
}
