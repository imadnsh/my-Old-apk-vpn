package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzyg extends zzabm {
    private final zzbg zza;

    public zzyg(zzabk zzabkVar, zzbg zzbgVar) {
        super(zzabkVar);
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabm
    public final boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof zzyg)) {
            return this.zza.equals(((zzyg) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzabm
    public final int hashCode() {
        return this.zza.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabp
    public final zzbg zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabp
    public final zzv zzb(int i) {
        return this.zza.zza(zzd().zzf(i));
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabk
    public final zzv zzc() {
        return this.zza.zza(zzd().zzh());
    }
}
