package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgnd implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;

    private zzgnd(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
    }

    public static zzgnd zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzgnd(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzipo zzipoVar = this.zzd;
        zzipo zzipoVar2 = this.zzc;
        zzipo zzipoVar3 = this.zzb;
        zzioz zzc = zzipe.zzc(this.zza);
        zzioz zzc2 = zzipe.zzc(zzipoVar3);
        zzioz zzc3 = zzipe.zzc(zzipoVar2);
        zzgfx zzgfxVar = (zzgfx) zzipoVar.zzb();
        return new zzgnc(zzc, zzc2, zzc3, zzgfxVar.zzk().zza(), zzgfxVar.zzk().zzd(), zzgfxVar.zzc(), zzgfxVar.zzw());
    }
}
