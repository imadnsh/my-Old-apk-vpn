package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhdp extends zzhdr {
    public zzhdp(zzgyx zzgyxVar, boolean z) {
        super(zzgyxVar, z);
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final /* bridge */ /* synthetic */ Object zzD(List list) {
        ArrayList zzb = zzhab.zzb(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzhdq zzhdqVar = (zzhdq) it.next();
            zzb.add(zzhdqVar != null ? zzhdqVar.zza : null);
        }
        return Collections.unmodifiableList(zzb);
    }
}
