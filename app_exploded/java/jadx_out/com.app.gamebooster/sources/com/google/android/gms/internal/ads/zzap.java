package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.Arrays;
import java.util.List;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzap {
    private final zzao[] zza;

    public zzap(long j, zzao... zzaoVarArr) {
        this.zza = zzaoVarArr;
    }

    private static final zzao zzh(zzao zzaoVar, Class cls, zzgwa zzgwaVar) {
        if (!cls.isAssignableFrom(zzaoVar.getClass())) {
            return null;
        }
        zzao zzaoVar2 = (zzao) cls.cast(zzaoVar);
        if (zzgwaVar.zza(zzaoVar2)) {
            return zzaoVar2;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzap.class == obj.getClass() && Arrays.equals(this.zza, ((zzap) obj).zza);
    }

    public final int hashCode() {
        return Long.hashCode(C1848C.TIME_UNSET) + (Arrays.hashCode(this.zza) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.zza);
        return GD0.m2530l("entries=", arrays, new StringBuilder(String.valueOf(arrays).length() + 8), "");
    }

    public final int zza() {
        return this.zza.length;
    }

    public final zzao zzb(int i) {
        return this.zza[i];
    }

    public final zzao zzc(Class cls, zzgwa zzgwaVar) {
        for (zzao zzaoVar : this.zza) {
            zzao zzh = zzh(zzaoVar, cls, zzgwaVar);
            if (zzh != null) {
                return zzh;
            }
        }
        return null;
    }

    public final zzgzb zzd(Class cls) {
        int i = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        for (zzao zzaoVar : this.zza) {
            if (cls.isAssignableFrom(zzaoVar.getClass())) {
                zzgyyVar.zzf((zzao) cls.cast(zzaoVar));
            }
        }
        return zzgyyVar.zzi();
    }

    public final zzgzb zze(Class cls, zzgwa zzgwaVar) {
        int i = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        for (zzao zzaoVar : this.zza) {
            zzao zzh = zzh(zzaoVar, cls, zzgwaVar);
            if (zzh != null) {
                zzgyyVar.zzf(zzh);
            }
        }
        return zzgyyVar.zzi();
    }

    public final zzap zzf(zzap zzapVar) {
        return zzapVar == null ? this : zzg(zzapVar.zza);
    }

    public final zzap zzg(zzao... zzaoVarArr) {
        int length = zzaoVarArr.length;
        if (length == 0) {
            return this;
        }
        zzao[] zzaoVarArr2 = this.zza;
        String str = zzfq.zza;
        int length2 = zzaoVarArr2.length;
        Object[] copyOf = Arrays.copyOf(zzaoVarArr2, length2 + length);
        System.arraycopy(zzaoVarArr, 0, copyOf, length2, length);
        return new zzap(C1848C.TIME_UNSET, (zzao[]) copyOf);
    }

    public zzap(List list) {
        this.zza = (zzao[]) list.toArray(new zzao[0]);
    }
}
