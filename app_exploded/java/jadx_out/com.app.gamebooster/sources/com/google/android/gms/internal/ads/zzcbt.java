package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzcbt extends zzbfg implements zzcbu {
    public zzcbt() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzcby zzcbyVar = null;
        zzcbz zzcbzVar = null;
        zzcby zzcbyVar2 = null;
        zzcby zzcbyVar3 = null;
        zzcby zzcbyVar4 = null;
        switch (i) {
            case 1:
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, null);
                return true;
            case 2:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    if (queryLocalInterface instanceof zzcbv) {
                    }
                }
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzcch zzcchVar = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbyVar = queryLocalInterface2 instanceof zzcby ? (zzcby) queryLocalInterface2 : new zzcbw(readStrongBinder2);
                }
                zzbfh.zzh(parcel);
                zze(zzcchVar, zzcbyVar);
                parcel2.writeNoException();
                return true;
            case 5:
                zzcch zzcchVar2 = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbyVar4 = queryLocalInterface3 instanceof zzcby ? (zzcby) queryLocalInterface3 : new zzcbw(readStrongBinder3);
                }
                zzbfh.zzh(parcel);
                zzf(zzcchVar2, zzcbyVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzcch zzcchVar3 = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbyVar3 = queryLocalInterface4 instanceof zzcby ? (zzcby) queryLocalInterface4 : new zzcbw(readStrongBinder4);
                }
                zzbfh.zzh(parcel);
                zzg(zzcchVar3, zzcbyVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String readString = parcel.readString();
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbyVar2 = queryLocalInterface5 instanceof zzcby ? (zzcby) queryLocalInterface5 : new zzcbw(readStrongBinder5);
                }
                zzbfh.zzh(parcel);
                zzh(readString, zzcbyVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzcbq zzcbqVar = (zzcbq) zzbfh.zzb(parcel, zzcbq.CREATOR);
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    zzcbzVar = queryLocalInterface6 instanceof zzcbz ? (zzcbz) queryLocalInterface6 : new zzcbz(readStrongBinder6);
                }
                zzbfh.zzh(parcel);
                zzj(zzcbqVar, zzcbzVar);
                parcel2.writeNoException();
                return true;
            case 9:
                String readString2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzi(readString2);
                parcel2.writeNoException();
                return true;
        }
    }
}
