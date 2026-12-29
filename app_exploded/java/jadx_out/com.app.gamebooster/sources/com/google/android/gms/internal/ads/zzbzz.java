package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzbzz extends zzbff implements zzcab {
    public zzbzz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzcab
    public final zzbzy zze(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        zzbzy zzbzwVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(1, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbzwVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            zzbzwVar = queryLocalInterface instanceof zzbzy ? (zzbzy) queryLocalInterface : new zzbzw(readStrongBinder);
        }
        zzdb.recycle();
        return zzbzwVar;
    }
}
