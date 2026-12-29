package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import com.ironsource.C5126m4;
import java.util.Objects;
import java.util.Set;
import p000.AbstractC13186t92;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzqo {
    public static final zzqo zza;
    public final int zzb;
    public final int zzc;
    private final zzgzl zzd;

    static {
        zzqo zzqoVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zzgzk zzgzkVar = new zzgzk();
            for (int i = 1; i <= 10; i++) {
                zzgzkVar.zzf(Integer.valueOf(zzfq.zzG(i)));
            }
            zzqoVar = new zzqo(2, zzgzkVar.zzh());
        } else {
            zzqoVar = new zzqo(2, 10);
        }
        zza = zzqoVar;
    }

    public zzqo(int i, int i2) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqo)) {
            return false;
        }
        zzqo zzqoVar = (zzqo) obj;
        return this.zzb == zzqoVar.zzb && this.zzc == zzqoVar.zzc && Objects.equals(this.zzd, zzqoVar.zzd);
    }

    public final int hashCode() {
        zzgzl zzgzlVar = this.zzd;
        return (((this.zzb * 31) + this.zzc) * 31) + (zzgzlVar == null ? 0 : zzgzlVar.hashCode());
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzd);
        int i = this.zzb;
        int length = String.valueOf(i).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(MA2.m4672u(length, 38, String.valueOf(i2).length(), 15, valueOf.length()) + 1);
        AbstractC13186t92.m34598p(i, i2, "AudioProfile[format=", ", maxChannelCount=", sb);
        return GD0.m2530l(", channelMasks=", valueOf, sb, C5126m4.j.f36039e);
    }

    public final int zza(int i, zzd zzdVar) {
        boolean isDirectPlaybackSupported;
        if (this.zzd != null) {
            return this.zzc;
        }
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) zzqp.zzb.getOrDefault(Integer.valueOf(this.zzb), 0);
            num.getClass();
            return num.intValue();
        }
        int i2 = this.zzb;
        for (int i3 = 10; i3 > 0; i3--) {
            int zzG = zzfq.zzG(i3);
            if (zzG != 0) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i2).setSampleRate(i).setChannelMask(zzG).build(), zzdVar.zza());
                if (isDirectPlaybackSupported) {
                    return i3;
                }
            }
        }
        return 0;
    }

    public final /* synthetic */ boolean zzb(int i, zzv zzvVar) {
        zzgzl zzgzlVar = this.zzd;
        if (zzgzlVar == null) {
            return i <= this.zzc;
        }
        int i2 = zzvVar.zzJ;
        if (i2 == -1 || zzvVar.zzI != i) {
            i2 = zzfq.zzG(i);
        }
        if (i2 != 0) {
            return zzgzlVar.contains(Integer.valueOf(i2));
        }
        return false;
    }

    public zzqo(int i, Set set) {
        this.zzb = i;
        zzgzl zzp = zzgzl.zzp(set);
        this.zzd = zzp;
        zzhbp it = zzp.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.zzc = i2;
    }
}
