package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddd implements com.google.android.gms.ads.internal.overlay.zzr {
    private final zzfmb zzc;
    private final zzflq zzd;
    private final Clock zze;
    private final zzeaw zzf;
    private final ScheduledExecutorService zzg;
    private final zzftx zzh;
    private final Object zzb = new Object();
    final zzfsv zza = zzfsw.zza();
    private boolean zzi = false;
    private boolean zzj = false;

    public zzddd(zzfmb zzfmbVar, zzflq zzflqVar, Clock clock, zzeaw zzeawVar, ScheduledExecutorService scheduledExecutorService, zzftx zzftxVar) {
        this.zzc = zzfmbVar;
        this.zzd = zzflqVar;
        this.zze = clock;
        this.zzf = zzeawVar;
        this.zzg = scheduledExecutorService;
        this.zzh = zzftxVar;
    }

    private final void zzn() {
        synchronized (this.zzb) {
            try {
                String encodeToString = Base64.encodeToString(((zzfsw) this.zza.zzbu()).zzaN(), 1);
                zzbji zzbjiVar = zzbjr.zzoL;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                    zzeaw zzeawVar = this.zzf;
                    String str = this.zzc.zzb.zzb.zzb;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                        zzeav zza = zzeawVar.zza();
                        zza.zzc("action", "pclma");
                        zza.zzc("pclmd", encodeToString);
                        zza.zzc("gqi", str);
                        zza.zzf();
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoM)).booleanValue()) {
                    zzflq zzflqVar = this.zzd;
                    String str2 = zzflqVar.zzaJ;
                    if (!TextUtils.isEmpty(str2)) {
                        String zza2 = zzgwq.zza(zzflqVar.zzaF);
                        this.zzh.zzb(String.valueOf(str2.replace("@label@", zza2)).concat(zzgwq.zza(zzflqVar.zzaG)).replace("@pclmd@", encodeToString), zzflqVar.zzax, null, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzo(int i) {
        synchronized (this.zzb) {
            try {
                if (!this.zzj && this.zzi) {
                    zzfsv zzfsvVar = this.zza;
                    zzfrf zza = zzfrg.zza();
                    zza.zzb(i);
                    zza.zza(this.zze.currentTimeMillis());
                    zzfsvVar.zza((zzfrg) zza.zzbu());
                    if (i == 10) {
                        zzn();
                        this.zzj = true;
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdA() {
        zzo(10);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdW() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdX(int i) {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
        zzo(3);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdq() {
        zzo(5);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
        zzo(4);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdw() {
        zzo(7);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdx() {
        zzo(8);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdy() {
        zzo(6);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdz() {
        zzo(9);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzh() {
    }

    public final void zzl() {
        synchronized (this.zzb) {
            int i = this.zzd.zzaE;
            if (i > 0 && !this.zzi) {
                this.zza.zzb(this.zze.currentTimeMillis());
                this.zzi = true;
                this.zzg.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzddc
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzddd.this.zzm();
                    }
                }, i, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final /* synthetic */ void zzm() {
        synchronized (this.zzb) {
            try {
                if (this.zzj) {
                    return;
                }
                this.zzj = true;
                zzn();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
