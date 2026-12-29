package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfop implements zzhed {
    final /* synthetic */ zzfos zza;
    final /* synthetic */ zzfou zzb;

    public zzfop(zzfou zzfouVar, zzfos zzfosVar) {
        this.zza = zzfosVar;
        Objects.requireNonNull(zzfouVar);
        this.zzb = zzfouVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfou zzfouVar = this.zzb;
        synchronized (zzfouVar) {
            zzfouVar.zzf(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfou zzfouVar = this.zzb;
        synchronized (zzfouVar) {
            try {
                zzfouVar.zzf(null);
                zzfouVar.zze().addFirst(this.zza);
                if (zzfouVar.zzg() == 1) {
                    zzfouVar.zzd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
