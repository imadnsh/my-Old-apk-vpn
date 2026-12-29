package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzsf {
    public final zzv zza;

    @Deprecated
    public final int zzb = 0;
    public final zzhcn zzc;
    public final zzbf zzd;
    public final zzxt zze;

    public /* synthetic */ zzsf(zzse zzseVar, byte[] bArr) {
        this.zza = zzseVar.zze();
        this.zzc = zzseVar.zzf();
        this.zzd = zzseVar.zzg();
        this.zze = zzseVar.zzh();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzsf)) {
            return false;
        }
        zzsf zzsfVar = (zzsf) obj;
        int i = zzsfVar.zzb;
        return this.zza.equals(zzsfVar.zza) && Objects.equals(this.zzc, zzsfVar.zzc) && this.zzd.equals(zzsfVar.zzd) && Objects.equals(this.zze, zzsfVar.zze);
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() * 961;
        zzhcn zzhcnVar = this.zzc;
        int hashCode2 = this.zzd.hashCode() + ((hashCode + (zzhcnVar == null ? 0 : zzhcnVar.hashCode())) * 31);
        zzxt zzxtVar = this.zze;
        return (hashCode2 * 31) + (zzxtVar != null ? zzxtVar.hashCode() : 0);
    }
}
