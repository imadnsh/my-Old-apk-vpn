package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaoi implements zzagr {
    private final zzagr zzb;
    private final zzaof zzc;
    private final SparseArray zzd = new SparseArray();
    private boolean zze;

    public zzaoi(zzagr zzagrVar, zzaof zzaofVar) {
        this.zzb = zzagrVar;
        this.zzc = zzaofVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final zzaia zzt(int i, int i2) {
        if (i2 != 3 && i2 != 5) {
            this.zze = true;
        }
        if (i2 != 3) {
            return this.zzb.zzt(i, i2);
        }
        SparseArray sparseArray = this.zzd;
        zzaok zzaokVar = (zzaok) sparseArray.get(i);
        if (zzaokVar != null) {
            return zzaokVar;
        }
        zzaok zzaokVar2 = new zzaok(this.zzb.zzt(i, 3), this.zzc);
        sparseArray.put(i, zzaokVar2);
        return zzaokVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzw() {
        this.zzb.zzw();
        if (!this.zze) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzd;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zzaok) sparseArray.valueAt(i)).zzf(true);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzx(zzahr zzahrVar) {
        this.zzb.zzx(zzahrVar);
    }
}
