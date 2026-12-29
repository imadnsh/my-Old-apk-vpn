package com.google.android.gms.internal.ads;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarf {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zza(com.google.android.gms.internal.ads.zzet r18, com.google.android.gms.internal.ads.zzard r19) throws com.google.android.gms.internal.ads.zzat {
        /*
            r0 = r18
            r1 = r19
            r0.zze()
            r2 = 3
            r3 = 8
            int r2 = zzf(r0, r2, r3, r3)
            r1.zza = r2
            r4 = 0
            r5 = -1
            if (r2 == r5) goto Ld1
            r2 = 2
            int r6 = java.lang.Math.max(r2, r3)
            r7 = 32
            int r6 = java.lang.Math.max(r6, r7)
            r8 = 63
            r9 = 1
            if (r6 > r8) goto L26
            r6 = r9
            goto L27
        L26:
            r6 = r4
        L27:
            com.google.android.gms.internal.ads.zzgvz.zza(r6)
            r10 = 3
            r12 = 255(0xff, double:1.26E-321)
            long r14 = java.lang.Math.addExact(r10, r12)
            r16 = r10
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            java.lang.Math.addExact(r14, r10)
            int r6 = r0.zzc()
            r10 = -1
            if (r6 >= r2) goto L46
        L44:
            r14 = r10
            goto L6f
        L46:
            long r14 = r0.zzk(r2)
            int r6 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r6 != 0) goto L6f
            int r6 = r0.zzc()
            if (r6 >= r3) goto L55
            goto L44
        L55:
            long r14 = r0.zzk(r3)
            long r16 = r14 + r16
            int r3 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r3 != 0) goto L6d
            int r3 = r0.zzc()
            if (r3 >= r7) goto L66
            goto L44
        L66:
            long r6 = r0.zzk(r7)
            long r14 = r6 + r16
            goto L6f
        L6d:
            r14 = r16
        L6f:
            r1.zzb = r14
            int r3 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r3 != 0) goto L76
            return r4
        L76:
            r6 = 16
            int r3 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r3 > 0) goto Lb1
            r6 = 0
            int r3 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r3 != 0) goto La3
            int r3 = r1.zza
            r6 = 0
            if (r3 == r9) goto L9c
            if (r3 == r2) goto L95
            r2 = 17
            if (r3 == r2) goto L8e
            goto La3
        L8e:
            java.lang.String r0 = "AudioTruncation packet with invalid packet label 0"
            com.google.android.gms.internal.ads.zzat r0 = com.google.android.gms.internal.ads.zzat.zzb(r0, r6)
            throw r0
        L95:
            java.lang.String r0 = "Mpegh3daFrame packet with invalid packet label 0"
            com.google.android.gms.internal.ads.zzat r0 = com.google.android.gms.internal.ads.zzat.zzb(r0, r6)
            throw r0
        L9c:
            java.lang.String r0 = "Mpegh3daConfig packet with invalid packet label 0"
            com.google.android.gms.internal.ads.zzat r0 = com.google.android.gms.internal.ads.zzat.zzb(r0, r6)
            throw r0
        La3:
            r2 = 11
            r3 = 24
            int r0 = zzf(r0, r2, r3, r3)
            r1.zzc = r0
            if (r0 == r5) goto Lb0
            return r9
        Lb0:
            return r4
        Lb1:
            java.lang.String r0 = java.lang.String.valueOf(r14)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 49
            r1.<init>(r0)
            java.lang.String r0 = "Contains sub-stream with an invalid packet label "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = r1.toString()
            com.google.android.gms.internal.ads.zzat r0 = com.google.android.gms.internal.ads.zzat.zzc(r0)
            throw r0
        Ld1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzarf.zza(com.google.android.gms.internal.ads.zzet, com.google.android.gms.internal.ads.zzard):boolean");
    }

    public static zzare zzb(zzet zzetVar) throws zzat {
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        char c2;
        int zzj = zzetVar.zzj(8);
        int i6 = 5;
        int zzj2 = zzetVar.zzj(5);
        if (zzj2 != 31) {
            switch (zzj2) {
                case 0:
                    i = 96000;
                    break;
                case 1:
                    i = 88200;
                    break;
                case 2:
                    i = 64000;
                    break;
                case 3:
                    i = 48000;
                    break;
                case 4:
                    i = 44100;
                    break;
                case 5:
                    i = 32000;
                    break;
                case 6:
                    i = 24000;
                    break;
                case 7:
                    i = 22050;
                    break;
                case 8:
                    i = 16000;
                    break;
                case 9:
                    i = 12000;
                    break;
                case 10:
                    i = 11025;
                    break;
                case 11:
                    i = 8000;
                    break;
                case 12:
                    i = 7350;
                    break;
                case 13:
                case 14:
                default:
                    StringBuilder sb = new StringBuilder(String.valueOf(zzj2).length() + 32);
                    sb.append("Unsupported sampling rate index ");
                    sb.append(zzj2);
                    throw zzat.zzc(sb.toString());
                case 15:
                    i = 57600;
                    break;
                case 16:
                    i = 51200;
                    break;
                case 17:
                    i = 40000;
                    break;
                case 18:
                    i = 38400;
                    break;
                case 19:
                    i = 34150;
                    break;
                case 20:
                    i = 28800;
                    break;
                case 21:
                    i = 25600;
                    break;
                case 22:
                    i = BrandSafetyUtils.f38774h;
                    break;
                case 23:
                    i = 19200;
                    break;
                case 24:
                    i = 17075;
                    break;
                case 25:
                    i = 14400;
                    break;
                case 26:
                    i = 12800;
                    break;
                case 27:
                    i = 9600;
                    break;
            }
        } else {
            i = zzetVar.zzj(24);
        }
        int zzj3 = zzetVar.zzj(3);
        int i7 = 1;
        if (zzj3 == 0) {
            i2 = 768;
        } else if (zzj3 == 1) {
            i2 = 1024;
        } else if (zzj3 == 2 || zzj3 == 3) {
            i2 = 2048;
        } else {
            if (zzj3 != 4) {
                StringBuilder sb2 = new StringBuilder(MA2.m4652a(zzj3, 36));
                sb2.append("Unsupported coreSbrFrameLengthIndex ");
                sb2.append(zzj3);
                throw zzat.zzc(sb2.toString());
            }
            i2 = 4096;
        }
        if (zzj3 == 0 || zzj3 == 1) {
            c = 0;
        } else if (zzj3 == 2) {
            c = 2;
        } else if (zzj3 == 3) {
            c = 3;
        } else {
            if (zzj3 != 4) {
                StringBuilder sb3 = new StringBuilder(MA2.m4652a(zzj3, 36));
                sb3.append("Unsupported coreSbrFrameLengthIndex ");
                sb3.append(zzj3);
                throw zzat.zzc(sb3.toString());
            }
            c = 1;
        }
        zzetVar.zzh(2);
        zzc(zzetVar);
        int zzj4 = zzetVar.zzj(5);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = 16;
            if (i8 < zzj4 + 1) {
                int zzj5 = zzetVar.zzj(3);
                i9 += zzf(zzetVar, 5, 8, 16) + 1;
                if ((zzj5 == 0 || zzj5 == 2) && zzetVar.zzi()) {
                    zzc(zzetVar);
                }
                i8++;
            } else {
                int zzf = zzf(zzetVar, 4, 8, 16) + 1;
                zzetVar.zzg();
                int i11 = 0;
                while (true) {
                    double d = 2.0d;
                    if (i11 >= zzf) {
                        int i12 = zzj;
                        byte[] bArr = null;
                        if (zzetVar.zzi()) {
                            int zzf2 = zzf(zzetVar, 2, 4, 8) + 1;
                            for (int i13 = 0; i13 < zzf2; i13++) {
                                int zzf3 = zzf(zzetVar, 4, 8, 16);
                                int zzf4 = zzf(zzetVar, 4, 8, 16);
                                if (zzf3 == 7) {
                                    int zzj6 = zzetVar.zzj(4) + 1;
                                    zzetVar.zzh(4);
                                    byte[] bArr2 = new byte[zzj6];
                                    for (int i14 = 0; i14 < zzj6; i14++) {
                                        bArr2[i14] = (byte) zzetVar.zzj(8);
                                    }
                                    bArr = bArr2;
                                } else {
                                    zzetVar.zzh(zzf4 * 8);
                                }
                            }
                        }
                        byte[] bArr3 = bArr;
                        switch (i) {
                            case 14700:
                            case 16000:
                                d = 3.0d;
                                break;
                            case 22050:
                            case 24000:
                                break;
                            case 29400:
                            case 32000:
                            case 58800:
                            case 64000:
                                d = 1.5d;
                                break;
                            case 44100:
                            case 48000:
                            case 88200:
                            case 96000:
                                d = 1.0d;
                                break;
                            default:
                                StringBuilder sb4 = new StringBuilder(String.valueOf(i).length() + 26);
                                sb4.append("Unsupported sampling rate ");
                                sb4.append(i);
                                throw zzat.zzc(sb4.toString());
                        }
                        return new zzare(i12, (int) (i * d), (int) (i2 * d), bArr3, null);
                    }
                    int zzj7 = zzetVar.zzj(2);
                    if (zzj7 == 0) {
                        i3 = zzj;
                        i4 = i7;
                        zzd(zzetVar);
                        if (c > 0) {
                            zze(zzetVar);
                        }
                    } else if (zzj7 == i7) {
                        i4 = i7;
                        if (zzd(zzetVar)) {
                            zzetVar.zzg();
                        }
                        if (c > 0) {
                            zze(zzetVar);
                            i5 = zzetVar.zzj(2);
                            c2 = c;
                        } else {
                            i5 = 0;
                            c2 = 0;
                        }
                        if (i5 > 0) {
                            zzetVar.zzh(6);
                            int zzj8 = zzetVar.zzj(2);
                            zzetVar.zzh(4);
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(i6);
                            }
                            if (i5 == 2 || i5 == 3) {
                                zzetVar.zzh(6);
                            }
                            if (zzj8 == 2) {
                                zzetVar.zzg();
                            }
                        }
                        i3 = zzj;
                        int floor = ((int) Math.floor(Math.log(i9 - 1) / Math.log(2.0d))) + 1;
                        int zzj9 = zzetVar.zzj(2);
                        if (zzj9 > 0 && zzetVar.zzi()) {
                            zzetVar.zzh(floor);
                        }
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(floor);
                        }
                        if (c2 == 0 && zzj9 == 0) {
                            zzetVar.zzg();
                        }
                    } else if (zzj7 != 3) {
                        i3 = zzj;
                        i4 = i7;
                    } else {
                        zzf(zzetVar, 4, 8, i10);
                        int zzf5 = zzf(zzetVar, 4, 8, i10);
                        i4 = i7;
                        if (zzetVar.zzi()) {
                            zzf(zzetVar, 8, i10, 0);
                        }
                        zzetVar.zzg();
                        if (zzf5 > 0) {
                            zzetVar.zzh(zzf5 * 8);
                        }
                        i3 = zzj;
                    }
                    i11++;
                    zzj = i3;
                    i7 = i4;
                    i6 = 5;
                    i10 = 16;
                }
            }
        }
    }

    private static void zzc(zzet zzetVar) {
        int zzj;
        int zzj2 = zzetVar.zzj(2);
        if (zzj2 == 0) {
            zzetVar.zzh(6);
            return;
        }
        int zzf = zzf(zzetVar, 5, 8, 16) + 1;
        if (zzj2 == 1) {
            zzetVar.zzh(zzf * 7);
            return;
        }
        if (zzj2 == 2) {
            boolean zzi = zzetVar.zzi();
            int i = true != zzi ? 5 : 1;
            int i2 = true == zzi ? 7 : 5;
            int i3 = true == zzi ? 8 : 6;
            int i4 = 0;
            while (i4 < zzf) {
                if (zzetVar.zzi()) {
                    zzetVar.zzh(7);
                    zzj = 0;
                } else {
                    if (zzetVar.zzj(2) == 3 && zzetVar.zzj(i2) * i != 0) {
                        zzetVar.zzg();
                    }
                    zzj = zzetVar.zzj(i3) * i;
                    if (zzj != 0 && zzj != 180) {
                        zzetVar.zzg();
                    }
                    zzetVar.zzg();
                }
                if (zzj != 0 && zzj != 180 && zzetVar.zzi()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    private static boolean zzd(zzet zzetVar) {
        zzetVar.zzh(3);
        boolean zzi = zzetVar.zzi();
        if (zzi) {
            zzetVar.zzh(13);
        }
        return zzi;
    }

    private static void zze(zzet zzetVar) {
        zzetVar.zzh(3);
        zzetVar.zzh(8);
        boolean zzi = zzetVar.zzi();
        boolean zzi2 = zzetVar.zzi();
        if (zzi) {
            zzetVar.zzh(5);
        }
        if (zzi2) {
            zzetVar.zzh(6);
        }
    }

    private static int zzf(zzet zzetVar, int i, int i2, int i3) {
        zzgvz.zza(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        Math.addExact(Math.addExact(i4, i5), 1 << i3);
        if (zzetVar.zzc() < i) {
            return -1;
        }
        int zzj = zzetVar.zzj(i);
        if (zzj == i4) {
            if (zzetVar.zzc() < i2) {
                return -1;
            }
            int zzj2 = zzetVar.zzj(i2);
            zzj += zzj2;
            if (zzj2 == i5) {
                if (zzetVar.zzc() < i3) {
                    return -1;
                }
                return zzetVar.zzj(i3) + zzj;
            }
        }
        return zzj;
    }
}
