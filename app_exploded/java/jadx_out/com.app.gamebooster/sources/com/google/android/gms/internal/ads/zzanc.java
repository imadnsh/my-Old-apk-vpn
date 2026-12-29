package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzanc {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static zzahv zza(zzagp zzagpVar) throws IOException {
        return zzc(zzagpVar, true);
    }

    public static zzahv zzb(zzagp zzagpVar) throws IOException {
        return zzc(zzagpVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static zzahv zzc(zzagp zzagpVar, boolean z) throws IOException {
        zzahv zzahvVar;
        long j;
        zzey zzeyVar;
        int i;
        int i2;
        zzey zzeyVar2;
        int i3;
        int i4;
        int[] iArr;
        long zzo = zzagpVar.zzo();
        long j2 = -1;
        long j3 = 4096;
        if (zzo != -1 && zzo <= 4096) {
            j3 = zzo;
        }
        zzey zzeyVar3 = new zzey(64);
        int i5 = (int) j3;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            zzeyVar3.zza(8);
            if (!zzagpVar.zzh(zzeyVar3.zzi(), i6, 8, true)) {
                break;
            }
            long zzz = zzeyVar3.zzz();
            int zzB = zzeyVar3.zzB();
            if (zzz == 1) {
                zzagpVar.zzi(zzeyVar3.zzi(), 8, 8);
                i = 16;
                zzeyVar3.zzf(16);
                j = zzeyVar3.zzD();
                zzeyVar = zzeyVar3;
            } else {
                if (zzz == 0) {
                    long zzo2 = zzagpVar.zzo();
                    if (zzo2 != j2) {
                        zzz = (zzo2 - zzagpVar.zzm()) + 8;
                    }
                }
                j = zzz;
                zzeyVar = zzeyVar3;
                i = 8;
            }
            long j4 = i;
            if (j < j4) {
                zzahvVar = null;
                if (zzB == 1718773093) {
                    if (i == 8) {
                        zzB = 1718773093;
                        j = 8;
                    } else {
                        zzB = 1718773093;
                    }
                }
                return new zzalr(zzB, j, i);
            }
            zzahvVar = null;
            i7 += i;
            if (zzB != 1836019574) {
                if (zzB == 1970628964) {
                    zzB = 1970628964;
                } else {
                    i2 = 1;
                    if (zzB != 1953653099 || zzB == 1835297121 || zzB == 1835626086) {
                        zzeyVar2 = zzeyVar;
                        i3 = 0;
                    } else {
                        if (zzB == 1836019558 || zzB == 1836475768) {
                            i6 = i2;
                            break;
                        }
                        i8 |= (zzB == 1835295092 ? 0 : i2) ^ 1;
                        if (zzB == 1937007212) {
                            if (j > C1848C.MICROS_PER_SECOND) {
                                i6 = 0;
                                break;
                            }
                            zzB = 1937007212;
                        }
                        int i9 = zzB;
                        if ((i7 + j) - j4 >= i5) {
                            i6 = 0;
                            break;
                        }
                        int i10 = (int) (j - j4);
                        i7 += i10;
                        if (i9 != 1718909296) {
                            zzeyVar2 = zzeyVar;
                            i3 = 0;
                            if (i10 != 0) {
                                zzagpVar.zzk(i10);
                            }
                        } else {
                            if (i10 < 8) {
                                return new zzalr(1718909296, i10, 8);
                            }
                            zzeyVar2 = zzeyVar;
                            zzeyVar2.zza(i10);
                            i3 = 0;
                            zzagpVar.zzi(zzeyVar2.zzi(), 0, i10);
                            int zzB2 = zzeyVar2.zzB();
                            int i11 = (zzd(zzB2) ? 1 : 0) | i8;
                            zzeyVar2.zzk(4);
                            int zzd = zzeyVar2.zzd() / 4;
                            if (i11 == 0 && zzd > 0) {
                                int[] iArr2 = new int[zzd];
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= zzd) {
                                        i4 = i11;
                                        iArr = iArr2;
                                        break;
                                    }
                                    int zzB3 = zzeyVar2.zzB();
                                    iArr2[i12] = zzB3;
                                    if (zzd(zzB3)) {
                                        iArr = iArr2;
                                        i4 = i2;
                                        break;
                                    }
                                    i12++;
                                }
                            } else {
                                i4 = i11;
                                iArr = zzahvVar;
                            }
                            if (i4 == 0) {
                                return new zzani(zzB2, iArr);
                            }
                            i8 = i4;
                        }
                    }
                    i6 = i3;
                    zzeyVar3 = zzeyVar2;
                    j2 = -1;
                }
            }
            i5 += (int) j;
            i2 = 1;
            if (zzo != -1 && i5 > zzo) {
                i5 = (int) zzo;
            }
            if (zzB == 1836019574) {
                zzeyVar3 = zzeyVar;
                j2 = -1;
                i6 = 0;
            } else {
                if (zzB != 1953653099) {
                }
                zzeyVar2 = zzeyVar;
                i3 = 0;
                i6 = i3;
                zzeyVar3 = zzeyVar2;
                j2 = -1;
            }
        }
        zzahvVar = null;
        return i8 == 0 ? zzamy.zza : z != i6 ? i6 != 0 ? zzamm.zza : zzamm.zzb : zzahvVar;
    }

    private static boolean zzd(int i) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        int[] iArr = zza;
        for (int i2 = 0; i2 < 29; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }
}
