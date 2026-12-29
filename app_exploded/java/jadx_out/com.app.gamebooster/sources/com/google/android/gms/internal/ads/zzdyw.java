package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbiw;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdyw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzdyw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
    }

    public static zzdyw zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        return new zzdyw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zza = ((zzcox) this.zza).zza();
        final String zzb = ((zzegj) this.zzb).zzb();
        VersionInfoParcel zza2 = ((zzcpn) this.zzc).zza();
        final zzbiw.zza.EnumC8616zza enumC8616zza = (zzbiw.zza.EnumC8616zza) this.zzd.zzb();
        final String str = (String) this.zze.zzb();
        zzbiq zzbiqVar = new zzbiq(new zzbiv(zza));
        zzbiw.zzar.zza zzs = zzbiw.zzar.zzs();
        zzs.zzc(zza2.buddyApkVersion);
        zzs.zzg(zza2.clientJarVersion);
        zzs.zzk(true != zza2.isClientJar ? 2 : 0);
        final zzbiw.zzar zzbu = zzs.zzbu();
        zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdyv
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzbiw.zza.zzb zzcd = zzaVar.zzY().zzcd();
                zzcd.zzc(zzbiw.zza.EnumC8616zza.this);
                zzaVar.zzaa(zzcd);
                zzbiw.zzm.zza zzcd2 = zzaVar.zzG().zzcd();
                zzcd2.zzd(zzb);
                zzcd2.zzs(zzbu);
                zzaVar.zzI(zzcd2);
                zzaVar.zzh(str);
            }
        });
        return zzbiqVar;
    }
}
