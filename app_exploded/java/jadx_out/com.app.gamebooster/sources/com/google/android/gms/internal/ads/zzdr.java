package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.net.ftp.FTPReply;
import p000.GD0;
import p000.MA2;

@SuppressLint({"InlinedApi"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzdr {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {"", "A", "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");
    private static final byte[] zze = {-75, 0, 60, 0, 1, 4};
    private static final byte[] zzf = {-75, 0, -112, 0, 1};

    public static zzgzb zza(byte b, byte b2, byte b3, byte b4) {
        return zzgzb.zzj(new byte[]{1, 1, b, 2, 1, b2, 3, 1, b3, 4, 1, b4});
    }

    public static String zzb(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String zzc(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        int i5;
        Object[] objArr = {zzc[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)};
        String str = zzfq.zza;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i6 = 6;
        while (true) {
            if (i6 <= 0) {
                break;
            }
            int i7 = i6 - 1;
            if (iArr[i7] != 0) {
                break;
            }
            i6 = i7;
        }
        for (i5 = 0; i5 < i6; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static String zzd(byte[] bArr) {
        int length = bArr.length;
        zzgvz.zzd(length >= 17, "Invalid APV CSD length: %s", length);
        byte b = bArr[0];
        zzgvz.zzd(b == 1, "Invalid APV CSD version: %s", b);
        int unsignedInt = Byte.toUnsignedInt(bArr[5]);
        int unsignedInt2 = Byte.toUnsignedInt(bArr[6]);
        int unsignedInt3 = Byte.toUnsignedInt(bArr[7]);
        String str = zzfq.zza;
        Locale locale = Locale.US;
        StringBuilder m2533o = GD0.m2533o(unsignedInt, "apv1.apvf", unsignedInt2, ".apvl", ".apvb");
        m2533o.append(unsignedInt3);
        return m2533o.toString();
    }

    public static Pair zze(zzv zzvVar) {
        zzdq zzf2 = zzf(zzvVar);
        if (zzf2 == null || !zzf2.zzc()) {
            return null;
        }
        return new Pair(Integer.valueOf(zzf2.zza()), Integer.valueOf(zzf2.zzb()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0148, code lost:
    
        if (r0.equals("12") != false) goto L98;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x048a A[Catch: NumberFormatException -> 0x04a6, TryCatch #1 {NumberFormatException -> 0x04a6, blocks: (B:230:0x0431, B:232:0x0445, B:243:0x0463, B:246:0x048a, B:248:0x049e), top: B:229:0x0431 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x049e A[Catch: NumberFormatException -> 0x04a6, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x04a6, blocks: (B:230:0x0431, B:232:0x0445, B:243:0x0463, B:246:0x048a, B:248:0x049e), top: B:229:0x0431 }] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0a45  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzdq zzf(com.google.android.gms.internal.ads.zzv r28) {
        /*
            Method dump skipped, instructions count: 3096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdr.zzf(com.google.android.gms.internal.ads.zzv):com.google.android.gms.internal.ads.zzdq");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009f, code lost:
    
        if (r11.equals("L123") != false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzdq zzg(java.lang.String r10, java.lang.String[] r11, com.google.android.gms.internal.ads.zzi r12) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdr.zzg(java.lang.String, java.lang.String[], com.google.android.gms.internal.ads.zzi):com.google.android.gms.internal.ads.zzdq");
    }

    public static byte[] zzh(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }

    public static boolean zzi(ByteBuffer byteBuffer, int i, int i2) {
        byte[] bArr = zze;
        int length = bArr.length;
        if (i2 - i < 6) {
            return false;
        }
        for (int i3 = 0; i3 < 6; i3++) {
            if (byteBuffer.get(i + i3) != bArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzj(byte[] bArr, int i) {
        byte[] bArr2 = zzf;
        int length = bArr2.length;
        if (i < 5) {
            return false;
        }
        for (int i2 = 0; i2 < 5; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzk(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = zzf;
        int length = bArr.length;
        if (remaining < 5) {
            return false;
        }
        int position = byteBuffer.position();
        for (int i = 0; i < 5; i++) {
            if (byteBuffer.get(position + i) != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    private static int zzl(int i, int i2) {
        switch (i) {
            case 30:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 33:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 93:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 120:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 123:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case FTPReply.FILE_STATUS_OK /* 150 */:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 153:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 180:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 183:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case AD_NOT_LOADED_VALUE:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            case 213:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                MA2.m4663l(MA2.m4652a(i2, 23), "Unrecognized APV band: ", i2, "CodecSpecificDataUtil");
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                MA2.m4669r(new StringBuilder(String.valueOf(i).length() + 30), "Unrecognized APV level index: ", i, "CodecSpecificDataUtil");
                break;
        }
        return -1;
    }
}
