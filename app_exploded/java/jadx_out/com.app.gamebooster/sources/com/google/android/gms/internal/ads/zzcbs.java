package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcbs extends zzbff implements zzcbu {
    public zzcbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zze(zzcch zzcchVar, zzcby zzcbyVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzcchVar);
        zzbfh.zze(zzda, zzcbyVar);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzf(zzcch zzcchVar, zzcby zzcbyVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzcchVar);
        zzbfh.zze(zzda, zzcbyVar);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzg(zzcch zzcchVar, zzcby zzcbyVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzcchVar);
        zzbfh.zze(zzda, zzcbyVar);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzh(String str, zzcby zzcbyVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zze(zzda, zzcbyVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzi(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzdc(9, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzj(zzcbq zzcbqVar, zzcbz zzcbzVar) throws RemoteException {
        throw null;
    }
}
