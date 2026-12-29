package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgzf extends zzhbp {
    final Iterator zza;
    Object zzb;
    Iterator zzc;
    final /* synthetic */ zzgzj zzd;

    public zzgzf(zzgzj zzgzjVar) {
        Objects.requireNonNull(zzgzjVar);
        this.zzd = zzgzjVar;
        this.zza = zzgzjVar.map.entrySet().zze().listIterator(0);
        this.zzb = null;
        this.zzc = zzgzr.zza;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc.hasNext() || this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.zzc.hasNext()) {
            Map.Entry entry = (Map.Entry) this.zza.next();
            this.zzb = entry.getKey();
            this.zzc = ((zzgyx) entry.getValue()).iterator();
        }
        Object obj = this.zzb;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.zzc.next());
    }
}
