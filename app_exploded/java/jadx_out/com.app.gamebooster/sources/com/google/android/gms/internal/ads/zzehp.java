package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzehp extends zzehn {
    private final Context zzg;
    private final Executor zzh;

    public zzehp(Context context, Executor executor) {
        this.zzg = context;
        this.zzh = executor;
        this.zzf = new zzcbj(context, com.google.android.gms.ads.internal.zzt.zzs().zza(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    try {
                        this.zzf.zzu().zzf(this.zze, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoZ)).booleanValue() ? new zzehm(this.zza, this.zze) : new zzehl(this));
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.zza.zzd(new zzeic(1));
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "RemoteSignalsClientTask.onConnected");
                        this.zza.zzd(new zzeic(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ListenableFuture zza(zzcch zzcchVar) {
        synchronized (this.zzb) {
            try {
                if (this.zzc) {
                    return this.zza;
                }
                this.zzc = true;
                this.zze = zzcchVar;
                this.zzf.checkAvailabilityAndConnect();
                zzcha zzchaVar = this.zza;
                zzchaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeho
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzehp.this.zzb();
                    }
                }, zzcgv.zzh);
                zzehn.zzc(this.zzg, zzchaVar, this.zzh);
                return zzchaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
