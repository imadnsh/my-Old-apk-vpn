package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgbv extends zzbff implements zzgbx {
    public zzgbv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zze() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zzf(int[] iArr) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeIntArray(null);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zzg(byte[] bArr) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeByteArray(bArr);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zzh(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zzi(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgbx
    public final void zzj(IObjectWrapper iObjectWrapper, String str, String str2) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeString(str);
        zzda.writeString(null);
        zzdc(8, zzda);
    }
}
