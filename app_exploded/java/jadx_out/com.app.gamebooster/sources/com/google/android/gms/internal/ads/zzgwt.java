package com.google.android.gms.internal.ads;

import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgwt implements zzgwr {
    private final zzgwx zza = new zzgwx();
    private volatile zzgwr zzb;
    private Object zzc;

    public zzgwt(zzgwr zzgwrVar) {
        this.zzb = zzgwrVar;
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj == null) {
            String valueOf = String.valueOf(this.zzc);
            obj = GD0.m2530l("<supplier that returned ", valueOf, new StringBuilder(valueOf.length() + 25), ">");
        }
        String obj2 = obj.toString();
        return GD0.m2530l("Suppliers.memoize(", obj2, new StringBuilder(obj2.length() + 19), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgwr
    public final Object zza() {
        if (this.zzb != null) {
            synchronized (this.zza) {
                try {
                    if (this.zzb != null) {
                        Object zza = this.zzb.zza();
                        this.zzc = zza;
                        this.zzb = null;
                        return zza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
