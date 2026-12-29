package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgxd implements Iterator {
    final Iterator zza;
    Collection zzb;
    final /* synthetic */ zzgxe zzc;

    public zzgxd(zzgxe zzgxeVar) {
        Objects.requireNonNull(zzgxeVar);
        this.zzc = zzgxeVar;
        this.zza = zzgxeVar.zza.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        this.zzb = (Collection) entry.getValue();
        return this.zzc.zzb(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzgvz.zzi(this.zzb != null, "no calls to next() since the last call to remove()");
        this.zza.remove();
        int size = this.zzb.size();
        zzgxr zzgxrVar = this.zzc.zzb;
        zzgxrVar.zzq(zzgxrVar.zzp() - size);
        this.zzb.clear();
        this.zzb = null;
    }
}
