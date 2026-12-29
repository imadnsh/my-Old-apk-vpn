package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbhj;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzcdl;
import com.google.android.gms.internal.ads.zzcdm;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcf extends zzbff implements zzch {
    public zzcf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final void zze(List list, zzcb zzcbVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeTypedList(list);
        zzbfh.zze(zzda, zzcbVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzf(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(2, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzcdm zzg(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(3, zzda);
        zzcdm zzs = zzcdl.zzs(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzs;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzh(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(4, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzbhk zzi(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(5, zzda);
        zzbhk zza = zzbhj.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzj(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(6, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzbu zzk(String str) throws RemoteException {
        zzbu zzbsVar;
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(7, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = queryLocalInterface instanceof zzbu ? (zzbu) queryLocalInterface : new zzbs(readStrongBinder);
        }
        zzdb.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final void zzl(zzbwg zzbwgVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbwgVar);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzm(String str, zzfp zzfpVar, zzce zzceVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zzc(zzda, zzfpVar);
        zzbfh.zze(zzda, zzceVar);
        Parcel zzdb = zzdb(9, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzn(int i, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeString(str);
        Parcel zzdb = zzdb(10, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzbu zzo(String str) throws RemoteException {
        zzbu zzbsVar;
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(11, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = queryLocalInterface instanceof zzbu ? (zzbu) queryLocalInterface : new zzbs(readStrongBinder);
        }
        zzdb.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzbhk zzp(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(12, zzda);
        zzbhk zza = zzbhj.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzcdm zzq(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(13, zzda);
        zzcdm zzs = zzcdl.zzs(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzs;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final zzfp zzr(int i, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeString(str);
        Parcel zzdb = zzdb(14, zzda);
        zzfp zzfpVar = (zzfp) zzbfh.zzb(zzdb, zzfp.CREATOR);
        zzdb.recycle();
        return zzfpVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final Bundle zzs(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        Parcel zzdb = zzdb(15, zzda);
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final int zzt(int i, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeString(str);
        Parcel zzdb = zzdb(16, zzda);
        int readInt = zzdb.readInt();
        zzdb.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final boolean zzu(int i, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzda.writeString(str);
        Parcel zzdb = zzdb(17, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    public final void zzv(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(18, zzda);
    }
}
