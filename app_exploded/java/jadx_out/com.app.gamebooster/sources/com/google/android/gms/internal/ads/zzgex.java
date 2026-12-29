package com.google.android.gms.internal.ads;

import p000.InterfaceC1284TJ;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgex implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzgex(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar3;
    }

    public static zzgex zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzgex(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgew zzb() {
        return new zzgew((InterfaceC1284TJ) this.zza.zzb(), zzcoz.zzc(), (zzdyh) this.zzb.zzb(), new zzgdv());
    }
}
