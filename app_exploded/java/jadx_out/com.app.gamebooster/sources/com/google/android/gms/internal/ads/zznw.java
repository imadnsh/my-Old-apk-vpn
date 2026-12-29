package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zznw {
    private final zzs zza;
    private final SparseArray zzb;

    public zznw(zzs zzsVar, SparseArray sparseArray) {
        this.zza = zzsVar;
        SparseArray sparseArray2 = new SparseArray(zzsVar.zzb());
        for (int i = 0; i < zzsVar.zzb(); i++) {
            int zzc = zzsVar.zzc(i);
            zznv zznvVar = (zznv) sparseArray.get(zzc);
            zznvVar.getClass();
            sparseArray2.append(zzc, zznvVar);
        }
        this.zzb = sparseArray2;
    }

    public final zznv zza(int i) {
        zznv zznvVar = (zznv) this.zzb.get(i);
        zznvVar.getClass();
        return zznvVar;
    }

    public final boolean zzb(int i) {
        return this.zza.zza(i);
    }

    public final int zzc() {
        return this.zza.zzb();
    }

    public final int zzd(int i) {
        return this.zza.zzc(i);
    }
}
