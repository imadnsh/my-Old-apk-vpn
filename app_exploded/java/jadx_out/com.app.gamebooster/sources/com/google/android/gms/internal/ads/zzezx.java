package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzezx implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzezx(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzezx zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzezx(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzh;
        zzfav zzb = ((zzfax) this.zza).zzb();
        Context zza = ((zzcox) this.zzb).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzni)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzc();
            if (com.google.android.gms.ads.internal.util.zzs.zzE(zza)) {
                zzh = zzgzl.zzi(zzb);
                zzipn.zzb(zzh);
                return zzh;
            }
        }
        zzh = zzgzl.zzh();
        zzipn.zzb(zzh);
        return zzh;
    }
}
