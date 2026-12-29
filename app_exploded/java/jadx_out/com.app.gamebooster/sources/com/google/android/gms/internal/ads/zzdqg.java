package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqg implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdqg(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdqg zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdqg(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdmd((Context) this.zza.zzb(), new HashSet(), ((zzczp) this.zzb).zza());
    }
}
