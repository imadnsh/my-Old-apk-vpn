package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzedi implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;
    private final zzipo zzh;
    private final zzipo zzi;

    private zzedi(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar5;
        this.zze = zzipoVar6;
        this.zzf = zzipoVar7;
        this.zzg = zzipoVar8;
        this.zzh = zzipoVar9;
        this.zzi = zzipoVar10;
    }

    public static zzedi zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10) {
        return new zzedi(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzedh((Executor) this.zza.zzb(), ((zzcox) this.zzb).zza(), ((zzcoy) this.zzc).zza(), zzfpl.zzc(), (zzdyn) this.zzd.zzb(), (ScheduledExecutorService) this.zze.zzb(), (zzebh) this.zzf.zzb(), ((zzcpn) this.zzg).zza(), ((zzdlj) this.zzh).zzb(), (zzfrw) this.zzi.zzb());
    }
}
