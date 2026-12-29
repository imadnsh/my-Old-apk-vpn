package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgzq extends zzgwz {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzgwa zzb;

    public zzgzq(Iterator it, zzgwa zzgwaVar) {
        this.zza = it;
        this.zzb = zzgwaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwz
    public final Object zza() {
        zzgwa zzgwaVar;
        Object next;
        do {
            Iterator it = this.zza;
            if (!it.hasNext()) {
                zzb();
                return null;
            }
            zzgwaVar = this.zzb;
            next = it.next();
        } while (!zzgwaVar.zza(next));
        return next;
    }
}
