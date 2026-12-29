package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbwr extends zzbff implements IInterface {
    public zzbwr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    public final String zze() throws RemoteException {
        Parcel zzdb = zzdb(2, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final List zzf() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        ArrayList zzf = zzbfh.zzf(zzdb);
        zzdb.recycle();
        return zzf;
    }

    public final String zzg() throws RemoteException {
        Parcel zzdb = zzdb(4, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final zzbng zzh() throws RemoteException {
        Parcel zzdb = zzdb(5, zzda());
        zzbng zzg = zzbnf.zzg(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzg;
    }

    public final String zzi() throws RemoteException {
        Parcel zzdb = zzdb(6, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final double zzj() throws RemoteException {
        Parcel zzdb = zzdb(7, zzda());
        double readDouble = zzdb.readDouble();
        zzdb.recycle();
        return readDouble;
    }

    public final String zzk() throws RemoteException {
        Parcel zzdb = zzdb(8, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final String zzl() throws RemoteException {
        Parcel zzdb = zzdb(9, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final void zzm() throws RemoteException {
        zzdc(10, zzda());
    }

    public final void zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(11, zzda);
    }

    public final void zzo(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(12, zzda);
    }

    public final boolean zzp() throws RemoteException {
        Parcel zzdb = zzdb(13, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    public final boolean zzq() throws RemoteException {
        Parcel zzdb = zzdb(14, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    public final Bundle zzr() throws RemoteException {
        Parcel zzdb = zzdb(15, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    public final void zzs(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(16, zzda);
    }

    public final com.google.android.gms.ads.internal.client.zzea zzt() throws RemoteException {
        Parcel zzdb = zzdb(17, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    public final IObjectWrapper zzu() throws RemoteException {
        return MA2.m4659h(zzdb(18, zzda()));
    }

    public final zzbmz zzv() throws RemoteException {
        Parcel zzdb = zzdb(19, zzda());
        zzbmz zzi = zzbmy.zzi(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzi;
    }

    public final IObjectWrapper zzw() throws RemoteException {
        return MA2.m4659h(zzdb(20, zzda()));
    }

    public final IObjectWrapper zzx() throws RemoteException {
        return MA2.m4659h(zzdb(21, zzda()));
    }

    public final void zzy(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, iObjectWrapper2);
        zzbfh.zze(zzda, iObjectWrapper3);
        zzdc(22, zzda);
    }
}
