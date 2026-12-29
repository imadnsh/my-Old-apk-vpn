package com.google.android.gms.internal.measurement;

import com.google.android.apps.common.proguard.SideEffectFree;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzpo {
    private final AtomicReferenceArray zza;
    private final zzog zzb;

    public zzpo(zzog zzogVar, int i) {
        this.zzb = zzogVar;
        this.zza = new AtomicReferenceArray(i);
    }

    @SideEffectFree
    public final zzom zza(int i, String str, boolean z) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zza = this.zzb.zza(str, z);
        while (!atomicReferenceArray.compareAndSet(i, null, zza)) {
            if (atomicReferenceArray.get(i) != null) {
                zzom zzomVar2 = (zzom) atomicReferenceArray.get(i);
                zzomVar2.getClass();
                return zzomVar2;
            }
        }
        return zza;
    }

    @SideEffectFree
    public final zzom zzb(int i, String str, long j) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzb = this.zzb.zzb(str, j);
        while (!atomicReferenceArray.compareAndSet(i, null, zzb)) {
            if (atomicReferenceArray.get(i) != null) {
                zzom zzomVar2 = (zzom) atomicReferenceArray.get(i);
                zzomVar2.getClass();
                return zzomVar2;
            }
        }
        return zzb;
    }

    @SideEffectFree
    public final zzom zzc(int i, String str, double d) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(2);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzc = this.zzb.zzc("measurement.test.double_flag", -3.0d);
        while (!atomicReferenceArray.compareAndSet(2, null, zzc)) {
            if (atomicReferenceArray.get(2) != null) {
                zzom zzomVar2 = (zzom) atomicReferenceArray.get(2);
                zzomVar2.getClass();
                return zzomVar2;
            }
        }
        return zzc;
    }

    @SideEffectFree
    public final zzom zzd(int i, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzd = this.zzb.zzd(str, str2);
        while (!atomicReferenceArray.compareAndSet(i, null, zzd)) {
            if (atomicReferenceArray.get(i) != null) {
                zzom zzomVar2 = (zzom) atomicReferenceArray.get(i);
                zzomVar2.getClass();
                return zzomVar2;
            }
        }
        return zzd;
    }
}
