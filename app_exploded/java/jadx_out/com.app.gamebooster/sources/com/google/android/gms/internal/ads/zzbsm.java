package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbsm extends zzbff implements IInterface {
    public zzbsm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzbsg zzbsgVar, zzbsl zzbslVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbsgVar);
        zzbfh.zze(zzda, zzbslVar);
        zzdd(2, zzda);
    }
}
