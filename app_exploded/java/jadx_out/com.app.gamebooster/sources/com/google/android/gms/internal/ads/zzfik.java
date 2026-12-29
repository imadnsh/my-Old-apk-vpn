package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfik implements zzfor {
    private final zzfjh zza;

    public zzfik(zzfjh zzfjhVar) {
        this.zza = zzfjhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfor
    public final ListenableFuture zza(zzfos zzfosVar) {
        zzfin zzfinVar = (zzfin) zzfosVar;
        return ((zzfij) this.zza).zzb(zzfinVar.zzb, zzfinVar.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfor
    public final void zzb(zzfoh zzfohVar) {
        zzfohVar.zza = ((zzfij) this.zza).zza();
    }
}
