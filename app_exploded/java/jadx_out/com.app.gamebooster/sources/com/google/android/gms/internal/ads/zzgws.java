package com.google.android.gms.internal.ads;

import java.io.Serializable;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgws implements Serializable, zzgwr {
    final zzgwr zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzgwx zzd = new zzgwx();

    public zzgws(zzgwr zzgwrVar) {
        this.zza = zzgwrVar;
    }

    public final String toString() {
        Object obj;
        if (this.zzb) {
            String valueOf = String.valueOf(this.zzc);
            obj = GD0.m2530l("<supplier that returned ", valueOf, new StringBuilder(valueOf.length() + 25), ">");
        } else {
            obj = this.zza;
        }
        String obj2 = obj.toString();
        return GD0.m2530l("Suppliers.memoize(", obj2, new StringBuilder(obj2.length() + 19), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object zza = this.zza.zza();
                        this.zzc = zza;
                        this.zzb = true;
                        return zza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
