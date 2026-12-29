package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfui {
    final AtomicBoolean zza = new AtomicBoolean(false);
    final Map zzb = new LinkedHashMap();
    final AtomicBoolean zzc = new AtomicBoolean(false);
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private ScheduledFuture zze;
    private final ScheduledExecutorService zzf;
    private final zzfuy zzg;
    private final Clock zzh;

    public zzfui(com.google.android.gms.ads.internal.util.zzg zzgVar, ScheduledExecutorService scheduledExecutorService, zzfuy zzfuyVar, Clock clock) {
        this.zzd = zzgVar;
        this.zzf = scheduledExecutorService;
        this.zzg = zzfuyVar;
        this.zzh = clock;
    }

    private final boolean zzA(zzfvw zzfvwVar) {
        if (this.zza.get() || zzfvwVar.zzt() != 0 || !zzfvwVar.zzu()) {
            return false;
        }
        zzfvwVar.zze();
        return true;
    }

    private final int zzq() {
        int zzR = this.zzd.zzR();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzS)).booleanValue() && zzR > 0) {
            return zzR;
        }
        return ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzad)).intValue();
    }

    private static String zzr(String str, AdFormat adFormat) {
        return str + ":" + adFormat;
    }

    private final void zzs(final zzfvw zzfvwVar) {
        if (zzfvwVar.zzt() > 0 || zzfvwVar.zzw()) {
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzftz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfui.this.zzi(zzfvwVar);
                }
            });
        }
        this.zza.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.zze;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zze = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzc.set(true);
    }

    private final boolean zzt(zzfvw zzfvwVar) {
        boolean z;
        AdFormat zzq = zzfvwVar.zzq();
        if (zzq == null) {
            return true;
        }
        Map map = this.zzb;
        synchronized (map) {
            z = !map.containsKey(zzr(zzfvwVar.zzp(), zzq));
        }
        return z;
    }

    private final boolean zzu() {
        zzgzb zzp;
        Map map = this.zzb;
        synchronized (map) {
            zzp = zzgzb.zzp(map.values());
        }
        int size = zzp.size();
        for (int i = 0; i < size; i++) {
            zzfvw zzfvwVar = (zzfvw) zzp.get(i);
            if (zzfvwVar.zzt() == 0 && zzfvwVar.zzu()) {
                return true;
            }
        }
        return false;
    }

    private final void zzv(long j) {
        if (this.zzc.compareAndSet(false, true)) {
            synchronized (this) {
                try {
                    if (j > 0) {
                        this.zze = this.zzf.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuc
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzfui.this.zzl();
                            }
                        }, j, TimeUnit.MILLISECONDS);
                    } else {
                        this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfub
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzfui.this.zzk();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzw, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzn() {
        zzfvw zzfvwVar;
        zzgzb zzp;
        if (this.zza.get()) {
            return;
        }
        synchronized (this) {
            zzfvwVar = null;
            this.zze = null;
        }
        int zzq = zzq();
        if (zzg() < zzq || zzu()) {
            Map map = this.zzb;
            synchronized (map) {
                zzp = zzgzb.zzp(map.values());
            }
            int size = zzp.size();
            double d = Double.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                zzfvw zzfvwVar2 = (zzfvw) zzp.get(i);
                if (zzfvwVar2.zzu()) {
                    double zzt = zzfvwVar2.zzt() / zzfvwVar2.zzs();
                    if (zzt < d) {
                        d = zzt;
                    }
                    if (zzt < d) {
                        zzfvwVar = zzfvwVar2;
                    }
                }
            }
            if (zzfvwVar != null) {
                zzfvwVar.zze();
                if (zzfvwVar.zzt() > 0) {
                    this.zzg.zzq(this.zzh.currentTimeMillis(), zzfvwVar.zzp(), zzfvwVar.zzr(), zzfvwVar.zzq(), zzfvwVar.zzs(), zzfvwVar.zzt(), zzg(), zzq);
                }
            }
            if (zzg() >= zzq) {
                zzy();
            }
            if (zzg() < zzq || zzu()) {
                if (zzu()) {
                    this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfud
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfui.this.zzm();
                        }
                    });
                    return;
                }
                synchronized (this) {
                    this.zze = this.zzf.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfue
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfui.this.zzn();
                        }
                    }, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaf)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            zzy();
        }
        this.zzc.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public final void zzh() {
        this.zza.set(false);
        zzn();
    }

    private final void zzy() {
        int size;
        Map map = this.zzb;
        synchronized (map) {
            size = map.size();
        }
        this.zzg.zzs(this.zzh.currentTimeMillis(), zzq(), size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public final void zzj(zzfvw zzfvwVar, int i) {
        this.zzg.zzr(this.zzh.currentTimeMillis(), zzfvwVar.zzp(), zzfvwVar.zzr(), zzfvwVar.zzq(), zzfvwVar.zzs(), zzfvwVar.zzt(), i, zzg(), zzq());
    }

    public final void zza(zzfvw zzfvwVar) {
        int i = 1;
        if (zzfvwVar.zzt() <= 0 && !zzfvwVar.zzw()) {
            i = 0;
        }
        zzd(zzfvwVar, i);
    }

    public final void zzb(zzfvw zzfvwVar) {
        if (zzt(zzfvwVar)) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzY)).booleanValue()) {
            zzs(zzfvwVar);
            return;
        }
        long zzC = zzfvwVar.zzC();
        if (zzC <= 0) {
            zza(zzfvwVar);
            return;
        }
        zzs(zzfvwVar);
        synchronized (this) {
            this.zze = this.zzf.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfui.this.zzh();
                }
            }, zzC, TimeUnit.MILLISECONDS);
        }
    }

    public final void zzc(zzfvw zzfvwVar, boolean z) {
        this.zzg.zzu(this.zzh.currentTimeMillis(), zzfvwVar.zzq(), zzfvwVar.zzp(), zzfvwVar.zzr(), z);
        zzh();
    }

    public final void zzd(final zzfvw zzfvwVar, final int i) {
        if (zzt(zzfvwVar)) {
            return;
        }
        if (i > 0) {
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfua
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfui.this.zzj(zzfvwVar, i);
                }
            });
        }
        if (!zzA(zzfvwVar)) {
            zzv(0L);
        } else {
            zzv(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzae)).longValue());
        }
    }

    public final void zze(String str, AdFormat adFormat, final zzfvw zzfvwVar) {
        Map map = this.zzb;
        String zzr = zzr(str, adFormat);
        synchronized (map) {
            if (map.containsKey(zzr)) {
                return;
            }
            map.put(zzr, zzfvwVar);
            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfuf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfui.this.zzo(zzfvwVar);
                }
            });
        }
    }

    public final void zzf(final zzfvw zzfvwVar) {
        AdFormat zzq = zzfvwVar.zzq();
        if (zzq == null) {
            return;
        }
        String zzr = zzr(zzfvwVar.zzp(), zzq);
        Map map = this.zzb;
        synchronized (map) {
            if (map.containsKey(zzr)) {
                map.remove(zzr);
                final int zzx = zzfvwVar.zzx();
                this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfug
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzfui.this.zzp(zzx, zzfvwVar);
                    }
                });
            }
        }
    }

    public final int zzg() {
        zzgzb zzp;
        Map map = this.zzb;
        synchronized (map) {
            zzp = zzgzb.zzp(map.values());
        }
        int size = zzp.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((zzfvw) zzp.get(i2)).zzx();
        }
        return i;
    }

    public final /* synthetic */ void zzi(zzfvw zzfvwVar) {
        zzj(zzfvwVar, 1);
    }

    public final /* synthetic */ void zzo(zzfvw zzfvwVar) {
        zzA(zzfvwVar);
        zzv(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzae)).longValue());
    }

    public final /* synthetic */ void zzp(int i, zzfvw zzfvwVar) {
        if (i > 0) {
            zzj(zzfvwVar, i);
        }
        zzv(0L);
    }
}
