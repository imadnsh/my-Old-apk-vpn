package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzth implements zzrd {
    private static final Object zza = new Object();
    private static ScheduledExecutorService zzb;
    private static int zzc;
    private final AudioTrack zzd;
    private final zzrm zze;
    private final float zzf;
    private final zzsu zzg;
    private zzsy zzh;
    private final zztp zzi;
    private final boolean zzj;
    private final int zzk;
    private final zztg zzl;
    private final zzeg zzm = new zzeg(Thread.currentThread());
    private boolean zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private int zzr;

    /* JADX WARN: Multi-variable type inference failed */
    public zzth(AudioTrack audioTrack, zzrm zzrmVar, zzsu zzsuVar, float f, zzdp zzdpVar) {
        this.zzd = audioTrack;
        this.zze = zzrmVar;
        this.zzf = f;
        this.zzg = zzsuVar;
        boolean zzE = zzfq.zzE(zzrmVar.zza);
        this.zzj = zzE;
        if (zzE) {
            this.zzk = zzfq.zzI(zzrmVar.zza) * Integer.bitCount(zzrmVar.zzc);
        } else {
            this.zzk = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.zzi = new zztp(new zzta(this, null), zzdpVar, audioTrack, zzrmVar.zza, this.zzk, zzrmVar.zze);
        if (zzsuVar != null) {
            this.zzh = new zzsy(audioTrack, zzsuVar, objArr2 == true ? 1 : 0);
        }
        this.zzl = zzg() ? new zztg(this, objArr == true ? 1 : 0) : null;
    }

    public static boolean zzp() {
        boolean z;
        synchronized (zza) {
            z = zzc > 0;
        }
        return z;
    }

    public static /* synthetic */ void zzq(AudioTrack audioTrack, Handler handler, final zzeg zzegVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsr
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzth.zzx(zzeg.this);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i = zzc - 1;
                    zzc = i;
                    if (i == 0) {
                        ScheduledExecutorService scheduledExecutorService = zzb;
                        if (scheduledExecutorService == null) {
                            throw null;
                        }
                        scheduledExecutorService.shutdown();
                        zzb = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzss
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzth.zzx(zzeg.this);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i2 = zzc - 1;
                    zzc = i2;
                    if (i2 == 0) {
                        ScheduledExecutorService scheduledExecutorService2 = zzb;
                        if (scheduledExecutorService2 == null) {
                            throw null;
                        }
                        scheduledExecutorService2.shutdown();
                        zzb = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public final long zzt() {
        if (!this.zzj) {
            return this.zzp;
        }
        long j = this.zzo;
        int i = this.zzk;
        String str = zzfq.zza;
        return ((j + r2) - 1) / i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzx(zzeg zzegVar) {
        if (zzegVar.zzb()) {
            zzegVar.zze(-1, zzsp.zza);
            zzegVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zza() {
        this.zzi.zzb();
        if (!this.zzn || zzg()) {
            this.zzd.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzb() {
        this.zzi.zzf();
        if (!this.zzn || zzg()) {
            this.zzd.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final boolean zzc(ByteBuffer byteBuffer, int i, long j) throws zzrc {
        zzsu zzsuVar;
        boolean z = this.zzj;
        if (!z && this.zzq == 0) {
            this.zzq = zzub.zzF(this.zze.zza, byteBuffer);
        }
        zzeg zzegVar = this.zzm;
        if (zzegVar.zzb()) {
            zzt();
            int underrunCount = this.zzd.getUnderrunCount();
            int i2 = this.zzr;
            this.zzr = underrunCount;
            if (underrunCount > i2) {
                zzegVar.zze(-1, zzsq.zza);
                zzegVar.zzf();
            }
        }
        int remaining = byteBuffer.remaining();
        int write = this.zzd.write(byteBuffer, byteBuffer.remaining(), 1);
        if (write >= 0) {
            r2 = write == remaining;
            if (z) {
                this.zzo += write;
                return r2;
            }
            if (r2) {
                this.zzp = (this.zzq * i) + this.zzp;
            }
            return r2;
        }
        if (write != -6 && write != -32) {
            r2 = false;
        }
        if (r2 && (zzsuVar = this.zzg) != null) {
            zztn zztnVar = ((zztm) zzsuVar).zza;
            if (zztnVar.zzj() != null) {
                zzqp zzqpVar = zzqp.zza;
                zztnVar.zzi(zzqpVar);
                zztnVar.zzj().zza(zzqpVar);
            }
        }
        throw new zzrc(write, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzd() {
        if (this.zzn) {
            return;
        }
        this.zzn = true;
        this.zzi.zze(zzt());
        this.zzd.stop();
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zze() {
        if (this.zzi.zzc()) {
            this.zzd.pause();
        }
        if (Build.VERSION.SDK_INT >= 29 && zzg()) {
            zztg zztgVar = this.zzl;
            zztgVar.getClass();
            zztgVar.zza();
        }
        zzsy zzsyVar = this.zzh;
        if (zzsyVar != null) {
            zzsyVar.zzd();
            this.zzh = null;
        }
        final AudioTrack audioTrack = this.zzd;
        final zzeg zzegVar = this.zzm;
        final Handler zzd = zzfq.zzd(null);
        synchronized (zza) {
            try {
                if (zzb == null) {
                    zzb = zzfq.zzh("ExoPlayer:AudioTrackReleaseThread");
                }
                zzc++;
                zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzst
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzth.zzq(audioTrack, zzd, zzegVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzf(float f) {
        this.zzd.setVolume(f);
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final boolean zzg() {
        boolean isOffloadedPlayback;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        isOffloadedPlayback = this.zzd.isOffloadedPlayback();
        return isOffloadedPlayback;
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final int zzh() {
        return this.zzd.getAudioSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final int zzi() {
        return this.zzd.getSampleRate();
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final long zzj() {
        return this.zzd.getBufferSizeInFrames();
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final long zzk() {
        return this.zzi.zza(zzt());
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final boolean zzl() {
        return this.zzi.zzd(zzt());
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzm(zzrb zzrbVar) {
        this.zzm.zzc(zzrbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzn(zzqn zzqnVar) {
        boolean equals;
        LogSessionId unused;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId zza2 = zzqnVar.zza();
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = zza2.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (equals) {
            return;
        }
        this.zzd.setLogSessionId(zza2);
    }

    @Override // com.google.android.gms.internal.ads.zzrd
    public final void zzo(AudioDeviceInfo audioDeviceInfo) {
        this.zzd.setPreferredDevice(audioDeviceInfo);
    }

    public final /* synthetic */ AudioTrack zzu() {
        return this.zzd;
    }

    public final /* synthetic */ zzeg zzv() {
        return this.zzm;
    }
}
