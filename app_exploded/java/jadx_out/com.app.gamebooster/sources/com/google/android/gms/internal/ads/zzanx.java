package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzanx extends zzanv {
    private zzanw zza;
    private int zzb;
    private boolean zzc;
    private zzhk zzd;
    private zzhi zze;

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        if ((zzeyVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        zzanw zzanwVar = this.zza;
        zzanwVar.getClass();
        byte b = zzeyVar.zzi()[0];
        zzhk zzhkVar = zzanwVar.zza;
        zzhj[] zzhjVarArr = zzanwVar.zzd;
        int i = zzhjVarArr[(b >> 1) & (255 >>> (8 - zzhl.zza(zzhjVarArr.length + (-1))))].zza ? zzhkVar.zzf : zzhkVar.zze;
        int i2 = this.zzc ? (this.zzb + i) / 4 : 0;
        if (zzeyVar.zzj() < zzeyVar.zze() + 4) {
            byte[] copyOf = Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze() + 4);
            zzeyVar.zzb(copyOf, copyOf.length);
        } else {
            zzeyVar.zzf(zzeyVar.zze() + 4);
        }
        long j = i2;
        byte[] zzi = zzeyVar.zzi();
        zzi[zzeyVar.zze() - 4] = (byte) (j & 255);
        zzi[zzeyVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        zzi[zzeyVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        zzi[zzeyVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws IOException {
        zzanw zzanwVar;
        int i;
        int i2;
        int i3;
        int i4;
        long j2;
        if (this.zza != null) {
            zzantVar.zza.getClass();
            return false;
        }
        zzhk zzhkVar = this.zzd;
        int i5 = 1;
        if (zzhkVar == null) {
            zzhl.zzc(1, zzeyVar, false);
            int zzI = zzeyVar.zzI();
            int zzs = zzeyVar.zzs();
            int zzI2 = zzeyVar.zzI();
            int zzC = zzeyVar.zzC();
            int i6 = zzC <= 0 ? -1 : zzC;
            int zzC2 = zzeyVar.zzC();
            int i7 = zzC2 <= 0 ? -1 : zzC2;
            int zzC3 = zzeyVar.zzC();
            int i8 = zzC3 <= 0 ? -1 : zzC3;
            int zzs2 = zzeyVar.zzs();
            this.zzd = new zzhk(zzI, zzs, zzI2, i6, i7, i8, (int) Math.pow(2.0d, zzs2 & 15), (int) Math.pow(2.0d, (zzs2 & 240) >> 4), 1 == (zzeyVar.zzs() & 1), Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze()));
        } else {
            int i9 = 4;
            zzhi zzhiVar = this.zze;
            if (zzhiVar == null) {
                this.zze = zzhl.zzb(zzeyVar, true, true);
            } else {
                byte[] bArr = new byte[zzeyVar.zze()];
                System.arraycopy(zzeyVar.zzi(), 0, bArr, 0, zzeyVar.zze());
                int i10 = zzhkVar.zza;
                int i11 = 5;
                zzhl.zzc(5, zzeyVar, false);
                int zzs3 = zzeyVar.zzs() + 1;
                zzhh zzhhVar = new zzhh(zzeyVar.zzi());
                zzhhVar.zzc(zzeyVar.zzg() * 8);
                int i12 = 0;
                while (true) {
                    int i13 = 2;
                    int i14 = 16;
                    if (i12 >= zzs3) {
                        int i15 = i5;
                        int i16 = 6;
                        int zzb = zzhhVar.zzb(6) + i15;
                        for (int i17 = 0; i17 < zzb; i17++) {
                            if (zzhhVar.zzb(16) != 0) {
                                throw zzat.zzb("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int zzb2 = zzhhVar.zzb(6) + i15;
                        int i18 = 0;
                        while (true) {
                            int i19 = 3;
                            if (i18 < zzb2) {
                                int zzb3 = zzhhVar.zzb(i14);
                                if (zzb3 == 0) {
                                    int i20 = 8;
                                    zzhhVar.zzc(8);
                                    zzhhVar.zzc(16);
                                    zzhhVar.zzc(16);
                                    zzhhVar.zzc(6);
                                    zzhhVar.zzc(8);
                                    int zzb4 = zzhhVar.zzb(4) + 1;
                                    int i21 = 0;
                                    while (i21 < zzb4) {
                                        zzhhVar.zzc(i20);
                                        i21++;
                                        i20 = 8;
                                    }
                                } else {
                                    if (zzb3 != 1) {
                                        StringBuilder sb = new StringBuilder(MA2.m4652a(zzb3, 41));
                                        sb.append("floor type greater than 1 not decodable: ");
                                        sb.append(zzb3);
                                        throw zzat.zzb(sb.toString(), null);
                                    }
                                    int zzb5 = zzhhVar.zzb(5);
                                    int[] iArr = new int[zzb5];
                                    int i22 = -1;
                                    for (int i23 = 0; i23 < zzb5; i23++) {
                                        int zzb6 = zzhhVar.zzb(4);
                                        iArr[i23] = zzb6;
                                        if (zzb6 > i22) {
                                            i22 = zzb6;
                                        }
                                    }
                                    int i24 = i22 + 1;
                                    int[] iArr2 = new int[i24];
                                    int i25 = 0;
                                    while (i25 < i24) {
                                        iArr2[i25] = zzhhVar.zzb(i19) + 1;
                                        int zzb7 = zzhhVar.zzb(2);
                                        if (zzb7 > 0) {
                                            i3 = 8;
                                            zzhhVar.zzc(8);
                                        } else {
                                            i3 = 8;
                                        }
                                        int i26 = i24;
                                        int i27 = 0;
                                        for (int i28 = 1; i27 < (i28 << zzb7); i28 = 1) {
                                            zzhhVar.zzc(i3);
                                            i27++;
                                            i3 = 8;
                                        }
                                        i25++;
                                        i24 = i26;
                                        i19 = 3;
                                    }
                                    zzhhVar.zzc(2);
                                    int zzb8 = zzhhVar.zzb(4);
                                    int i29 = 0;
                                    int i30 = 0;
                                    for (int i31 = 0; i31 < zzb5; i31++) {
                                        i29 += iArr2[iArr[i31]];
                                        while (i30 < i29) {
                                            zzhhVar.zzc(zzb8);
                                            i30++;
                                        }
                                    }
                                }
                                i18++;
                                i16 = 6;
                                i14 = 16;
                            } else {
                                int i32 = 1;
                                int zzb9 = zzhhVar.zzb(i16) + 1;
                                int i33 = 0;
                                while (i33 < zzb9) {
                                    if (zzhhVar.zzb(16) > 2) {
                                        throw zzat.zzb("residueType greater than 2 is not decodable", null);
                                    }
                                    zzhhVar.zzc(24);
                                    zzhhVar.zzc(24);
                                    zzhhVar.zzc(24);
                                    int zzb10 = zzhhVar.zzb(i16) + i32;
                                    int i34 = 8;
                                    zzhhVar.zzc(8);
                                    int[] iArr3 = new int[zzb10];
                                    for (int i35 = 0; i35 < zzb10; i35++) {
                                        iArr3[i35] = ((zzhhVar.zza() ? zzhhVar.zzb(5) : 0) * 8) + zzhhVar.zzb(3);
                                    }
                                    int i36 = 0;
                                    while (i36 < zzb10) {
                                        int i37 = 0;
                                        while (i37 < i34) {
                                            if ((iArr3[i36] & (1 << i37)) != 0) {
                                                zzhhVar.zzc(i34);
                                            }
                                            i37++;
                                            i34 = 8;
                                        }
                                        i36++;
                                        i34 = 8;
                                    }
                                    i33++;
                                    i16 = 6;
                                    i32 = 1;
                                }
                                int zzb11 = zzhhVar.zzb(i16) + 1;
                                for (int i38 = 0; i38 < zzb11; i38++) {
                                    int zzb12 = zzhhVar.zzb(16);
                                    if (zzb12 != 0) {
                                        StringBuilder sb2 = new StringBuilder(MA2.m4652a(zzb12, 41));
                                        sb2.append("mapping type other than 0 not supported: ");
                                        sb2.append(zzb12);
                                        zzeh.zze("VorbisUtil", sb2.toString());
                                    } else {
                                        if (zzhhVar.zza()) {
                                            i = 1;
                                            i2 = zzhhVar.zzb(4) + 1;
                                        } else {
                                            i = 1;
                                            i2 = 1;
                                        }
                                        if (zzhhVar.zza()) {
                                            int zzb13 = zzhhVar.zzb(8) + i;
                                            for (int i39 = 0; i39 < zzb13; i39++) {
                                                int i40 = i10 - 1;
                                                zzhhVar.zzc(zzhl.zza(i40));
                                                zzhhVar.zzc(zzhl.zza(i40));
                                            }
                                        }
                                        if (zzhhVar.zzb(2) != 0) {
                                            throw zzat.zzb("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (i2 > 1) {
                                            for (int i41 = 0; i41 < i10; i41++) {
                                                zzhhVar.zzc(4);
                                            }
                                        }
                                        for (int i42 = 0; i42 < i2; i42++) {
                                            zzhhVar.zzc(8);
                                            zzhhVar.zzc(8);
                                            zzhhVar.zzc(8);
                                        }
                                    }
                                }
                                int zzb14 = zzhhVar.zzb(6);
                                int i43 = zzb14 + 1;
                                zzhj[] zzhjVarArr = new zzhj[i43];
                                for (int i44 = 0; i44 < i43; i44++) {
                                    zzhjVarArr[i44] = new zzhj(zzhhVar.zza(), zzhhVar.zzb(16), zzhhVar.zzb(16), zzhhVar.zzb(8));
                                }
                                if (!zzhhVar.zza()) {
                                    throw zzat.zzb("framing bit after modes not set as expected", null);
                                }
                                zzanwVar = new zzanw(zzhkVar, zzhiVar, bArr, zzhjVarArr, zzhl.zza(zzb14));
                            }
                        }
                    } else {
                        if (zzhhVar.zzb(24) != 5653314) {
                            int zzd = zzhhVar.zzd();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(zzd).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(zzd);
                            throw zzat.zzb(sb3.toString(), null);
                        }
                        int zzb15 = zzhhVar.zzb(16);
                        int zzb16 = zzhhVar.zzb(24);
                        if (zzhhVar.zza()) {
                            zzhhVar.zzc(i11);
                            for (int i45 = 0; i45 < zzb16; i45 += zzhhVar.zzb(zzhl.zza(zzb16 - i45))) {
                            }
                        } else {
                            boolean zza = zzhhVar.zza();
                            for (int i46 = 0; i46 < zzb16; i46++) {
                                if (!zza) {
                                    zzhhVar.zzc(i11);
                                } else if (zzhhVar.zza()) {
                                    zzhhVar.zzc(i11);
                                }
                            }
                        }
                        int i47 = i9;
                        int zzb17 = zzhhVar.zzb(i47);
                        if (zzb17 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(zzb17).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(zzb17);
                            throw zzat.zzb(sb4.toString(), null);
                        }
                        if (zzb17 == i5) {
                            i13 = zzb17;
                        } else if (zzb17 != 2) {
                            i4 = i5;
                            i12++;
                            i5 = i4;
                            i9 = 4;
                            i11 = 5;
                        }
                        zzhhVar.zzc(32);
                        zzhhVar.zzc(32);
                        int zzb18 = zzhhVar.zzb(i47) + i5;
                        zzhhVar.zzc(i5);
                        if (i13 != i5) {
                            i4 = i5;
                            j2 = zzb15 * zzb16;
                        } else if (zzb15 != 0) {
                            i4 = i5;
                            j2 = (long) Math.floor(Math.pow(zzb16, 1.0d / zzb15));
                        } else {
                            i4 = i5;
                            j2 = 0;
                        }
                        zzhhVar.zzc((int) (j2 * zzb18));
                        i12++;
                        i5 = i4;
                        i9 = 4;
                        i11 = 5;
                    }
                }
            }
        }
        zzanwVar = null;
        this.zza = zzanwVar;
        if (zzanwVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        zzhk zzhkVar2 = zzanwVar.zza;
        arrayList.add(zzhkVar2.zzg);
        arrayList.add(zzanwVar.zzc);
        zzap zzb19 = zzaic.zzb(zzgzb.zzq(zzanwVar.zzb.zza));
        zzt zztVar = new zzt();
        zztVar.zzn(MimeTypes.AUDIO_OGG);
        zztVar.zzo(MimeTypes.AUDIO_VORBIS);
        zztVar.zzi(zzhkVar2.zzd);
        zztVar.zzj(zzhkVar2.zzc);
        zztVar.zzH(zzhkVar2.zza);
        zztVar.zzJ(zzhkVar2.zzb);
        zztVar.zzr(arrayList);
        zztVar.zzl(zzb19);
        zzantVar.zza = zztVar.zzQ();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zzj(long j) {
        super.zzj(j);
        this.zzc = j != 0;
        zzhk zzhkVar = this.zzd;
        this.zzb = zzhkVar != null ? zzhkVar.zze : 0;
    }
}
