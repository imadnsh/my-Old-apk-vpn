package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbkk extends zzbff implements zzbkm {
    public zzbkk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbkm
    public final void zze(zzbkj zzbkjVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbkjVar);
        zzdc(1, zzda);
    }
}
