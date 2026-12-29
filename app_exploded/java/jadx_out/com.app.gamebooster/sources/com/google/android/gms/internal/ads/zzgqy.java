package com.google.android.gms.internal.ads;

import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgqy implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzgqy(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
    }

    public static zzgqy zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzgqy(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        File file = (File) this.zza.zzb();
        zzghx zzghxVar = (zzghx) this.zzb.zzb();
        final zzgsw zzgswVar = (zzgsw) this.zzc.zzb();
        return zzghxVar.zza(file, zzgil.zzi(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgqx
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgsw.this.zzd(20308, (Throwable) obj);
                return zzgil.zzi();
            }
        });
    }
}
