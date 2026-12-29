package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaeq extends zzaen implements Choreographer$VsyncCallback {
    private final Handler zzf;

    public /* synthetic */ zzaeq(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        super(choreographer, displayManager, null);
        this.zzf = zzfq.zzd(null);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.zzf.removeCallbacksAndMessages(null);
            Choreographer choreographer = this.zza;
            choreographer.removeVsyncCallback(this);
            choreographer.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        long frameTimeNanos;
        Choreographer.FrameTimeline[] frameTimelines;
        long expectedPresentationTimeNanos;
        long expectedPresentationTimeNanos2;
        frameTimeNanos = frameData.getFrameTimeNanos();
        this.zzc = frameTimeNanos;
        frameTimelines = frameData.getFrameTimelines();
        int length = frameTimelines.length;
        long j = C1848C.TIME_UNSET;
        if (length >= 2) {
            expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos();
            expectedPresentationTimeNanos2 = frameTimelines[0].getExpectedPresentationTimeNanos();
            long j2 = expectedPresentationTimeNanos - expectedPresentationTimeNanos2;
            if (j2 != 0) {
                j = j2;
            }
            this.zzd = j;
        } else {
            this.zzd = C1848C.TIME_UNSET;
        }
        Handler handler = this.zzf;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaep
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzaeq zzaeqVar = zzaeq.this;
                zzaeqVar.zza.postVsyncCallback(zzaeqVar);
            }
        }, 500L);
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void zza() {
        super.zza();
        Choreographer choreographer = this.zza;
        choreographer.removeVsyncCallback(this);
        choreographer.postVsyncCallback(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void zzb() {
        this.zzb.unregisterDisplayListener(this);
        this.zzf.removeCallbacksAndMessages(null);
        this.zza.removeVsyncCallback(this);
        this.zzc = C1848C.TIME_UNSET;
        this.zzd = C1848C.TIME_UNSET;
    }
}
