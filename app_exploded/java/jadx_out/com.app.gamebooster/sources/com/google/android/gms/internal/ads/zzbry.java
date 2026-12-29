package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbry extends zzbff implements zzbsa {
    public zzbry(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbsa
    public final zzbrx zze(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i, zzbru zzbruVar) throws RemoteException {
        zzbrx zzbrvVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzbfh.zze(zzda, zzbruVar);
        Parcel zzdb = zzdb(1, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbrvVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
            zzbrvVar = queryLocalInterface instanceof zzbrx ? (zzbrx) queryLocalInterface : new zzbrv(readStrongBinder);
        }
        zzdb.recycle();
        return zzbrvVar;
    }
}
