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
public final class zzbov extends zzbff implements zzbox {
    public zzbov(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final boolean zzA() throws RemoteException {
        Parcel zzdb = zzdb(24, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzB(com.google.android.gms.ads.internal.client.zzdg zzdgVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdgVar);
        zzdc(25, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzC(com.google.android.gms.ads.internal.client.zzdc zzdcVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdcVar);
        zzdc(26, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzD() throws RemoteException {
        zzdc(27, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzE() throws RemoteException {
        zzdc(28, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final zzbnd zzF() throws RemoteException {
        zzbnd zzbnbVar;
        Parcel zzdb = zzdb(29, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbnbVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            zzbnbVar = queryLocalInterface instanceof zzbnd ? (zzbnd) queryLocalInterface : new zzbnb(readStrongBinder);
        }
        zzdb.recycle();
        return zzbnbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final boolean zzG() throws RemoteException {
        Parcel zzdb = zzdb(30, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final com.google.android.gms.ads.internal.client.zzdx zzH() throws RemoteException {
        Parcel zzdb = zzdb(31, zzda());
        com.google.android.gms.ads.internal.client.zzdx zza = com.google.android.gms.ads.internal.client.zzdw.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzI(com.google.android.gms.ads.internal.client.zzdq zzdqVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdqVar);
        zzdc(32, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzJ(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzdc(33, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final long zzK() throws RemoteException {
        Parcel zzdb = zzdb(34, zzda());
        long readLong = zzdb.readLong();
        zzdb.recycle();
        return readLong;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzL(long j) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeLong(j);
        zzdc(35, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zze() throws RemoteException {
        Parcel zzdb = zzdb(2, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final List zzf() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        ArrayList zzf = zzbfh.zzf(zzdb);
        zzdb.recycle();
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzg() throws RemoteException {
        Parcel zzdb = zzdb(4, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final zzbng zzh() throws RemoteException {
        zzbng zzbneVar;
        Parcel zzdb = zzdb(5, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbneVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzbneVar = queryLocalInterface instanceof zzbng ? (zzbng) queryLocalInterface : new zzbne(readStrongBinder);
        }
        zzdb.recycle();
        return zzbneVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzi() throws RemoteException {
        Parcel zzdb = zzdb(6, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzj() throws RemoteException {
        Parcel zzdb = zzdb(7, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final double zzk() throws RemoteException {
        Parcel zzdb = zzdb(8, zzda());
        double readDouble = zzdb.readDouble();
        zzdb.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzl() throws RemoteException {
        Parcel zzdb = zzdb(9, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzm() throws RemoteException {
        Parcel zzdb = zzdb(10, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final com.google.android.gms.ads.internal.client.zzea zzn() throws RemoteException {
        Parcel zzdb = zzdb(11, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final String zzo() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzp() throws RemoteException {
        zzdc(13, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final zzbmz zzq() throws RemoteException {
        zzbmz zzbmxVar;
        Parcel zzdb = zzdb(14, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbmxVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zzbmxVar = queryLocalInterface instanceof zzbmz ? (zzbmz) queryLocalInterface : new zzbmx(readStrongBinder);
        }
        zzdb.recycle();
        return zzbmxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzr(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzdc(15, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final boolean zzs(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        Parcel zzdb = zzdb(16, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzt(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzdc(17, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final IObjectWrapper zzu() throws RemoteException {
        return MA2.m4659h(zzdb(18, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final IObjectWrapper zzv() throws RemoteException {
        return MA2.m4659h(zzdb(19, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final Bundle zzw() throws RemoteException {
        Parcel zzdb = zzdb(20, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzx(zzbou zzbouVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbouVar);
        zzdc(21, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzy() throws RemoteException {
        zzdc(22, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final List zzz() throws RemoteException {
        Parcel zzdb = zzdb(23, zzda());
        ArrayList zzf = zzbfh.zzf(zzdb);
        zzdb.recycle();
        return zzf;
    }
}
