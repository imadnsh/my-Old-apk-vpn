package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzamn {
    public static void zza(int i, zzap zzapVar, zzt zztVar, zzap zzapVar2, zzap... zzapVarArr) {
        if (zzapVar2 == null) {
            zzapVar2 = new zzap(C1848C.TIME_UNSET, new zzao[0]);
        }
        if (zzapVar != null) {
            zzgzb zzd = zzapVar.zzd(zzgb.class);
            int size = zzd.size();
            for (int i2 = 0; i2 < size; i2++) {
                zzgb zzgbVar = (zzgb) zzd.get(i2);
                if (!zzgbVar.zza.equals("com.android.capture.fps") || i == 2) {
                    zzapVar2 = zzapVar2.zzg(zzgbVar);
                }
            }
        }
        for (zzap zzapVar3 : zzapVarArr) {
            zzapVar2 = zzapVar2.zzf(zzapVar3);
        }
        if (zzapVar2.zza() > 0) {
            zztVar.zzl(zzapVar2);
        }
    }

    public static void zzb(int i, zzahh zzahhVar, zzt zztVar) {
        if (i == 1 && zzahhVar.zzb()) {
            zztVar.zzL(zzahhVar.zza);
            zztVar.zzM(zzahhVar.zzb);
        }
    }

    public static zzao zzc(zzey zzeyVar, boolean z) {
        String str;
        zzao zzajwVar;
        int zzg = zzeyVar.zzg();
        int zzB = zzeyVar.zzB();
        zzao zzaoVar = null;
        if (zzB < 8) {
            zzeh.zzc("MetadataUtil", "Skipped empty metadata entry");
            return null;
        }
        int i = zzg + zzB;
        int zzB2 = zzeyVar.zzB();
        int i2 = zzB2 >> 24;
        try {
            if (i - zzeyVar.zzg() < 8) {
                String zze = zzgf.zze(zzB2);
                StringBuilder sb = new StringBuilder(zze.length() + 30);
                sb.append("Skipped empty metadata entry: ");
                sb.append(zze);
                zzeh.zzc("MetadataUtil", sb.toString());
            } else {
                int i3 = i2 & 255;
                if (i3 == 169 || i3 == 253) {
                    int i4 = zzB2 & 16777215;
                    if (i4 == 6516084) {
                        int zzB3 = zzeyVar.zzB();
                        if (zzeyVar.zzB() == 1684108385) {
                            zzeyVar.zzk(8);
                            String zzL = zzeyVar.zzL(zzB3 - 16);
                            zzaoVar = new zzaka(C1848C.LANGUAGE_UNDETERMINED, zzL, zzL);
                        } else {
                            zzeh.zzc("MetadataUtil", "Failed to parse comment attribute: ".concat(zzgf.zze(zzB2)));
                        }
                    } else {
                        if (i4 != 7233901 && i4 != 7631467) {
                            if (i4 != 6516589 && i4 != 7828084) {
                                if (i4 == 6578553) {
                                    zzaoVar = zzd(zzB2, "TDRC", zzeyVar);
                                } else if (i4 == 4280916) {
                                    zzaoVar = zzd(zzB2, "TPE1", zzeyVar);
                                } else if (i4 == 7630703) {
                                    zzaoVar = zzd(zzB2, "TSSE", zzeyVar);
                                } else if (i4 == 6384738) {
                                    zzaoVar = zzd(zzB2, "TALB", zzeyVar);
                                } else if (i4 == 7108978) {
                                    zzaoVar = zzd(zzB2, "USLT", zzeyVar);
                                } else if (i4 == 6776174) {
                                    zzaoVar = zzd(zzB2, "TCON", zzeyVar);
                                } else if (i4 == 6779504) {
                                    zzaoVar = zzd(zzB2, "TIT1", zzeyVar);
                                } else if (i4 == 7173742) {
                                    zzaoVar = zzd(zzB2, "MVNM", zzeyVar);
                                } else {
                                    if (i4 == 7173737) {
                                        zzaoVar = zze(zzB2, "MVIN", zzeyVar, true, false);
                                    }
                                    String zze2 = zzgf.zze(zzB2);
                                    StringBuilder sb2 = new StringBuilder(zze2.length() + 32);
                                    sb2.append("Skipped unknown metadata entry: ");
                                    sb2.append(zze2);
                                    zzeh.zza("MetadataUtil", sb2.toString());
                                }
                            }
                            zzaoVar = zzd(zzB2, "TCOM", zzeyVar);
                        }
                        zzaoVar = zzd(zzB2, "TIT2", zzeyVar);
                    }
                } else if (zzB2 == 1735291493) {
                    String zza = zzakh.zza(zzf(zzeyVar) - 1);
                    if (zza != null) {
                        zzajwVar = new zzakl("TCON", null, zzgzb.zzj(zza));
                        zzaoVar = zzajwVar;
                    } else {
                        zzeh.zzc("MetadataUtil", "Failed to parse standard genre code");
                    }
                } else if (zzB2 == 1684632427) {
                    zzaoVar = zzg(1684632427, "TPOS", zzeyVar);
                } else if (zzB2 == 1953655662) {
                    zzaoVar = zzg(1953655662, "TRCK", zzeyVar);
                } else if (zzB2 == 1953329263) {
                    zzaoVar = zze(1953329263, "TBPM", zzeyVar, true, false);
                } else if (zzB2 == 1668311404) {
                    zzaoVar = zze(1668311404, "TCMP", zzeyVar, true, true);
                } else if (zzB2 == 1668249202) {
                    int zzB4 = zzeyVar.zzB();
                    if (zzeyVar.zzB() == 1684108385) {
                        int zzB5 = zzeyVar.zzB();
                        int i5 = zzamd.zza;
                        int i6 = zzB5 & 16777215;
                        if (i6 == 13) {
                            str = MimeTypes.IMAGE_JPEG;
                        } else if (i6 == 14) {
                            str = MimeTypes.IMAGE_PNG;
                            i6 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 30);
                            sb3.append("Unrecognized cover art flags: ");
                            sb3.append(i6);
                            zzeh.zzc("MetadataUtil", sb3.toString());
                        } else {
                            zzeyVar.zzk(4);
                            int i7 = zzB4 - 16;
                            byte[] bArr = new byte[i7];
                            zzeyVar.zzm(bArr, 0, i7);
                            zzajwVar = new zzajw(str, null, 3, bArr);
                            zzaoVar = zzajwVar;
                        }
                    } else {
                        zzeh.zzc("MetadataUtil", "Failed to parse cover art attribute");
                    }
                } else if (zzB2 == 1631670868) {
                    zzaoVar = zzd(1631670868, "TPE2", zzeyVar);
                } else if (zzB2 == 1936682605) {
                    zzaoVar = zzd(1936682605, "TSOT", zzeyVar);
                } else if (zzB2 == 1936679276) {
                    zzaoVar = zzd(1936679276, "TSOA", zzeyVar);
                } else if (zzB2 == 1936679282) {
                    zzaoVar = zzd(1936679282, "TSOP", zzeyVar);
                } else if (zzB2 == 1936679265) {
                    zzaoVar = zzd(1936679265, "TSO2", zzeyVar);
                } else if (zzB2 == 1936679791) {
                    zzaoVar = zzd(1936679791, "TSOC", zzeyVar);
                } else if (zzB2 == 1920233063) {
                    zzaoVar = zze(1920233063, "ITUNESADVISORY", zzeyVar, false, false);
                } else if (zzB2 == 1885823344) {
                    zzaoVar = zze(1885823344, "ITUNESGAPLESS", zzeyVar, false, true);
                } else if (zzB2 == 1936683886) {
                    zzaoVar = zzd(1936683886, "TVSHOWSORT", zzeyVar);
                } else if (zzB2 == 1953919848) {
                    zzaoVar = zzd(1953919848, "TVSHOW", zzeyVar);
                } else {
                    if (zzB2 == 757935405) {
                        String str2 = null;
                        String str3 = null;
                        int i8 = -1;
                        int i9 = -1;
                        while (zzeyVar.zzg() < i) {
                            int zzg2 = zzeyVar.zzg();
                            int zzB6 = zzeyVar.zzB();
                            int zzB7 = zzeyVar.zzB();
                            zzeyVar.zzk(4);
                            if (zzB7 == 1835360622) {
                                str2 = zzeyVar.zzL(zzB6 - 12);
                            } else {
                                int i10 = zzB6 - 12;
                                if (zzB7 == 1851878757) {
                                    str3 = zzeyVar.zzL(i10);
                                } else {
                                    if (zzB7 == 1684108385) {
                                        i9 = zzB6;
                                    }
                                    if (zzB7 == 1684108385) {
                                        i8 = zzg2;
                                    }
                                    zzeyVar.zzk(i10);
                                }
                            }
                        }
                        if (str2 != null && str3 != null && i8 != -1) {
                            zzeyVar.zzh(i8);
                            zzeyVar.zzk(16);
                            zzaoVar = new zzaki(str2, str3, zzeyVar.zzL(i9 - 16));
                        }
                    }
                    String zze22 = zzgf.zze(zzB2);
                    StringBuilder sb22 = new StringBuilder(zze22.length() + 32);
                    sb22.append("Skipped unknown metadata entry: ");
                    sb22.append(zze22);
                    zzeh.zza("MetadataUtil", sb22.toString());
                }
            }
            return zzaoVar;
        } finally {
            zzeyVar.zzh(i);
        }
    }

    private static zzakl zzd(int i, String str, zzey zzeyVar) {
        int zzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385) {
            zzeyVar.zzk(8);
            return new zzakl(str, null, zzgzb.zzj(zzeyVar.zzL(zzB - 16)));
        }
        zzeh.zzc("MetadataUtil", "Failed to parse text attribute: ".concat(zzgf.zze(i)));
        return null;
    }

    private static zzakg zze(int i, String str, zzey zzeyVar, boolean z, boolean z2) {
        int zzf = zzf(zzeyVar);
        if (z2) {
            zzf = Math.min(1, zzf);
        }
        if (zzf >= 0) {
            return z ? new zzakl(str, null, zzgzb.zzj(Integer.toString(zzf))) : new zzaka(C1848C.LANGUAGE_UNDETERMINED, str, Integer.toString(zzf));
        }
        zzeh.zzc("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzgf.zze(i)));
        return null;
    }

    private static int zzf(zzey zzeyVar) {
        int zzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385) {
            zzeyVar.zzk(8);
            int i = zzB - 16;
            if (i == 1) {
                return zzeyVar.zzs();
            }
            if (i == 2) {
                return zzeyVar.zzt();
            }
            if (i == 3) {
                return zzeyVar.zzx();
            }
            if (i == 4 && (zzeyVar.zzn() & 128) == 0) {
                return zzeyVar.zzH();
            }
        }
        zzeh.zzc("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static zzakl zzg(int i, String str, zzey zzeyVar) {
        int zzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385 && zzB >= 22) {
            zzeyVar.zzk(10);
            int zzt = zzeyVar.zzt();
            if (zzt > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(zzt).length());
                sb.append(zzt);
                String sb2 = sb.toString();
                int zzt2 = zzeyVar.zzt();
                if (zzt2 > 0) {
                    StringBuilder sb3 = new StringBuilder(sb2.length() + 1 + String.valueOf(zzt2).length());
                    sb3.append(sb2);
                    sb3.append("/");
                    sb3.append(zzt2);
                    sb2 = sb3.toString();
                }
                return new zzakl(str, null, zzgzb.zzj(sb2));
            }
        }
        zzeh.zzc("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzgf.zze(i)));
        return null;
    }
}
