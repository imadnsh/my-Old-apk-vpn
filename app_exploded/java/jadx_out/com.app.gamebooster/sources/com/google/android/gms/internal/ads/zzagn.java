package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.net.nntp.NNTPReply;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagn {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] zzd = {64, 112, 128, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] zze = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    private static final int[] zzf = {5, 8, 10, 12};
    private static final int[] zzg = {6, 9, 12, 15};
    private static final int[] zzh = {2, 4, 6, 8};
    private static final int[] zzi = {9, 11, 13, 16};
    private static final int[] zzj = {5, 8, 10, 12};

    public static boolean zza(String str) {
        return Objects.equals(str, MimeTypes.AUDIO_DTS) || Objects.equals(str, MimeTypes.AUDIO_DTS_HD);
    }

    public static int zzb(int i) {
        if (i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368) {
            return 1;
        }
        if (i == 1683496997 || i == 622876772) {
            return 2;
        }
        if (i == 1078008818 || i == -233094848) {
            return 3;
        }
        return (i == 1908687592 || i == -398277519) ? 4 : 0;
    }

    public static zzv zzc(byte[] bArr, String str, String str2, int i, String str3, zzq zzqVar) {
        zzet zzl = zzl(bArr);
        zzl.zzh(60);
        int i2 = zzb[zzl.zzj(6)];
        int i3 = zzc[zzl.zzj(4)];
        int zzj2 = zzl.zzj(5);
        int i4 = zzj2 >= 29 ? -1 : (zzd[zzj2] * 1000) / 2;
        zzl.zzh(10);
        int i5 = i2 + (zzl.zzj(2) > 0 ? 1 : 0);
        zzt zztVar = new zzt();
        zztVar.zza(str);
        zztVar.zzn(MimeTypes.VIDEO_MP2T);
        zztVar.zzo(MimeTypes.AUDIO_DTS);
        zztVar.zzi(i4);
        zztVar.zzH(i5);
        zztVar.zzJ(i3);
        zztVar.zzs(null);
        zztVar.zze(str2);
        zztVar.zzg(i);
        return zztVar.zzQ();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zzd(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4e
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r7 = r7[r3]
        L1f:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r1 = r1 | r2
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5c
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r2 = 8
            r7 = r7[r2]
        L35:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r0 = r0 | r1
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5c
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r2 = 9
            r7 = r7[r2]
            goto L35
        L4e:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r7 = r7[r4]
            goto L1f
        L5c:
            if (r0 == 0) goto L62
            int r7 = r7 * 16
            int r7 = r7 / 14
        L62:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagn.zzd(byte[]):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0253, code lost:
    
        if ((r0.zzj(12) & 256) != 0) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzagm zze(byte[] r27) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagn.zze(byte[]):com.google.android.gms.internal.ads.zzagm");
    }

    public static int zzf(byte[] bArr) {
        zzet zzl = zzl(bArr);
        zzl.zzh(42);
        return zzl.zzj(true != zzl.zzi() ? 8 : 12) + 1;
    }

    public static zzagm zzg(byte[] bArr, AtomicInteger atomicInteger) throws zzat {
        long j;
        int i;
        AtomicInteger atomicInteger2;
        int i2;
        int i3;
        zzet zzl = zzl(bArr);
        int zzj2 = zzl.zzj(32);
        int zzk = zzk(zzl, zzf, true);
        int i4 = zzk + 1;
        char c = zzj2 == 1078008818 ? (char) 1 : (char) 0;
        if (c == 0) {
            j = C1848C.TIME_UNSET;
            i = C1848C.RATE_UNSET_INT;
        } else {
            if (!zzl.zzi()) {
                throw zzat.zzc("Only supports full channel mask-based audio presentation");
            }
            int i5 = zzk - 1;
            if (((bArr[zzk] & 255) | ((char) (bArr[i5] << 8))) != zzfq.zzM(bArr, 0, i5, 65535)) {
                throw zzat.zzb("CRC check failed", null);
            }
            int zzj3 = zzl.zzj(2);
            if (zzj3 == 0) {
                i2 = 512;
            } else if (zzj3 == 1) {
                i2 = NNTPReply.AUTHENTICATION_REQUIRED;
            } else {
                if (zzj3 != 2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(zzj3).length() + 51);
                    sb.append("Unsupported base duration index in DTS UHD header: ");
                    sb.append(zzj3);
                    throw zzat.zzb(sb.toString(), null);
                }
                i2 = 384;
            }
            int zzj4 = zzl.zzj(3) + 1;
            int zzj5 = zzl.zzj(2);
            if (zzj5 == 0) {
                i3 = 32000;
            } else if (zzj5 == 1) {
                i3 = 44100;
            } else {
                if (zzj5 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzj5).length() + 48);
                    sb2.append("Unsupported clock rate index in DTS UHD header: ");
                    sb2.append(zzj5);
                    throw zzat.zzb(sb2.toString(), null);
                }
                i3 = 48000;
            }
            if (zzl.zzi()) {
                zzl.zzh(36);
            }
            i = (1 << zzl.zzj(2)) * i3;
            j = zzfq.zzw(i2 * zzj4, C1848C.MICROS_PER_SECOND, i3, RoundingMode.DOWN);
        }
        int i6 = i;
        long j2 = j;
        int i7 = 0;
        for (char c2 = 0; c2 < c; c2 = 1) {
            i7 += zzk(zzl, zzg, true);
        }
        for (int i8 = 0; i8 <= 0; i8++) {
            if (c != 0) {
                atomicInteger2 = atomicInteger;
                atomicInteger2.set(zzk(zzl, zzh, true));
            } else {
                atomicInteger2 = atomicInteger;
            }
            i7 += atomicInteger2.get() != 0 ? zzk(zzl, zzi, true) : 0;
        }
        return new zzagm(MimeTypes.AUDIO_DTS_X, 2, i6, i4 + i7, j2, 0, null);
    }

    public static int zzh(byte[] bArr) {
        zzet zzl = zzl(bArr);
        zzl.zzh(32);
        return zzk(zzl, zzj, true) + 1;
    }

    public static zzv zzi(zzagp zzagpVar, int i, zzv zzvVar) throws IOException {
        zzey zzeyVar = new zzey(i);
        if (zzagpVar.zzh(zzeyVar.zzi(), 0, i, true)) {
            zzagpVar.zzl();
            int zzr = zzeyVar.zzr();
            if (zzb(zzr) == 1) {
                if (zzeyVar.zzd() >= 10) {
                    byte[] bArr = new byte[10];
                    zzeyVar.zzm(bArr, 0, 10);
                    int zzd2 = zzd(bArr);
                    if (zzeyVar.zze() >= zzd2 + 4) {
                        zzeyVar.zzh(zzd2);
                        zzr = zzeyVar.zzr();
                    }
                }
            }
            if (zzb(zzr) == 2 && zzeyVar.zzd() >= 7) {
                int zzg2 = zzeyVar.zzg();
                byte[] bArr2 = new byte[7];
                zzeyVar.zzm(bArr2, 0, 7);
                zzeyVar.zzh(zzg2);
                int zzf2 = zzf(bArr2);
                if (zzf2 > 0 && zzeyVar.zzd() >= zzf2) {
                    byte[] bArr3 = new byte[zzf2];
                    zzeyVar.zzm(bArr3, 0, zzf2);
                    String str = zze(bArr3).zza;
                    String str2 = zzvVar.zzp;
                    if (str == null) {
                        str = MimeTypes.AUDIO_DTS_HD;
                    }
                    if (!Objects.equals(str2, str)) {
                        zzt zza2 = zzvVar.zza();
                        zza2.zzo(str);
                        return zza2.zzQ();
                    }
                }
            }
        }
        return zzvVar;
    }

    private static int zzj(int i) {
        int i2 = i & 1;
        if ((i & 2) != 0) {
            i2 += 2;
        }
        if ((i & 4) != 0) {
            i2 += 2;
        }
        if ((i & 8) != 0) {
            i2++;
        }
        if ((i & 16) != 0) {
            i2++;
        }
        if ((i & 32) != 0) {
            i2 += 2;
        }
        if ((i & 64) != 0) {
            i2 += 2;
        }
        if ((i & 128) != 0) {
            i2++;
        }
        if ((i & 256) != 0) {
            i2++;
        }
        if ((i & 512) != 0) {
            i2 += 2;
        }
        if ((i & 1024) != 0) {
            i2 += 2;
        }
        if ((i & 2048) != 0) {
            i2 += 2;
        }
        if ((i & 4096) != 0) {
            i2++;
        }
        if ((i & 8192) != 0) {
            i2 += 2;
        }
        if ((i & 16384) != 0) {
            i2++;
        }
        return (i & 32768) != 0 ? i2 + 2 : i2;
    }

    private static int zzk(zzet zzetVar, int[] iArr, boolean z) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && zzetVar.zzi(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return zzetVar.zzj(iArr[i]) + i3;
    }

    private static zzet zzl(byte[] bArr) {
        byte b = bArr[0];
        if (b == Byte.MAX_VALUE || b == 100 || b == 64 || b == 113) {
            return new zzet(bArr, bArr.length);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = copyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b3 = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b3;
            }
        }
        int length = copyOf.length;
        zzet zzetVar = new zzet(copyOf, length);
        if (copyOf[0] == 31) {
            zzet zzetVar2 = new zzet(copyOf, length);
            while (zzetVar2.zzc() >= 16) {
                zzetVar2.zzh(2);
                zzetVar.zzp(zzetVar2.zzj(14), 14);
            }
        }
        zzetVar.zzb(copyOf, copyOf.length);
        return zzetVar;
    }
}
