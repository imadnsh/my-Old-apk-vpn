package com.google.android.gms.internal.ads;

import android.graphics.Color;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzapa {
    public final String zza;
    public final int zzb;
    public final Integer zzc;
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzapa(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = num;
        this.zzd = num2;
        this.zze = f;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = z3;
        this.zzi = z4;
        this.zzj = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0117 A[Catch: RuntimeException -> 0x00ba, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00ba, blocks: (B:22:0x00c0, B:24:0x00c6, B:27:0x00d6, B:29:0x00da, B:32:0x00e9, B:34:0x00ed, B:37:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0117, B:46:0x011f, B:52:0x013d, B:50:0x0130, B:66:0x00a1, B:20:0x008d), top: B:19:0x008d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzapa zza(java.lang.String r20, com.google.android.gms.internal.ads.zzaoy r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzapa.zza(java.lang.String, com.google.android.gms.internal.ads.zzaoy):com.google.android.gms.internal.ads.zzapa");
    }

    public static Integer zzb(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzgvz.zza(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(zzhcr.zza(((parseLong >> 24) & 255) ^ 255), zzhcr.zza(parseLong & 255), zzhcr.zza((parseLong >> 8) & 255), zzhcr.zza((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            zzeh.zzd("SsaStyle", GD0.m2530l("Failed to parse color expression: '", str, new StringBuilder(String.valueOf(str).length() + 36), "'"), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzd(String str) {
        int parseInt;
        try {
            parseInt = Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
        }
        switch (parseInt) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return parseInt;
            default:
                MA2.m4666o(str, "Ignoring unknown alignment: ", "SsaStyle");
                return -1;
        }
    }

    private static boolean zze(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            zzeh.zzd("SsaStyle", GD0.m2530l("Failed to parse boolean value: '", str, new StringBuilder(String.valueOf(str).length() + 33), "'"), e);
            return false;
        }
    }
}
