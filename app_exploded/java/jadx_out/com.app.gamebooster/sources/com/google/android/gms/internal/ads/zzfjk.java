package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfjk implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzfjk(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
    }

    public static zzfjk zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzfjk(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfjh zzb() {
        Context context = (Context) this.zza.zzb();
        zzfnu zzfnuVar = (zzfnu) this.zzb.zzb();
        zzfom zzfomVar = (zzfom) this.zzc.zzb();
        zzcgc zzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhz)).booleanValue() ? com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi() : com.google.android.gms.ads.internal.zzt.zzh().zzp().zzj();
        boolean z = false;
        if (zzi != null && zzi.zzi()) {
            z = true;
        }
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhB)).intValue() > 0) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhy)).booleanValue() || z) {
                zzfol zza = zzfomVar.zza(zzfoc.Rewarded, context, zzfnuVar, new zzfik(new zzfij()));
                zzfiy zzfiyVar = new zzfiy(new zzfix());
                zzfny zzfnyVar = zza.zza;
                zzher zzherVar = zzcgv.zza;
                return new zzfio(zzfiyVar, new zzfiu(zzfnyVar, zzherVar), zza.zzb, zzfnyVar.zze().zzf, zzherVar);
            }
        }
        return new zzfix();
    }
}
