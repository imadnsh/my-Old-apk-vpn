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
public final class zzbws extends zzbff implements IInterface {
    public zzbws(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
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

    public final String zzj() throws RemoteException {
        Parcel zzdb = zzdb(7, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    public final void zzk() throws RemoteException {
        zzdc(8, zzda());
    }

    public final void zzl(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(9, zzda);
    }

    public final void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(10, zzda);
    }

    public final boolean zzn() throws RemoteException {
        Parcel zzdb = zzdb(11, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    public final boolean zzo() throws RemoteException {
        Parcel zzdb = zzdb(12, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    public final Bundle zzp() throws RemoteException {
        Parcel zzdb = zzdb(13, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    public final void zzq(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(14, zzda);
    }

    public final IObjectWrapper zzr() throws RemoteException {
        return MA2.m4659h(zzdb(15, zzda()));
    }

    public final com.google.android.gms.ads.internal.client.zzea zzs() throws RemoteException {
        Parcel zzdb = zzdb(16, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    public final zzbmz zzt() throws RemoteException {
        Parcel zzdb = zzdb(19, zzda());
        zzbmz zzi = zzbmy.zzi(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzi;
    }

    public final IObjectWrapper zzu() throws RemoteException {
        return MA2.m4659h(zzdb(20, zzda()));
    }

    public final IObjectWrapper zzv() throws RemoteException {
        return MA2.m4659h(zzdb(21, zzda()));
    }

    public final void zzw(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, iObjectWrapper2);
        zzbfh.zze(zzda, iObjectWrapper3);
        zzdc(22, zzda);
    }
}
