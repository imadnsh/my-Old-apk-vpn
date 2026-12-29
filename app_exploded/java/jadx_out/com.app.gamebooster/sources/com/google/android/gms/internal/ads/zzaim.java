package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzaim {
    private final zzail zza;
    private final zzaia zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;
    private final boolean zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long[] zzn;
    private int[] zzo;

    public zzaim(int i, zzail zzailVar, zzaia zzaiaVar, boolean z) {
        this.zza = zzailVar;
        this.zzf = z;
        int zzc = zzailVar.zzc();
        boolean z2 = true;
        if (zzc != 1) {
            if (zzc == 2) {
                zzc = 2;
            } else {
                z2 = false;
            }
        }
        zzgvz.zza(z2);
        int i2 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.zzc = (zzc == 2 ? 1667497984 : 1651965952) | i2;
        this.zze = zzailVar.zzd();
        this.zzb = zzaiaVar;
        this.zzd = zzc == 2 ? i2 | 1650720768 : -1;
        this.zzm = -1L;
        this.zzn = new long[512];
        this.zzo = new int[512];
        this.zzg = zzailVar.zzd;
    }

    private final long zzh(int i) {
        return (this.zze * i) / this.zzg;
    }

    private final zzahs zzi(int i) {
        return new zzahs(this.zzo[i] * zzh(1), this.zzn[i]);
    }

    public final void zza(long j, boolean z) {
        if (this.zzm == -1) {
            this.zzm = j;
        }
        if (z || this.zzf) {
            if (this.zzl == this.zzo.length) {
                long[] jArr = this.zzn;
                this.zzn = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.zzo;
                this.zzo = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.zzn;
            int i = this.zzl;
            jArr2[i] = j;
            this.zzo[i] = this.zzk;
            this.zzl = i + 1;
        }
        this.zzk++;
    }

    public final void zzb() {
        int i;
        this.zzn = Arrays.copyOf(this.zzn, this.zzl);
        this.zzo = Arrays.copyOf(this.zzo, this.zzl);
        if (!this.zzf || this.zza.zzf == 0 || (i = this.zzl) <= 0) {
            return;
        }
        this.zzg = i;
    }

    public final boolean zzc(int i) {
        return this.zzc == i || this.zzd == i;
    }

    public final void zzd(int i) {
        this.zzh = i;
        this.zzi = i;
    }

    public final boolean zze(zzagp zzagpVar) throws IOException {
        int i = this.zzi;
        zzaia zzaiaVar = this.zzb;
        int zza = i - zzaiaVar.zza(zzagpVar, i, false);
        this.zzi = zza;
        boolean z = zza == 0;
        if (z) {
            if (this.zzh > 0) {
                zzaiaVar.zze(zzh(this.zzj), (this.zzf || Arrays.binarySearch(this.zzo, this.zzj) >= 0) ? 1 : 0, this.zzh, 0, null);
            }
            this.zzj++;
        }
        return z;
    }

    public final void zzf(long j) {
        if (this.zzl == 0) {
            this.zzj = 0;
        } else {
            this.zzj = this.zzo[zzfq.zzo(this.zzn, j, true, true)];
        }
    }

    public final zzahp zzg(long j) {
        if (this.zzl == 0) {
            zzahs zzahsVar = new zzahs(0L, this.zzm);
            return new zzahp(zzahsVar, zzahsVar);
        }
        int zzh = (int) (j / zzh(1));
        int zzn = zzfq.zzn(this.zzo, zzh, true, true);
        if (this.zzo[zzn] == zzh) {
            zzahs zzi = zzi(zzn);
            return new zzahp(zzi, zzi);
        }
        zzahs zzi2 = zzi(zzn);
        int i = zzn + 1;
        return i < this.zzn.length ? new zzahp(zzi2, zzi(i)) : new zzahp(zzi2, zzi2);
    }
}
