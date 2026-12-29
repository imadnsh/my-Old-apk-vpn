package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class zzhdr extends zzhdi {
    private List zza;

    public zzhdr(zzgyx zzgyxVar, boolean z) {
        super(zzgyxVar, z, true);
        List zzb = zzgyxVar.isEmpty() ? Collections.EMPTY_LIST : zzhab.zzb(zzgyxVar.size());
        for (int i = 0; i < zzgyxVar.size(); i++) {
            zzb.add(null);
        }
        this.zza = zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzA(int i) {
        super.zzA(i);
        this.zza = null;
    }

    public abstract Object zzD(List list);

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzw(int i, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i, new zzhdq(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzx() {
        List list = this.zza;
        if (list != null) {
            zza(zzD(list));
        }
    }
}
