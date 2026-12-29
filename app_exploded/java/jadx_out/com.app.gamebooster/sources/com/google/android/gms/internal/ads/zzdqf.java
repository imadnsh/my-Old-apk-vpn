package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqf implements zzipf {
    private final zzdqa zza;

    private zzdqf(zzdqa zzdqaVar) {
        this.zza = zzdqaVar;
    }

    public static zzdqf zzc(zzdqa zzdqaVar) {
        return new zzdqf(zzdqaVar);
    }

    public static zzdwi zzd(zzdqa zzdqaVar) {
        zzdwi zzd = zzdqaVar.zzd();
        zzipn.zzb(zzd);
        return zzd;
    }

    public final zzdwi zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
