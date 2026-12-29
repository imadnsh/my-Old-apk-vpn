package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class zzgxo extends AbstractCollection {
    final Object zza;
    Collection zzb;
    final zzgxo zzc;
    final Collection zzd;
    final /* synthetic */ zzgxr zze;

    public zzgxo(zzgxr zzgxrVar, Object obj, Collection collection, zzgxo zzgxoVar) {
        Objects.requireNonNull(zzgxrVar);
        this.zze = zzgxrVar;
        this.zza = obj;
        this.zzb = collection;
        this.zzc = zzgxoVar;
        this.zzd = zzgxoVar == null ? null : zzgxoVar.zzb;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zza();
        boolean isEmpty = this.zzb.isEmpty();
        boolean add = this.zzb.add(obj);
        if (add) {
            zzgxr zzgxrVar = this.zze;
            zzgxrVar.zzq(zzgxrVar.zzp() + 1);
            if (isEmpty) {
                zzc();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.zzb.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.zzb.size();
        zzgxr zzgxrVar = this.zze;
        zzgxrVar.zzq(zzgxrVar.zzp() + (size2 - size));
        if (size != 0) {
            return addAll;
        }
        zzc();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.zzb.clear();
        zzgxr zzgxrVar = this.zze;
        zzgxrVar.zzq(zzgxrVar.zzp() - size);
        zzb();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zza();
        return this.zzb.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zza();
        return this.zzb.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zza();
        return this.zzb.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zza();
        return this.zzb.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zza();
        return new zzgxn(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zza();
        boolean remove = this.zzb.remove(obj);
        if (remove) {
            this.zze.zzq(r0.zzp() - 1);
            zzb();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.zzb.removeAll(collection);
        if (removeAll) {
            int size2 = this.zzb.size();
            zzgxr zzgxrVar = this.zze;
            zzgxrVar.zzq(zzgxrVar.zzp() + (size2 - size));
            zzb();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.zzb.retainAll(collection);
        if (retainAll) {
            int size2 = this.zzb.size();
            zzgxr zzgxrVar = this.zze;
            zzgxrVar.zzq(zzgxrVar.zzp() + (size2 - size));
            zzb();
        }
        return retainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zza();
        return this.zzb.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zza();
        return this.zzb.toString();
    }

    public final void zza() {
        zzgxo zzgxoVar = this.zzc;
        if (zzgxoVar != null) {
            zzgxoVar.zza();
            if (zzgxoVar.zzb != this.zzd) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.zzb.isEmpty()) {
            zzgxr zzgxrVar = this.zze;
            Collection collection = (Collection) zzgxrVar.zzo().get(this.zza);
            if (collection != null) {
                this.zzb = collection;
            }
        }
    }

    public final void zzb() {
        zzgxo zzgxoVar = this.zzc;
        if (zzgxoVar != null) {
            zzgxoVar.zzb();
        } else if (this.zzb.isEmpty()) {
            zzgxr zzgxrVar = this.zze;
            zzgxrVar.zzo().remove(this.zza);
        }
    }

    public final void zzc() {
        zzgxo zzgxoVar = this.zzc;
        if (zzgxoVar != null) {
            zzgxoVar.zzc();
            return;
        }
        zzgxr zzgxrVar = this.zze;
        zzgxrVar.zzo().put(this.zza, this.zzb);
    }
}
