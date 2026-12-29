package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzied extends zziee implements Iterable {
    private final ArrayList zza = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzied) && ((zzied) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    public final void zza(zziee zzieeVar) {
        this.zza.add(zzieeVar);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final zziee zzc(int i) {
        return (zziee) this.zza.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zziee
    public final String zzd() {
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        if (size == 1) {
            return ((zziee) arrayList.get(0)).zzd();
        }
        throw new IllegalStateException(AbstractC13186t92.m34591i(size, "Array must have size 1, but has size ", new StringBuilder(String.valueOf(size).length() + 37)));
    }
}
