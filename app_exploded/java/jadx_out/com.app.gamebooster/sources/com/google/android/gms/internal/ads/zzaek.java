package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaek {
    private final zzaej zzb;
    private final zzaer zzc;
    private boolean zzd;
    private long zzg;
    private boolean zzi;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private int zze = 0;
    private long zzf = C1848C.TIME_UNSET;
    private long zzh = C1848C.TIME_UNSET;
    private float zzj = 1.0f;
    private zzdp zzk = zzdp.zza;
    private long zza = 50000;

    public zzaek(Context context, zzaej zzaejVar, long j, boolean z) {
        this.zzb = zzaejVar;
        this.zzc = new zzaer(context);
        zzr();
    }

    private final void zzq(int i) {
        this.zze = Math.min(this.zze, i);
    }

    private final void zzr() {
        this.zzn = C1848C.TIME_UNSET;
        this.zzo = C1848C.TIME_UNSET;
        this.zzp = C1848C.TIME_UNSET;
        this.zzq = C1848C.TIME_UNSET;
    }

    private final void zzs(long j, long j2) {
        this.zzo = this.zzn;
        this.zzn = j;
        this.zzq = this.zzp;
        this.zzp = j2;
    }

    public final void zza(long j) {
        this.zza = 50000L;
    }

    public final void zzb(int i) {
        if (i == 0) {
            this.zze = 1;
        } else if (i != 1) {
            zzq(2);
        } else {
            this.zze = 0;
        }
        this.zzc.zzd();
    }

    public final void zzc() {
        this.zzd = true;
        this.zzg = zzfq.zzt(this.zzk.zzb());
        this.zzc.zzb();
    }

    public final void zzd() {
        this.zzd = false;
        this.zzh = C1848C.TIME_UNSET;
        this.zzc.zzg();
        zzr();
    }

    public final void zze(Surface surface) {
        this.zzl = surface != null;
        this.zzm = false;
        this.zzc.zzc(surface);
        zzq(1);
    }

    public final void zzf(float f) {
        this.zzc.zzf(f);
    }

    public final boolean zzg() {
        int i = this.zze;
        this.zze = 3;
        this.zzg = zzfq.zzt(this.zzk.zzb());
        return i != 3;
    }

    public final void zzh(zzdp zzdpVar) {
        this.zzk = zzdpVar;
    }

    public final void zzi() {
        if (this.zze == 0) {
            this.zze = 1;
        }
    }

    public final boolean zzj(boolean z) {
        if (z && (this.zze == 3 || (this.zzm && !this.zzl))) {
            this.zzh = C1848C.TIME_UNSET;
            return true;
        }
        if (this.zzh == C1848C.TIME_UNSET) {
            return false;
        }
        if (this.zzk.zzb() < this.zzh) {
            return true;
        }
        this.zzh = C1848C.TIME_UNSET;
        return false;
    }

    public final void zzk(boolean z) {
        this.zzi = z;
        this.zzh = C1848C.TIME_UNSET;
    }

    public final boolean zzl() {
        return this.zzh != C1848C.TIME_UNSET;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x00b0, code lost:
    
        if (r8 > 100000) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00bb, code lost:
    
        if (r29 >= r33) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00c0, code lost:
    
        if (r26.zzd != false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzm(long r27, long r29, long r31, long r33, boolean r35, boolean r36, long r37, long r39, com.google.android.gms.internal.ads.zzaei r41) throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaek.zzm(long, long, long, long, boolean, boolean, long, long, com.google.android.gms.internal.ads.zzaei):int");
    }

    public final void zzn() {
        this.zzc.zzd();
        this.zzf = C1848C.TIME_UNSET;
        zzq(1);
        this.zzh = C1848C.TIME_UNSET;
        this.zzm = false;
        zzr();
    }

    public final void zzo(int i) {
        this.zzc.zza(i);
    }

    public final void zzp(float f) {
        zzgvz.zza(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (f == this.zzj) {
            return;
        }
        this.zzj = f;
        this.zzc.zze(f);
    }
}
