package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.nio.ByteOrder;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzahb {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final long zzj;
    public final zzaha zzk;
    private final zzap zzl;

    public zzahb(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, zzaha zzahaVar, zzap zzapVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = zzf(i5);
        this.zzg = i6;
        this.zzh = i7;
        this.zzi = zzg(i7);
        this.zzj = j;
        this.zzk = zzahaVar;
        this.zzl = zzapVar;
    }

    private static int zzf(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    private static int zzg(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public final long zza() {
        long j = this.zzj;
        return j == 0 ? C1848C.TIME_UNSET : (j * C1848C.MICROS_PER_SECOND) / this.zze;
    }

    public final long zzb(long j) {
        String str = zzfq.zza;
        return Math.max(0L, Math.min((j * this.zze) / C1848C.MICROS_PER_SECOND, this.zzj - 1));
    }

    public final zzv zzc(byte[] bArr, zzap zzapVar) {
        bArr[4] = Byte.MIN_VALUE;
        zzap zzd = zzd(zzapVar);
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.AUDIO_FLAC);
        int i = this.zzd;
        if (i <= 0) {
            i = -1;
        }
        zztVar.zzp(i);
        zztVar.zzH(this.zzg);
        zztVar.zzJ(this.zze);
        zztVar.zzK(zzfq.zzC(this.zzh, ByteOrder.LITTLE_ENDIAN));
        zztVar.zzr(Collections.singletonList(bArr));
        zztVar.zzl(zzd);
        return zztVar.zzQ();
    }

    public final zzap zzd(zzap zzapVar) {
        zzap zzapVar2 = this.zzl;
        return zzapVar2 == null ? zzapVar : zzapVar2.zzf(zzapVar);
    }

    public final zzahb zze(zzaha zzahaVar) {
        return new zzahb(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, zzahaVar, this.zzl);
    }

    public zzahb(byte[] bArr, int i) {
        zzet zzetVar = new zzet(bArr, bArr.length);
        zzetVar.zzf(i * 8);
        this.zza = zzetVar.zzj(16);
        this.zzb = zzetVar.zzj(16);
        this.zzc = zzetVar.zzj(24);
        this.zzd = zzetVar.zzj(24);
        int zzj = zzetVar.zzj(20);
        this.zze = zzj;
        this.zzf = zzf(zzj);
        this.zzg = zzetVar.zzj(3) + 1;
        int zzj2 = zzetVar.zzj(5) + 1;
        this.zzh = zzj2;
        this.zzi = zzg(zzj2);
        this.zzj = zzetVar.zzk(36);
        this.zzk = null;
        this.zzl = null;
    }
}
