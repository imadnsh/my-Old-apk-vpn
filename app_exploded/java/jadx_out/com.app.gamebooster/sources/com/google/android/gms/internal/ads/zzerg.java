package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzerg extends zzesh {
    private final zzdms zza;

    public zzerg(zzdea zzdeaVar, zzdmh zzdmhVar, zzdeu zzdeuVar, zzdfj zzdfjVar, zzdfo zzdfoVar, zzdep zzdepVar, zzdjg zzdjgVar, zzdnf zzdnfVar, zzdgn zzdgnVar, zzdms zzdmsVar, zzdjc zzdjcVar) {
        super(zzdeaVar, zzdmhVar, zzdeuVar, zzdfjVar, zzdfoVar, zzdjgVar, zzdgnVar, zzdnfVar, zzdjcVar, zzdepVar);
        this.zza = zzdmsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzn() {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzo() {
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzp(zzcdf zzcdfVar) {
        this.zza.zzb(zzcdfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzr(zzcdj zzcdjVar) throws RemoteException {
        this.zza.zzb(new zzcdf(zzcdjVar.zze(), zzcdjVar.zzf()));
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzt() throws RemoteException {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzesh, com.google.android.gms.internal.ads.zzbwm
    public final void zzz() throws RemoteException {
        this.zza.zzb(null);
    }
}
