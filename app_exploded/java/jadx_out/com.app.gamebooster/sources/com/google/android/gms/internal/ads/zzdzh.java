package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdzh implements zzipf {
    private final zzipo zza;

    private zzdzh(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzdzh zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdzh(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzher zzc = zzfpl.zzc();
        Set singleton = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgr)).booleanValue() ? Collections.singleton(new zzdmb(((zzeaa) this.zza).zzb(), zzc)) : Collections.EMPTY_SET;
        zzipn.zzb(singleton);
        return singleton;
    }
}
