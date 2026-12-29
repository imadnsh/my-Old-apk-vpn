package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzzd implements zzxs {
    private final zzhv zza;
    private final zzym zzb;
    private int zzc;
    private final zzacf zzd;

    public zzzd(zzhv zzhvVar, final zzagu zzaguVar) {
        zzym zzymVar = new zzym() { // from class: com.google.android.gms.internal.ads.zzzc
            @Override // com.google.android.gms.internal.ads.zzym
            public final /* synthetic */ zzyn zza(zzqn zzqnVar) {
                return new zzww(zzagu.this);
            }
        };
        zzacf zzacfVar = new zzacf(-1);
        this.zza = zzhvVar;
        this.zzb = zzymVar;
        this.zzd = zzacfVar;
        this.zzc = 1048576;
    }

    public final zzzd zza(int i) {
        this.zzc = i;
        return this;
    }

    public final zzze zzb(zzak zzakVar) {
        zzakVar.zzb.getClass();
        return new zzze(zzakVar, this.zza, this.zzb, zzux.zza, this.zzd, this.zzc, true, 0, null, null, null);
    }
}
