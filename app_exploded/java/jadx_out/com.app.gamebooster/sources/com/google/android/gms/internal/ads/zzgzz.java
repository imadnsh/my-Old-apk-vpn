package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgzz extends zzhbo {
    final /* synthetic */ zzhaa zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzz(zzhaa zzhaaVar, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(zzhaaVar);
        this.zza = zzhaaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    public final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}
