package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfgh implements zzipf {
    public static zzfdy zza(Context context, zzcfw zzcfwVar, zzcfx zzcfxVar, Object obj, zzffa zzffaVar, zzffu zzffuVar, zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzioz zziozVar5, zzioz zziozVar6, zzioz zziozVar7, Executor executor, zzfrt zzfrtVar) {
        HashSet hashSet = new HashSet();
        hashSet.add((zzffn) obj);
        hashSet.add(zzffaVar);
        hashSet.add(zzffuVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgZ)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzha)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar2.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhc)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar4.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhd)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar5.zzb());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeh)).booleanValue()) {
            hashSet.add((zzfdv) zziozVar7.zzb());
        }
        return new zzfdy(context, executor, hashSet, zzfrtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
