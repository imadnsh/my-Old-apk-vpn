package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzefx implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzefx(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar3;
        this.zzb = zzipoVar4;
    }

    public static zzefx zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzefx(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzefw zzb() {
        return new zzefw(zzfpr.zzc(), zzfpl.zzc(), ((zzegk) this.zza).zzb(), zzipe.zzc(this.zzb));
    }
}
