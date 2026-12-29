package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Surface;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaer {
    private final Context zza;
    private boolean zzb;
    private zzaen zzc;
    private boolean zzd;
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh = 1.0f;
    private int zzi = 0;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzaer(Context context) {
        this.zza = context;
    }

    private final void zzj() {
        this.zzo = -1L;
        this.zzl = -1L;
        this.zzn = C1848C.TIME_UNSET;
        this.zzj = 0L;
        this.zzk = 0L;
    }

    private final void zzk(boolean z) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzi == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        boolean z2 = this.zzd;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z2) {
            float f2 = this.zzf;
            if (f2 != -1.0f) {
                f = this.zzh * f2;
            }
        }
        if (z || this.zzg != f) {
            this.zzg = f;
            zzaem.zza(this.zze, f);
        }
    }

    private final void zzl() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzi == Integer.MIN_VALUE || this.zzg == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || !surface.isValid()) {
            return;
        }
        this.zzg = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        zzaem.zza(this.zze, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final void zza(int i) {
        if (this.zzi == i) {
            return;
        }
        this.zzi = i;
        zzk(true);
    }

    public final void zzb() {
        this.zzd = true;
        zzj();
        if (!this.zzb) {
            DisplayManager displayManager = (DisplayManager) this.zza.getSystemService("display");
            zzaen zzaenVar = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    zzaenVar = Build.VERSION.SDK_INT >= 33 ? new zzaeq(choreographer, displayManager, null) : new zzaeo(choreographer, displayManager, null);
                } catch (RuntimeException e) {
                    zzeh.zzd("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            this.zzc = zzaenVar;
            this.zzb = true;
        }
        zzaen zzaenVar2 = this.zzc;
        if (zzaenVar2 != null) {
            zzaenVar2.zza();
        }
        zzk(false);
    }

    public final void zzc(Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzl();
        this.zze = surface;
        zzk(true);
    }

    public final void zzd() {
        zzj();
    }

    public final void zze(float f) {
        this.zzh = f;
        zzk(false);
    }

    public final void zzf(float f) {
        if (this.zzf == f) {
            return;
        }
        this.zzf = f;
        zzk(false);
    }

    public final void zzg() {
        this.zzd = false;
        zzaen zzaenVar = this.zzc;
        if (zzaenVar != null) {
            zzaenVar.zzb();
        }
        zzl();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzh(long r19, long r21, long r23, long r25) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaer.zzh(long, long, long, long):long");
    }

    public final long zzi() {
        zzaen zzaenVar = this.zzc;
        return zzaenVar != null ? zzaenVar.zzd : C1848C.TIME_UNSET;
    }
}
