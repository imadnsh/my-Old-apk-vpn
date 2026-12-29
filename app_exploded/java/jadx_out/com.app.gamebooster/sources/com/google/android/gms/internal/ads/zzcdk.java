package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcdk extends zzbff implements zzcdm {
    public zzcdk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zza(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, zzcdtVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzc(com.google.android.gms.ads.internal.client.zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, zzcdtVar);
        zzdc(14, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzd(zzcdp zzcdpVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzcdpVar);
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zze(com.google.android.gms.ads.internal.client.zzdn zzdnVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdnVar);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final Bundle zzf() throws RemoteException {
        Parcel zzdb = zzdb(9, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzg(zzcea zzceaVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzceaVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final boolean zzh() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final String zzi() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzj(IObjectWrapper iObjectWrapper, boolean z) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final zzcdj zzk() throws RemoteException {
        zzcdj zzcdhVar;
        Parcel zzdb = zzdb(11, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzcdhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
            zzcdhVar = queryLocalInterface instanceof zzcdj ? (zzcdj) queryLocalInterface : new zzcdh(readStrongBinder);
        }
        zzdb.recycle();
        return zzcdhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final com.google.android.gms.ads.internal.client.zzdx zzl() throws RemoteException {
        Parcel zzdb = zzdb(12, zzda());
        com.google.android.gms.ads.internal.client.zzdx zza = com.google.android.gms.ads.internal.client.zzdw.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final String zzm() throws RemoteException {
        Parcel zzdb = zzdb(16, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzn(com.google.android.gms.ads.internal.client.zzdq zzdqVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdqVar);
        zzdc(13, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzo(boolean z) throws RemoteException {
        Parcel zzda = zzda();
        int i = zzbfh.zza;
        zzda.writeInt(z ? 1 : 0);
        zzdc(15, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final long zzp() throws RemoteException {
        Parcel zzdb = zzdb(17, zzda());
        long readLong = zzdb.readLong();
        zzdb.recycle();
        return readLong;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzq(long j) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeLong(j);
        zzdc(18, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzr(zzcdu zzcduVar) throws RemoteException {
        throw null;
    }
}
