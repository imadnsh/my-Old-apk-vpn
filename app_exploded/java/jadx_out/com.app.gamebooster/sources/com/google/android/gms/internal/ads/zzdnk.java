package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdnk extends zzcyy {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdln zze;
    private final zzdoz zzf;
    private final zzczt zzg;
    private final zzgah zzh;
    private final zzdep zzi;
    private final zzcgm zzj;
    private final zzeaw zzk;
    private boolean zzl;

    public zzdnk(zzcyx zzcyxVar, Context context, zzcly zzclyVar, zzdln zzdlnVar, zzdoz zzdozVar, zzczt zzcztVar, zzgah zzgahVar, zzdep zzdepVar, zzcgm zzcgmVar, zzeaw zzeawVar) {
        super(zzcyxVar);
        this.zzl = false;
        this.zzc = context;
        this.zzd = new WeakReference(zzclyVar);
        this.zze = zzdlnVar;
        this.zzf = zzdozVar;
        this.zzg = zzcztVar;
        this.zzh = zzgahVar;
        this.zzi = zzdepVar;
        this.zzj = zzcgmVar;
        this.zzk = zzeawVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcly zzclyVar = (zzcly) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhT)).booleanValue()) {
                if (!this.zzl && zzclyVar != null) {
                    zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdnj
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
    /* JADX WARN: Type inference failed for: r8v3, types: [android.content.Context] */
    public final boolean zza(boolean z, Activity activity) {
        zzflq zzC;
        zzdln zzdlnVar = this.zze;
        zzdlnVar.zza();
        com.google.android.gms.ads.internal.zzt.zzc();
        zzdoz zzdozVar = this.zzf;
        if (!com.google.android.gms.ads.internal.util.zzs.zzR(zzdozVar.zzb())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzQ(this.zzc, this.zzb, this.zzk);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbv)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                if (com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc)) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                    this.zzi.zze();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbw)).booleanValue()) {
                        this.zzh.zza(this.zza.zzb.zzb.zzb);
                    }
                    return false;
                }
            }
        }
        zzcly zzclyVar = (zzcly) this.zzd.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue() || zzclyVar == null || (zzC = zzclyVar.zzC()) == null || !zzC.zzar || zzC.zzas == this.zzj.zzj()) {
            if (this.zzl) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                this.zzi.zzc(zzfnl.zzd(10, null, null));
            }
            Activity activity2 = activity;
            if (!this.zzl) {
                if (activity == null) {
                    activity2 = this.zzc;
                }
                try {
                    zzdozVar.zza(z, activity2, this.zzi);
                    zzdlnVar.zzb();
                    this.zzl = true;
                    return true;
                } catch (zzdoy e) {
                    this.zzi.zzd(e);
                }
            }
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial consent form has been shown.");
            this.zzi.zzc(zzfnl.zzd(12, "The consent form has already been shown.", null));
        }
        return false;
    }

    public final boolean zzb() {
        return this.zzg.zzl();
    }
}
