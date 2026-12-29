package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgyh extends AbstractCollection {
    final /* synthetic */ zzgyi zza;

    public /* synthetic */ zzgyh(zzgyi zzgyiVar, byte[] bArr) {
        Objects.requireNonNull(zzgyiVar);
        this.zza = zzgyiVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzgyi zzgyiVar = this.zza;
        Map zzc = zzgyiVar.zzc();
        return zzc != null ? zzc.values().iterator() : new zzgyc(zzgyiVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.size();
    }
}
