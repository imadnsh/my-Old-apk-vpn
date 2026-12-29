package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzeiv implements zzehh {
    final /* synthetic */ zzeiy zza;

    public zzeiv(zzeiy zzeiyVar) {
        Objects.requireNonNull(zzeiyVar);
        this.zza = zzeiyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzehh
    public final void zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqf)).booleanValue()) {
            zzeav zza = this.zza.zzd().zza();
            zza.zzc("action", "ptard");
            zza.zzc("ptard", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            zza.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzehh
    public final void zzb(RemoteException remoteException) {
        this.zza.zzc();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqg)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(remoteException, "Preconnect Remote");
        }
    }
}
