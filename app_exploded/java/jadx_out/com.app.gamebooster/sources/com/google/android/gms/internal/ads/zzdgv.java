package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzdgv extends zzdka {
    private boolean zzb;

    public zzdgv(Set set) {
        super(set);
        this.zzb = false;
    }

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzs(zzdgu.zza);
        this.zzb = true;
    }
}
