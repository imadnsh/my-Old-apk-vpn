package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgue extends zzgtc {
    final /* synthetic */ zzgug zza;
    private final zzgul zzb;

    public zzgue(zzgug zzgugVar, zzgul zzgulVar) {
        Objects.requireNonNull(zzgugVar);
        this.zza = zzgugVar;
        this.zzb = zzgulVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtd
    public final void zza(Bundle bundle) {
        int i = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        int i2 = bundle.getInt("uiMode", 0);
        zzguj zze = zzguk.zze();
        zze.zza(i);
        if (string != null) {
            zze.zzb(string);
        }
        zze.zzc(i2);
        if (bundle.containsKey("userInteracted")) {
            zze.zzd(Boolean.valueOf(bundle.getBoolean("userInteracted")));
        }
        this.zzb.zza(zze.zze());
        if (i == 8157) {
            this.zza.zzd();
        }
    }
}
