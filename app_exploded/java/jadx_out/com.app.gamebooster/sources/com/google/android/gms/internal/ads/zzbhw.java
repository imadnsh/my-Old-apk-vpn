package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbhw implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzbhy zza;

    public zzbhw(zzbhy zzbhyVar) {
        Objects.requireNonNull(zzbhyVar);
        this.zza = zzbhyVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            try {
                if (zzbhyVar.zzi() != null) {
                    zzbhyVar.zzk(zzbhyVar.zzi().zzv());
                }
            } catch (DeadObjectException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                this.zza.zzg();
            }
            this.zza.zzh().notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            zzbhyVar.zzk(null);
            zzbhyVar.zzh().notifyAll();
        }
    }
}
