package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;
import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzaga {
    private static final zzaga zza = new zzaga(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzaga(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzaga zza() {
        return zza;
    }

    public static zzaga zzb() {
        return new zzaga(0, new int[8], new Object[8], true);
    }

    public static zzaga zzc(zzaga zzagaVar, zzaga zzagaVar2) {
        int i = zzagaVar.zzb + zzagaVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzagaVar.zzc, i);
        System.arraycopy(zzagaVar2.zzc, 0, copyOf, zzagaVar.zzb, zzagaVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzagaVar.zzd, i);
        System.arraycopy(zzagaVar2.zzd, 0, copyOf2, zzagaVar.zzb, zzagaVar2.zzb);
        return new zzaga(i, copyOf, copyOf2, true);
    }

    private final void zzm(int i) {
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
        if (obj == null || !(obj instanceof zzaga)) {
            return false;
        }
        zzaga zzagaVar = (zzaga) obj;
        int i = this.zzb;
        if (i == zzagaVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzagaVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzagaVar.zzd;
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

    public final void zzf(zzago zzagoVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzagoVar.zzv(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzg(zzago zzagoVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzagoVar.zzc(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzagoVar.zzj(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzagoVar.zzn(i4, (zzacr) obj);
                } else if (i3 == 3) {
                    zzagoVar.zzt(i4);
                    ((zzaga) obj).zzg(zzagoVar);
                    zzagoVar.zzu(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzaeg("Protocol message tag had invalid wire type."));
                    }
                    zzagoVar.zzk(i4, ((Integer) obj).intValue());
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
            zzacr zzacrVar = (zzacr) this.zzd[i3];
            int zzE = zzada.zzE(8);
            int zzE2 = zzada.zzE(i4) + zzada.zzE(16);
            int zzE3 = zzada.zzE(24);
            int zzb = zzacrVar.zzb();
            i2 = AbstractC0804Lz.m4608y(zzE + zzE, zzE2, MA2.m4653b(zzb, zzb, zzE3), i2);
        }
        this.zze = i2;
        return i2;
    }

    public final int zzi() {
        int zzE;
        int zzF;
        int zzE2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).getClass();
                    zzE2 = zzada.zzE(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzacr zzacrVar = (zzacr) this.zzd[i3];
                    int zzE3 = zzada.zzE(i7);
                    int zzb = zzacrVar.zzb();
                    i2 = MA2.m4654c(zzb, zzb, zzE3, i2);
                } else if (i6 == 3) {
                    int zzE4 = zzada.zzE(i5 << 3);
                    zzE = zzE4 + zzE4;
                    zzF = ((zzaga) this.zzd[i3]).zzi();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzaeg("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i3]).getClass();
                    zzE2 = zzada.zzE(i5 << 3) + 4;
                }
                i2 = zzE2 + i2;
            } else {
                int i8 = i5 << 3;
                long longValue = ((Long) this.zzd[i3]).longValue();
                zzE = zzada.zzE(i8);
                zzF = zzada.zzF(longValue);
            }
            i2 = zzF + zzE + i2;
        }
        this.zze = i2;
        return i2;
    }

    public final void zzj(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzafe.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzk(int i, Object obj) {
        zze();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final zzaga zzl(zzaga zzagaVar) {
        if (zzagaVar.equals(zza)) {
            return this;
        }
        zze();
        int i = this.zzb + zzagaVar.zzb;
        zzm(i);
        System.arraycopy(zzagaVar.zzc, 0, this.zzc, this.zzb, zzagaVar.zzb);
        System.arraycopy(zzagaVar.zzd, 0, this.zzd, this.zzb, zzagaVar.zzb);
        this.zzb = i;
        return this;
    }

    private zzaga() {
        this(0, new int[8], new Object[8], true);
    }
}
