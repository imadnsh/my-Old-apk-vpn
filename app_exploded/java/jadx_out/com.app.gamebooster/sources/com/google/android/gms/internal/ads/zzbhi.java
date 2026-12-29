package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbhi extends zzbff implements zzbhk {
    public zzbhi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzbu zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzf(IObjectWrapper iObjectWrapper, zzbhr zzbhrVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbhrVar);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzdx zzg() throws RemoteException {
        Parcel zzdb = zzdb(5, zzda());
        com.google.android.gms.ads.internal.client.zzdx zza = com.google.android.gms.ads.internal.client.zzdw.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzh(boolean z) throws RemoteException {
        Parcel zzda = zzda();
        int i = zzbfh.zza;
        zzda.writeInt(z ? 1 : 0);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzi(com.google.android.gms.ads.internal.client.zzdq zzdqVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdqVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final String zzj() throws RemoteException {
        Parcel zzdb = zzdb(8, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final long zzk() throws RemoteException {
        Parcel zzdb = zzdb(9, zzda());
        long readLong = zzdb.readLong();
        zzdb.recycle();
        return readLong;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzl(long j) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeLong(j);
        zzdc(10, zzda);
    }
}
