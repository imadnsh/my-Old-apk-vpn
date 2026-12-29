package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddo implements zzipf {
    private final zzddm zza;
    private final zzipo zzb;

    private zzddo(zzddm zzddmVar, zzipo zzipoVar) {
        this.zza = zzddmVar;
        this.zzb = zzipoVar;
    }

    public static zzddo zza(zzddm zzddmVar, zzipo zzipoVar) {
        return new zzddo(zzddmVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zzf = this.zza.zzf(((zzcox) this.zzb).zza());
        zzipn.zzb(zzf);
        return zzf;
    }
}
