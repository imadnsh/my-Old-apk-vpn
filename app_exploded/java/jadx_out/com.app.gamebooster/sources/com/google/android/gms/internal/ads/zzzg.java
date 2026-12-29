package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzzg {
    private final zzabv zza;
    private final zzey zzb = new zzey(32);
    private zzzf zzc;
    private zzzf zzd;
    private zzzf zze;
    private long zzf;

    public zzzg(zzabv zzabvVar) {
        this.zza = zzabvVar;
        zzzf zzzfVar = new zzzf(0L, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        this.zzc = zzzfVar;
        this.zzd = zzzfVar;
        this.zze = zzzfVar;
    }

    private final void zzj(zzzf zzzfVar) {
        if (zzzfVar.zzc == null) {
            return;
        }
        this.zza.zzc(zzzfVar);
        zzzfVar.zzc();
    }

    private final int zzk(int i) {
        zzzf zzzfVar = this.zze;
        if (zzzfVar.zzc == null) {
            zzabt zza = this.zza.zza();
            zzzf zzzfVar2 = new zzzf(this.zze.zzb, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
            zzzfVar.zzc = zza;
            zzzfVar.zzd = zzzfVar2;
        }
        return Math.min(i, (int) (this.zze.zzb - this.zzf));
    }

    private final void zzl(int i) {
        long j = this.zzf + i;
        this.zzf = j;
        zzzf zzzfVar = this.zze;
        if (j == zzzfVar.zzb) {
            this.zze = zzzfVar.zzd;
        }
    }

    private static zzzf zzm(zzzf zzzfVar, zzjc zzjcVar, zzzh zzzhVar, zzey zzeyVar) {
        zzzf zzzfVar2;
        if (zzjcVar.zzl()) {
            long j = zzzhVar.zzb;
            int i = 1;
            zzeyVar.zza(1);
            zzzf zzo = zzo(zzzfVar, j, zzeyVar.zzi(), 1);
            long j2 = j + 1;
            byte b = zzeyVar.zzi()[0];
            int i2 = b & 128;
            int i3 = b & Byte.MAX_VALUE;
            zziz zzizVar = zzjcVar.zzb;
            byte[] bArr = zzizVar.zza;
            if (bArr == null) {
                zzizVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z = i2 != 0;
            zzzfVar2 = zzo(zzo, j2, zzizVar.zza, i3);
            long j3 = j2 + i3;
            if (z) {
                zzeyVar.zza(2);
                zzzfVar2 = zzo(zzzfVar2, j3, zzeyVar.zzi(), 2);
                j3 += 2;
                i = zzeyVar.zzt();
            }
            int i4 = i;
            int[] iArr = zzizVar.zzd;
            if (iArr == null || iArr.length < i4) {
                iArr = new int[i4];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzizVar.zze;
            if (iArr3 == null || iArr3.length < i4) {
                iArr3 = new int[i4];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i5 = i4 * 6;
                zzeyVar.zza(i5);
                zzzfVar2 = zzo(zzzfVar2, j3, zzeyVar.zzi(), i5);
                j3 += i5;
                zzeyVar.zzh(0);
                for (int i6 = 0; i6 < i4; i6++) {
                    iArr2[i6] = zzeyVar.zzt();
                    iArr4[i6] = zzeyVar.zzH();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzzhVar.zza - ((int) (j3 - zzzhVar.zzb));
            }
            zzahz zzahzVar = zzzhVar.zzc;
            String str = zzfq.zza;
            zzizVar.zza(i4, iArr2, iArr4, zzahzVar.zzb, zzizVar.zza, zzahzVar.zza, zzahzVar.zzc, zzahzVar.zzd);
            long j4 = zzzhVar.zzb;
            int i7 = (int) (j3 - j4);
            zzzhVar.zzb = j4 + i7;
            zzzhVar.zza -= i7;
        } else {
            zzzfVar2 = zzzfVar;
        }
        if (!zzjcVar.zze()) {
            zzjcVar.zzk(zzzhVar.zza);
            return zzn(zzzfVar2, zzzhVar.zzb, zzjcVar.zzc, zzzhVar.zza);
        }
        zzeyVar.zza(4);
        zzzf zzo2 = zzo(zzzfVar2, zzzhVar.zzb, zzeyVar.zzi(), 4);
        int zzH = zzeyVar.zzH();
        zzzhVar.zzb += 4;
        zzzhVar.zza -= 4;
        zzjcVar.zzk(zzH);
        zzzf zzn = zzn(zzo2, zzzhVar.zzb, zzjcVar.zzc, zzH);
        zzzhVar.zzb += zzH;
        int i8 = zzzhVar.zza - zzH;
        zzzhVar.zza = i8;
        zzjcVar.zzj(i8);
        return zzn(zzn, zzzhVar.zzb, zzjcVar.zze, zzzhVar.zza);
    }

    private static zzzf zzn(zzzf zzzfVar, long j, ByteBuffer byteBuffer, int i) {
        zzzf zzp = zzp(zzzfVar, j);
        while (i > 0) {
            int min = Math.min(i, (int) (zzp.zzb - j));
            byteBuffer.put(zzp.zzc.zza, zzp.zzb(j), min);
            i -= min;
            j += min;
            if (j == zzp.zzb) {
                zzp = zzp.zzd;
            }
        }
        return zzp;
    }

    private static zzzf zzo(zzzf zzzfVar, long j, byte[] bArr, int i) {
        zzzf zzp = zzp(zzzfVar, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (zzp.zzb - j));
            System.arraycopy(zzp.zzc.zza, zzp.zzb(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == zzp.zzb) {
                zzp = zzp.zzd;
            }
        }
        return zzp;
    }

    private static zzzf zzp(zzzf zzzfVar, long j) {
        while (j >= zzzfVar.zzb) {
            zzzfVar = zzzfVar.zzd;
        }
        return zzzfVar;
    }

    public final void zza() {
        zzj(this.zzc);
        this.zzc.zza(0L, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        zzzf zzzfVar = this.zzc;
        this.zzd = zzzfVar;
        this.zze = zzzfVar;
        this.zzf = 0L;
        this.zza.zzd();
    }

    public final void zzb(long j) {
        zzgvz.zza(j <= this.zzf);
        this.zzf = j;
        if (j != 0) {
            zzzf zzzfVar = this.zzc;
            if (j != zzzfVar.zza) {
                while (this.zzf > zzzfVar.zzb) {
                    zzzfVar = zzzfVar.zzd;
                }
                zzzf zzzfVar2 = zzzfVar.zzd;
                zzzfVar2.getClass();
                zzj(zzzfVar2);
                zzzf zzzfVar3 = new zzzf(zzzfVar.zzb, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
                zzzfVar.zzd = zzzfVar3;
                if (this.zzf == zzzfVar.zzb) {
                    zzzfVar = zzzfVar3;
                }
                this.zze = zzzfVar;
                if (this.zzd == zzzfVar2) {
                    this.zzd = zzzfVar3;
                    return;
                }
                return;
            }
        }
        zzj(this.zzc);
        zzzf zzzfVar4 = new zzzf(this.zzf, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        this.zzc = zzzfVar4;
        this.zzd = zzzfVar4;
        this.zze = zzzfVar4;
    }

    public final void zzc() {
        this.zzd = this.zzc;
    }

    public final void zzd(zzjc zzjcVar, zzzh zzzhVar) {
        this.zzd = zzm(this.zzd, zzjcVar, zzzhVar, this.zzb);
    }

    public final void zze(zzjc zzjcVar, zzzh zzzhVar) {
        zzm(this.zzd, zzjcVar, zzzhVar, this.zzb);
    }

    public final void zzf(long j) {
        zzzf zzzfVar;
        if (j != -1) {
            while (true) {
                zzzfVar = this.zzc;
                if (j < zzzfVar.zzb) {
                    break;
                }
                this.zza.zzb(zzzfVar.zzc);
                this.zzc = this.zzc.zzc();
            }
            if (this.zzd.zza < zzzfVar.zza) {
                this.zzd = zzzfVar;
            }
        }
    }

    public final long zzg() {
        return this.zzf;
    }

    public final int zzh(zzj zzjVar, int i, boolean z) throws IOException {
        int zzk = zzk(i);
        zzzf zzzfVar = this.zze;
        int zza = zzjVar.zza(zzzfVar.zzc.zza, zzzfVar.zzb(this.zzf), zzk);
        if (zza != -1) {
            zzl(zza);
            return zza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void zzi(zzey zzeyVar, int i) {
        while (i > 0) {
            int zzk = zzk(i);
            zzzf zzzfVar = this.zze;
            zzeyVar.zzm(zzzfVar.zzc.zza, zzzfVar.zzb(this.zzf), zzk);
            i -= zzk;
            zzl(zzk);
        }
    }
}
