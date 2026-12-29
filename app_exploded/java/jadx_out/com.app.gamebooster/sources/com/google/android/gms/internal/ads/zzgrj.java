package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgrj implements zzgri {
    private final zzioz zza;
    private final zzgsw zzb;
    private final long zzc;

    public zzgrj(zzioz zziozVar, zzgsw zzgswVar, zzgff zzgffVar, long j) {
        this.zza = zziozVar;
        this.zzb = zzgswVar;
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zza(zzgil zzgilVar) {
        if (zzgilVar == null || zzgilVar.equals(zzgil.zzi())) {
            this.zzb.zzb(15104);
            return true;
        }
        if (zzgilVar.zzc() != this.zza.zzb()) {
            this.zzb.zzb(15105);
            return true;
        }
        boolean z = (zzgilVar.zza().zzc() * 1000) - System.currentTimeMillis() <= this.zzc;
        if (z) {
            this.zzb.zzb(15106);
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zzb(zzgil zzgilVar) {
        if (zzgilVar == null || zzgilVar.equals(zzgil.zzi())) {
            this.zzb.zzb(15102);
            return false;
        }
        if (zzgilVar.zzc() == this.zza.zzb()) {
            return true;
        }
        this.zzb.zzb(15103);
        return false;
    }
}
