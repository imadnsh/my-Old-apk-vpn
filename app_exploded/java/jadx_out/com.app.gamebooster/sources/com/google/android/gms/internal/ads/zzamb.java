package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzamb implements zzalx {
    private final zzey zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzamb(zzge zzgeVar) {
        zzey zzeyVar = zzgeVar.zza;
        this.zza = zzeyVar;
        zzeyVar.zzh(12);
        this.zzc = zzeyVar.zzH() & 255;
        this.zzb = zzeyVar.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzb() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzalx
    public final int zzc() {
        int i = this.zzc;
        if (i == 8) {
            return this.zza.zzs();
        }
        if (i == 16) {
            return this.zza.zzt();
        }
        int i2 = this.zzd;
        this.zzd = i2 + 1;
        if (i2 % 2 != 0) {
            return this.zze & 15;
        }
        int zzs = this.zza.zzs();
        this.zze = zzs;
        return (zzs & 240) >> 4;
    }
}
