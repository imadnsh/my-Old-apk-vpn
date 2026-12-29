package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdpt implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;

    private zzdpt(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
    }

    public static zzdpt zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        return new zzdpt(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcoo zzcooVar = (zzcoo) this.zza.zzb();
        zzddl zza = ((zzddu) this.zzb).zza();
        zzdkc zza2 = ((zzdkx) this.zzc).zza();
        zzdpi zza3 = ((zzdpk) this.zzd).zza();
        zzdhd zzb = ((zzcwp) this.zze).zzb();
        zzeqo zzeqoVar = (zzeqo) this.zzf.zzb();
        zzcxu zzi = zzcooVar.zzi();
        zzi.zzl(zza.zze());
        zzi.zzm(zza2);
        zzi.zzd(zza3);
        zzi.zzk(new zzest(null));
        zzi.zzg(new zzcyq(zzb, null));
        zzi.zze(new zzcwn(null));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeN)).booleanValue()) {
            zzi.zzf(zzeqx.zza(zzeqoVar));
        }
        zzczb zzd = zzi.zzh().zzd();
        zzipn.zzb(zzd);
        return zzd;
    }
}
