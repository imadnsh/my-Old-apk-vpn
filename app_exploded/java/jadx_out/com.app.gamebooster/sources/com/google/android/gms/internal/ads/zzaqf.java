package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqf implements zzaqp {
    private final zzet zza;
    private final zzey zzb;
    private final String zzc;
    private final int zzd;
    private final String zze;
    private String zzf;
    private zzaia zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private long zzk;
    private zzv zzl;
    private int zzm;
    private long zzn;

    public zzaqf(String str, int i, String str2) {
        zzet zzetVar = new zzet(new byte[128], 128);
        this.zza = zzetVar;
        this.zzb = new zzey(zzetVar.zza);
        this.zzh = 0;
        this.zzn = C1848C.TIME_UNSET;
        this.zzc = str;
        this.zzd = i;
        this.zze = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = false;
        this.zzn = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzasdVar.zzc();
        this.zzg = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzn = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzg.getClass();
        while (zzeyVar.zzd() > 0) {
            int i = this.zzh;
            if (i == 0) {
                while (true) {
                    if (zzeyVar.zzd() <= 0) {
                        break;
                    }
                    if (this.zzj) {
                        int zzs = zzeyVar.zzs();
                        if (zzs == 119) {
                            this.zzj = false;
                            this.zzh = 1;
                            zzey zzeyVar2 = this.zzb;
                            zzeyVar2.zzi()[0] = 11;
                            zzeyVar2.zzi()[1] = 119;
                            this.zzi = 2;
                            break;
                        }
                        this.zzj = zzs == 11;
                    } else {
                        this.zzj = zzeyVar.zzs() == 11;
                    }
                }
            } else if (i != 1) {
                int min = Math.min(zzeyVar.zzd(), this.zzm - this.zzi);
                this.zzg.zzc(zzeyVar, min);
                int i2 = this.zzi + min;
                this.zzi = i2;
                if (i2 == this.zzm) {
                    zzgvz.zzh(this.zzn != C1848C.TIME_UNSET);
                    this.zzg.zze(this.zzn, 1, this.zzm, 0, null);
                    this.zzn += this.zzk;
                    this.zzh = 0;
                }
            } else {
                zzey zzeyVar3 = this.zzb;
                byte[] zzi = zzeyVar3.zzi();
                int min2 = Math.min(zzeyVar.zzd(), 128 - this.zzi);
                zzeyVar.zzm(zzi, this.zzi, min2);
                int i3 = this.zzi + min2;
                this.zzi = i3;
                if (i3 == 128) {
                    zzet zzetVar = this.zza;
                    zzetVar.zzf(0);
                    zzafn zzc = zzafo.zzc(zzetVar);
                    zzv zzvVar = this.zzl;
                    if (zzvVar == null || zzc.zzc != zzvVar.zzI || zzc.zzb != zzvVar.zzK || !Objects.equals(zzc.zza, zzvVar.zzp)) {
                        zzt zztVar = new zzt();
                        zztVar.zza(this.zzf);
                        zztVar.zzn(this.zze);
                        String str = zzc.zza;
                        zztVar.zzo(str);
                        zztVar.zzH(zzc.zzc);
                        zztVar.zzJ(zzc.zzb);
                        zztVar.zze(this.zzc);
                        zztVar.zzg(this.zzd);
                        int i4 = zzc.zzf;
                        zztVar.zzj(i4);
                        if (MimeTypes.AUDIO_AC3.equals(str)) {
                            zztVar.zzi(i4);
                        }
                        zzv zzQ = zztVar.zzQ();
                        this.zzl = zzQ;
                        this.zzg.zzD(zzQ);
                    }
                    this.zzm = zzc.zzd;
                    this.zzk = (zzc.zze * C1848C.MICROS_PER_SECOND) / this.zzl.zzK;
                    zzeyVar3.zzh(0);
                    this.zzg.zzc(zzeyVar3, 128);
                    this.zzh = 2;
                }
            }
        }
    }
}
