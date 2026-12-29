package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzevk implements zzevd {
    private final zzfmi zza;
    private final zzcoo zzb;
    private final Context zzc;
    private final zzeva zzd;
    private final zzfrw zze;
    private zzczn zzf;

    public zzevk(zzcoo zzcooVar, Context context, zzeva zzevaVar, zzfmi zzfmiVar) {
        this.zzb = zzcooVar;
        this.zzc = context;
        this.zzd = zzevaVar;
        this.zza = zzfmiVar;
        this.zze = zzcooVar.zzx();
        zzfmiVar.zzt(zzevaVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) throws RemoteException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        Context context = this.zzc;
        if (com.google.android.gms.ads.internal.util.zzs.zzK(context) && zzmVar.zzs == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load the ad because app ID is missing.");
            this.zzb.zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzevk.this.zzc();
                }
            });
            return false;
        }
        if (str == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for NativeAdLoader.");
            this.zzb.zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevi
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzevk.this.zzd();
                }
            });
            return false;
        }
        boolean z = zzmVar.zzf;
        zzfng.zzb(context, z);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && z) {
            this.zzb.zzw().zzc(true);
        }
        int i3 = ((zzeve) zzevbVar).zza;
        long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        String zza = zzeaf.PUBLIC_API_CALL.zza();
        Long valueOf = Long.valueOf(currentTimeMillis);
        Bundle zza2 = zzeah.zza(new Pair(zza, valueOf), new Pair(zzeaf.DYNAMITE_ENTER.zza(), valueOf));
        zzfmi zzfmiVar = this.zza;
        zzfmiVar.zza(zzmVar);
        zzfmiVar.zzv(zza2);
        zzfmiVar.zzl(i3);
        zzfmj zzB = zzfmiVar.zzB();
        zzfrj zzo = zzfrj.zzo(context, zzfrs.zzg(zzB), 8, zzmVar);
        com.google.android.gms.ads.internal.client.zzcl zzclVar = zzB.zzo;
        if (zzclVar != null) {
            this.zzd.zzc().zzo(zzclVar);
        }
        zzcoo zzcooVar = this.zzb;
        zzdpm zzo2 = zzcooVar.zzo();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(context);
        zzddlVar.zzb(zzB);
        zzo2.zzf(zzddlVar.zze());
        zzdkb zzdkbVar = new zzdkb();
        zzeva zzevaVar = this.zzd;
        zzdkbVar.zze(zzevaVar.zzc(), zzcooVar.zzb());
        zzo2.zzg(zzdkbVar.zzn());
        zzo2.zze(zzevaVar.zzb());
        zzfrt zzfrtVar = null;
        zzo2.zzd(new zzcwn(null));
        zzdpn zzh = zzo2.zzh();
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfrtVar = zzh.zzc();
            zzfrtVar.zzi(8);
            zzfrtVar.zzc(zzmVar.zzp);
            zzfrtVar.zzd(zzmVar.zzm);
        }
        zzfrt zzfrtVar2 = zzfrtVar;
        zzcooVar.zzv().zza(1);
        zzher zzc = zzfpl.zzc();
        ScheduledExecutorService zzc2 = zzcooVar.zzc();
        zzdac zza3 = zzh.zza();
        zzczn zzcznVar = new zzczn(zzc, zzc2, zza3.zzc(zza3.zzb()));
        this.zzf = zzcznVar;
        zzcznVar.zza(new zzevh(this, zzevcVar, zzfrtVar2, zzo, zzh));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        zzczn zzcznVar = this.zzf;
        return zzcznVar != null && zzcznVar.zzb();
    }

    public final /* synthetic */ void zzc() {
        this.zzd.zze().zzdK(zzfnl.zzd(4, null, null));
    }

    public final /* synthetic */ void zzd() {
        this.zzd.zze().zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ zzcoo zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzeva zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzfrw zzg() {
        return this.zze;
    }
}
