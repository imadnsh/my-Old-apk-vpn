package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbi {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzbet zzd;

    public zzgbi(Context context, zzbet zzbetVar) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzgbj.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = zzbetVar;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd.zza()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        int zza = this.zzd.zza();
        return AbstractC13186t92.m34591i(zza, "FBAMTD", new StringBuilder(String.valueOf(zza).length() + 6));
    }

    private final String zzf() {
        int zza = this.zzd.zza();
        return AbstractC13186t92.m34591i(zza, "LATMTD", new StringBuilder(String.valueOf(zza).length() + 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(com.google.android.gms.internal.ads.zzbev r9, com.google.android.gms.internal.ads.zzgbo r10) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgbi.zza(com.google.android.gms.internal.ads.zzbev, com.google.android.gms.internal.ads.zzgbo):boolean");
    }

    public final zzgbh zzb(int i) {
        zzbfc zzc = zzc(1);
        if (zzc == null) {
            return null;
        }
        String zza = zzc.zza();
        File zza2 = zzgbj.zza(zza, "pcam.jar", zzd());
        if (!zza2.exists()) {
            zza2 = zzgbj.zza(zza, "pcam", zzd());
        }
        return new zzgbh(zzc, zza2, zzgbj.zza(zza, "pcbc", zzd()), zzgbj.zza(zza, "pcopt", zzd()));
    }

    public final zzbfc zzc(int i) {
        String string = i == 1 ? this.zzc.getString(zzf(), null) : this.zzc.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] stringToBytes = Hex.stringToBytes(string);
            zzifx zzifxVar = zzifx.zza;
            zzbfc zzg = zzbfc.zzg(zzifx.zzt(stringToBytes, 0, stringToBytes.length));
            String zza = zzg.zza();
            File zza2 = zzgbj.zza(zza, "pcam.jar", zzd());
            if (!zza2.exists()) {
                zza2 = zzgbj.zza(zza, "pcam", zzd());
            }
            File zza3 = zzgbj.zza(zza, "pcbc", zzd());
            if (zza2.exists()) {
                if (zza3.exists()) {
                    return zzg;
                }
            }
        } catch (zzihu unused) {
        }
        return null;
    }
}
