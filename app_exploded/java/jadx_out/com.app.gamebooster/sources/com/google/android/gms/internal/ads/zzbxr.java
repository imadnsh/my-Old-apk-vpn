package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzbxr extends zzbff implements zzbxt {
    public zzbxr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzf(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString("Adapter returned null.");
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzeVar);
        zzdc(3, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzh(zzbwp zzbwpVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbwpVar);
        zzdc(4, zzda);
    }
}
