package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcdn extends zzbff implements zzcdp {
    public zzcdn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zze() throws RemoteException {
        zzdc(1, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzf() throws RemoteException {
        zzdc(2, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzg(zzcdj zzcdjVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzcdjVar);
        zzdc(3, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzh(int i) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeInt(i);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzi(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzeVar);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzj() throws RemoteException {
        zzdc(6, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzk() throws RemoteException {
        zzdc(7, zzda());
    }
}
