package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqc implements zzipf {
    private final zzdqa zza;

    private zzdqc(zzdqa zzdqaVar) {
        this.zza = zzdqaVar;
    }

    public static zzdqc zzc(zzdqa zzdqaVar) {
        return new zzdqc(zzdqaVar);
    }

    public static JSONObject zzd(zzdqa zzdqaVar) {
        JSONObject zzc = zzdqaVar.zzc();
        zzipn.zzb(zzc);
        return zzc;
    }

    public final JSONObject zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
