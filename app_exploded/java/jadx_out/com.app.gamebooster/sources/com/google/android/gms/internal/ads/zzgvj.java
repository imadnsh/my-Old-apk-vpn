package com.google.android.gms.internal.ads;

import org.apache.commons.p027io.IOUtils;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgvj extends zzgvi {
    private final char zza;

    public zzgvj(char c) {
        this.zza = c;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = IOUtils.DIR_SEPARATOR_WINDOWS;
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i = this.zza;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        String copyValueOf = String.copyValueOf(cArr);
        return GD0.m2530l("CharMatcher.is('", copyValueOf, new StringBuilder(String.valueOf(copyValueOf).length() + 18), "')");
    }

    @Override // com.google.android.gms.internal.ads.zzgvn
    public final boolean zzb(char c) {
        return c == this.zza;
    }
}
