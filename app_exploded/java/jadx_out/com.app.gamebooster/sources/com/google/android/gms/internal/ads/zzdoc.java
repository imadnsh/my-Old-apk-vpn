package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdoc implements zzipf {
    private final zzdno zza;
    private final zzipo zzb;

    private zzdoc(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzdnoVar;
        this.zzb = zzipoVar;
    }

    public static zzdoc zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdoc(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set zze = this.zza.zze((zzdcr) this.zzb.zzb());
        zzipn.zzb(zze);
        return zze;
    }
}
