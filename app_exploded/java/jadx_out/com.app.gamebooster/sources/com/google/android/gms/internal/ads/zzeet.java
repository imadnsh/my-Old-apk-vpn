package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzeet extends AdListener {
    final /* synthetic */ zzeez zza;

    public zzeet(zzeez zzeezVar) {
        Objects.requireNonNull(zzeezVar);
        this.zza = zzeezVar;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        String zzl;
        zzeez zzeezVar = this.zza;
        zzl = zzeez.zzl(loadAdError);
        zzeezVar.zzf(zzl);
    }
}
