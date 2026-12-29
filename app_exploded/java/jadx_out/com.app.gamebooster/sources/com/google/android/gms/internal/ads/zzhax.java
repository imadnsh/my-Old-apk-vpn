package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhax extends zzgzb {
    final /* synthetic */ zzhay zza;

    public zzhax(zzhay zzhayVar) {
        Objects.requireNonNull(zzhayVar);
        this.zza = zzhayVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzhay zzhayVar = this.zza;
        zzgvz.zzl(i, zzhayVar.zzx(), FirebaseAnalytics.Param.INDEX);
        int i2 = i + i;
        Object obj = zzhayVar.zzw()[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzhayVar.zzw()[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final boolean zzf() {
        return true;
    }
}
