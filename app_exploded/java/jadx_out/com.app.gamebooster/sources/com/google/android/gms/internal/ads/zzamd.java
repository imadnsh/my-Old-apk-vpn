package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.apache.commons.p027io.IOUtils;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzamd {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        String str = zzfq.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00af, code lost:
    
        if (r9 == 0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0e30  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0d79  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List zza(com.google.android.gms.internal.ads.zzgd r76, com.google.android.gms.internal.ads.zzahh r77, long r78, com.google.android.gms.internal.ads.zzq r80, boolean r81, boolean r82, com.google.android.gms.internal.ads.zzgvq r83, boolean r84) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 3647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamd.zza(com.google.android.gms.internal.ads.zzgd, com.google.android.gms.internal.ads.zzahh, long, com.google.android.gms.internal.ads.zzq, boolean, boolean, com.google.android.gms.internal.ads.zzgvq, boolean):java.util.List");
    }

    public static zzap zzb(zzge zzgeVar, boolean z) {
        int zzF;
        zzey zzeyVar = zzgeVar.zza;
        zzeyVar.zzh(8);
        zzap zzapVar = new zzap(C1848C.TIME_UNSET, new zzao[0]);
        while (zzeyVar.zzd() >= 8) {
            int zzg = zzeyVar.zzg();
            int zzB = zzeyVar.zzB() + zzg;
            int zzB2 = zzeyVar.zzB();
            zzap zzapVar2 = null;
            if (zzB2 == 1835365473) {
                zzeyVar.zzh(zzg);
                zzeyVar.zzk(8);
                zze(zzeyVar);
                while (true) {
                    if (zzeyVar.zzg() >= zzB) {
                        break;
                    }
                    int zzg2 = zzeyVar.zzg();
                    int zzB3 = zzeyVar.zzB() + zzg2;
                    if (zzeyVar.zzB() == 1768715124) {
                        zzeyVar.zzh(zzg2);
                        zzeyVar.zzk(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzeyVar.zzg() < zzB3) {
                            zzao zzc = zzamn.zzc(zzeyVar, false);
                            if (zzc != null) {
                                arrayList.add(zzc);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzapVar2 = new zzap(arrayList);
                        }
                    } else {
                        zzeyVar.zzh(zzB3);
                    }
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (zzB2 == 1936553057) {
                zzeyVar.zzh(zzg);
                zzeyVar.zzk(12);
                while (true) {
                    if (zzeyVar.zzg() >= zzB) {
                        break;
                    }
                    int zzg3 = zzeyVar.zzg();
                    int zzB4 = zzeyVar.zzB();
                    if (zzeyVar.zzB() != 1935766900) {
                        zzeyVar.zzh(zzg3 + zzB4);
                    } else if (zzB4 >= 16) {
                        zzeyVar.zzk(4);
                        int i = -1;
                        int i2 = 0;
                        for (int i3 = 0; i3 < 2; i3++) {
                            int zzs = zzeyVar.zzs();
                            int zzs2 = zzeyVar.zzs();
                            if (zzs == 0) {
                                i = zzs2;
                            } else if (zzs == 1) {
                                i2 = zzs2;
                            }
                        }
                        if (i == 12) {
                            zzF = 240;
                        } else if (i == 13) {
                            zzF = 120;
                        } else {
                            if (i == 21 && zzeyVar.zzd() >= 8 && zzeyVar.zzg() + 8 <= zzB) {
                                int zzB5 = zzeyVar.zzB();
                                int zzB6 = zzeyVar.zzB();
                                if (zzB5 >= 12 && zzB6 == 1936877170) {
                                    zzF = zzeyVar.zzF();
                                }
                            }
                            zzF = -2147483647;
                        }
                        if (zzF != -2147483647) {
                            zzapVar2 = new zzap(C1848C.TIME_UNSET, new zzakp(zzF, i2));
                        }
                    }
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (zzB2 == -1451722374) {
                zzapVar = zzapVar.zzf(zzh(zzeyVar));
            } else if (zzB2 == 1667788908) {
                zzapVar = zzapVar.zzf(zzg(zzeyVar));
            }
            zzeyVar.zzh(zzB);
        }
        return zzapVar;
    }

    public static zzgh zzc(zzey zzeyVar) {
        long zzD;
        long zzD2;
        zzeyVar.zzh(8);
        if (((zzeyVar.zzB() >> 24) & 255) == 0) {
            zzD = zzeyVar.zzz();
            zzD2 = zzeyVar.zzz();
        } else {
            zzD = zzeyVar.zzD();
            zzD2 = zzeyVar.zzD();
        }
        return new zzgh(zzD, zzD2, zzeyVar.zzz());
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        r8 = r12.zzB();
        r10 = r12.zzB();
        r9 = r9 - 16;
        r11 = new byte[r9];
        r12.zzm(r11, 0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        r9 = new com.google.android.gms.internal.ads.zzgb(r6, r11, r10, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        p000.MA2.m4666o(r6, "Failed to parse metadata entry with key: ", "MetadataUtil");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzap zzd(com.google.android.gms.internal.ads.zzgd r12) {
        /*
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            com.google.android.gms.internal.ads.zzge r0 = r12.zzc(r0)
            r1 = 1801812339(0x6b657973, float:2.7741754E26)
            com.google.android.gms.internal.ads.zzge r1 = r12.zzc(r1)
            r2 = 1768715124(0x696c7374, float:1.7865732E25)
            com.google.android.gms.internal.ads.zzge r12 = r12.zzc(r2)
            r2 = 0
            if (r0 == 0) goto Ld8
            if (r1 == 0) goto Ld8
            if (r12 == 0) goto Ld8
            com.google.android.gms.internal.ads.zzey r0 = r0.zza
            int r0 = zzi(r0)
            r3 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r0 == r3) goto L29
            goto Ld8
        L29:
            com.google.android.gms.internal.ads.zzey r0 = r1.zza
            r1 = 12
            r0.zzh(r1)
            int r1 = r0.zzB()
            java.lang.String[] r3 = new java.lang.String[r1]
            r4 = 0
            r5 = r4
        L38:
            if (r5 >= r1) goto L4f
            int r6 = r0.zzB()
            r7 = 4
            r0.zzk(r7)
            int r6 = r6 + (-8)
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r6 = r0.zzK(r6, r7)
            r3[r5] = r6
            int r5 = r5 + 1
            goto L38
        L4f:
            com.google.android.gms.internal.ads.zzey r12 = r12.zza
            r0 = 8
            r12.zzh(r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L5b:
            int r6 = r12.zzd()
            if (r6 <= r0) goto Lcc
            int r6 = r12.zzg()
            int r7 = r12.zzB()
            int r7 = r7 + r6
            int r6 = r12.zzB()
            int r6 = r6 + (-1)
            if (r6 < 0) goto Lb2
            if (r6 >= r1) goto Lb2
            r6 = r3[r6]
        L76:
            int r8 = r12.zzg()
            if (r8 >= r7) goto La5
            int r9 = r12.zzB()
            int r10 = r12.zzB()
            r11 = 1684108385(0x64617461, float:1.6635614E22)
            if (r10 != r11) goto La7
            int r8 = r12.zzB()
            int r10 = r12.zzB()
            int r9 = r9 + (-16)
            byte[] r11 = new byte[r9]
            r12.zzm(r11, r4, r9)
            com.google.android.gms.internal.ads.zzgb r9 = new com.google.android.gms.internal.ads.zzgb     // Catch: java.lang.Exception -> L9e
            r9.<init>(r6, r11, r10, r8)     // Catch: java.lang.Exception -> L9e
            goto Lac
        L9e:
            java.lang.String r8 = "Failed to parse metadata entry with key: "
            java.lang.String r9 = "MetadataUtil"
            p000.MA2.m4666o(r6, r8, r9)
        La5:
            r9 = r2
            goto Lac
        La7:
            int r8 = r8 + r9
            r12.zzh(r8)
            goto L76
        Lac:
            if (r9 == 0) goto Lc8
            r5.add(r9)
            goto Lc8
        Lb2:
            java.lang.String r8 = java.lang.String.valueOf(r6)
            int r8 = r8.length()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            int r8 = r8 + 41
            r9.<init>(r8)
            java.lang.String r8 = "Skipped metadata with unknown key index: "
            java.lang.String r10 = "BoxParsers"
            p000.MA2.m4669r(r9, r8, r6, r10)
        Lc8:
            r12.zzh(r7)
            goto L5b
        Lcc:
            boolean r12 = r5.isEmpty()
            if (r12 != 0) goto Ld8
            com.google.android.gms.internal.ads.zzap r12 = new com.google.android.gms.internal.ads.zzap
            r12.<init>(r5)
            return r12
        Ld8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamd.zzd(com.google.android.gms.internal.ads.zzgd):com.google.android.gms.internal.ads.zzap");
    }

    public static void zze(zzey zzeyVar) {
        int zzg = zzeyVar.zzg();
        zzeyVar.zzk(4);
        if (zzeyVar.zzB() != 1751411826) {
            zzg += 4;
        }
        zzeyVar.zzh(zzg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0429  */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzanh zzf(com.google.android.gms.internal.ads.zzane r43, com.google.android.gms.internal.ads.zzgd r44, com.google.android.gms.internal.ads.zzahh r45, boolean r46) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 1819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamd.zzf(com.google.android.gms.internal.ads.zzane, com.google.android.gms.internal.ads.zzgd, com.google.android.gms.internal.ads.zzahh, boolean):com.google.android.gms.internal.ads.zzanh");
    }

    public static zzap zzg(zzey zzeyVar) {
        try {
            zzeyVar.zzk(5);
            int zzB = zzeyVar.zzB();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < zzB; i++) {
                long zzD = zzeyVar.zzD() / 10000;
                if (zzD < 0) {
                    zzD = C1848C.TIME_UNSET;
                }
                String zzK = zzeyVar.zzK(zzeyVar.zzs(), StandardCharsets.UTF_8);
                zzajm zzajmVar = new zzajm();
                zzajmVar.zza(zzD);
                zzajmVar.zzd(new zzx(null, zzK));
                arrayList.add(zzajmVar.zze());
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new zzap(arrayList);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    private static zzap zzh(zzey zzeyVar) {
        short zzv = zzeyVar.zzv();
        zzeyVar.zzk(2);
        String zzK = zzeyVar.zzK(zzv, StandardCharsets.UTF_8);
        int max = Math.max(zzK.lastIndexOf(43), zzK.lastIndexOf(45));
        try {
            return new zzap(C1848C.TIME_UNSET, new zzgg(Float.parseFloat(zzK.substring(0, max)), Float.parseFloat(zzK.substring(max, zzK.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int zzi(zzey zzeyVar) {
        zzeyVar.zzh(16);
        return zzeyVar.zzB();
    }

    private static int zzj(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728 || i == 1937072752) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    private static zzalw zzk(zzey zzeyVar) {
        long j;
        String str;
        zzeyVar.zzh(8);
        int zzB = (zzeyVar.zzB() >> 24) & 255;
        zzeyVar.zzk(zzB == 0 ? 8 : 16);
        long zzz = zzeyVar.zzz();
        int zzg = zzeyVar.zzg();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = zzB == 0 ? 4 : 8;
            if (i2 >= i3) {
                zzeyVar.zzk(i3);
                break;
            }
            if (zzeyVar.zzi()[zzg + i2] != -1) {
                long zzz2 = zzB == 0 ? zzeyVar.zzz() : zzeyVar.zzJ();
                if (zzz2 != 0) {
                    long zzw = zzfq.zzw(zzz2, C1848C.MICROS_PER_SECOND, zzz, RoundingMode.DOWN);
                    zzz = zzz;
                    j = zzw;
                }
            } else {
                i2++;
            }
        }
        j = -9223372036854775807L;
        int zzt = zzeyVar.zzt();
        char[] cArr = {(char) (((zzt >> 10) & 31) + 96), (char) (((zzt >> 5) & 31) + 96), (char) ((zzt & 31) + 96)};
        while (true) {
            if (i >= 3) {
                str = new String(cArr);
                break;
            }
            char c = cArr[i];
            str = null;
            if (c < 'a' || c > 'z') {
                break;
            }
            i++;
        }
        return new zzalw(zzz, j, str);
    }

    private static String zzl(byte[] bArr, int i, int i2) {
        zzgvz.zzh(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i3 = 0; i3 < bArr.length - 3; i3 += 4) {
            int i4 = (bArr[i3] << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8) | (bArr[i3 + 3] & 255);
            String str = zzfq.zza;
            int i5 = ((i4 >> 8) & 255) - 128;
            int i6 = (i4 >> 16) & 255;
            int i7 = (i4 & 255) - 128;
            arrayList.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(((i7 * 17790) / 10000) + i6, 255)) | (Math.max(0, Math.min(((i5 * 14075) / 10000) + i6, 255)) << 16) | (Math.max(0, Math.min((i6 - ((i7 * 3455) / 10000)) - ((i5 * 7169) / 10000), 255)) << 8))));
        }
        String zzd = zzgvt.zzd(arrayList, ", ");
        StringBuilder sb = new StringBuilder(MA2.m4656e(MA2.m4656e(String.valueOf(i).length() + 7, 10, String.valueOf(i2)), 1, zzd));
        sb.append("size: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return GD0.m2530l("\npalette: ", zzd, sb, IOUtils.LINE_SEPARATOR_UNIX);
    }

    private static zzi zzm(zzey zzeyVar) {
        zzh zzhVar = new zzh();
        byte[] zzi = zzeyVar.zzi();
        zzet zzetVar = new zzet(zzi, zzi.length);
        zzetVar.zzf(zzeyVar.zzg() * 8);
        zzetVar.zzo(1);
        int zzj = zzetVar.zzj(8);
        for (int i = 0; i < zzj; i++) {
            zzetVar.zzo(1);
            int zzj2 = zzetVar.zzj(8);
            for (int i2 = 0; i2 < zzj2; i2++) {
                zzetVar.zzh(6);
                boolean zzi2 = zzetVar.zzi();
                zzetVar.zzg();
                zzetVar.zzo(11);
                zzetVar.zzh(4);
                int zzj3 = zzetVar.zzj(4) + 8;
                zzhVar.zze(zzj3);
                zzhVar.zzf(zzj3);
                zzetVar.zzo(1);
                if (zzi2) {
                    int zzj4 = zzetVar.zzj(8);
                    int zzj5 = zzetVar.zzj(8);
                    zzetVar.zzo(1);
                    boolean zzi3 = zzetVar.zzi();
                    zzhVar.zza(zzi.zzb(zzj4));
                    zzhVar.zzb(true != zzi3 ? 2 : 1);
                    zzhVar.zzc(zzi.zzc(zzj5));
                }
            }
        }
        return zzhVar.zzg();
    }

    private static ByteBuffer zzn() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static Pair zzo(zzgd zzgdVar) {
        zzge zzc = zzgdVar.zzc(1701606260);
        if (zzc == null) {
            return null;
        }
        zzey zzeyVar = zzc.zza;
        zzeyVar.zzh(8);
        int zzB = zzeyVar.zzB() >> 24;
        int zzH = zzeyVar.zzH();
        zzhco zza2 = zzhcp.zza(zzH);
        zzhco zza3 = zzhcp.zza(zzH);
        for (int i = 0; i < zzH; i++) {
            int i2 = zzB & 255;
            zza2.zza(i2 == 1 ? zzeyVar.zzJ() : zzeyVar.zzz());
            zza3.zza(i2 == 1 ? zzeyVar.zzD() : zzeyVar.zzB());
            if (zzeyVar.zzv() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            zzeyVar.zzk(2);
        }
        return Pair.create(zza2.zzb(), zza3.zzb());
    }

    /* JADX WARN: Code restructure failed: missing block: B:276:0x0156, code lost:
    
        if (r12 == (-1)) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzp(com.google.android.gms.internal.ads.zzey r34, int r35, int r36, int r37, int r38, java.lang.String r39, boolean r40, com.google.android.gms.internal.ads.zzq r41, com.google.android.gms.internal.ads.zzalz r42, int r43) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 1806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamd.zzp(com.google.android.gms.internal.ads.zzey, int, int, int, int, java.lang.String, boolean, com.google.android.gms.internal.ads.zzq, com.google.android.gms.internal.ads.zzalz, int):void");
    }

    private static zzalu zzq(zzey zzeyVar, int i) {
        zzeyVar.zzh(i + 12);
        zzeyVar.zzk(1);
        zzt(zzeyVar);
        zzeyVar.zzk(2);
        int zzs = zzeyVar.zzs();
        if ((zzs & 128) != 0) {
            zzeyVar.zzk(2);
        }
        if ((zzs & 64) != 0) {
            zzeyVar.zzk(zzeyVar.zzs());
        }
        if ((zzs & 32) != 0) {
            zzeyVar.zzk(2);
        }
        zzeyVar.zzk(1);
        zzt(zzeyVar);
        String zze = zzas.zze(zzeyVar.zzs());
        if (MimeTypes.AUDIO_MPEG.equals(zze) || MimeTypes.AUDIO_DTS.equals(zze) || MimeTypes.AUDIO_DTS_HD.equals(zze)) {
            return new zzalu(zze, null, -1L, -1L);
        }
        zzeyVar.zzk(4);
        long zzz = zzeyVar.zzz();
        long zzz2 = zzeyVar.zzz();
        zzeyVar.zzk(1);
        int zzt = zzt(zzeyVar);
        long j = zzz2;
        byte[] bArr = new byte[zzt];
        zzeyVar.zzm(bArr, 0, zzt);
        if (j <= 0) {
            j = -1;
        }
        return new zzalu(zze, bArr, j, zzz > 0 ? zzz : -1L);
    }

    private static zzals zzr(zzey zzeyVar, int i) {
        zzeyVar.zzh(i + 8);
        zzeyVar.zzk(4);
        return new zzals(zzeyVar.zzz(), zzeyVar.zzz());
    }

    private static Pair zzs(zzey zzeyVar, int i, int i2) throws zzat {
        Integer num;
        zzanf zzanfVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int zzg = zzeyVar.zzg();
        while (zzg - i < i2) {
            zzeyVar.zzh(zzg);
            int zzB = zzeyVar.zzB();
            zzags.zza(zzB > 0, "childAtomSize must be positive");
            if (zzeyVar.zzB() == 1936289382) {
                int i5 = zzg + 8;
                int i6 = 0;
                int i7 = -1;
                Integer num3 = null;
                String str = null;
                while (i5 - zzg < zzB) {
                    zzeyVar.zzh(i5);
                    int zzB2 = zzeyVar.zzB();
                    int zzB3 = zzeyVar.zzB();
                    if (zzB3 == 1718775137) {
                        num3 = Integer.valueOf(zzeyVar.zzB());
                    } else if (zzB3 == 1935894637) {
                        zzeyVar.zzk(4);
                        str = zzeyVar.zzK(4, StandardCharsets.UTF_8);
                    } else if (zzB3 == 1935894633) {
                        i7 = i5;
                        i6 = zzB2;
                    }
                    i5 += zzB2;
                }
                byte[] bArr = null;
                if (C1848C.CENC_TYPE_cenc.equals(str) || C1848C.CENC_TYPE_cbc1.equals(str) || C1848C.CENC_TYPE_cens.equals(str) || C1848C.CENC_TYPE_cbcs.equals(str)) {
                    zzags.zza(num3 != null, "frma atom is mandatory");
                    zzags.zza(i7 != -1, "schi atom is mandatory");
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = num3;
                            zzanfVar = null;
                            break;
                        }
                        zzeyVar.zzh(i8);
                        int zzB4 = zzeyVar.zzB();
                        if (zzeyVar.zzB() == 1952804451) {
                            int zzB5 = zzeyVar.zzB() >> 24;
                            zzeyVar.zzk(1);
                            if ((zzB5 & 255) == 0) {
                                zzeyVar.zzk(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int zzs = zzeyVar.zzs();
                                i3 = zzs & 15;
                                i4 = (zzs & 240) >> 4;
                            }
                            if (zzeyVar.zzs() == 1) {
                                num2 = num3;
                                z = true;
                            } else {
                                num2 = num3;
                                z = false;
                            }
                            int zzs2 = zzeyVar.zzs();
                            byte[] bArr2 = new byte[16];
                            zzeyVar.zzm(bArr2, 0, 16);
                            if (z && zzs2 == 0) {
                                int zzs3 = zzeyVar.zzs();
                                byte[] bArr3 = new byte[zzs3];
                                zzeyVar.zzm(bArr3, 0, zzs3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zzanfVar = new zzanf(z, str, zzs2, bArr2, i4, i3, bArr);
                        } else {
                            i8 += zzB4;
                        }
                    }
                    zzags.zza(zzanfVar != null, "tenc atom is mandatory");
                    String str2 = zzfq.zza;
                    create = Pair.create(num, zzanfVar);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            zzg += zzB;
        }
        return null;
    }

    private static int zzt(zzey zzeyVar) {
        int zzs = zzeyVar.zzs();
        int i = zzs & 127;
        while ((zzs & 128) == 128) {
            zzs = zzeyVar.zzs();
            i = (i << 7) | (zzs & 127);
        }
        return i;
    }
}
