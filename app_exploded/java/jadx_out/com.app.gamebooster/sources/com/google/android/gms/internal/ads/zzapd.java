package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzapd {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzgzl zze = zzgzl.zzj("auto", "none");
    private static final zzgzl zzf = zzgzl.zzk("dot", "sesame", "circle");
    private static final zzgzl zzg = zzgzl.zzj("filled", "open");
    private static final zzgzl zzh = zzgzl.zzk("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzapd(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    public static zzapd zza(String str) {
        boolean z;
        if (str == null) {
            return null;
        }
        String zza = zzgvh.zza(str.trim());
        if (zza.isEmpty()) {
            return null;
        }
        zzgzl zzq = zzgzl.zzq(TextUtils.split(zza, zzd));
        String str2 = (String) zzgzp.zzb(zzhbl.zza(zzh, zzq), "outside");
        int hashCode = str2.hashCode();
        int i = -1;
        int i2 = 0;
        if (hashCode != -1106037339) {
            if (hashCode == 92734940 && str2.equals("after")) {
                z = false;
            }
            z = -1;
        } else {
            if (str2.equals("outside")) {
                z = true;
            }
            z = -1;
        }
        int i3 = z ? !z ? 1 : -2 : 2;
        zzhbk zza2 = zzhbl.zza(zze, zzq);
        if (zza2.isEmpty()) {
            zzhbk zza3 = zzhbl.zza(zzg, zzq);
            zzhbk zza4 = zzhbl.zza(zzf, zzq);
            if (!zza3.isEmpty() || !zza4.isEmpty()) {
                String str3 = (String) zzgzp.zzb(zza3, "filled");
                int i4 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzgzp.zzb(zza4, "circle");
                int hashCode2 = str4.hashCode();
                if (hashCode2 != -905816648) {
                    if (hashCode2 == 99657 && str4.equals("dot")) {
                        i = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i = 1;
                }
                if (i == 0) {
                    i = 2;
                } else if (i != 1) {
                    i2 = i4;
                    i = 1;
                } else {
                    i = 3;
                }
                i2 = i4;
            }
        } else {
            String str5 = (String) zza2.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i = 0;
            }
        }
        return new zzapd(i, i2, i3);
    }
}
