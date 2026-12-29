package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwx extends zzcyy {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdoz zze;
    private final zzdln zzf;
    private final zzdep zzg;
    private final zzdfw zzh;
    private final zzczt zzi;
    private final zzcdj zzj;
    private final zzgah zzk;
    private final zzfmd zzl;
    private final zzeaw zzm;
    private boolean zzn;

    public zzdwx(zzcyx zzcyxVar, Context context, zzcly zzclyVar, zzdoz zzdozVar, zzdln zzdlnVar, zzdep zzdepVar, zzdfw zzdfwVar, zzczt zzcztVar, zzflq zzflqVar, zzgah zzgahVar, zzfmd zzfmdVar, zzeaw zzeawVar) {
        super(zzcyxVar);
        this.zzn = false;
        this.zzc = context;
        this.zze = zzdozVar;
        this.zzd = new WeakReference(zzclyVar);
        this.zzf = zzdlnVar;
        this.zzg = zzdepVar;
        this.zzh = zzdfwVar;
        this.zzi = zzcztVar;
        this.zzk = zzgahVar;
        zzcdf zzcdfVar = zzflqVar.zzl;
        this.zzj = new zzced(zzcdfVar != null ? zzcdfVar.zza : "", zzcdfVar != null ? zzcdfVar.zzb : 1);
        this.zzl = zzfmdVar;
        this.zzm = zzeawVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcly zzclyVar = (zzcly) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhT)).booleanValue()) {
                if (!this.zzn && zzclyVar != null) {
                    zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdww
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzcly.this.destroy();
                        }
                    });
                }
            } else if (zzclyVar != null) {
                zzclyVar.destroy();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    public final boolean zza(boolean z, Activity activity) {
        com.google.android.gms.ads.internal.zzt.zzc();
        zzdoz zzdozVar = this.zze;
        if (!com.google.android.gms.ads.internal.util.zzs.zzR(zzdozVar.zzb())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzQ(this.zzc, this.zzb, this.zzm);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbv)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                if (com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc)) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzg.zze();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbw)).booleanValue()) {
                        this.zzk.zza(this.zza.zzb.zzb.zzb);
                    }
                    return false;
                }
            }
        }
        if (this.zzn) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The rewarded ad have been showed.");
            this.zzg.zzc(zzfnl.zzd(10, null, null));
            return false;
        }
        this.zzn = true;
        zzdln zzdlnVar = this.zzf;
        zzdlnVar.zza();
        Activity activity2 = activity;
        if (activity == null) {
            activity2 = this.zzc;
        }
        try {
            zzdozVar.zza(z, activity2, this.zzg);
            zzdlnVar.zzb();
            return true;
        } catch (zzdoy e) {
            this.zzg.zzd(e);
            return false;
        }
    }

    public final boolean zzb() {
        return this.zzn;
    }

    public final zzcdj zzc() {
        return this.zzj;
    }

    public final boolean zze() {
        return this.zzi.zzl();
    }

    public final boolean zzf() {
        zzcly zzclyVar = (zzcly) this.zzd.get();
        return (zzclyVar == null || zzclyVar.zzaB()) ? false : true;
    }

    public final Bundle zzg() {
        return this.zzh.zzb();
    }

    public final zzfmd zzh() {
        return this.zzl;
    }
}
