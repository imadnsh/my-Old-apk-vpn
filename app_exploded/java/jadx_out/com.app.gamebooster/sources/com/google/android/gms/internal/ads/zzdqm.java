package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqm extends zzbnc {
    private final zzdre zza;
    private IObjectWrapper zzb;

    public zzdqm(zzdre zzdreVar) {
        this.zza = zzdreVar;
    }

    private static float zza(IObjectWrapper iObjectWrapper) {
        Drawable drawable;
        return (iObjectWrapper == null || (drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapper)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zze() throws RemoteException {
        zzcoj zzN;
        int i;
        int i2;
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzab() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return zzdreVar.zzab();
        }
        if (zzdreVar.zzy() != null) {
            try {
                return zzdreVar.zzy().zzm();
            } catch (RemoteException e) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Remote exception getting video controller aspect ratio.", e);
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        IObjectWrapper iObjectWrapper = this.zzb;
        if (iObjectWrapper != null) {
            return zza(iObjectWrapper);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzok)).booleanValue() && zzdreVar.zzU() != null && (zzN = zzdreVar.zzU().zzN()) != null && (i = zzN.zzb) >= 0 && (i2 = zzN.zza) > 0) {
            return i / i2;
        }
        zzbng zzD = zzdreVar.zzD();
        if (zzD == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float zzd = (zzD.zzd() == -1 || zzD.zze() == -1) ? 0.0f : zzD.zzd() / zzD.zze();
        return zzd == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? zza(zzD.zza()) : zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzf(IObjectWrapper iObjectWrapper) {
        this.zzb = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final IObjectWrapper zzg() throws RemoteException {
        IObjectWrapper iObjectWrapper = this.zzb;
        if (iObjectWrapper != null) {
            return iObjectWrapper;
        }
        zzbng zzD = this.zza.zzD();
        if (zzD == null) {
            return null;
        }
        return zzD.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzh() throws RemoteException {
        zzdre zzdreVar = this.zza;
        return zzdreVar.zzy() != null ? zzdreVar.zzy().zzj() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzi() throws RemoteException {
        zzdre zzdreVar = this.zza;
        return zzdreVar.zzy() != null ? zzdreVar.zzy().zzk() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final com.google.android.gms.ads.internal.client.zzea zzj() throws RemoteException {
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzk() throws RemoteException {
        return this.zza.zzy() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzl() throws RemoteException {
        return this.zza.zzV();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzm(zzbol zzbolVar) {
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzy() instanceof zzcnf) {
            ((zzcnf) zzdreVar.zzy()).zzu(zzbolVar);
        }
    }
}
