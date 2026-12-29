package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzefr implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzefr(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzefr zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzefr(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzefq(((zzcox) this.zza).zza(), (zzeaw) this.zzb.zzb());
    }
}
