package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbuu implements zzchc {
    final /* synthetic */ zzbus zza;

    public zzbuu(zzbux zzbuxVar, zzbus zzbusVar) {
        this.zza = zzbusVar;
        Objects.requireNonNull(zzbuxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("Rejecting reference for JS Engine.");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziS)).booleanValue()) {
            this.zza.zzh(new IllegalStateException("Unable to create JS engine reference."), "SdkJavascriptFactory.createNewReference.FailureCallback");
        } else {
            this.zza.zzg();
        }
    }
}
