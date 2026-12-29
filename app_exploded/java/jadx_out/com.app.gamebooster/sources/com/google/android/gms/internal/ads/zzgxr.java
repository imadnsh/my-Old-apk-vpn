package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
abstract class zzgxr extends zzgxu implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    public zzgxr(Map map) {
        zzgvz.zza(map.isEmpty());
        this.zza = map;
    }

    public abstract Collection zza(Collection collection);

    public abstract Collection zzb(Object obj, Collection collection);

    public abstract Collection zzc();

    @Override // com.google.android.gms.internal.ads.zzhaj
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu, com.google.android.gms.internal.ads.zzhaj
    public final boolean zze(Object obj, Object obj2) {
        Map map = this.zza;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection zzc = zzc();
        if (!zzc.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        map.put(obj, zzc);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzhaj
    public final void zzf() {
        Map map = this.zza;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.zzb = 0;
    }

    public final List zzg(Object obj, List list, zzgxo zzgxoVar) {
        return list instanceof RandomAccess ? new zzgxk(this, obj, list, zzgxoVar) : new zzgxq(this, obj, list, zzgxoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public Set zzh() {
        throw null;
    }

    public final Set zzi() {
        Map map = this.zza;
        return map instanceof NavigableMap ? new zzgxj(this, (NavigableMap) map) : map instanceof SortedMap ? new zzgxm(this, (SortedMap) map) : new zzgxh(this, map);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final Collection zzj() {
        return new zzgxt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final Iterator zzk() {
        return new zzgxb(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public Map zzl() {
        throw null;
    }

    public final Map zzm() {
        Map map = this.zza;
        return map instanceof NavigableMap ? new zzgxi(this, (NavigableMap) map) : map instanceof SortedMap ? new zzgxl(this, (SortedMap) map) : new zzgxe(this, map);
    }

    public final /* synthetic */ void zzn(Object obj) {
        Object obj2;
        try {
            obj2 = this.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.zzb -= size;
        }
    }

    public final /* synthetic */ Map zzo() {
        return this.zza;
    }

    public final /* synthetic */ int zzp() {
        return this.zzb;
    }

    public final /* synthetic */ void zzq(int i) {
        this.zzb = i;
    }
}
