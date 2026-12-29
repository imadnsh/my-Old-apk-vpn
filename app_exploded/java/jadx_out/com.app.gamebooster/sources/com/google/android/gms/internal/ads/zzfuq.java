package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfuq extends zzfvw {
    public zzfuq(ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock) {
        super(clientApi, context, i, zzfnfVar, zzfpVar, zzcbVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final ListenableFuture zza(Context context) {
        zzfhx zzfhxVar;
        zzfuq zzfuqVar;
        zzbwg zzd = this.zzd.zzd();
        if (zzd != null && (zzfhxVar = (zzfhx) this.zza.zzl(ObjectWrapper.wrap(context), com.google.android.gms.ads.internal.client.zzr.zzd(), ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, zzd, this.zzc)) != null) {
            zzhfd zze = zzhfd.zze();
            try {
                zzB(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzc);
                zzfui zzfuiVar = this.zzf;
                if (zzfuiVar != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
                        zzfuqVar = this;
                        try {
                            zzfhxVar.zzL(new zzfut(zzfuiVar, this.zzi, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzac)).longValue(), zzfuqVar));
                            zzfhxVar.zzI(new zzfup(new zzfvj(this, zze), ((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zza));
                            zzfhxVar.zzd(((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zzc);
                            return zze;
                        } catch (RemoteException e) {
                            e = e;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load app open ad.", e);
                            return zzheh.zzc(new zzfuj(1, "remote exception"));
                        }
                    }
                }
                zzfuqVar = this;
                zzfhxVar.zzI(new zzfup(new zzfvj(this, zze), ((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zza));
                zzfhxVar.zzd(((com.google.android.gms.ads.internal.client.zzfp) zzfuqVar.zze.get()).zzc);
                return zze;
            } catch (RemoteException e2) {
                e = e2;
            }
        }
        return zzheh.zzc(new zzfuj(1, "Failed to create an app open ad manager."));
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final long zzb() {
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzX)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzc(Object obj) {
        try {
            return ((zzbhk) obj).zzg();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Failed to get response info for the app open ad.", e);
            return null;
        }
    }

    public zzfuq(String str, ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, zzfui zzfuiVar) {
        super(str, clientApi, context, i, zzfnfVar, zzfpVar, zzceVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, zzfuiVar);
    }
}
