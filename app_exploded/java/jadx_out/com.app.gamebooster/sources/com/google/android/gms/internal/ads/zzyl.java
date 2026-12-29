package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import androidx.media3.common.C1848C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzyl implements zzzm {
    private final zzzm zza;
    private final zzzm zzb;
    private final zzme zzc = new zzme();
    private final zzjc zzd = new zzjc(1, 0);
    private final LongSparseArray zze = new LongSparseArray();
    private final int zzf;
    private byte[] zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    public zzyl(zzzm zzzmVar, zzzm zzzmVar2, zzv zzvVar) {
        this.zza = zzzmVar;
        this.zzb = zzzmVar2;
        int i = zzvVar.zzr;
        this.zzf = i != -1 ? i + 2 : 18;
        this.zzh = C1848C.TIME_UNSET;
    }

    public final zzzm zza() {
        return this.zza;
    }

    public final zzzm zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final boolean zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzd() throws IOException {
        this.zza.zzd();
        if (this.zzi) {
            return;
        }
        this.zzb.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zze(zzme zzmeVar, zzjc zzjcVar, int i) {
        int i2;
        int i3;
        int zze = this.zza.zze(zzmeVar, zzjcVar, i);
        if (zze != -4) {
            return zze;
        }
        if (!zzjcVar.zzb() && (i & 4) == 0) {
            boolean z = true;
            if ((i & 1) == 0 && !this.zzi) {
                long j = zzjcVar.zzd;
                byte[] bArr = null;
                if (!this.zzj) {
                    while (true) {
                        zzjc zzjcVar2 = this.zzd;
                        zzjcVar2.zza();
                        zzzm zzzmVar = this.zzb;
                        zzme zzmeVar2 = this.zzc;
                        int zze2 = zzzmVar.zze(zzmeVar2, zzjcVar2, 0);
                        if (zze2 == -3) {
                            break;
                        }
                        if (zze2 != -5) {
                            if (zzjcVar2.zzb()) {
                                this.zzj = z;
                                break;
                            }
                            long j2 = zzjcVar2.zzd;
                            long j3 = this.zzh;
                            if (j3 != C1848C.TIME_UNSET && j2 < j3) {
                                this.zzi = z;
                                this.zze.clear();
                                this.zzg = null;
                            }
                            this.zzh = j2;
                            ByteBuffer byteBuffer = zzjcVar2.zzc;
                            if (!this.zzi && byteBuffer != null) {
                                zzjcVar2.zzm();
                                zzv zzvVar = zzmeVar2.zzb;
                                if (zzvVar != null) {
                                    int i4 = 0;
                                    i2 = 0;
                                    while (true) {
                                        List list = zzvVar.zzs;
                                        if (i4 >= list.size()) {
                                            break;
                                        }
                                        i2 += ((byte[]) list.get(i4)).length;
                                        i4++;
                                    }
                                } else {
                                    i2 = 0;
                                }
                                byte[] bArr2 = new byte[byteBuffer.remaining() + i2];
                                if (zzvVar != null) {
                                    int i5 = 0;
                                    i3 = 0;
                                    while (true) {
                                        List list2 = zzvVar.zzs;
                                        if (i5 >= list2.size()) {
                                            break;
                                        }
                                        byte[] bArr3 = (byte[]) list2.get(i5);
                                        int length = bArr3.length;
                                        System.arraycopy(bArr3, 0, bArr2, i3, length);
                                        i3 += length;
                                        i5++;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byteBuffer.get(bArr2, i3, byteBuffer.remaining());
                                LongSparseArray longSparseArray = this.zze;
                                longSparseArray.put(j2, bArr2);
                                while (longSparseArray.size() > this.zzf) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j2 > j) {
                                break;
                            }
                            z = true;
                        }
                    }
                }
                long j4 = zzjcVar.zzd;
                LongSparseArray longSparseArray2 = this.zze;
                int size = longSparseArray2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    if (longSparseArray2.keyAt(size) <= j4) {
                        bArr = (byte[]) longSparseArray2.valueAt(size);
                        break;
                    }
                }
                if (bArr != null) {
                    this.zzg = bArr;
                }
                byte[] bArr4 = this.zzg;
                if (bArr4 == null) {
                    return -4;
                }
                zzjcVar.zzj(bArr4.length);
                zzjcVar.zze.put(bArr4);
                zzjcVar.zzh(268435456);
            }
        }
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzf(long j) {
        return this.zza.zzf(j);
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzg() {
        return this.zza.zzg();
    }

    public final void zzh() {
        this.zze.clear();
        this.zzg = null;
        this.zzh = C1848C.TIME_UNSET;
        this.zzi = false;
        this.zzj = false;
        this.zzd.zza();
    }
}
