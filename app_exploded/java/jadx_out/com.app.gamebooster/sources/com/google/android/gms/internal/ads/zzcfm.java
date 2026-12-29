package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzcfm extends zzbfg implements zzcfn {
    public zzcfm() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.readString();
            parcel.readString();
            zzbfh.zzh(parcel);
        } else if (i == 2) {
            String readString = parcel.readString();
            zzbfh.zzh(parcel);
            zza(readString);
        } else {
            if (i != 3) {
                return false;
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Bundle bundle = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
            zzbfh.zzh(parcel);
            zzb(readString2, readString3, bundle);
        }
        parcel2.writeNoException();
        return true;
    }
}
