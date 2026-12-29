package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzxc implements zzzo {
    private final zzgzb zza;
    private long zzb;

    public zzxc(List list, List list2) {
        int i = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        zzgvz.zza(list.size() == list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzgyyVar.zzf(new zzxb((zzzo) list.get(i2), (List) list2.get(i2)));
        }
        this.zza = zzgyyVar.zzi();
        this.zzb = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i >= zzgzbVar.size()) {
                break;
            }
            zzxb zzxbVar = (zzxb) zzgzbVar.get(i);
            long zzb = zzxbVar.zzb();
            if ((zzxbVar.zza().contains(1) || zzxbVar.zza().contains(2) || zzxbVar.zza().contains(4)) && zzb != Long.MIN_VALUE) {
                j = Math.min(j, zzb);
            }
            if (zzb != Long.MIN_VALUE) {
                j2 = Math.min(j2, zzb);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.zzb = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.zzb;
        return j3 != C1848C.TIME_UNSET ? j3 : j2;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i >= zzgzbVar.size()) {
                break;
            }
            long zzc = ((zzxb) zzgzbVar.get(i)).zzc();
            if (zzc != Long.MIN_VALUE) {
                j = Math.min(j, zzc);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        boolean z;
        boolean z2 = false;
        do {
            long zzc = zzc();
            if (zzc == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            z = false;
            while (true) {
                zzgzb zzgzbVar = this.zza;
                if (i >= zzgzbVar.size()) {
                    break;
                }
                long zzc2 = ((zzxb) zzgzbVar.get(i)).zzc();
                boolean z3 = zzc2 != Long.MIN_VALUE && zzc2 <= zzmiVar.zza;
                if (zzc2 == zzc || z3) {
                    z |= ((zzxb) zzgzbVar.get(i)).zzd(zzmiVar);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        int i = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i >= zzgzbVar.size()) {
                return false;
            }
            if (((zzxb) zzgzbVar.get(i)).zze()) {
                return true;
            }
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        int i = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i >= zzgzbVar.size()) {
                return;
            }
            ((zzxb) zzgzbVar.get(i)).zzf(j);
            i++;
        }
    }
}
