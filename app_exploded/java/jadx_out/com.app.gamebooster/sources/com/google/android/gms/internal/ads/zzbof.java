package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbof extends zzbff implements zzboh {
    public zzbof(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzboh
    public final void zze(zzbnx zzbnxVar, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbnxVar);
        zzda.writeString(str);
        zzdc(1, zzda);
    }
}
