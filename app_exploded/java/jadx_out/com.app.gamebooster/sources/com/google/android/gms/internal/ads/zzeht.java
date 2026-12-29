package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeht extends zzehn {
    private String zzg;
    private int zzh = 1;

    public zzeht(Context context) {
        this.zzf = new zzcbj(context, com.google.android.gms.ads.internal.zzt.zzs().zza(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    try {
                        int i = this.zzh;
                        if (i == 2) {
                            this.zzf.zzu().zzg(this.zze, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoZ)).booleanValue() ? new zzehm(this.zza, this.zze) : new zzehl(this));
                        } else if (i == 3) {
                            this.zzf.zzu().zzh(this.zzg, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoZ)).booleanValue() ? new zzehm(this.zza, this.zze) : new zzehl(this));
                        } else {
                            this.zza.zzd(new zzeic(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.zza.zzd(new zzeic(1));
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "RemoteUrlAndCacheKeyClientTask.onConnected");
                        this.zza.zzd(new zzeic(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzehn, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Cannot connect to remote service, fallback to local instance.");
        this.zza.zzd(new zzeic(1));
    }

    public final ListenableFuture zza(zzcch zzcchVar) {
        synchronized (this.zzb) {
            try {
                int i = this.zzh;
                if (i != 1 && i != 2) {
                    return zzheh.zzc(new zzeic(2));
                }
                if (this.zzc) {
                    return this.zza;
                }
                this.zzh = 2;
                this.zzc = true;
                this.zze = zzcchVar;
                this.zzf.checkAvailabilityAndConnect();
                zzcha zzchaVar = this.zza;
                zzchaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzehs
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzeht.this.zzb();
                    }
                }, zzcgv.zzh);
                return zzchaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ListenableFuture zzd(String str) {
        synchronized (this.zzb) {
            try {
                int i = this.zzh;
                if (i != 1 && i != 3) {
                    return zzheh.zzc(new zzeic(2));
                }
                if (this.zzc) {
                    return this.zza;
                }
                this.zzh = 3;
                this.zzc = true;
                this.zzg = str;
                this.zzf.checkAvailabilityAndConnect();
                zzcha zzchaVar = this.zza;
                zzchaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzehr
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzeht.this.zzb();
                    }
                }, zzcgv.zzh);
                return zzchaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
