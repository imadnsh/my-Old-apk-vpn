package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcdc extends zzbff implements zzcde {
    public zzcdc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzf(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(3, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzh(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzi(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzk(IObjectWrapper iObjectWrapper, zzcdf zzcdfVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzcdfVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzl(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzm(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeInt(i);
        zzdc(9, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzo(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(11, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzp(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(13, zzda);
    }
}
