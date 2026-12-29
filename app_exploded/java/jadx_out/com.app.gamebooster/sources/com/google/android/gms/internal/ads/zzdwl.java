package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwl extends zzdvw implements zzdmj {
    private zzdmj zza;

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final synchronized void zzdU() {
        zzdmj zzdmjVar = this.zza;
        if (zzdmjVar != null) {
            zzdmjVar.zzdU();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final synchronized void zzdv() {
        zzdmj zzdmjVar = this.zza;
        if (zzdmjVar != null) {
            zzdmjVar.zzdv();
        }
    }

    public final synchronized void zzn(com.google.android.gms.ads.internal.client.zza zzaVar, zzbpi zzbpiVar, com.google.android.gms.ads.internal.overlay.zzr zzrVar, zzbpk zzbpkVar, com.google.android.gms.ads.internal.overlay.zzad zzadVar, zzdmj zzdmjVar) {
        try {
            try {
                zzm(zzaVar, zzbpiVar, zzrVar, zzbpkVar, zzadVar);
                this.zza = zzdmjVar;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }
}
