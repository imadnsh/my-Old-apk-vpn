package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgxc extends zzhae {
    final /* synthetic */ zzgxe zza;

    public zzgxc(zzgxe zzgxeVar) {
        Objects.requireNonNull(zzgxeVar);
        this.zza = zzgxeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhae, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return zzgxz.zza(this.zza.zza.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzgxd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhae, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzgxe zzgxeVar = this.zza;
        zzgxeVar.zzb.zzn(entry.getKey());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final Map zza() {
        return this.zza;
    }
}
