package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzid implements zzhv {
    private zziu zzb;
    private String zzc;
    private boolean zzf;
    private final zzio zza = new zzio();
    private int zzd = 8000;
    private int zze = 8000;

    public final zzid zzb(String str) {
        this.zzc = str;
        return this;
    }

    public final zzid zzc(int i) {
        this.zzd = i;
        return this;
    }

    public final zzid zzd(int i) {
        this.zze = i;
        return this;
    }

    public final zzid zze(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzid zzf(zziu zziuVar) {
        this.zzb = zziuVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzih zza() {
        zzih zzihVar = new zzih(this.zzc, this.zzd, this.zze, this.zzf, false, this.zza, null, false, null);
        zziu zziuVar = this.zzb;
        if (zziuVar != null) {
            zzihVar.zze(zziuVar);
        }
        return zzihVar;
    }
}
