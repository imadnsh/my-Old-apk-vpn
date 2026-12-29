package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzse {
    private final zzv zza;
    private zzhcn zzb = null;
    private zzbf zzc = zzbf.zza;
    private zzxt zzd = null;

    public zzse(zzv zzvVar) {
        this.zza = zzvVar;
    }

    public final zzse zza(zzhcn zzhcnVar) {
        this.zzb = zzhcnVar;
        return this;
    }

    public final zzse zzb(zzbf zzbfVar) {
        this.zzc = zzbfVar;
        return this;
    }

    public final zzse zzc(zzxt zzxtVar) {
        this.zzd = zzxtVar;
        return this;
    }

    public final zzsf zzd() {
        zzxt zzxtVar;
        if (!this.zzc.zzg() && (zzxtVar = this.zzd) != null) {
            zzgvz.zza(this.zzc.zze(zzxtVar.zza) != -1);
        }
        return new zzsf(this, null);
    }

    public final /* synthetic */ zzv zze() {
        return this.zza;
    }

    public final /* synthetic */ zzhcn zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzbf zzg() {
        return this.zzc;
    }

    public final /* synthetic */ zzxt zzh() {
        return this.zzd;
    }
}
