package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzaco {
    public static final zzaci zza = new zzaci(2, C1848C.TIME_UNSET, null);
    public static final zzaci zzb = new zzaci(3, C1848C.TIME_UNSET, null);
    private final zzacu zzc = zzacu.zzb(zzfq.zzg("ExoPlayer:Loader:ProgressiveMediaPeriod"), zzach.zza);
    private zzacj zzd;
    private IOException zze;

    public zzaco(String str) {
    }

    public static zzaci zza(boolean z, long j) {
        return new zzaci(z ? 1 : 0, j, null);
    }

    public final void zzb() {
        this.zze = null;
    }

    public final long zzc(zzack zzackVar, zzacg zzacgVar, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.zze = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new zzacj(this, myLooper, zzackVar, zzacgVar, i, elapsedRealtime).zzb(0L);
        return elapsedRealtime;
    }

    public final boolean zzd() {
        return this.zzd != null;
    }

    public final void zze() {
        zzacj zzacjVar = this.zzd;
        zzacjVar.getClass();
        zzacjVar.zzc(false);
    }

    public final void zzf(zzacl zzaclVar) {
        zzacj zzacjVar = this.zzd;
        if (zzacjVar != null) {
            zzacjVar.zzc(true);
        }
        zzacu zzacuVar = this.zzc;
        zzacuVar.execute(new zzacm(zzaclVar));
        zzacuVar.zza();
    }

    public final void zzg(int i) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null) {
            throw iOException;
        }
        zzacj zzacjVar = this.zzd;
        if (zzacjVar != null) {
            zzacjVar.zza(i);
        }
    }

    public final /* synthetic */ zzacu zzh() {
        return this.zzc;
    }

    public final /* synthetic */ zzacj zzi() {
        return this.zzd;
    }

    public final /* synthetic */ void zzj(zzacj zzacjVar) {
        this.zzd = zzacjVar;
    }

    public final /* synthetic */ void zzk(IOException iOException) {
        this.zze = iOException;
    }
}
