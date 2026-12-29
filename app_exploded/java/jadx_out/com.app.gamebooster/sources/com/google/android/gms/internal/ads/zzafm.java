package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzafm {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzafl zza(byte[] bArr) throws zzat {
        return zzb(new zzet(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if (r11 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzafl zzb(com.google.android.gms.internal.ads.zzet r11, boolean r12) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafm.zzb(com.google.android.gms.internal.ads.zzet, boolean):com.google.android.gms.internal.ads.zzafl");
    }

    private static int zzc(zzet zzetVar) {
        int zzj = zzetVar.zzj(5);
        return zzj == 31 ? zzetVar.zzj(6) + 32 : zzj;
    }

    private static int zzd(zzet zzetVar) throws zzat {
        int zzj = zzetVar.zzj(4);
        if (zzj == 15) {
            if (zzetVar.zzc() >= 24) {
                return zzetVar.zzj(24);
            }
            throw zzat.zzb("AAC header insufficient data", null);
        }
        if (zzj < 13) {
            return zzb[zzj];
        }
        throw zzat.zzb("AAC header wrong Sampling Frequency Index", null);
    }
}
