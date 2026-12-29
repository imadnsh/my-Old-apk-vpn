package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcpv implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzcpv(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzcpv zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzcpv(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcca zzb() {
        Context zza = ((zzcox) this.zza).zza();
        zzfrw zzfrwVar = (zzfrw) this.zzb.zzb();
        zzher zzc = zzfpl.zzc();
        zzbvm zza2 = com.google.android.gms.ads.internal.zzt.zzr().zza(zza, VersionInfoParcel.forPackage(), zzfrwVar);
        zzbvg zzbvgVar = zzbvj.zza;
        zza2.zza("google.afma.request.getAdDictionary", zzbvgVar, zzbvgVar);
        return new zzccd(zza, com.google.android.gms.ads.internal.zzt.zzr().zza(zza, VersionInfoParcel.forPackage(), zzfrwVar).zza("google.afma.sdkConstants.getSdkConstants", zzbvgVar, zzbvgVar), VersionInfoParcel.forPackage(), zzc);
    }
}
