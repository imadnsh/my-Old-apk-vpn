package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcwl extends zzbhj {
    private final zzcwk zza;
    private final com.google.android.gms.ads.internal.client.zzbu zzb;
    private final zzfhp zzc;
    private boolean zzd;
    private final zzeaw zze;

    public zzcwl(zzcwk zzcwkVar, com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfhp zzfhpVar, zzeaw zzeawVar) {
        this.zza = zzcwkVar;
        this.zzb = zzbuVar;
        this.zzc = zzfhpVar;
        this.zze = zzeawVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzby)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.zzd = true;
        } else {
            this.zzd = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbz)).booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzbu zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzf(IObjectWrapper iObjectWrapper, zzbhr zzbhrVar) {
        try {
            this.zzc.zzp(zzbhrVar);
            this.zza.zzb((Activity) ObjectWrapper.unwrap(iObjectWrapper), zzbhrVar, this.zzd);
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzdx zzg() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhV)).booleanValue()) {
            return this.zza.zzn();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzh(boolean z) {
        this.zzd = z;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzi(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        if (this.zzc != null) {
            try {
                if (!zzdqVar.zzf()) {
                    this.zze.zzb();
                }
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Error in making CSI ping for reporting paid event callback", e);
            }
            this.zzc.zzr(zzdqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final String zzj() {
        try {
            return this.zzb.zzt();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final long zzk() {
        zzcwk zzcwkVar = this.zza;
        if (zzcwkVar == null || zzcwkVar.zzo() == null) {
            return 0L;
        }
        return zzcwkVar.zzo().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzl(long j) {
        zzcwk zzcwkVar = this.zza;
        if (zzcwkVar == null || zzcwkVar.zzo() == null) {
            return;
        }
        zzcwkVar.zzo().zzb(j);
    }
}
