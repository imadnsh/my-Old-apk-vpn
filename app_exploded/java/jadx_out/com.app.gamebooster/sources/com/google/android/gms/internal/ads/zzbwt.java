package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbwt extends zzbff implements zzbwv {
    public zzbwt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzA() throws RemoteException {
        Parcel zzdb = zzdb(24, zzda());
        float readFloat = zzdb.readFloat();
        zzdb.recycle();
        return readFloat;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzB() throws RemoteException {
        Parcel zzdb = zzdb(25, zzda());
        float readFloat = zzdb.readFloat();
        zzdb.recycle();
        return readFloat;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzC() throws RemoteException {
        zzdc(26, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zze() throws RemoteException {
        Parcel zzdb = zzdb(2, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final List zzf() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        ArrayList zzf = zzbfh.zzf(zzdb);
        zzdb.recycle();
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzg() throws RemoteException {
        Parcel zzdb = zzdb(4, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final zzbng zzh() throws RemoteException {
        Parcel zzdb = zzdb(5, zzda());
        zzbng zzg = zzbnf.zzg(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzi() throws RemoteException {
        Parcel zzdb = zzdb(6, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzj() throws RemoteException {
        Parcel zzdb = zzdb(7, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final double zzk() throws RemoteException {
        Parcel zzdb = zzdb(8, zzda());
        double readDouble = zzdb.readDouble();
        zzdb.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzl() throws RemoteException {
        Parcel zzdb = zzdb(9, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzm() throws RemoteException {
        Parcel zzdb = zzdb(10, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final com.google.android.gms.ads.internal.client.zzea zzn() throws RemoteException {
        Parcel zzdb = zzdb(11, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final zzbmz zzo() throws RemoteException {
        Parcel zzdb = zzdb(12, zzda());
        zzbmz zzi = zzbmy.zzi(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final IObjectWrapper zzp() throws RemoteException {
        return MA2.m4659h(zzdb(13, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final IObjectWrapper zzq() throws RemoteException {
        return MA2.m4659h(zzdb(14, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final IObjectWrapper zzr() throws RemoteException {
        return MA2.m4659h(zzdb(15, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final Bundle zzs() throws RemoteException {
        Parcel zzdb = zzdb(16, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final boolean zzt() throws RemoteException {
        Parcel zzdb = zzdb(17, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final boolean zzu() throws RemoteException {
        Parcel zzdb = zzdb(18, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzv() throws RemoteException {
        zzdc(19, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzw(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(20, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzx(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, iObjectWrapper2);
        zzbfh.zze(zzda, iObjectWrapper3);
        zzdc(21, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzy(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(22, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzz() throws RemoteException {
        Parcel zzdb = zzdb(23, zzda());
        float readFloat = zzdb.readFloat();
        zzdb.recycle();
        return readFloat;
    }
}
