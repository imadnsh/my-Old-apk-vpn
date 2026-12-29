package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.ads.zzbiw;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdpe implements zzdec, zzdlo {
    private final zzcfa zza;
    private final Context zzb;
    private final zzcfd zzc;
    private final View zzd;
    private String zze;
    private final zzbiw.zza.EnumC8616zza zzf;
    private final zzflq zzg;

    public zzdpe(zzcfa zzcfaVar, Context context, zzcfd zzcfdVar, View view, zzbiw.zza.EnumC8616zza enumC8616zza, zzflq zzflqVar) {
        this.zza = zzcfaVar;
        this.zzb = context;
        this.zzc = zzcfdVar;
        this.zzd = view;
        this.zzf = enumC8616zza;
        this.zzg = zzflqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzd(zzcct zzcctVar, String str, String str2) {
        zzcfd zzcfdVar = this.zzc;
        Context context = this.zzb;
        if (zzcfdVar.zzb(context) && this.zzg.zzaI) {
            try {
                zzcfdVar.zzp(context, zzcfdVar.zzk(context), this.zza.zzb(), zzcctVar.zza(), zzcctVar.zzb());
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Remote Exception to get reward item.", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdL() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdt() {
        if (this.zzg.zzaI) {
            this.zza.zza(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdu() {
        if (this.zzg.zzaI) {
            View view = this.zzd;
            if (view != null && this.zze != null) {
                this.zzc.zzh(view.getContext(), this.zze);
            }
            this.zza.zza(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzh() {
        zzbiw.zza.EnumC8616zza enumC8616zza = this.zzf;
        if (enumC8616zza != zzbiw.zza.EnumC8616zza.APP_OPEN && this.zzg.zzaI) {
            String zzg = this.zzc.zzg(this.zzb);
            this.zze = zzg;
            this.zze = String.valueOf(zzg).concat(enumC8616zza == zzbiw.zza.EnumC8616zza.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }
}
