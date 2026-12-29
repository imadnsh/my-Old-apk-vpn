package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaiw implements zzago {
    private final byte[] zza;
    private final zzey zzb;
    private final zzagv zzc;
    private zzagr zzd;
    private zzaia zze;
    private int zzf;
    private zzap zzg;
    private zzahb zzh;
    private int zzi;
    private int zzj;
    private zzaiu zzk;
    private int zzl;
    private long zzm;

    public zzaiw() {
        throw null;
    }

    private final long zzh(zzey zzeyVar, boolean z) {
        boolean z2;
        this.zzh.getClass();
        int zzg = zzeyVar.zzg();
        while (zzg <= zzeyVar.zze() - 16) {
            zzeyVar.zzh(zzg);
            zzahb zzahbVar = this.zzh;
            int i = this.zzj;
            zzagv zzagvVar = this.zzc;
            if (zzagw.zza(zzeyVar, zzahbVar, i, zzagvVar)) {
                zzeyVar.zzh(zzg);
                return zzagvVar.zza;
            }
            zzg++;
        }
        if (!z) {
            zzeyVar.zzh(zzg);
            return -1L;
        }
        while (zzg <= zzeyVar.zze() - this.zzi) {
            zzeyVar.zzh(zzg);
            try {
                z2 = zzagw.zza(zzeyVar, this.zzh, this.zzj, this.zzc);
            } catch (IndexOutOfBoundsException unused) {
                z2 = false;
            }
            if (zzeyVar.zzg() <= zzeyVar.zze() && z2) {
                zzeyVar.zzh(zzg);
                return this.zzc.zza;
            }
            zzg++;
        }
        zzeyVar.zzh(zzeyVar.zze());
        return -1L;
    }

    private final void zzi() {
        long j = this.zzm * C1848C.MICROS_PER_SECOND;
        zzahb zzahbVar = this.zzh;
        String str = zzfq.zza;
        this.zze.zze(j / zzahbVar.zze, 1, this.zzl, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzagy.zza(zzagpVar, false, false);
        zzey zzeyVar = new zzey(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == 1716281667;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzd = zzagrVar;
        this.zze = zzagrVar.zzt(0, 1);
        zzagrVar.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean zzb;
        zzahb zzahbVar;
        zzahr zzahqVar;
        boolean z;
        int i = this.zzf;
        if (i == 0) {
            zzagpVar.zzl();
            long zzm = zzagpVar.zzm();
            zzap zza = zzagy.zza(zzagpVar, true, false);
            zzagpVar.zzf((int) (zzagpVar.zzm() - zzm));
            this.zzg = zza;
            this.zzf = 1;
            return 0;
        }
        if (i == 1) {
            zzagpVar.zzi(this.zza, 0, 42);
            zzagpVar.zzl();
            this.zzf = 2;
            return 0;
        }
        if (i == 2) {
            zzey zzeyVar = new zzey(4);
            zzagpVar.zzc(zzeyVar.zzi(), 0, 4);
            if (zzeyVar.zzz() != 1716281667) {
                throw zzat.zzb("Failed to read FLAC stream marker.", null);
            }
            this.zzf = 3;
            return 0;
        }
        if (i == 3) {
            zzagx zzagxVar = new zzagx(this.zzh);
            do {
                zzb = zzagy.zzb(zzagpVar, zzagxVar, false);
                zzahbVar = zzagxVar.zza;
                String str = zzfq.zza;
                this.zzh = zzahbVar;
            } while (!zzb);
            zzahbVar.getClass();
            this.zzi = Math.max(zzahbVar.zzc, 6);
            zzv zzc = this.zzh.zzc(this.zza, this.zzg);
            zzaia zzaiaVar = this.zze;
            zzt zza2 = zzc.zza();
            zza2.zzn(MimeTypes.AUDIO_FLAC);
            zzaiaVar.zzD(zza2.zzQ());
            this.zze.zzU(this.zzh.zza());
            this.zzf = 4;
            return 0;
        }
        if (i == 4) {
            zzagpVar.zzl();
            zzey zzeyVar2 = new zzey(2);
            zzagpVar.zzi(zzeyVar2.zzi(), 0, 2);
            int zzt = zzeyVar2.zzt();
            if ((zzt >> 2) != 16382) {
                zzagpVar.zzl();
                throw zzat.zzb("First frame does not start with sync code.", null);
            }
            zzagpVar.zzl();
            this.zzj = zzt;
            zzagr zzagrVar = this.zzd;
            String str2 = zzfq.zza;
            long zzn = zzagpVar.zzn();
            long zzo = zzagpVar.zzo();
            zzahb zzahbVar2 = this.zzh;
            zzahbVar2.getClass();
            zzaha zzahaVar = zzahbVar2.zzk;
            if (zzahaVar != null && zzahaVar.zza.length > 0) {
                zzahqVar = new zzagz(zzahbVar2, zzn);
            } else if (zzo == -1 || zzahbVar2.zzj <= 0) {
                zzahqVar = new zzahq(zzahbVar2.zza(), 0L);
            } else {
                zzaiu zzaiuVar = new zzaiu(zzahbVar2, this.zzj, zzn, zzo);
                this.zzk = zzaiuVar;
                zzahqVar = zzaiuVar.zza();
            }
            zzagrVar.zzx(zzahqVar);
            this.zzf = 5;
            return 0;
        }
        this.zze.getClass();
        zzahb zzahbVar3 = this.zzh;
        zzahbVar3.getClass();
        zzaiu zzaiuVar2 = this.zzk;
        if (zzaiuVar2 != null && zzaiuVar2.zzc()) {
            return zzaiuVar2.zzd(zzagpVar, zzahoVar);
        }
        if (this.zzm == -1) {
            this.zzm = zzagw.zzb(zzagpVar, zzahbVar3);
            return 0;
        }
        zzey zzeyVar3 = this.zzb;
        int zze = zzeyVar3.zze();
        if (zze < 32768) {
            int zza3 = zzagpVar.zza(zzeyVar3.zzi(), zze, 32768 - zze);
            z = zza3 == -1;
            if (!z) {
                zzeyVar3.zzf(zze + zza3);
            } else if (zzeyVar3.zzd() == 0) {
                zzi();
                return -1;
            }
        } else {
            z = false;
        }
        int zzg = zzeyVar3.zzg();
        int i2 = this.zzl;
        int i3 = this.zzi;
        if (i2 < i3) {
            zzeyVar3.zzk(Math.min(i3 - i2, zzeyVar3.zzd()));
        }
        long zzh = zzh(zzeyVar3, z);
        int zzg2 = zzeyVar3.zzg() - zzg;
        zzeyVar3.zzh(zzg);
        this.zze.zzc(zzeyVar3, zzg2);
        this.zzl += zzg2;
        if (zzh != -1) {
            zzi();
            this.zzl = 0;
            this.zzm = zzh;
        }
        int length = zzeyVar3.zzi().length - zzeyVar3.zze();
        if (zzeyVar3.zzd() >= 16 || length >= 16) {
            return 0;
        }
        int zzd = zzeyVar3.zzd();
        System.arraycopy(zzeyVar3.zzi(), zzeyVar3.zzg(), zzeyVar3.zzi(), 0, zzd);
        zzeyVar3.zzh(0);
        zzeyVar3.zzf(zzd);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzf = 0;
        } else {
            zzaiu zzaiuVar = this.zzk;
            if (zzaiuVar != null) {
                zzaiuVar.zzb(j2);
            }
        }
        this.zzm = j2 != 0 ? -1L : 0L;
        this.zzl = 0;
        this.zzb.zza(0);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzaiw(int i) {
        this.zza = new byte[42];
        this.zzb = new zzey(new byte[32768], 0);
        this.zzc = new zzagv();
        this.zzf = 0;
    }
}
