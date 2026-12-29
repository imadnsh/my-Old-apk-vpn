package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzarc implements zzaqp {
    private String zzf;
    private zzaia zzg;
    private boolean zzj;
    private int zzl;
    private int zzm;
    private int zzo;
    private int zzp;
    private int zzt;
    private boolean zzv;
    private final String zza = MimeTypes.VIDEO_MP2T;
    private int zze = 0;
    private final zzey zzb = new zzey(new byte[15], 2);
    private final zzet zzc = new zzet();
    private final zzey zzd = new zzey();
    private final zzard zzq = new zzard();
    private int zzr = C1848C.RATE_UNSET_INT;
    private int zzs = -1;
    private long zzu = -1;
    private boolean zzk = true;
    private boolean zzn = true;
    private double zzh = -9.223372036854776E18d;
    private double zzi = -9.223372036854776E18d;

    public zzarc(String str) {
    }

    private static final void zzg(zzey zzeyVar, zzey zzeyVar2, boolean z) {
        int zzg = zzeyVar.zzg();
        int min = Math.min(zzeyVar.zzd(), zzeyVar2.zzd());
        zzeyVar.zzm(zzeyVar2.zzi(), zzeyVar2.zzg(), min);
        zzeyVar2.zzk(min);
        if (z) {
            zzeyVar.zzh(zzg);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zze = 0;
        this.zzm = 0;
        this.zzb.zza(2);
        this.zzo = 0;
        this.zzp = 0;
        this.zzr = C1848C.RATE_UNSET_INT;
        this.zzs = -1;
        this.zzt = 0;
        this.zzu = -1L;
        this.zzv = false;
        this.zzj = false;
        this.zzn = true;
        this.zzk = true;
        this.zzh = -9.223372036854776E18d;
        this.zzi = -9.223372036854776E18d;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzasdVar.zzc();
        this.zzg = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzl = i;
        if (!this.zzk && (this.zzp != 0 || !this.zzn)) {
            this.zzj = true;
        }
        if (j != C1848C.TIME_UNSET) {
            double d = j;
            if (this.zzj) {
                this.zzi = d;
            } else {
                this.zzh = d;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) throws zzat {
        int i;
        this.zzg.getClass();
        while (zzeyVar.zzd() > 0) {
            int i2 = this.zze;
            int i3 = 0;
            if (i2 == 0) {
                int i4 = this.zzl;
                if ((i4 & 2) != 0) {
                    if ((i4 & 4) == 0) {
                        while (zzeyVar.zzd() > 0) {
                            int i5 = this.zzm << 8;
                            this.zzm = i5;
                            int zzs = i5 | zzeyVar.zzs();
                            this.zzm = zzs;
                            if ((zzs & 16777215) == 12583333) {
                                zzeyVar.zzh(zzeyVar.zzg() - 3);
                                this.zzm = 0;
                            }
                        }
                    }
                    this.zze = 1;
                    break;
                }
                zzeyVar.zzh(zzeyVar.zze());
            } else if (i2 != 1) {
                zzard zzardVar = this.zzq;
                int i6 = zzardVar.zza;
                if (i6 == 1 || i6 == 17) {
                    zzg(zzeyVar, this.zzd, true);
                }
                int min = Math.min(zzeyVar.zzd(), zzardVar.zzc - this.zzo);
                this.zzg.zzc(zzeyVar, min);
                int i7 = this.zzo + min;
                this.zzo = i7;
                if (i7 == zzardVar.zzc) {
                    int i8 = zzardVar.zza;
                    if (i8 == 1) {
                        byte[] zzi = this.zzd.zzi();
                        zzare zzb = zzarf.zzb(new zzet(zzi, zzi.length));
                        this.zzr = zzb.zzb;
                        this.zzs = zzb.zzc;
                        long j = this.zzu;
                        long j2 = zzardVar.zzb;
                        if (j != j2) {
                            this.zzu = j2;
                            int i9 = zzb.zza;
                            String concat = i9 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i9))) : "mhm1";
                            byte[] bArr = zzb.zzd;
                            zzgzb zzgzbVar = null;
                            if (bArr != null && bArr.length > 0) {
                                zzgzbVar = zzgzb.zzk(zzfq.zzb, bArr);
                            }
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzf);
                            zztVar.zzn(this.zza);
                            zztVar.zzo(MimeTypes.AUDIO_MPEGH_MHM1);
                            zztVar.zzJ(this.zzr);
                            zztVar.zzk(concat);
                            zztVar.zzr(zzgzbVar);
                            this.zzg.zzD(zztVar.zzQ());
                        }
                        this.zzv = true;
                    } else if (i8 == 17) {
                        byte[] zzi2 = this.zzd.zzi();
                        zzet zzetVar = new zzet(zzi2, zzi2.length);
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(2);
                            i3 = zzetVar.zzj(13);
                        }
                        this.zzt = i3;
                    } else if (i8 == 2) {
                        if (this.zzv) {
                            this.zzk = false;
                            i = 1;
                        } else {
                            i = 0;
                        }
                        int i10 = this.zzs - this.zzt;
                        double d = this.zzr;
                        long round = Math.round(this.zzh);
                        if (this.zzj) {
                            this.zzj = false;
                            this.zzh = this.zzi;
                        } else {
                            this.zzh += (i10 * 1000000.0d) / d;
                        }
                        this.zzg.zze(round, i, this.zzp, 0, null);
                        this.zzv = false;
                        this.zzt = 0;
                        this.zzp = 0;
                    }
                    this.zze = 1;
                }
            } else {
                zzey zzeyVar2 = this.zzb;
                zzg(zzeyVar, zzeyVar2, false);
                if (zzeyVar2.zzd() == 0) {
                    zzet zzetVar2 = this.zzc;
                    int zze = zzeyVar2.zze();
                    zzetVar2.zzb(zzeyVar2.zzi(), zze);
                    zzard zzardVar2 = this.zzq;
                    if (zzarf.zza(zzetVar2, zzardVar2)) {
                        this.zzo = 0;
                        this.zzp = zzardVar2.zzc + zze + this.zzp;
                        zzeyVar2.zzh(0);
                        this.zzg.zzc(zzeyVar2, zzeyVar2.zze());
                        zzeyVar2.zza(2);
                        this.zzd.zza(zzardVar2.zzc);
                        this.zzn = true;
                        this.zze = 2;
                    } else if (zzeyVar2.zze() < 15) {
                        zzeyVar2.zzf(zzeyVar2.zze() + 1);
                    }
                }
                this.zzn = false;
            }
        }
    }
}
