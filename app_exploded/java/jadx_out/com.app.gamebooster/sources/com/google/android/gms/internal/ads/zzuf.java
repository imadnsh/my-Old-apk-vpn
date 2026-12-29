package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.net.telnet.TelnetCommand;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzuf {
    public static final zzgzl zza;

    static {
        Integer valueOf = Integer.valueOf(TelnetCommand.WONT);
        zza = Build.VERSION.SDK_INT < 32 ? zzgzl.zzl(12, valueOf, 6396, 4) : zzgzl.zzn(12, valueOf, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }

    public static int zza(zzqp zzqpVar) {
        int zzb = zzb(zzqpVar.zze());
        if (zzb != 0) {
            return zzb;
        }
        int zzb2 = zzb(zzqpVar.zzd());
        if (zzb2 != 0) {
            return zzb2;
        }
        return 12;
    }

    private static int zzb(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (zza.contains(num)) {
                return intValue;
            }
        }
        return 0;
    }
}
