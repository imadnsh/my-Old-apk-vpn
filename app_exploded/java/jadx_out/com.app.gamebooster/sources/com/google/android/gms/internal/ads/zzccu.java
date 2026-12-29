package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzccu extends zzbff implements IInterface {
    public zzccu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
    }

    public final void zze(zzcct zzcctVar, String str, String str2) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzcctVar);
        zzda.writeString(str);
        zzda.writeString(str2);
        zzdc(2, zzda);
    }
}
