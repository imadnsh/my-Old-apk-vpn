package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbhc implements Comparator {
    public zzbhc(zzbhd zzbhdVar) {
        Objects.requireNonNull(zzbhdVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbgs zzbgsVar = (zzbgs) obj;
        zzbgs zzbgsVar2 = (zzbgs) obj2;
        if (zzbgsVar.zzb() < zzbgsVar2.zzb()) {
            return -1;
        }
        if (zzbgsVar.zzb() > zzbgsVar2.zzb()) {
            return 1;
        }
        if (zzbgsVar.zza() < zzbgsVar2.zza()) {
            return -1;
        }
        if (zzbgsVar.zza() > zzbgsVar2.zza()) {
            return 1;
        }
        float zzd = (zzbgsVar.zzd() - zzbgsVar.zzb()) * (zzbgsVar.zzc() - zzbgsVar.zza());
        float zzd2 = (zzbgsVar2.zzd() - zzbgsVar2.zzb()) * (zzbgsVar2.zzc() - zzbgsVar2.zza());
        if (zzd > zzd2) {
            return -1;
        }
        return zzd < zzd2 ? 1 : 0;
    }
}
