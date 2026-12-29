package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbie extends zzbff implements IInterface {
    public zzbie(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final zzbhz zze(zzbic zzbicVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbicVar);
        Parcel zzdb = zzdb(1, zzda);
        zzbhz zzbhzVar = (zzbhz) zzbfh.zzb(zzdb, zzbhz.CREATOR);
        zzdb.recycle();
        return zzbhzVar;
    }

    public final zzbhz zzf(zzbic zzbicVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbicVar);
        Parcel zzdb = zzdb(2, zzda);
        zzbhz zzbhzVar = (zzbhz) zzbfh.zzb(zzdb, zzbhz.CREATOR);
        zzdb.recycle();
        return zzbhzVar;
    }

    public final long zzg(zzbic zzbicVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbicVar);
        Parcel zzdb = zzdb(3, zzda);
        long readLong = zzdb.readLong();
        zzdb.recycle();
        return readLong;
    }
}
