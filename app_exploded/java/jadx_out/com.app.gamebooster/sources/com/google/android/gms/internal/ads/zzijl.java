package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzijl {
    private static final zzijl zza = new zzijl(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzijl(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzijl zza() {
        return zza;
    }

    public static zzijl zzb() {
        return new zzijl();
    }

    public static zzijl zzc(zzijl zzijlVar, zzijl zzijlVar2) {
        int i = zzijlVar.zzb + zzijlVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzijlVar.zzc, i);
        System.arraycopy(zzijlVar2.zzc, 0, copyOf, zzijlVar.zzb, zzijlVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzijlVar.zzd, i);
        System.arraycopy(zzijlVar2.zzd, 0, copyOf2, zzijlVar.zzb, zzijlVar2.zzb);
        return new zzijl(i, copyOf, copyOf2, true);
    }

    private final void zzn(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzijl)) {
            return false;
        }
        zzijl zzijlVar = (zzijl) obj;
        int i = this.zzb;
        if (i == zzijlVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzijlVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzijlVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final void zzd() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zze() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzf(zzigi zzigiVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzigiVar.zzv(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzg(zzigi zzigiVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzigiVar.zzc(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzigiVar.zzj(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzigiVar.zzn(i3, (zzifx) obj);
                } else if (i4 == 3) {
                    zzigiVar.zzt(i3);
                    ((zzijl) obj).zzg(zzigiVar);
                    zzigiVar.zzu(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(new zziht("Protocol message tag had invalid wire type."));
                    }
                    zzigiVar.zzk(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int zzh() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3] >>> 3;
            zzifx zzifxVar = (zzifx) this.zzd[i3];
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i4) * 9;
            int numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int zzb = zzifxVar.zzb();
            int i5 = (352 - numberOfLeadingZeros) >>> 6;
            i2 = AbstractC0804Lz.m4608y((352 - numberOfLeadingZeros4) >>> 6, (AbstractC8323vk.m35190a(zzb, 9, 352) >>> 6) + zzb, ((352 - numberOfLeadingZeros2) >>> 6) + ((352 - numberOfLeadingZeros3) >>> 6) + i5 + i5, i2);
        }
        this.zze = i2;
        return i2;
    }

    public final int zzi() {
        int numberOfLeadingZeros;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + ((640 - (Long.numberOfLeadingZeros(((Long) this.zzd[i3]).longValue()) * 9)) >>> 6);
            } else if (i6 == 1) {
                ((Long) this.zzd[i3]).getClass();
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
            } else if (i6 == 2) {
                int i7 = i5 << 3;
                zzifx zzifxVar = (zzifx) this.zzd[i3];
                int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i7) * 9;
                int zzb = zzifxVar.zzb();
                numberOfLeadingZeros = ((352 - numberOfLeadingZeros2) >>> 6) + (AbstractC8323vk.m35190a(zzb, 9, 352) >>> 6) + zzb;
            } else if (i6 == 3) {
                int numberOfLeadingZeros3 = (352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6;
                i2 = AbstractC0804Lz.m4608y(numberOfLeadingZeros3, numberOfLeadingZeros3, ((zzijl) this.zzd[i3]).zzi(), i2);
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(new zziht("Protocol message tag had invalid wire type."));
                }
                ((Integer) this.zzd[i3]).getClass();
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
            }
            i2 = numberOfLeadingZeros + i2;
        }
        this.zze = i2;
        return i2;
    }

    public final void zzj(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zziik.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzk(int i, Object obj) {
        zze();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final boolean zzl(int i, zzigb zzigbVar) throws IOException {
        int zza2;
        zze();
        int i2 = i & 7;
        if (i2 == 0) {
            zzk(i, Long.valueOf(zzigbVar.zzg()));
            return true;
        }
        if (i2 == 1) {
            zzk(i, Long.valueOf(zzigbVar.zzi()));
            return true;
        }
        if (i2 == 2) {
            zzk(i, zzigbVar.zzn());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                zzigbVar.zzL();
                return false;
            }
            if (i2 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            zzk(i, Integer.valueOf(zzigbVar.zzj()));
            return true;
        }
        zzigbVar.zzK();
        zzigbVar.zzb++;
        zzijl zzijlVar = new zzijl();
        do {
            zza2 = zzigbVar.zza();
            if (zza2 == 0) {
                break;
            }
        } while (zzijlVar.zzl(zza2, zzigbVar));
        zzigbVar.zzb--;
        zzigbVar.zzb(4 | ((i >>> 3) << 3));
        zzk(i, zzijlVar);
        return true;
    }

    public final zzijl zzm(zzijl zzijlVar) {
        if (zzijlVar.equals(zza)) {
            return this;
        }
        zze();
        int i = this.zzb + zzijlVar.zzb;
        zzn(i);
        System.arraycopy(zzijlVar.zzc, 0, this.zzc, this.zzb, zzijlVar.zzb);
        System.arraycopy(zzijlVar.zzd, 0, this.zzd, this.zzb, zzijlVar.zzb);
        this.zzb = i;
        return this;
    }

    private zzijl() {
        this(0, new int[8], new Object[8], true);
    }
}
