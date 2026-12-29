package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcbz extends zzbff implements IInterface {
    public zzcbz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
    }

    public final void zze(String str, zzcbq zzcbqVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zzc(zzda, zzcbqVar);
        zzdc(1, zzda);
    }

    public final void zzf(com.google.android.gms.ads.internal.util.zzba zzbaVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbaVar);
        zzdc(2, zzda);
    }
}
