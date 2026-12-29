package com.google.android.gms.internal.ads;

import android.os.Build;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqq {
    public static final /* synthetic */ int zza = 0;

    static {
        Charset.forName(Constants.ENCODING);
    }

    public static boolean zza() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static Integer zzb() {
        if (zza()) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }

    public static boolean zzc(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzd(zzhgo zzhgoVar) {
        for (int i = 0; i < zzhgoVar.zzd(); i++) {
            zzhgl zze = ((zzhgn) zzhgoVar).zze(i);
            if (zze.zzd() && zze.zzb().equals(zzhge.zza)) {
                return true;
            }
        }
        return false;
    }
}
