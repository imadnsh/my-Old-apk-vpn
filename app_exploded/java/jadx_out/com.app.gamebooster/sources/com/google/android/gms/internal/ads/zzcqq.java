package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqq implements zzech {
    private final Long zza;
    private final String zzb;
    private final zzcqc zzc;
    private final zzcqs zzd;

    public zzcqq(zzcqc zzcqcVar, zzcqs zzcqsVar, Long l, String str) {
        this.zzc = zzcqcVar;
        this.zzd = zzcqsVar;
        this.zza = l;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzech
    public final zzecq zza() {
        long longValue = this.zza.longValue();
        zzcqs zzcqsVar = this.zzd;
        return zzecr.zza(longValue, zzcqsVar.zzd(), zzcqsVar.zza(), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzech
    public final zzecu zzb() {
        long longValue = this.zza.longValue();
        zzcqs zzcqsVar = this.zzd;
        return zzecv.zza(longValue, zzcqsVar.zzd(), zzcqsVar.zza(), this.zzc, this.zzb);
    }
}
