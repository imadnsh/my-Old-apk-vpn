package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzdcf implements zzdhi, zzdmv {
    private final Context zza;
    private final zzfmj zzb;
    private final VersionInfoParcel zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzedh zze;
    private final zzfrw zzf;
    private final zzeec zzg;

    public zzdcf(Context context, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.util.zzg zzgVar, zzedh zzedhVar, zzfrw zzfrwVar, zzeec zzeecVar) {
        this.zza = context;
        this.zzb = zzfmjVar;
        this.zzc = versionInfoParcel;
        this.zzd = zzgVar;
        this.zze = zzedhVar;
        this.zzf = zzfrwVar;
        this.zzg = zzeecVar;
    }

    private final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfi)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzd;
            Context context = this.zza;
            VersionInfoParcel versionInfoParcel = this.zzc;
            zzfmj zzfmjVar = this.zzb;
            zzfrw zzfrwVar = this.zzf;
            zzeec zzeecVar = this.zzg;
            com.google.android.gms.ads.internal.zzt.zzl().zzb(context, versionInfoParcel, zzfmjVar.zzg, zzgVar.zzi(), zzfrwVar, zzeecVar.zzs());
        }
        this.zze.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zzd(com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfj)).booleanValue()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zze(String str) {
    }
}
