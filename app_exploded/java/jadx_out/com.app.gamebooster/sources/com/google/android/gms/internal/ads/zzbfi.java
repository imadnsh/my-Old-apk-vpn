package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbfi extends zzbff implements zzbfk {
    public zzbfi(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.ads.zzbfk
    public final Bundle zze(Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        Parcel zzdb = zzdb(1, zzda);
        Bundle bundle2 = (Bundle) zzbfh.zzb(zzdb, Bundle.CREATOR);
        zzdb.recycle();
        return bundle2;
    }
}
