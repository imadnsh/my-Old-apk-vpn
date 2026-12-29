package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdnf extends zzdka {
    private boolean zzb;

    public zzdnf(Set set) {
        super(set);
    }

    public final void zza() {
        zzs(zzdne.zza);
    }

    public final void zzb() {
        zzs(zzdna.zza);
    }

    public final synchronized void zzc() {
        zzs(zzdnb.zza);
        this.zzb = true;
    }

    public final synchronized void zzd() {
        try {
            if (!this.zzb) {
                zzs(zzdnd.zza);
                this.zzb = true;
            }
            zzs(zzdnc.zza);
        } catch (Throwable th) {
            throw th;
        }
    }
}
