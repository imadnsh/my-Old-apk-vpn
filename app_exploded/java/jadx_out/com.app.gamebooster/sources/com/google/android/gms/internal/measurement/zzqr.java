package com.google.android.gms.internal.measurement;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzqr {
    private final boolean zza;
    private final int zzb;
    private final int zzc;

    public zzqr() {
        this.zzb = 2;
        this.zzc = 2;
        this.zza = true;
    }

    public final zzmd zza() {
        if (this.zza) {
            return zzmd.zzb();
        }
        int i = this.zzb;
        zzmc zza = zzmd.zza();
        zza.zza(i);
        zza.zzb(this.zzc);
        return (zzmd) zza.zzbd();
    }

    public final int zzb() {
        return this.zzc;
    }

    public final /* synthetic */ int zzc() {
        return this.zzb;
    }

    public zzqr(int i) {
        this.zzb = 2;
        this.zzc = i;
        this.zza = false;
    }

    public zzqr(int i, int i2) {
        this.zzb = i;
        this.zzc = i2;
        this.zza = false;
    }
}
