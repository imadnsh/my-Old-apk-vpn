package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgyd extends AbstractSet {
    final /* synthetic */ zzgyi zza;

    public /* synthetic */ zzgyd(zzgyi zzgyiVar, byte[] bArr) {
        Objects.requireNonNull(zzgyiVar);
        this.zza = zzgyiVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        zzgyi zzgyiVar = this.zza;
        Map zzc = zzgyiVar.zzc();
        if (zzc != null) {
            return zzc.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int zzi = zzgyiVar.zzi(entry.getKey());
            if (zzi != -1 && Objects.equals(zzgyiVar.zzp(zzi), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzgyi zzgyiVar = this.zza;
        Map zzc = zzgyiVar.zzc();
        return zzc != null ? zzc.entrySet().iterator() : new zzgyb(zzgyiVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int zzh;
        int zzd;
        zzgyi zzgyiVar = this.zza;
        Map zzc = zzgyiVar.zzc();
        if (zzc != null) {
            return zzc.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (zzgyiVar.zzb() || (zzd = zzgyj.zzd(entry.getKey(), entry.getValue(), (zzh = zzgyiVar.zzh()), zzgyiVar.zzk(), zzgyiVar.zzl(), zzgyiVar.zzm(), zzgyiVar.zzn())) == -1) {
            return false;
        }
        zzgyiVar.zze(zzd, zzh);
        zzgyiVar.zzu(zzgyiVar.zzt() - 1);
        zzgyiVar.zzd();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
