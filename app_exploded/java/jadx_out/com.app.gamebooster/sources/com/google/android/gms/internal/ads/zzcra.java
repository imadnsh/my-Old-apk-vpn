package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcra implements zzeja {
    private final zzcqc zza;
    private final zzcqz zzb;
    private zzehh zzc;

    public /* synthetic */ zzcra(zzcqc zzcqcVar, zzcqz zzcqzVar, byte[] bArr) {
        this.zza = zzcqcVar;
        this.zzb = zzcqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeja
    public final zzejb zza() {
        zzipn.zzc(this.zzc, zzehh.class);
        return new zzcrb(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzeja
    public final /* bridge */ /* synthetic */ zzeja zzb(zzehh zzehhVar) {
        this.zzc = zzehhVar;
        return this;
    }
}
