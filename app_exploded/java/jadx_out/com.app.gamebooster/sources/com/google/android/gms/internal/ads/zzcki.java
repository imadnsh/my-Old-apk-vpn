package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcki extends zzcke {
    public zzcki(zzcir zzcirVar) {
        super(zzcirVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zze(String str) {
        String zzg = com.google.android.gms.ads.internal.util.client.zzf.zzg(str);
        zzcir zzcirVar = (zzcir) this.zzc.get();
        if (zzcirVar != null && zzg != null) {
            zzcirVar.zzt(zzg, this);
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("VideoStreamNoopCache is doing nothing.");
        zzq(str, zzg, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzl() {
    }
}
