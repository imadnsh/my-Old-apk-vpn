package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztn implements zzrn {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zztm zzc;
    private final float zzd;
    private zzeg zze;
    private zzdp zzf;
    private zzqp zzg;
    private zzqv zzh;
    private Looper zzi;
    private Context zzj;
    private final zztr zzk;

    static {
        zzgwu.zza(zztj.zza);
    }

    public /* synthetic */ zztn(zztl zztlVar, byte[] bArr) {
        this.zzb = zztlVar.zzd();
        zztr zzg = zztlVar.zzg();
        zzg.getClass();
        this.zzk = zzg;
        this.zzg = zztlVar.zze();
        this.zzc = zztlVar.zzd() != null ? new zztm(this, null) : null;
        this.zzd = 8.0f;
        this.zzf = zzdp.zza;
    }

    private final void zzk(zzrg zzrgVar) {
        Context context;
        zzl();
        zzqv zzqvVar = this.zzh;
        if (zzqvVar == null && (context = this.zzb) != null) {
            zzqv zzqvVar2 = new zzqv(context, new zzqu() { // from class: com.google.android.gms.internal.ads.zztk
                @Override // com.google.android.gms.internal.ads.zzqu
                public final /* synthetic */ void zza(zzqp zzqpVar) {
                    zztn.this.zzh(zzqpVar);
                }
            }, zzrgVar.zzb, zzrgVar.zzc);
            this.zzh = zzqvVar2;
            this.zzg = zzqvVar2.zzd();
        } else if (zzqvVar != null) {
            AudioDeviceInfo audioDeviceInfo = zzrgVar.zzc;
            if (audioDeviceInfo != null) {
                zzqvVar.zzc(audioDeviceInfo);
            }
            this.zzh.zzb(zzrgVar.zzb);
        }
        this.zzg.getClass();
    }

    private final void zzl() {
        if (this.zzb == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.zzi;
        boolean z = true;
        if (looper != null && looper != myLooper) {
            z = false;
        }
        String zzm = zzm(looper);
        String zzm2 = zzm(myLooper);
        if (!z) {
            throw new IllegalStateException(zzgwq.zzd("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", zzm, zzm2));
        }
        this.zzi = myLooper;
    }

    private static String zzm(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final zzri zza(zzrg zzrgVar) {
        zzk(zzrgVar);
        zztr zztrVar = this.zzk;
        zzv zzvVar = zzrgVar.zza;
        zzd zzdVar = zzrgVar.zzb;
        zzra zza2 = zztrVar.zza(zzvVar, zzdVar);
        zzrh zzrhVar = new zzrh();
        int i = 0;
        if (!Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_RAW) ? this.zzg.zzf(zzvVar, zzdVar) != null : zzvVar.zzL == 2) {
            i = 2;
        }
        zzrhVar.zzd(i);
        zzrhVar.zza(zza2.zzb);
        zzrhVar.zzb(zza2.zzc);
        zzrhVar.zzc(zza2.zzd);
        return zzrhVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final zzrm zzb(zzrg zzrgVar) throws zzre {
        int i;
        int i2;
        int intValue;
        int i3;
        int intValue2;
        zzk(zzrgVar);
        zzv zzvVar = zzrgVar.zza;
        String str = zzvVar.zzp;
        if (Objects.equals(str, MimeTypes.AUDIO_RAW)) {
            int i4 = zzvVar.zzL;
            zzgvz.zza(zzfq.zzE(i4));
            i = zzvVar.zzK;
            intValue2 = zzfq.zzF(zzvVar);
            i2 = zzfq.zzI(i4) * zzvVar.zzI;
            intValue = i4;
            i3 = 0;
        } else {
            i = zzvVar.zzK;
            zzra zzraVar = zzra.zza;
            Pair zzf = this.zzg.zzf(zzvVar, zzrgVar.zzb);
            if (zzf == null) {
                throw new zzre("Unable to configure passthrough for: ".concat(String.valueOf(zzvVar)));
            }
            i2 = -1;
            intValue = ((Integer) zzf.first).intValue();
            i3 = 2;
            intValue2 = ((Integer) zzf.second).intValue();
        }
        int i5 = i;
        int i6 = zzvVar.zzj;
        if (Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS) && i6 == -1) {
            i6 = 768000;
        }
        int i7 = i6;
        int i8 = zzrgVar.zzf;
        if (i8 == -1) {
            int i9 = i2;
            zzgvz.zzh(AudioTrack.getMinBufferSize(i5, intValue2, intValue) != -2);
            int i10 = i9 == -1 ? 1 : i9;
            i8 = (((Math.max(r8, zzud.zza(r8, intValue, i3, r11, i5, i7)) + i10) - 1) / i10) * i10;
        }
        zzrl zzrlVar = new zzrl();
        zzrlVar.zzb(i5);
        zzrlVar.zzc(intValue2);
        zzrlVar.zza(intValue);
        zzrlVar.zze(i8);
        zzrlVar.zzg(zzrgVar.zzd);
        zzrlVar.zzf(zzrgVar.zzb);
        zzrlVar.zzd(false);
        zzrlVar.zzh(zzrgVar.zze);
        return new zzrm(zzrlVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zzc(zzrk zzrkVar) {
        zzl();
        if (this.zze == null) {
            this.zze = new zzeg(Thread.currentThread());
        }
        this.zze.zzc(zzrkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zzd(zzdp zzdpVar) {
        this.zzf = zzdpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrn
    public final void zze() {
        zzeg zzegVar = this.zze;
        if (zzegVar != null) {
            zzegVar.zzg();
        }
        zzqv zzqvVar = this.zzh;
        if (zzqvVar != null) {
            zzqvVar.zze();
        }
    }

    public final zzth zzf(zzrm zzrmVar) throws zzrj {
        Context context;
        Context createDeviceContext;
        int deviceId;
        try {
            int i = zzrmVar.zzg;
            int i2 = zzrmVar.zzh;
            Context context2 = null;
            if (i2 != -1 && (context = this.zzb) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.zzj;
                if (context3 != null) {
                    deviceId = context3.getDeviceId();
                    if (deviceId != i2) {
                    }
                    context2 = this.zzj;
                    i = 0;
                }
                createDeviceContext = context.createDeviceContext(i2);
                this.zzj = createDeviceContext;
                context2 = this.zzj;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzrmVar.zzf.zza()).setAudioFormat(new AudioFormat.Builder().setSampleRate(zzrmVar.zzb).setChannelMask(zzrmVar.zzc).setEncoding(zzrmVar.zza).build()).setTransferMode(1).setBufferSizeInBytes(zzrmVar.zze).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i3 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new zzth(build, zzrmVar, this.zzc, this.zzd, this.zzf);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new zzrj();
        } catch (IllegalArgumentException e) {
            e = e;
            throw new zzrj(e);
        } catch (UnsupportedOperationException e2) {
            e = e2;
            throw new zzrj(e);
        }
    }

    public final zzqp zzg() {
        return this.zzg;
    }

    public final void zzh(zzqp zzqpVar) {
        zzl();
        zzqp zzqpVar2 = this.zzg;
        if (zzqpVar2 == null || zzqpVar.equals(zzqpVar2)) {
            return;
        }
        this.zzg = zzqpVar;
        zzeg zzegVar = this.zze;
        if (zzegVar != null) {
            zzegVar.zze(-1, zzti.zza);
            zzegVar.zzf();
        }
    }

    public final /* synthetic */ void zzi(zzqp zzqpVar) {
        this.zzg = zzqpVar;
    }

    public final /* synthetic */ zzqv zzj() {
        return this.zzh;
    }
}
