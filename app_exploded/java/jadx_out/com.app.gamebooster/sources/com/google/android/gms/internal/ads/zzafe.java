package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzafe {
    private final Handler zza;
    private final zzaff zzb;

    public zzafe(Handler handler, zzaff zzaffVar) {
        if (zzaffVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.zza = handler;
        this.zzb = zzaffVar;
    }

    public final void zza(final zzji zzjiVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzl(zzjiVar);
                }
            });
        }
    }

    public final void zzb(final String str, final long j, final long j2) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaet
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzm(str, j, j2);
                }
            });
        }
    }

    public final void zzc(final zzv zzvVar, final zzjj zzjjVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaeu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzn(zzvVar, zzjjVar);
                }
            });
        }
    }

    public final void zzd(final int i, final long j) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaev
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzo(i, j);
                }
            });
        }
    }

    public final void zze(final long j, final int i) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaew
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzp(j, i);
                }
            });
        }
    }

    public final void zzf(final zzbv zzbvVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaex
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzq(zzbvVar);
                }
            });
        }
    }

    public final void zzg(final Object obj) {
        Handler handler = this.zza;
        if (handler != null) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaey
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzr(obj, elapsedRealtime);
                }
            });
        }
    }

    public final void zzh(final String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaez
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzs(str);
                }
            });
        }
    }

    public final void zzi(final zzji zzjiVar) {
        zzjiVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafa
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzt(zzjiVar);
                }
            });
        }
    }

    public final void zzj(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzu(exc);
                }
            });
        }
    }

    public final void zzk(final zzjg zzjgVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzafc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzafe.this.zzv(zzjgVar);
                }
            });
        }
    }

    public final /* synthetic */ void zzl(zzji zzjiVar) {
        String str = zzfq.zza;
        this.zzb.zzb(zzjiVar);
    }

    public final /* synthetic */ void zzm(String str, long j, long j2) {
        String str2 = zzfq.zza;
        this.zzb.zzc(str, j, j2);
    }

    public final /* synthetic */ void zzn(zzv zzvVar, zzjj zzjjVar) {
        String str = zzfq.zza;
        this.zzb.zzd(zzvVar, zzjjVar);
    }

    public final /* synthetic */ void zzo(int i, long j) {
        String str = zzfq.zza;
        this.zzb.zze(i, j);
    }

    public final /* synthetic */ void zzp(long j, int i) {
        String str = zzfq.zza;
        this.zzb.zzj(j, i);
    }

    public final /* synthetic */ void zzq(zzbv zzbvVar) {
        String str = zzfq.zza;
        this.zzb.zzf(zzbvVar);
    }

    public final /* synthetic */ void zzr(Object obj, long j) {
        String str = zzfq.zza;
        this.zzb.zzg(obj, j);
    }

    public final /* synthetic */ void zzs(String str) {
        String str2 = zzfq.zza;
        this.zzb.zzh(str);
    }

    public final /* synthetic */ void zzt(zzji zzjiVar) {
        zzjiVar.zza();
        String str = zzfq.zza;
        this.zzb.zzi(zzjiVar);
    }

    public final /* synthetic */ void zzu(Exception exc) {
        String str = zzfq.zza;
        this.zzb.zzk(exc);
    }

    public final /* synthetic */ void zzv(zzjg zzjgVar) {
        String str = zzfq.zza;
        this.zzb.zzz(zzjgVar);
    }
}
