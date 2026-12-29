package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgof {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzioz zzd;
    private final zzgsw zze;

    public zzgof(Context context, SharedPreferences sharedPreferences, zzioz zziozVar, zzgsw zzgswVar) {
        this.zzc = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        zzgbj.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = zziozVar;
        this.zze = zzgswVar;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(((zzbet) this.zzd.zzb()).zza()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        int zza = ((zzbet) this.zzd.zzb()).zza();
        return AbstractC13186t92.m34591i(zza, "FBAMTD", new StringBuilder(String.valueOf(zza).length() + 6));
    }

    private final String zzf() {
        int zza = ((zzbet) this.zzd.zzb()).zza();
        return AbstractC13186t92.m34591i(zza, "LATMTD", new StringBuilder(String.valueOf(zza).length() + 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012b A[LOOP:0: B:24:0x012b->B:30:0x0148, LOOP_START, PHI: r2
      0x012b: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:23:0x0129, B:30:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(com.google.android.gms.internal.ads.zzgil r7, byte[] r8, byte[] r9) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgof.zza(com.google.android.gms.internal.ads.zzgil, byte[], byte[]):boolean");
    }

    public final zzgbh zzb(int i) {
        zzgil zzc = zzc(1);
        if (zzc == null) {
            this.zze.zzb(15315);
            return null;
        }
        String zza = zzc.zza().zza();
        File zza2 = zzgbj.zza(zza, "pcam.jar", zzd());
        zza2.getClass();
        if (!zza2.exists()) {
            zza2 = zzgbj.zza(zza, "pcam", zzd());
            zza2.getClass();
        }
        File zza3 = zzgbj.zza(zza, "pcopt", zzd());
        zza3.getClass();
        File zza4 = zzgbj.zza(zza, "pcbc", zzd());
        zza4.getClass();
        return new zzgbh(zzc.zza(), zza2, zza4, zza3);
    }

    public final zzgil zzc(int i) {
        zzgil zze;
        String zza;
        File zza2;
        String string = i == 1 ? this.zzc.getString(zzf(), null) : this.zzc.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] stringToBytes = Hex.stringToBytes(string);
            zzifx zzifxVar = zzifx.zza;
            zze = zzgil.zze(zzifx.zzt(stringToBytes, 0, stringToBytes.length));
            zza = zze.zza().zza();
            zza2 = zzgbj.zza(zza, "pcam.jar", zzd());
        } catch (zzihu unused) {
            this.zze.zzb(15317);
        }
        if (zza2 == null) {
            throw null;
        }
        if (!zza2.exists() && (zza2 = zzgbj.zza(zza, "pcam", zzd())) == null) {
            throw null;
        }
        File zza3 = zzgbj.zza(zza, "pcbc", zzd());
        if (zza3 == null) {
            throw null;
        }
        if (zza2.exists() && zza3.exists()) {
            return zze;
        }
        return null;
    }
}
