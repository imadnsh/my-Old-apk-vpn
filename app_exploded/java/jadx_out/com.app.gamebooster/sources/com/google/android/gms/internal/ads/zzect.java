package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzect extends zzcdo {
    final /* synthetic */ zzecu zza;

    public zzect(zzecu zzecuVar) {
        Objects.requireNonNull(zzecuVar);
        this.zza = zzecuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zze() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzm(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzf() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzo(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzg(zzcdj zzcdjVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzp(zzecuVar.zzd(), zzcdjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzh(int i) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzn(zzecuVar.zzd(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzi(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzn(zzecuVar.zzd(), zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzj() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzq(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzk() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzr(zzecuVar.zzd());
    }
}
