package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzept extends zzbxy {
    final /* synthetic */ zzepu zza;
    private final zzeng zzb;

    public /* synthetic */ zzept(zzepu zzepuVar, zzeng zzengVar, byte[] bArr) {
        Objects.requireNonNull(zzepuVar);
        this.zza = zzepuVar;
        this.zzb = zzengVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zze(zzbwv zzbwvVar) throws RemoteException {
        this.zza.zzc(zzbwvVar);
        ((zzeos) this.zzb.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zzf(String str) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzx(zzeVar);
    }
}
