package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcpl implements zzipf {
    private final zzipo zza;

    private zzcpl(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcpl zza(zzipo zzipoVar) {
        return new zzcpl(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zza = ((zzcox) this.zza).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznn)).booleanValue()) {
            return com.google.android.gms.ads.internal.util.client.zzf.zzf(zza);
        }
        return null;
    }
}
