package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfld implements zzevd {
    private final Context zza;
    private final Executor zzb;
    private final zzcoo zzc;
    private final zzfku zzd;
    private final zzfjh zze;
    private final zzfmc zzf;
    private final zzfrw zzg;
    private final zzfmi zzh;
    private ListenableFuture zzi;

    public zzfld(Context context, Executor executor, zzcoo zzcooVar, zzfjh zzfjhVar, zzfku zzfkuVar, zzfmi zzfmiVar, zzfmc zzfmcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcooVar;
        this.zze = zzfjhVar;
        this.zzd = zzfkuVar;
        this.zzh = zzfmiVar;
        this.zzf = zzfmcVar;
        this.zzg = zzcooVar.zzx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzdxb zze(zzfjf zzfjfVar) {
        zzdxb zzp = this.zzc.zzp();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(this.zza);
        zzddlVar.zzb(((zzflc) zzfjfVar).zza);
        zzddlVar.zzf(this.zzf);
        zzp.zzd(zzddlVar.zze());
        zzp.zze(new zzdkb().zzn());
        return zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) throws RemoteException {
        zzfrt zzfrtVar;
        zzcda zzcdaVar = new zzcda(zzmVar, str);
        String str2 = zzcdaVar.zzb;
        if (str2 == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzflb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfld.this.zzc();
                }
            });
            return false;
        }
        ListenableFuture listenableFuture = this.zzi;
        if (listenableFuture != null && !listenableFuture.isDone()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfjh zzfjhVar = this.zze;
            if (zzfjhVar.zzd() != null) {
                zzfrt zzd = ((zzdxc) zzfjhVar.zzd()).zzd();
                zzd.zzi(5);
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzcdaVar.zza;
                zzd.zzc(zzmVar2.zzp);
                zzd.zzd(zzmVar2.zzm);
                zzfrtVar = zzd;
                Context context = this.zza;
                com.google.android.gms.ads.internal.client.zzm zzmVar3 = zzcdaVar.zza;
                boolean z = zzmVar3.zzf;
                zzfng.zzb(context, z);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && z) {
                    this.zzc.zzw().zzc(true);
                }
                Bundle zza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar3.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
                zzfmi zzfmiVar = this.zzh;
                zzfmiVar.zzg(str2);
                zzfmiVar.zzc(com.google.android.gms.ads.internal.client.zzr.zzc());
                zzfmiVar.zza(zzmVar3);
                zzfmiVar.zzv(zza);
                zzfmj zzB = zzfmiVar.zzB();
                zzfrj zzo = zzfrj.zzo(context, zzfrs.zzg(zzB), 5, zzmVar3);
                zzflc zzflcVar = new zzflc(null);
                zzflcVar.zza = zzB;
                ListenableFuture zzc = this.zze.zzc(new zzfji(zzflcVar, null), new zzfjg() { // from class: com.google.android.gms.internal.ads.zzfla
                    @Override // com.google.android.gms.internal.ads.zzfjg
                    public final /* synthetic */ zzddj zza(zzfjf zzfjfVar) {
                        return zzfld.this.zzd(zzfjfVar);
                    }
                }, null);
                this.zzi = zzc;
                zzheh.zzs(zzc, new zzfkz(this, zzevcVar, zzfrtVar, zzo, zzflcVar), this.zzb);
                return true;
            }
        }
        zzfrtVar = null;
        Context context2 = this.zza;
        com.google.android.gms.ads.internal.client.zzm zzmVar32 = zzcdaVar.zza;
        boolean z2 = zzmVar32.zzf;
        zzfng.zzb(context2, z2);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue()) {
            this.zzc.zzw().zzc(true);
        }
        Bundle zza2 = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar32.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
        zzfmi zzfmiVar2 = this.zzh;
        zzfmiVar2.zzg(str2);
        zzfmiVar2.zzc(com.google.android.gms.ads.internal.client.zzr.zzc());
        zzfmiVar2.zza(zzmVar32);
        zzfmiVar2.zzv(zza2);
        zzfmj zzB2 = zzfmiVar2.zzB();
        zzfrj zzo2 = zzfrj.zzo(context2, zzfrs.zzg(zzB2), 5, zzmVar32);
        zzflc zzflcVar2 = new zzflc(null);
        zzflcVar2.zza = zzB2;
        ListenableFuture zzc2 = this.zze.zzc(new zzfji(zzflcVar2, null), new zzfjg() { // from class: com.google.android.gms.internal.ads.zzfla
            @Override // com.google.android.gms.internal.ads.zzfjg
            public final /* synthetic */ zzddj zza(zzfjf zzfjfVar) {
                return zzfld.this.zzd(zzfjfVar);
            }
        }, null);
        this.zzi = zzc2;
        zzheh.zzs(zzc2, new zzfkz(this, zzevcVar, zzfrtVar, zzo2, zzflcVar2), this.zzb);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        throw null;
    }

    public final /* synthetic */ void zzc() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzfku zzg() {
        return this.zzd;
    }

    public final /* synthetic */ zzfjh zzh() {
        return this.zze;
    }

    public final /* synthetic */ zzfrw zzi() {
        return this.zzg;
    }

    public final void zzj(int i) {
        this.zzh.zzj().zza(i);
    }
}
