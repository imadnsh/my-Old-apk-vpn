package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcwy implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;

    private zzcwy(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
    }

    public static zzcwy zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcwy(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return this.zza.zze(((zzipr) this.zzb).zzb());
    }
}
