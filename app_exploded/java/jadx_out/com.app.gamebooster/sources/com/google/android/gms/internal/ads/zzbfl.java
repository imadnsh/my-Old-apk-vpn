package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbfl extends zzbff implements zzbfn {
    public zzbfl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zze(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeString("GMA_SDK");
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzf() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzg(int[] iArr) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeIntArray(null);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzh(byte[] bArr) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeByteArray(bArr);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzi(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(0);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzj(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(7, zzda);
    }
}
