package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import java.util.Iterator;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhbm extends zzgzl {
    final transient Object zza;

    public zzhbm(Object obj) {
        obj.getClass();
        this.zza = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzgzt(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String obj = this.zza.toString();
        return GD0.m2530l(C5126m4.j.f36037d, obj, new StringBuilder(String.valueOf(obj).length() + 2), C5126m4.j.f36039e);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx
    /* renamed from: zza */
    public final zzhbp iterator() {
        return new zzgzt(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx
    public final zzgzb zze() {
        return zzgzb.zzj(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final int zzg(Object[] objArr, int i) {
        objArr[i] = this.zza;
        return i + 1;
    }
}
