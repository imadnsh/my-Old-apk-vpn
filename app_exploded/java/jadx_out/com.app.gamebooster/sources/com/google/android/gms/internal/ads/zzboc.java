package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzboc extends zzbff implements zzboe {
    public zzboc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzboe
    public final void zze(zzbnu zzbnuVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbnuVar);
        zzdc(1, zzda);
    }
}
