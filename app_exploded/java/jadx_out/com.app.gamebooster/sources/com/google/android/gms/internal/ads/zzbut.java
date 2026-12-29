package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbut implements zzche {
    final /* synthetic */ zzbus zza;

    public zzbut(zzbux zzbuxVar, zzbus zzbusVar) {
        this.zza = zzbusVar;
        Objects.requireNonNull(zzbuxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzche
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("Getting a new session for JS Engine.");
        this.zza.zzf(((zzbtt) obj).zzl());
    }
}
