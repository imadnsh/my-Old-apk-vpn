package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbf extends zzbff implements IInterface {
    public zzgbf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzgbd zze(zzgbb zzgbbVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzgbbVar);
        Parcel zzdb = zzdb(1, zzda);
        zzgbd zzgbdVar = (zzgbd) zzbfh.zzb(zzdb, zzgbd.CREATOR);
        zzdb.recycle();
        return zzgbdVar;
    }

    public final void zzf(zzgay zzgayVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzgayVar);
        zzdc(2, zzda);
    }

    public final zzgbm zzg(zzgbk zzgbkVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzgbkVar);
        Parcel zzdb = zzdb(3, zzda);
        zzgbm zzgbmVar = (zzgbm) zzbfh.zzb(zzdb, zzgbm.CREATOR);
        zzdb.recycle();
        return zzgbmVar;
    }
}
