package com.google.android.gms.internal.playcore_hsdp;

import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzi implements zzg {
    private final zzk zza = new zzk();
    private volatile zzg zzb;
    private Object zzc;

    public zzi(zzg zzgVar) {
        this.zzb = zzgVar;
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj == null) {
            obj = AbstractC8323vk.m35203n("<supplier that returned ", String.valueOf(this.zzc), ">");
        }
        return AbstractC8323vk.m35203n("Suppliers.memoize(", obj.toString(), ")");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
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
