package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzbzw extends zzbff implements zzbzy {
    public zzbzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zze(Intent intent) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, intent);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzf(IObjectWrapper iObjectWrapper, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzg() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzh(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(4, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzi(String[] strArr, int[] iArr, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeStringArray(strArr);
        zzda.writeIntArray(iArr);
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzj(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzaVar);
        zzdc(6, zzda);
    }
}
