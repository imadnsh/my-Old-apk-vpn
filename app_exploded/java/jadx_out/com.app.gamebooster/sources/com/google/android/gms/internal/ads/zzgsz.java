package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgsz extends zzbff implements zzgtb {
    public zzgsz(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zze(String str, Bundle bundle, zzgtd zzgtdVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zzc(zzda, bundle);
        zzbfh.zze(zzda, zzgtdVar);
        zzdd(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zzf(Bundle bundle, zzgtd zzgtdVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzbfh.zze(zzda, zzgtdVar);
        zzdd(2, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zzg(Bundle bundle, zzgtd zzgtdVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, bundle);
        zzbfh.zze(zzda, zzgtdVar);
        zzdd(3, zzda);
    }
}
