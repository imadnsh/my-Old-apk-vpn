package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.ironsource.C5242pg;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzecj {
    private final zzbru zza;

    public zzecj(zzbru zzbruVar) {
        this.zza = zzbruVar;
    }

    private final void zzs(zzeci zzeciVar) throws RemoteException {
        String zza = zzeciVar.zza();
        String concat = "Dispatching AFMA event on publisher webview: ".concat(zza);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(concat);
        this.zza.zza(zza);
    }

    public final void zza() throws RemoteException {
        zzs(new zzeci("initialize", null));
    }

    public final void zzb(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("creation", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("nativeObjectCreated");
        zzs(zzeciVar);
    }

    public final void zzc(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("creation", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("nativeObjectNotCreated");
        zzs(zzeciVar);
    }

    public final void zzd(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzeciVar);
    }

    public final void zze(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc(C5242pg.f37035j);
        zzs(zzeciVar);
    }

    public final void zzf(long j, int i) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdFailedToLoad");
        zzeciVar.zzd(Integer.valueOf(i));
        zzs(zzeciVar);
    }

    public final void zzg(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc(C5242pg.f37028c);
        zzs(zzeciVar);
    }

    public final void zzh(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc(C5242pg.f37031f);
        this.zza.zza(zzeciVar.zza());
    }

    public final void zzi(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc(C5242pg.f37032g);
        zzs(zzeciVar);
    }

    public final void zzj(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzeciVar);
    }

    public final void zzk(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdLoaded");
        zzs(zzeciVar);
    }

    public final void zzl(long j, int i) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdFailedToLoad");
        zzeciVar.zzd(Integer.valueOf(i));
        zzs(zzeciVar);
    }

    public final void zzm(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdOpened");
        zzs(zzeciVar);
    }

    public final void zzn(long j, int i) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdFailedToShow");
        zzeciVar.zzd(Integer.valueOf(i));
        zzs(zzeciVar);
    }

    public final void zzo(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdClosed");
        zzs(zzeciVar);
    }

    public final void zzp(long j, zzcdj zzcdjVar) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onUserEarnedReward");
        zzeciVar.zze(zzcdjVar.zze());
        zzeciVar.zzf(Integer.valueOf(zzcdjVar.zzf()));
        zzs(zzeciVar);
    }

    public final void zzq(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdImpression");
        zzs(zzeciVar);
    }

    public final void zzr(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc(C5242pg.f37031f);
        zzs(zzeciVar);
    }
}
