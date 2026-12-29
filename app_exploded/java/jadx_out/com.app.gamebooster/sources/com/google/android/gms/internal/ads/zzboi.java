package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzboi extends zzbff implements zzbok {
    public zzboi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zze(zzbnx zzbnxVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbnxVar);
        zzdc(1, zzda);
    }
}
