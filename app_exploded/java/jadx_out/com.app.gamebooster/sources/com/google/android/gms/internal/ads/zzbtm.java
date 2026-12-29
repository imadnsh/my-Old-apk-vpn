package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbtm extends zzbff implements zzbto {
    public zzbtm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zze(zzbti zzbtiVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbtiVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzf(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzeVar);
        zzdc(3, zzda);
    }
}
