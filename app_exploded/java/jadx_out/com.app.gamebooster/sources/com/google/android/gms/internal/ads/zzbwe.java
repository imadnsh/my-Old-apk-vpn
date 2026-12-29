package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbwe extends zzbff implements zzbwg {
    public zzbwe(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final zzbwj zza(String str) throws RemoteException {
        zzbwj zzbwhVar;
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(1, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbwhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            zzbwhVar = queryLocalInterface instanceof zzbwj ? (zzbwj) queryLocalInterface : new zzbwh(readStrongBinder);
        }
        zzdb.recycle();
        return zzbwhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final boolean zzb(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(2, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final boolean zzc(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(4, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final zzbyf zzd(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(3, zzda);
        zzbyf zza = zzbye.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }
}
