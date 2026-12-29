package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzarb implements zzaqp {
    private final zzey zza;
    private final zzahl zzb;
    private final String zzc;
    private final int zzd;
    private final String zze;
    private zzaia zzf;
    private String zzg;
    private int zzh = 0;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzarb(String str, int i, String str2) {
        zzey zzeyVar = new zzey(4);
        this.zza = zzeyVar;
        zzeyVar.zzi()[0] = -1;
        this.zzb = new zzahl();
        this.zzn = C1848C.TIME_UNSET;
        this.zzc = str;
        this.zzd = i;
        this.zze = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzk = false;
        this.zzn = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzg = zzasdVar.zzc();
        this.zzf = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzn = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzf.getClass();
        while (zzeyVar.zzd() > 0) {
            int i = this.zzh;
            if (i == 0) {
                byte[] zzi = zzeyVar.zzi();
                int zzg = zzeyVar.zzg();
                int zze = zzeyVar.zze();
                while (true) {
                    if (zzg >= zze) {
                        zzeyVar.zzh(zze);
                        break;
                    }
                    int i2 = zzg + 1;
                    byte b = zzi[zzg];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.zzk && (b & 224) == 224;
                    this.zzk = z;
                    if (z2) {
                        zzeyVar.zzh(i2);
                        this.zzk = false;
                        this.zza.zzi()[1] = zzi[zzg];
                        this.zzi = 2;
                        this.zzh = 1;
                        break;
                    }
                    zzg = i2;
                }
            } else if (i != 1) {
                int min = Math.min(zzeyVar.zzd(), this.zzm - this.zzi);
                this.zzf.zzc(zzeyVar, min);
                int i3 = this.zzi + min;
                this.zzi = i3;
                if (i3 >= this.zzm) {
                    zzgvz.zzh(this.zzn != C1848C.TIME_UNSET);
                    this.zzf.zze(this.zzn, 1, this.zzm, 0, null);
                    this.zzn += this.zzl;
                    this.zzi = 0;
                    this.zzh = 0;
                }
            } else {
                int min2 = Math.min(zzeyVar.zzd(), 4 - this.zzi);
                zzey zzeyVar2 = this.zza;
                zzeyVar.zzm(zzeyVar2.zzi(), this.zzi, min2);
                int i4 = this.zzi + min2;
                this.zzi = i4;
                if (i4 >= 4) {
                    zzeyVar2.zzh(0);
                    zzahl zzahlVar = this.zzb;
                    if (zzahlVar.zza(zzeyVar2.zzB())) {
                        this.zzm = zzahlVar.zzc;
                        if (!this.zzj) {
                            this.zzl = (zzahlVar.zzg * C1848C.MICROS_PER_SECOND) / zzahlVar.zzd;
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzg);
                            zztVar.zzn(this.zze);
                            zztVar.zzo(zzahlVar.zzb);
                            zztVar.zzp(4096);
                            zztVar.zzH(zzahlVar.zze);
                            zztVar.zzJ(zzahlVar.zzd);
                            zztVar.zze(this.zzc);
                            zztVar.zzg(this.zzd);
                            this.zzf.zzD(zztVar.zzQ());
                            this.zzj = true;
                        }
                        zzeyVar2.zzh(0);
                        this.zzf.zzc(zzeyVar2, 4);
                        this.zzh = 2;
                    } else {
                        this.zzi = 0;
                        this.zzh = 1;
                    }
                }
            }
        }
    }
}
