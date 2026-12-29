package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzahh {
    private static final Pattern zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int zza = -1;
    public int zzb = -1;

    private final boolean zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = zzfq.zza;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.zza = parseInt;
            this.zzb = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean zza(zzap zzapVar) {
        zzgzb zze = zzapVar.zze(zzaka.class, zzahg.zza);
        int size = zze.size();
        int i = 0;
        while (i < size) {
            boolean zzc2 = zzc(((zzaka) zze.get(i)).zzc);
            i++;
            if (zzc2) {
                return true;
            }
        }
        zzgzb zze2 = zzapVar.zze(zzaki.class, zzahf.zza);
        int size2 = zze2.size();
        int i2 = 0;
        while (i2 < size2) {
            boolean zzc3 = zzc(((zzaki) zze2.get(i2)).zzc);
            i2++;
            if (zzc3) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzb() {
        return (this.zza == -1 || this.zzb == -1) ? false : true;
    }
}
