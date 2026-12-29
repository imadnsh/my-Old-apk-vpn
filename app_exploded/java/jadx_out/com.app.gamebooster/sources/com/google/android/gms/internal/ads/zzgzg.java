package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgzg extends zzhbp {
    final Iterator zza;
    Iterator zzb;
    final /* synthetic */ zzgzj zzc;

    public zzgzg(zzgzj zzgzjVar) {
        Objects.requireNonNull(zzgzjVar);
        this.zzc = zzgzjVar;
        this.zza = ((zzgzb) zzgzjVar.map.values()).listIterator(0);
        this.zzb = zzgzr.zza;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext() || this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.zzb.hasNext()) {
            this.zzb = ((zzgyx) this.zza.next()).iterator();
        }
        return this.zzb.next();
    }
}
