package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzbwf extends zzbfg implements zzbwg {
    public zzbwf() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbwg zze(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return queryLocalInterface instanceof zzbwg ? (zzbwg) queryLocalInterface : new zzbwe(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            String readString = parcel.readString();
            zzbfh.zzh(parcel);
            zzbwj zza = zza(readString);
            parcel2.writeNoException();
            zzbfh.zze(parcel2, zza);
        } else if (i == 2) {
            String readString2 = parcel.readString();
            zzbfh.zzh(parcel);
            boolean zzb = zzb(readString2);
            parcel2.writeNoException();
            parcel2.writeInt(zzb ? 1 : 0);
        } else if (i == 3) {
            String readString3 = parcel.readString();
            zzbfh.zzh(parcel);
            zzbyf zzd = zzd(readString3);
            parcel2.writeNoException();
            zzbfh.zze(parcel2, zzd);
        } else {
            if (i != 4) {
                return false;
            }
            String readString4 = parcel.readString();
            zzbfh.zzh(parcel);
            boolean zzc = zzc(readString4);
            parcel2.writeNoException();
            parcel2.writeInt(zzc ? 1 : 0);
        }
        return true;
    }
}
