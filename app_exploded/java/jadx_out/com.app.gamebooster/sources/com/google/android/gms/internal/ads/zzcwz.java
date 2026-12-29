package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcwz implements zzipf {
    private final zzcwx zza;

    private zzcwz(zzcwx zzcwxVar) {
        this.zza = zzcwxVar;
    }

    public static zzcwz zzc(zzcwx zzcwxVar) {
        return new zzcwz(zzcwxVar);
    }

    public static View zzd(zzcwx zzcwxVar) {
        View zzb = zzcwxVar.zzb();
        zzipn.zzb(zzb);
        return zzb;
    }

    public final View zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
