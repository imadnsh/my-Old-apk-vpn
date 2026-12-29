package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcfl extends zzbff implements zzcfn {
    public zzcfl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zza(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzb(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, bundle);
        zzdc(3, zzda);
    }
}
