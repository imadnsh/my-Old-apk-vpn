package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzecs extends zzcds {
    final /* synthetic */ zzecu zza;

    public zzecs(zzecu zzecuVar) {
        Objects.requireNonNull(zzecuVar);
        this.zza = zzecuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zze() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzk(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzf(int i) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzl(zzecuVar.zzd(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzl(zzecuVar.zzd(), zzeVar.zza);
    }
}
