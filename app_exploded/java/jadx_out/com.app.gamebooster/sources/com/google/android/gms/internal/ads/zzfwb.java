package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfwb extends zzfvw {
    public zzfwb(ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock) {
        super(clientApi, context, i, zzfnfVar, zzfpVar, zzcbVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final ListenableFuture zza(Context context) {
        zzflh zzflhVar;
        zzfwb zzfwbVar;
        zzbwg zzd = this.zzd.zzd();
        if (zzd != null && (zzflhVar = (zzflh) this.zza.zzk(ObjectWrapper.wrap(context), ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, zzd, this.zzc)) != null) {
            zzhfd zze = zzhfd.zze();
            try {
                zzB(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzc);
                zzfui zzfuiVar = this.zzf;
                if (zzfuiVar != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
                        zzfwbVar = this;
                        try {
                            zzflhVar.zzt(new zzfut(zzfuiVar, this.zzi, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzab)).longValue(), zzfwbVar));
                            zzflhVar.zzb(((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zzc, new zzfwa(zzflhVar, new zzfvj(this, zze), ((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zza));
                            return zze;
                        } catch (RemoteException unused) {
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to load rewarded ad.");
                            return zzheh.zzc(new zzfuj(1, "remote exception"));
                        }
                    }
                }
                zzfwbVar = this;
                zzflhVar.zzb(((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zzc, new zzfwa(zzflhVar, new zzfvj(this, zze), ((com.google.android.gms.ads.internal.client.zzfp) zzfwbVar.zze.get()).zza));
                return zze;
            } catch (RemoteException unused2) {
            }
        }
        return zzheh.zzc(new zzfuj(1, "Failed to create a rewarded ad."));
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final long zzb() {
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzW)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzc(Object obj) {
        try {
            return ((zzcdm) obj).zzl();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Failed to get response info for the rewarded ad.", e);
            return null;
        }
    }

    public zzfwb(String str, ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, zzfui zzfuiVar) {
        super(str, clientApi, context, i, zzfnfVar, zzfpVar, zzceVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, zzfuiVar);
    }
}
