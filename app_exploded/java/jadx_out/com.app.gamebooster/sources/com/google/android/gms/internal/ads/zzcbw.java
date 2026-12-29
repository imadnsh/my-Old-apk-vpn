package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcbw extends zzbff implements zzcby {
    public zzcbw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzcby
    public final void zze(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, parcelFileDescriptor);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcby
    public final void zzf(com.google.android.gms.ads.internal.util.zzba zzbaVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbaVar);
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcby
    public final void zzg(ParcelFileDescriptor parcelFileDescriptor, zzcch zzcchVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, parcelFileDescriptor);
        zzbfh.zzc(zzda, zzcchVar);
        zzdc(3, zzda);
    }
}
