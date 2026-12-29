package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbhx implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzbhy zza;

    public zzbhx(zzbhy zzbhyVar) {
        Objects.requireNonNull(zzbhyVar);
        this.zza = zzbhyVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            try {
                zzbhyVar.zzk(null);
                if (zzbhyVar.zzi() != null) {
                    zzbhyVar.zzj(null);
                }
                zzbhyVar.zzh().notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
