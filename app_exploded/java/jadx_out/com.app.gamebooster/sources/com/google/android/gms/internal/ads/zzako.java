package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzako implements zzao {
    public final List zza;

    public zzako(List list) {
        this.zza = list;
        boolean z = false;
        if (!list.isEmpty()) {
            long j = ((zzakn) list.get(0)).zzb;
            int i = 1;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                if (((zzakn) list.get(i)).zza < j) {
                    z = true;
                    break;
                } else {
                    j = ((zzakn) list.get(i)).zzb;
                    i++;
                }
            }
        }
        zzgvz.zza(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzako.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzako) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }
}
