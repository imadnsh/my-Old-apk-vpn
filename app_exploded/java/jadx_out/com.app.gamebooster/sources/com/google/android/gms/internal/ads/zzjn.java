package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.media3.common.C1848C;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzjn implements zzmg {
    public static final zzgzb zza = zzgzb.zzn("file", "content", "data", "android.resource", "rawresource", "asset");
    private final zzbe zzb;
    private final zzbd zzc;
    private final zzacb zzd;
    private final long zze;
    private final long zzf;
    private final long zzg;
    private final long zzh;
    private final long zzi;
    private final long zzj;
    private final long zzk;
    private final long zzl;
    private final long zzm;
    private final zzgze zzn;
    private final ConcurrentHashMap zzo;
    private long zzp;

    public zzjn() {
        zzacb zzacbVar = new zzacb(true, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE, 0);
        zzgze zza2 = zzgze.zza();
        this.zzb = new zzbe();
        this.zzc = new zzbd();
        this.zzd = zzacbVar;
        this.zze = zzfq.zzt(50000L);
        this.zzf = zzfq.zzt(1000L);
        this.zzg = zzfq.zzt(50000L);
        this.zzh = zzfq.zzt(50000L);
        this.zzi = zzfq.zzt(1000L);
        this.zzj = zzfq.zzt(1000L);
        this.zzk = zzfq.zzt(2000L);
        this.zzl = zzfq.zzt(1000L);
        this.zzm = zzfq.zzt(0L);
        this.zzo = new ConcurrentHashMap();
        this.zzn = zzgze.zzc(zza2);
        this.zzp = -1L;
    }

    private final int zzm(zzqn zzqnVar) {
        Integer num = (Integer) this.zzn.get(zzqnVar.zzb);
        if (num == null || num.intValue() == -1) {
            return -1;
        }
        return num.intValue();
    }

    private final void zzn(zzqn zzqnVar) {
        ConcurrentHashMap concurrentHashMap = this.zzo;
        zzjm zzjmVar = (zzjm) concurrentHashMap.get(zzqnVar);
        if (zzjmVar != null) {
            int i = zzjmVar.zza - 1;
            zzjmVar.zza = i;
            if (i == 0) {
                concurrentHashMap.remove(zzqnVar);
                zzo();
            }
        }
    }

    private final void zzo() {
        ConcurrentHashMap concurrentHashMap = this.zzo;
        if (concurrentHashMap.isEmpty()) {
            this.zzd.zze();
            return;
        }
        zzacb zzacbVar = this.zzd;
        Iterator it = concurrentHashMap.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((zzjm) it.next()).zzc;
        }
        zzacbVar.zzf(i);
    }

    private final boolean zzp(zzmf zzmfVar) {
        zzbf zzbfVar = zzmfVar.zzb;
        zzag zzagVar = zzbfVar.zzb(zzbfVar.zzo(zzmfVar.zzc.zza, this.zzc).zzc, this.zzb, 0L).zzd.zzb;
        if (zzagVar == null) {
            return false;
        }
        String scheme = zzagVar.zza.getScheme();
        return TextUtils.isEmpty(scheme) || zza.contains(scheme);
    }

    private final int zzq(zzqn zzqnVar) {
        zzjm zzjmVar = (zzjm) this.zzo.get(zzqnVar);
        zzjmVar.getClass();
        return zzjmVar.zzc() * C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
    }

    private final int zzr(zzqn zzqnVar) {
        zzjm zzjmVar = (zzjm) this.zzo.get(zzqnVar);
        zzjmVar.getClass();
        return zzjmVar.zzc;
    }

    private static final boolean zzs(boolean z) {
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zza(zzqn zzqnVar) {
        long id = Thread.currentThread().getId();
        long j = this.zzp;
        zzgvz.zzi(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.zzp = id;
        ConcurrentHashMap concurrentHashMap = this.zzo;
        zzjm zzjmVar = (zzjm) concurrentHashMap.get(zzqnVar);
        if (zzjmVar == null) {
            concurrentHashMap.put(zzqnVar, new zzjm());
        } else {
            zzjmVar.zza++;
        }
        zzjm zzjmVar2 = (zzjm) concurrentHashMap.get(zzqnVar);
        zzjmVar2.getClass();
        int zzm = zzm(zzqnVar);
        if (zzm == -1) {
            zzm = 13107200;
        }
        zzjmVar2.zzc = zzm;
        zzjmVar2.zzb = false;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzb(zzmf zzmfVar, zzzx zzzxVar, zzabk[] zzabkVarArr) {
        ConcurrentHashMap concurrentHashMap = this.zzo;
        zzqn zzqnVar = zzmfVar.zza;
        int zzm = zzm(zzqnVar);
        zzjm zzjmVar = (zzjm) concurrentHashMap.get(zzqnVar);
        zzjmVar.getClass();
        if (zzm == -1) {
            boolean zzp = zzp(zzmfVar);
            int length = zzabkVarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < length) {
                    zzabk zzabkVar = zzabkVarArr[i];
                    if (zzabkVar != null) {
                        switch (zzabkVar.zza().zzc) {
                            case -1:
                            case 1:
                                break;
                            case 0:
                                i3 = 144310272;
                                break;
                            case 2:
                                if (!zzp) {
                                    i3 = 131072000;
                                    break;
                                } else {
                                    i3 = 19660800;
                                    break;
                                }
                            case 3:
                            case 5:
                            default:
                                i3 = 131072;
                                break;
                            case 4:
                                i3 = 26214400;
                                break;
                        }
                        i2 += i3;
                    }
                    i++;
                } else {
                    String str = zzfq.zza;
                    zzm = Math.max(13107200, Math.min(i2, 210239488));
                }
            }
        }
        zzjmVar.zzc = zzm;
        zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzc(zzqn zzqnVar) {
        zzn(zzqnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzd(zzqn zzqnVar) {
        zzn(zzqnVar);
        if (this.zzo.isEmpty()) {
            this.zzp = -1L;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final zzabv zze(zzqn zzqnVar) {
        return new zzjl(this, zzqnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final long zzf(zzqn zzqnVar) {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzg(zzqn zzqnVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzh(zzmf zzmfVar) {
        ConcurrentHashMap concurrentHashMap = this.zzo;
        zzqn zzqnVar = zzmfVar.zza;
        zzjm zzjmVar = (zzjm) concurrentHashMap.get(zzqnVar);
        zzjmVar.getClass();
        int zzq = zzq(zzqnVar);
        int zzr = zzr(zzqnVar);
        boolean z = false;
        if (zzqnVar.equals(zzqn.zza)) {
            return zzq < zzr;
        }
        boolean zzp = zzp(zzmfVar);
        long j = zzp ? this.zzf : this.zze;
        long j2 = zzp ? this.zzh : this.zzg;
        float f = zzmfVar.zzf;
        if (f > 1.0f) {
            j = Math.min(zzfq.zzy(j, f), j2);
        }
        long j3 = zzmfVar.zze;
        if (j3 < Math.max(j, 500000L)) {
            boolean zzs = zzs(zzp);
            Runtime runtime = Runtime.getRuntime();
            long maxMemory = runtime.maxMemory();
            boolean z2 = runtime.totalMemory() < maxMemory || runtime.freeMemory() + ((long) this.zzd.zzh()) >= maxMemory / 25;
            if (!zzs ? zzq < zzr : !(!z2 && zzq >= zzr)) {
                z = true;
            }
            zzjmVar.zzb = z;
            if (!z && zzs && !z2) {
                zzeh.zzb("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!zzjmVar.zzb && j3 < 500000) {
                zzeh.zzc("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= j2 || zzq >= zzr) {
            zzjmVar.zzb = false;
        }
        return zzjmVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzi(zzmf zzmfVar) {
        long j;
        boolean z;
        boolean z2 = zzmfVar.zzg;
        long j2 = zzmfVar.zze;
        float f = zzmfVar.zzf;
        boolean zzp = zzp(zzmfVar);
        long zzz = zzfq.zzz(j2, f);
        if (z2) {
            if (zzp) {
                j = this.zzl;
                z = true;
            } else {
                j = this.zzk;
                z = false;
            }
        } else if (zzp) {
            j = this.zzj;
            z = true;
        } else {
            j = this.zzi;
            z = false;
        }
        long j3 = zzmfVar.zzh;
        if (j3 != C1848C.TIME_UNSET) {
            j = Math.min(j3 / 2, j);
        }
        if (j <= 0 || zzz >= j) {
            return true;
        }
        if (!zzs(z)) {
            zzqn zzqnVar = zzmfVar.zza;
            if (zzq(zzqnVar) >= zzr(zzqnVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final boolean zzj(zzqn zzqnVar, zzbf zzbfVar, zzxt zzxtVar, long j) {
        Iterator it = this.zzo.values().iterator();
        while (it.hasNext()) {
            if (((zzjm) it.next()).zzb) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ zzacb zzk() {
        return this.zzd;
    }

    public final /* synthetic */ ConcurrentHashMap zzl() {
        return this.zzo;
    }
}
