package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbvo implements zzchc {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzbus zzb;

    public zzbvo(zzbvq zzbvqVar, zzcha zzchaVar, zzbus zzbusVar) {
        this.zza = zzchaVar;
        this.zzb = zzbusVar;
        Objects.requireNonNull(zzbvqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise rejected");
        this.zza.zzd(new zzbvb("Unable to obtain a JavascriptEngine."));
        this.zzb.zza();
    }
}
