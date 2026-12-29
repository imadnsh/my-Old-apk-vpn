package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdub implements zzhed {
    final /* synthetic */ zzcha zza;

    public zzdub(zzdun zzdunVar, zzcha zzchaVar) {
        this.zza = zzchaVar;
        Objects.requireNonNull(zzdunVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load media data due to video view load failure.");
        this.zza.zzd(th);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcly zzclyVar = (zzcly) obj;
        if (zzclyVar == null) {
            this.zza.zzd(new zzeqs(1, "Missing webview from video view future."));
            return;
        }
        final zzcha zzchaVar = this.zza;
        zzclyVar.zzab("/video", new zzcjq(new zzcjp() { // from class: com.google.android.gms.internal.ads.zzdua
            @Override // com.google.android.gms.internal.ads.zzcjp
            public final /* synthetic */ void zza(String str) {
                zzcha.this.zzc(MA2.m4658g("mediaUrl", str));
            }
        }));
        zzclyVar.zzI();
    }
}
