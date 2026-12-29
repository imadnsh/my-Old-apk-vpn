package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaql implements zzaqp {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzaia zzi;
    private zzaia zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzaia zzw;
    private long zzx;
    private final zzet zzc = new zzet(new byte[7], 7);
    private final zzey zzd = new zzey(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = C1848C.TIME_UNSET;
    private long zzv = C1848C.TIME_UNSET;

    public zzaql(boolean z, String str, int i, String str2) {
        this.zzb = z;
        this.zze = str;
        this.zzf = i;
        this.zzg = str2;
        zzi();
    }

    public static boolean zze(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzi();
    }

    private final boolean zzh(zzey zzeyVar, byte[] bArr, int i) {
        int min = Math.min(zzeyVar.zzd(), i - this.zzl);
        zzeyVar.zzm(bArr, this.zzl, min);
        int i2 = this.zzl + min;
        this.zzl = i2;
        return i2 == i;
    }

    private final void zzi() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzj(zzaia zzaiaVar, long j, int i, int i2) {
        this.zzk = 4;
        this.zzl = i;
        this.zzw = zzaiaVar;
        this.zzx = j;
        this.zzu = i2;
    }

    private final void zzk() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private static final boolean zzl(zzey zzeyVar, byte[] bArr, int i) {
        if (zzeyVar.zzd() < i) {
            return false;
        }
        zzeyVar.zzm(bArr, 0, i);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzv = C1848C.TIME_UNSET;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzh = zzasdVar.zzc();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 1);
        this.zzi = zzt;
        this.zzw = zzt;
        if (!this.zzb) {
            this.zzj = new zzagl();
            return;
        }
        zzasdVar.zza();
        zzaia zzt2 = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzj = zzt2;
        zzt zztVar = new zzt();
        zztVar.zza(zzasdVar.zzc());
        zztVar.zzn(this.zzg);
        zztVar.zzo(MimeTypes.APPLICATION_ID3);
        zzt2.zzD(zztVar.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        this.zzv = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) throws zzat {
        int i;
        byte b;
        char c;
        int i2;
        int i3;
        boolean z;
        int i4;
        this.zzi.getClass();
        String str = zzfq.zza;
        while (zzeyVar.zzd() > 0) {
            int i5 = this.zzk;
            char c2 = 7;
            int i6 = 3;
            int i7 = 2;
            if (i5 == 0) {
                byte[] zzi = zzeyVar.zzi();
                int zzg = zzeyVar.zzg();
                int zze = zzeyVar.zze();
                while (true) {
                    if (zzg >= zze) {
                        zzeyVar.zzh(zzg);
                        break;
                    }
                    i = zzg + 1;
                    b = zzi[zzg];
                    int i8 = b & 255;
                    int i9 = i6;
                    if (this.zzm != 512 || !zze((((byte) i8) & 255) | 65280)) {
                        c = c2;
                    } else {
                        if (this.zzo) {
                            break;
                        }
                        int i10 = zzg - 1;
                        zzeyVar.zzh(zzg);
                        zzet zzetVar = this.zzc;
                        if (zzl(zzeyVar, zzetVar.zza, 1)) {
                            zzetVar.zzf(4);
                            int zzj = zzetVar.zzj(1);
                            int i11 = this.zzp;
                            if (i11 == -1 || zzj == i11) {
                                if (this.zzq != -1) {
                                    if (!zzl(zzeyVar, zzetVar.zza, 1)) {
                                        break;
                                    }
                                    zzetVar.zzf(i7);
                                    if (zzetVar.zzj(4) == this.zzq) {
                                        zzeyVar.zzh(zzg + 1);
                                    }
                                }
                                if (!zzl(zzeyVar, zzetVar.zza, 4)) {
                                    break;
                                }
                                zzetVar.zzf(14);
                                int zzj2 = zzetVar.zzj(13);
                                c = 7;
                                if (zzj2 >= 7) {
                                    byte[] zzi2 = zzeyVar.zzi();
                                    int zze2 = zzeyVar.zze();
                                    int i12 = i10 + zzj2;
                                    if (i12 < zze2) {
                                        byte b2 = zzi2[i12];
                                        if (b2 != -1) {
                                            if (b2 == 73) {
                                                int i13 = i12 + 1;
                                                if (i13 == zze2) {
                                                    break;
                                                }
                                                if (zzi2[i13] == 68) {
                                                    int i14 = i12 + 2;
                                                    if (i14 == zze2) {
                                                        break;
                                                    } else if (zzi2[i14] == 51) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i15 = i12 + 1;
                                            if (i15 == zze2) {
                                                break;
                                            }
                                            byte b3 = zzi2[i15];
                                            if (zze((b3 & 255) | 65280) && ((b3 & 8) >> 3) == zzj) {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                        c = 7;
                    }
                    int i16 = this.zzm;
                    int i17 = i16 | i8;
                    if (i17 == 329) {
                        i2 = i9;
                        i3 = 2;
                        z = false;
                        i4 = 768;
                    } else if (i17 == 511) {
                        i2 = i9;
                        i3 = 2;
                        z = false;
                        i4 = 512;
                    } else if (i17 == 836) {
                        i2 = i9;
                        i3 = 2;
                        z = false;
                        i4 = 1024;
                    } else {
                        if (i17 == 1075) {
                            this.zzk = 2;
                            this.zzl = i9;
                            this.zzu = 0;
                            this.zzd.zzh(0);
                            zzeyVar.zzh(i);
                            break;
                        }
                        if (i16 != 256) {
                            this.zzm = 256;
                            c2 = c;
                            i6 = i9;
                            i7 = 2;
                        } else {
                            i2 = i9;
                            i3 = 2;
                            z = false;
                            zzg = i;
                            i6 = i2;
                            c2 = c;
                            i7 = i3;
                        }
                    }
                    this.zzm = i4;
                    zzg = i;
                    i6 = i2;
                    c2 = c;
                    i7 = i3;
                }
                this.zzr = (b & 8) >> 3;
                this.zzn = 1 == ((b & 1) ^ 1);
                if (this.zzo) {
                    zzk();
                } else {
                    this.zzk = 1;
                    this.zzl = 0;
                }
                zzeyVar.zzh(i);
            } else if (i5 != 1) {
                if (i5 == 2) {
                    zzey zzeyVar2 = this.zzd;
                    if (zzh(zzeyVar, zzeyVar2.zzi(), 10)) {
                        this.zzj.zzc(zzeyVar2, 10);
                        zzeyVar2.zzh(6);
                        zzj(this.zzj, 0L, 10, zzeyVar2.zzG() + 10);
                    }
                } else if (i5 != 3) {
                    int min = Math.min(zzeyVar.zzd(), this.zzu - this.zzl);
                    this.zzw.zzc(zzeyVar, min);
                    int i18 = this.zzl + min;
                    this.zzl = i18;
                    if (i18 == this.zzu) {
                        zzgvz.zzh(this.zzv != C1848C.TIME_UNSET);
                        this.zzw.zze(this.zzv, 1, this.zzu, 0, null);
                        this.zzv += this.zzx;
                        zzi();
                    }
                } else {
                    int i19 = true != this.zzn ? 5 : 7;
                    zzet zzetVar2 = this.zzc;
                    if (zzh(zzeyVar, zzetVar2.zza, i19)) {
                        zzetVar2.zzf(0);
                        if (this.zzs) {
                            zzetVar2.zzh(10);
                        } else {
                            int zzj3 = zzetVar2.zzj(2) + 1;
                            if (zzj3 != 2) {
                                StringBuilder sb = new StringBuilder(String.valueOf(zzj3).length() + 50);
                                sb.append("Detected audio object type: ");
                                sb.append(zzj3);
                                sb.append(", but assuming AAC LC.");
                                zzeh.zzc("AdtsReader", sb.toString());
                            }
                            zzetVar2.zzh(5);
                            int zzj4 = zzetVar2.zzj(3);
                            int i20 = this.zzq;
                            byte[] bArr = {(byte) (((i20 >> 1) & 7) | 16), (byte) (((zzj4 << 3) & 120) | ((i20 << 7) & 128))};
                            zzafl zza2 = zzafm.zza(bArr);
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzh);
                            zztVar.zzn(this.zzg);
                            zztVar.zzo(MimeTypes.AUDIO_AAC);
                            zztVar.zzk(zza2.zzc);
                            zztVar.zzH(zza2.zzb);
                            zztVar.zzJ(zza2.zza);
                            zztVar.zzr(Collections.singletonList(bArr));
                            zztVar.zze(this.zze);
                            zztVar.zzg(this.zzf);
                            zzv zzQ = zztVar.zzQ();
                            this.zzt = 1024000000 / zzQ.zzK;
                            this.zzi.zzD(zzQ);
                            this.zzs = true;
                        }
                        zzetVar2.zzh(4);
                        int zzj5 = zzetVar2.zzj(13);
                        int i21 = zzj5 - 7;
                        if (this.zzn) {
                            i21 = zzj5 - 9;
                        }
                        zzj(this.zzi, this.zzt, 0, i21);
                    }
                }
            } else if (zzeyVar.zzd() != 0) {
                zzet zzetVar3 = this.zzc;
                zzetVar3.zza[0] = zzeyVar.zzi()[zzeyVar.zzg()];
                zzetVar3.zzf(2);
                int zzj6 = zzetVar3.zzj(4);
                int i22 = this.zzq;
                if (i22 == -1 || zzj6 == i22) {
                    if (!this.zzo) {
                        this.zzo = true;
                        this.zzp = this.zzr;
                        this.zzq = zzj6;
                    }
                    zzk();
                } else {
                    zzg();
                }
            }
        }
    }
}
