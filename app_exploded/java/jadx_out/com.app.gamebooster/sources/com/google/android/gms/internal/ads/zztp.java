package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import androidx.media3.common.C1848C;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zztp {
    private boolean zzA;
    private long zzB;
    private final zzto zza;
    private final zzdp zzb;
    private final long[] zzc;
    private final AudioTrack zzd;
    private final int zze;
    private final long zzf;
    private final boolean zzg;
    private final zzso zzh;
    private float zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private Method zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zztp(zzto zztoVar, zzdp zzdpVar, AudioTrack audioTrack, int i, int i2, int i3) {
        this.zza = zztoVar;
        this.zzb = zzdpVar;
        this.zzd = audioTrack;
        try {
            this.zzm = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzc = new long[10];
        this.zzz = C1848C.TIME_UNSET;
        this.zzy = C1848C.TIME_UNSET;
        this.zzh = new zzso(audioTrack, zztoVar);
        int sampleRate = audioTrack.getSampleRate();
        this.zze = sampleRate;
        boolean zzE = zzfq.zzE(i);
        this.zzg = zzE;
        this.zzf = zzE ? zzfq.zzu(i3 / i2, sampleRate) : -9223372036854775807L;
        this.zzq = 0L;
        this.zzr = 0L;
        this.zzA = false;
        this.zzB = 0L;
        this.zzu = C1848C.TIME_UNSET;
        this.zzv = C1848C.TIME_UNSET;
        this.zzo = 0L;
        this.zzn = 0L;
        this.zzi = 1.0f;
        this.zzj = C1848C.TIME_UNSET;
    }

    private final void zzg(long j) {
        long j2 = this.zzj;
        if (j2 == C1848C.TIME_UNSET || j < j2) {
            return;
        }
        long zzz = zzfq.zzz(j - j2, this.zzi);
        zzdp zzdpVar = this.zzb;
        long zza = zzdpVar.zza() - zzfq.zzs(zzz);
        this.zzj = C1848C.TIME_UNSET;
        this.zza.zzb(zza);
    }

    private final long zzh(long j) {
        long max = Math.max(0L, (this.zzt == 0 ? this.zzu != C1848C.TIME_UNSET ? zzfq.zzu(zzl(), this.zze) : zzj() : zzfq.zzy(j + this.zzk, this.zzi)) - this.zzn);
        return this.zzu != C1848C.TIME_UNSET ? Math.min(zzfq.zzu(this.zzx, this.zze), max) : max;
    }

    private final void zzi() {
        this.zzk = 0L;
        this.zzt = 0;
        this.zzs = 0;
        this.zzl = 0L;
        this.zzy = C1848C.TIME_UNSET;
        this.zzz = C1848C.TIME_UNSET;
    }

    private final long zzj() {
        return zzfq.zzu(zzk(), this.zze);
    }

    private final long zzk() {
        if (this.zzu != C1848C.TIME_UNSET) {
            return Math.min(this.zzx, zzl());
        }
        long zzb = this.zzb.zzb();
        if (zzb - this.zzp >= 5) {
            AudioTrack audioTrack = this.zzd;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
                if (Build.VERSION.SDK_INT <= 29) {
                    if (playbackHeadPosition != 0 || this.zzq <= 0 || playState != 3) {
                        this.zzv = C1848C.TIME_UNSET;
                    } else if (this.zzv == C1848C.TIME_UNSET) {
                        this.zzv = zzb;
                    }
                }
                if (this.zzq > playbackHeadPosition) {
                    this.zzr++;
                }
                this.zzq = playbackHeadPosition;
            }
            this.zzp = zzb;
        }
        return this.zzq + this.zzB + (this.zzr << 32);
    }

    private final long zzl() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.zzw;
        }
        return this.zzw + zzfq.zzv(zzfq.zzy(zzfq.zzt(this.zzb.zzb()) - this.zzu, this.zzi), this.zze);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zza(long r21) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztp.zza(long):long");
    }

    public final void zzb() {
        if (this.zzu != C1848C.TIME_UNSET) {
            this.zzu = zzfq.zzt(this.zzb.zzb());
        }
        this.zzj = zzj();
        this.zzh.zzd();
    }

    public final boolean zzc() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzd(long j) {
        return this.zzv != C1848C.TIME_UNSET && j > 0 && this.zzb.zzb() - this.zzv >= 200;
    }

    public final void zze(long j) {
        this.zzw = zzk();
        this.zzu = zzfq.zzt(this.zzb.zzb());
        this.zzx = j;
    }

    public final void zzf() {
        zzi();
        if (this.zzu == C1848C.TIME_UNSET) {
            this.zzh.zzd();
        }
        this.zzw = zzk();
    }
}
