package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbni extends zzbff implements zzbnk {
    public zzbni(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zza(String str, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final IObjectWrapper zzb(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        return MA2.m4659h(zzdb(2, zzda));
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzc(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(3, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzd() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdC(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdD(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(9, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdE(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdF(zzbnd zzbndVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbndVar);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zze(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeInt(i);
        zzdc(5, zzda);
    }
}
