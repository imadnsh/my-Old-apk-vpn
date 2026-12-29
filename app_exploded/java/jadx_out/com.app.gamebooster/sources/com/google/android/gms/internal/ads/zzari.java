package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzari implements zzase {
    private final zzaqp zza;
    private final zzet zzb = new zzet(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzfn zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzari(zzaqp zzaqpVar) {
        this.zza = zzaqpVar;
    }

    private final void zze(int i) {
        this.zzc = i;
        this.zzd = 0;
    }

    private final boolean zzf(zzey zzeyVar, byte[] bArr, int i) {
        int min = Math.min(zzeyVar.zzd(), i - this.zzd);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            zzeyVar.zzk(min);
        } else {
            zzeyVar.zzm(bArr, this.zzd, min);
        }
        int i2 = this.zzd + min;
        this.zzd = i2;
        return i2 == i;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zze = zzfnVar;
        this.zza.zzb(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzb() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzc(zzey zzeyVar, int i) throws zzat {
        int i2;
        int i3;
        long j;
        long j2;
        this.zze.getClass();
        int i4 = -1;
        int i5 = 2;
        if ((i & 1) != 0) {
            int i6 = this.zzc;
            if (i6 != 0 && i6 != 1) {
                if (i6 != 2) {
                    int i7 = this.zzj;
                    if (i7 != -1) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 48);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i7);
                        sb.append(" more bytes");
                        zzeh.zzc("PesReader", sb.toString());
                    }
                    this.zza.zzf();
                } else {
                    zzeh.zzc("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (zzeyVar.zze() == 0) {
                this.zza.zzm();
            }
            zze(1);
        }
        int i8 = i;
        while (zzeyVar.zzd() > 0) {
            int i9 = this.zzc;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != i5) {
                        int zzd = zzeyVar.zzd();
                        int i10 = this.zzj;
                        int i11 = i10 != i4 ? zzd - i10 : 0;
                        if (i11 > 0) {
                            zzd -= i11;
                            zzeyVar.zzf(zzeyVar.zzg() + zzd);
                        }
                        zzaqp zzaqpVar = this.zza;
                        zzaqpVar.zzd(zzeyVar);
                        int i12 = this.zzj;
                        if (i12 != i4) {
                            int i13 = i12 - zzd;
                            this.zzj = i13;
                            if (i13 == 0) {
                                zzaqpVar.zzf();
                                zze(1);
                            }
                        }
                    } else {
                        int min = Math.min(10, this.zzi);
                        zzet zzetVar = this.zzb;
                        if (zzf(zzeyVar, zzetVar.zza, min) && zzf(zzeyVar, null, this.zzi)) {
                            zzetVar.zzf(0);
                            if (this.zzf) {
                                zzetVar.zzh(4);
                                long zzj = zzetVar.zzj(3);
                                zzetVar.zzh(1);
                                int zzj2 = zzetVar.zzj(15) << 15;
                                zzetVar.zzh(1);
                                long zzj3 = zzetVar.zzj(15);
                                zzetVar.zzh(1);
                                if (this.zzh || !this.zzg) {
                                    j2 = zzj;
                                } else {
                                    zzetVar.zzh(4);
                                    j2 = zzj;
                                    zzetVar.zzh(1);
                                    int zzj4 = zzetVar.zzj(15) << 15;
                                    zzetVar.zzh(1);
                                    long zzj5 = zzetVar.zzj(15);
                                    zzetVar.zzh(1);
                                    this.zze.zze((zzetVar.zzj(3) << 30) | zzj4 | zzj5);
                                    this.zzh = true;
                                }
                                j = this.zze.zze(zzj3 | (j2 << 30) | zzj2);
                            } else {
                                j = C1848C.TIME_UNSET;
                            }
                            i8 |= true != this.zzk ? 0 : 4;
                            this.zza.zzc(j, i8);
                            zze(3);
                            i4 = -1;
                            i5 = 2;
                        }
                    }
                    i2 = i5;
                } else {
                    zzet zzetVar2 = this.zzb;
                    if (zzf(zzeyVar, zzetVar2.zza, 9)) {
                        zzetVar2.zzf(0);
                        int zzj6 = zzetVar2.zzj(24);
                        if (zzj6 != 1) {
                            MA2.m4669r(new StringBuilder(String.valueOf(zzj6).length() + 30), "Unexpected start code prefix: ", zzj6, "PesReader");
                            i4 = -1;
                            this.zzj = -1;
                            i3 = 0;
                            i2 = 2;
                        } else {
                            zzetVar2.zzh(8);
                            int zzj7 = zzetVar2.zzj(16);
                            zzetVar2.zzh(5);
                            this.zzk = zzetVar2.zzi();
                            i2 = 2;
                            zzetVar2.zzh(2);
                            this.zzf = zzetVar2.zzi();
                            this.zzg = zzetVar2.zzi();
                            zzetVar2.zzh(6);
                            int zzj8 = zzetVar2.zzj(8);
                            this.zzi = zzj8;
                            if (zzj7 == 0) {
                                this.zzj = -1;
                                i4 = -1;
                            } else {
                                int i14 = (zzj7 - 3) - zzj8;
                                this.zzj = i14;
                                if (i14 < 0) {
                                    MA2.m4669r(new StringBuilder(String.valueOf(i14).length() + 36), "Found negative packet payload size: ", i14, "PesReader");
                                    i4 = -1;
                                    this.zzj = -1;
                                } else {
                                    i4 = -1;
                                }
                            }
                            i3 = 2;
                        }
                        zze(i3);
                    } else {
                        i4 = -1;
                        i2 = 2;
                    }
                }
            } else {
                i2 = i5;
                zzeyVar.zzk(zzeyVar.zzd());
            }
            i5 = i2;
        }
    }

    public final boolean zzd(boolean z) {
        int i = this.zzc;
        if (i == 3) {
            if (this.zzj != -1) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        return true;
    }
}
