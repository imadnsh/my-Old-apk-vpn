package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgne implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;

    private zzgne(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
    }

    public static zzgne zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        return new zzgne(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgri zzgriVar = (zzgri) this.zza.zzb();
        zzgpm zzgpmVar = (zzgpm) this.zzb.zzb();
        zzgqg zzgqgVar = (zzgqg) this.zzc.zzb();
        zzgsw zzgswVar = (zzgsw) this.zzd.zzb();
        zzghg zzghgVar = (zzghg) this.zze.zzb();
        zzgfx zzgfxVar = (zzgfx) this.zzf.zzb();
        return new zzgnu(zzgriVar, zzgpmVar, zzgqgVar, zzgswVar, zzghgVar, zzgfxVar.zzk().zze(), zzgfxVar.zzk().zzg(), zzgfxVar.zzk().zzh());
    }
}
