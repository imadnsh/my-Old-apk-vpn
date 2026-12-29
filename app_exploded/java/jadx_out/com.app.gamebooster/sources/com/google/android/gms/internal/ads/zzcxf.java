package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcxf implements zzipf {
    private final zzipo zza;

    private zzcxf(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcxf zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxf(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzox)).booleanValue() ? zzgzl.zzi(new zzdmb(((zzcyj) this.zza).zzb(), zzcgv.zza)) : zzgzl.zzh();
        zzipn.zzb(zzi);
        return zzi;
    }
}
