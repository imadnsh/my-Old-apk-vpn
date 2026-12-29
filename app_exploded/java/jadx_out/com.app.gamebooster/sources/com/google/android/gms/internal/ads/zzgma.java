package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgma implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzgma(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
    }

    public static zzgma zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        return new zzgma(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzglz((zzayj) this.zza.zzb(), (zzgko) this.zzb.zzb(), (Map) this.zzc.zzb(), (DisplayMetrics) this.zzd.zzb(), (zzgsw) this.zze.zzb());
    }
}
