package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzckq implements zzmg {
    private final zzacb zza;
    private long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private int zzf;
    private boolean zzg;

    public zzckq() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zza(zzqn zzqnVar) {
        zzo(false);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzb(zzmf zzmfVar, zzzx zzzxVar, zzabk[] zzabkVarArr) {
        int i;
        this.zzf = 0;
        for (zzabk zzabkVar : zzabkVarArr) {
            if (zzabkVar != null) {
                int i2 = this.zzf;
                int i3 = zzabkVar.zza().zzc;
                if (i3 == 0) {
                    i = 144310272;
                } else if (i3 == 1) {
                    i = 13107200;
                } else if (i3 != 2) {
                    i = 131072;
                    if (i3 != 3 && i3 != 5 && i3 != 6) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    i = 131072000;
                }
                this.zzf = i2 + i;
            }
        }
        this.zza.zzf(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzc(zzqn zzqnVar) {
        zzo(true);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzd(zzqn zzqnVar) {
        zzo(true);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final zzabv zze(zzqn zzqnVar) {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final long zzf(zzqn zzqnVar) {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzg(zzqn zzqnVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzh(zzmf zzmfVar) {
        long j = zzmfVar.zze;
        boolean z = true;
        char c = j > this.zzc ? (char) 0 : j < this.zzb ? (char) 2 : (char) 1;
        int zzg = this.zza.zzg();
        int i = this.zzf;
        if (c != 2 && (c != 1 || !this.zzg || zzg >= i)) {
            z = false;
        }
        this.zzg = z;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzi(zzmf zzmfVar) {
        long j = zzmfVar.zzg ? this.zze : this.zzd;
        return j <= 0 || zzmfVar.zze >= j;
    }

    public final synchronized void zzk(int i) {
        this.zzb = i * 1000;
    }

    public final synchronized void zzl(int i) {
        this.zzc = i * 1000;
    }

    public final synchronized void zzm(int i) {
        this.zzd = i * 1000;
    }

    public final synchronized void zzn(int i) {
        this.zze = i * 1000;
    }

    public final void zzo(boolean z) {
        this.zzf = 0;
        this.zzg = false;
        if (z) {
            this.zza.zze();
        }
    }

    public zzckq(int i, int i2, long j, long j2) {
        this.zza = new zzacb(true, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE, 0);
        this.zzb = 15000000L;
        this.zzc = 30000000L;
        this.zzd = 2500000L;
        this.zze = 5000000L;
    }
}
