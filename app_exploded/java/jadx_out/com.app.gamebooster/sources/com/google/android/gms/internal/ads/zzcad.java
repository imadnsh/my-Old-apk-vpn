package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcad extends zzbff implements zzcaf {
    public zzcad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzG(int i, String[] strArr, int[] iArr) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeStringArray(strArr);
        zzda.writeIntArray(iArr);
        zzdc(15, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzd() throws RemoteException {
        zzdc(10, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zze() throws RemoteException {
        zzdc(14, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final boolean zzf() throws RemoteException {
        Parcel zzdb = zzdb(11, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzg(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzh() throws RemoteException {
        zzdc(2, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzi() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzj() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzk() throws RemoteException {
        zzdc(5, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzl(int i, int i2, Intent intent) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeInt(i2);
        zzbfh.zzc(zzda, intent);
        zzdc(12, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(13, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzn(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        Parcel zzdb = zzdb(6, zzda);
        if (zzdb.readInt() != 0) {
            bundle.readFromParcel(zzdb);
        }
        zzdb.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzo() throws RemoteException {
        zzdc(7, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzp() throws RemoteException {
        zzdc(8, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzr() throws RemoteException {
        zzdc(9, zzda());
    }
}
