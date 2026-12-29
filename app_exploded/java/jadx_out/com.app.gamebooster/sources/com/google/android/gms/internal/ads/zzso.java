package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.media3.common.C1848C;
import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzso {
    private final zzsn zza;
    private final int zzb;
    private final zzto zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    public zzso(AudioTrack audioTrack, zzto zztoVar) {
        this.zza = new zzsn(audioTrack);
        this.zzb = audioTrack.getSampleRate();
        this.zzc = zztoVar;
        zzf(0);
    }

    private final void zzf(int i) {
        this.zzd = i;
        long j = 10000;
        if (i == 0) {
            this.zzg = 0L;
            this.zzh = -1L;
            this.zzi = C1848C.TIME_UNSET;
            this.zze = System.nanoTime() / 1000;
        } else {
            if (i == 1) {
                this.zzf = 10000L;
                return;
            }
            j = (i == 2 || i == 3) ? 10000000L : 500000L;
        }
        this.zzf = j;
    }

    private final long zzg(long j, float f) {
        zzsn zzsnVar = this.zza;
        return zzh(zzsnVar.zzc(), zzsnVar.zzb(), j, f);
    }

    private final long zzh(long j, long j2, long j3, float f) {
        long j4 = j3 - j2;
        return zzfq.zzy(j4, f) + zzfq.zzu(j, this.zzb);
    }

    public final void zza(long j, float f, long j2, boolean z) {
        boolean z2;
        int i;
        if (z || j - this.zzg >= this.zzf) {
            this.zzg = j;
            zzsn zzsnVar = this.zza;
            boolean zza = zzsnVar.zza();
            if (zza) {
                long zzb = zzsnVar.zzb();
                long zzg = zzg(j, f);
                i = 2;
                if (Math.abs(zzb - j) > 5000000) {
                    zzto zztoVar = this.zzc;
                    long zzc = zzsnVar.zzc();
                    long zzt = ((zzta) zztoVar).zza.zzt();
                    int length = String.valueOf(zzc).length();
                    int length2 = String.valueOf(zzb).length();
                    int length3 = String.valueOf(j).length();
                    StringBuilder sb = new StringBuilder(length + 52 + length2 + 2 + length3 + 2 + String.valueOf(j2).length() + 2 + String.valueOf(zzt).length());
                    AbstractC0804Lz.m4607x(sb, "Spurious audio timestamp (system clock mismatch): ", zzc, ", ");
                    sb.append(zzb);
                    AbstractC0804Lz.m4607x(sb, ", ", j, ", ");
                    sb.append(j2);
                    String m4661j = MA2.m4661j(zzt, ", ", sb);
                    int i2 = zzal.zza;
                    zzeh.zzc("AudioTrackAudioOutput", m4661j);
                    zzf(4);
                    z2 = zza;
                } else if (Math.abs(zzg - j2) > 5000000) {
                    zzto zztoVar2 = this.zzc;
                    long zzc2 = zzsnVar.zzc();
                    long zzt2 = ((zzta) zztoVar2).zza.zzt();
                    int length4 = String.valueOf(zzc2).length();
                    int length5 = String.valueOf(zzb).length();
                    int length6 = String.valueOf(j).length();
                    int length7 = length4 + 54 + length5 + 2 + length6 + 2 + String.valueOf(j2).length() + 2;
                    z2 = zza;
                    StringBuilder sb2 = new StringBuilder(length7 + String.valueOf(zzt2).length());
                    AbstractC0804Lz.m4607x(sb2, "Spurious audio timestamp (frame position mismatch): ", zzc2, ", ");
                    sb2.append(zzb);
                    AbstractC0804Lz.m4607x(sb2, ", ", j, ", ");
                    sb2.append(j2);
                    String m4661j2 = MA2.m4661j(zzt2, ", ", sb2);
                    int i3 = zzal.zza;
                    zzeh.zzc("AudioTrackAudioOutput", m4661j2);
                    zzf(4);
                } else {
                    z2 = zza;
                    if (this.zzd == 4) {
                        zzf(0);
                    }
                }
            } else {
                z2 = zza;
                i = 2;
            }
            int i4 = this.zzd;
            if (i4 == 0) {
                if (!z2) {
                    if (j - this.zze > 500000) {
                        zzf(3);
                        return;
                    }
                    return;
                } else {
                    if (zzsnVar.zzb() >= this.zze) {
                        this.zzh = zzsnVar.zzc();
                        this.zzi = zzsnVar.zzb();
                        zzf(1);
                        return;
                    }
                    return;
                }
            }
            if (i4 != 1) {
                if (i4 == i) {
                    if (z2) {
                        return;
                    }
                    zzf(0);
                    return;
                } else {
                    if (i4 == 3 && z2) {
                        zzf(0);
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                zzf(0);
                return;
            }
            long zzc3 = zzsnVar.zzc();
            long j3 = this.zzh;
            if (zzc3 > j3) {
                if (Math.abs(zzg(j, f) - zzh(j3, this.zzi, j, f)) < 1000) {
                    zzf(2);
                    return;
                }
            }
            if (j - this.zze > 2000000) {
                zzf(3);
            } else {
                this.zzh = zzsnVar.zzc();
                this.zzi = zzsnVar.zzb();
            }
        }
    }

    public final boolean zzb() {
        return this.zzd == 2;
    }

    public final boolean zzc() {
        int i = this.zzd;
        return i == 0 || i == 1;
    }

    public final void zzd() {
        zzf(0);
    }

    public final long zze(long j, float f) {
        return zzg(j, f);
    }
}
