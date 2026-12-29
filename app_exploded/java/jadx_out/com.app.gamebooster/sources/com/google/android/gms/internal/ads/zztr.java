package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztr {
    private final Context zza;
    private Boolean zzb;

    public zztr() {
        this(null);
    }

    public final zzra zza(zzv zzvVar, zzd zzdVar) {
        int i;
        boolean booleanValue;
        boolean isOffloadedPlaybackSupported;
        int playbackOffloadSupport;
        int directPlaybackSupport;
        zzvVar.getClass();
        zzdVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || (i = zzvVar.zzK) == -1) {
            return zzra.zza;
        }
        Context context = this.zza;
        Boolean bool = this.zzb;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = zzcj.zza(context).getParameters("offloadVariableRateSupported");
                this.zzb = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.zzb = Boolean.FALSE;
            }
            booleanValue = this.zzb.booleanValue();
        }
        String str = zzvVar.zzp;
        str.getClass();
        int zzg = zzas.zzg(str, zzvVar.zzk);
        if (zzg == 0 || i2 < zzfq.zzH(zzg)) {
            return zzra.zza;
        }
        int zzF = zzfq.zzF(zzvVar);
        if (zzF == 0) {
            return zzra.zza;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(zzF).setEncoding(zzg).build();
            if (i2 >= 33) {
                directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, zzdVar.zza());
                if ((directPlaybackSupport & 1) == 0) {
                    return zzra.zza;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                zzqz zzqzVar = new zzqz();
                zzqzVar.zza(true);
                zzqzVar.zzb(r4);
                zzqzVar.zzc(booleanValue);
                return zzqzVar.zzd();
            }
            if (i2 < 31) {
                isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(build, zzdVar.zza());
                if (!isOffloadedPlaybackSupported) {
                    return zzra.zza;
                }
                zzqz zzqzVar2 = new zzqz();
                zzqzVar2.zza(true);
                zzqzVar2.zzc(booleanValue);
                return zzqzVar2.zzd();
            }
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, zzdVar.zza());
            if (playbackOffloadSupport == 0) {
                return zzra.zza;
            }
            zzqz zzqzVar3 = new zzqz();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            zzqzVar3.zza(true);
            zzqzVar3.zzb(r4);
            zzqzVar3.zzc(booleanValue);
            return zzqzVar3.zzd();
        } catch (IllegalArgumentException unused) {
            return zzra.zza;
        }
    }

    public zztr(Context context) {
        this.zza = context == null ? null : context.getApplicationContext();
    }
}
