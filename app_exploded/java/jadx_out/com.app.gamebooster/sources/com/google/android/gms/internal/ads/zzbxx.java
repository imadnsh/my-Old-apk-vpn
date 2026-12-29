package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzbxx extends zzbff implements zzbxz {
    public zzbxx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zze(zzbwv zzbwvVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbwvVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zzf(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString("Adapter returned null.");
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbxz
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzeVar);
        zzdc(3, zzda);
    }
}
