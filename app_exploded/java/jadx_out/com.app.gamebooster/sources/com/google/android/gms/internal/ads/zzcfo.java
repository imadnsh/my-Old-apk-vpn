package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcfo extends zzbff implements zzcfq {
    public zzcfo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zze(IObjectWrapper iObjectWrapper, zzcfu zzcfuVar, zzcfn zzcfnVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzcfuVar);
        zzbfh.zze(zzda, zzcfnVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzg(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzi(zzcax zzcaxVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzk(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final IObjectWrapper zzm(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, iObjectWrapper2);
        zzda.writeString(str);
        zzbfh.zze(zzda, iObjectWrapper3);
        return MA2.m4659h(zzdb(11, zzda));
    }
}
