package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbik implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzbic zza;
    final /* synthetic */ zzcha zzb;
    final /* synthetic */ zzbim zzc;

    public zzbik(zzbim zzbimVar, zzbic zzbicVar, zzcha zzchaVar) {
        this.zza = zzbicVar;
        this.zzb = zzchaVar;
        Objects.requireNonNull(zzbimVar);
        this.zzc = zzbimVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbim zzbimVar = this.zzc;
        synchronized (zzbimVar.zzf()) {
            try {
                if (zzbimVar.zzd()) {
                    return;
                }
                zzbimVar.zze(true);
                final zzbib zzc = zzbimVar.zzc();
                if (zzc == null) {
                    return;
                }
                zzher zzherVar = zzcgv.zza;
                final zzbic zzbicVar = this.zza;
                final zzcha zzchaVar = this.zzb;
                final ListenableFuture submit = zzherVar.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbij
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcha zzchaVar2 = zzchaVar;
                        zzbib zzbibVar = zzc;
                        zzbik zzbikVar = zzbik.this;
                        try {
                            zzbie zzv = zzbibVar.zzv();
                            boolean zzu = zzbibVar.zzu();
                            zzbic zzbicVar2 = zzbicVar;
                            zzbhz zzf = zzu ? zzv.zzf(zzbicVar2) : zzv.zze(zzbicVar2);
                            if (!zzf.zza()) {
                                zzchaVar2.zzd(new RuntimeException("No entry contents."));
                                zzbikVar.zzc.zzb();
                                return;
                            }
                            zzbih zzbihVar = new zzbih(zzbikVar, zzf.zzb(), 1);
                            int read = zzbihVar.read();
                            if (read == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzbihVar.unread(read);
                            zzchaVar2.zzc(zzbio.zza(zzbihVar, zzf.zzd(), zzf.zzg(), zzf.zzf(), zzf.zze()));
                        } catch (RemoteException e) {
                            e = e;
                            int i = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                            zzchaVar2.zzd(e);
                            zzbikVar.zzc.zzb();
                        } catch (IOException e2) {
                            e = e2;
                            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                            zzchaVar2.zzd(e);
                            zzbikVar.zzc.zzb();
                        }
                    }
                });
                zzchaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbii
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        if (zzcha.this.isCancelled()) {
                            submit.cancel(true);
                        }
                    }
                }, zzcgv.zzh);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
