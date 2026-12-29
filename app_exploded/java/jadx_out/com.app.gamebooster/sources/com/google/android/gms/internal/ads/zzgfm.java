package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgfm implements zzipf {
    private final zzipo zza;

    private zzgfm(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzgfm zza(zzipo zzipoVar) {
        return new zzgfm(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzher zzc = zzhey.zzc((ExecutorService) this.zza.zzb());
        zzipn.zzb(zzc);
        return zzc;
    }
}
