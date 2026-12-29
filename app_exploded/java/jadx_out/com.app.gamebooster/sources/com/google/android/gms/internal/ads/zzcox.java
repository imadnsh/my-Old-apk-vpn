package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcox implements zzipf {
    private final zzcoq zza;

    private zzcox(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
    }

    public static zzcox zzc(zzcoq zzcoqVar) {
        return new zzcox(zzcoqVar);
    }

    public static Context zzd(zzcoq zzcoqVar) {
        Context zza = zzcoqVar.zza();
        zzipn.zzb(zza);
        return zza;
    }

    public final Context zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
