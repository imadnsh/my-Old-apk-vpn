package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzabr {
    private zzabq zza;
    private zzaca zzb;

    public void zzb(zzabq zzabqVar, zzaca zzacaVar) {
        zzgvz.zzh(this.zza == null);
        this.zza = zzabqVar;
        this.zzb = zzacaVar;
    }

    public void zzc(zzbl zzblVar) {
        throw null;
    }

    public void zzd() {
        this.zza = null;
        this.zzb = null;
    }

    public boolean zzf() {
        throw null;
    }

    public void zzg(zzd zzdVar) {
        throw null;
    }

    public zznj zzi() {
        throw null;
    }

    public abstract void zzs(Object obj);

    public abstract zzabs zzt(zznk[] zznkVarArr, zzzx zzzxVar, zzxt zzxtVar, zzbf zzbfVar) throws zzjr;

    public final void zzu(zzbl zzblVar) {
        zzabq zzabqVar = this.zza;
        if (zzabqVar != null) {
            zzabqVar.zzr(zzblVar);
        }
    }

    public final zzaca zzv() {
        zzaca zzacaVar = this.zzb;
        zzacaVar.getClass();
        return zzacaVar;
    }
}
