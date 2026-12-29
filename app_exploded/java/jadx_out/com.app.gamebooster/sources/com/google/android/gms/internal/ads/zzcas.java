package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcas extends zzbff implements zzcau {
    public zzcas(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    public final void zze(List list) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeTypedList(list);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcau
    public final void zzf(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzdc(2, zzda);
    }
}
