package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;
import java.util.Map;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbne extends zzbff implements zzbng {
    public zzbne(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final IObjectWrapper zza() throws RemoteException {
        return MA2.m4659h(zzdb(1, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final Uri zzb() throws RemoteException {
        Parcel zzdb = zzdb(2, zzda());
        Uri uri = (Uri) zzbfh.zzb(zzdb, Uri.CREATOR);
        zzdb.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final double zzc() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        double readDouble = zzdb.readDouble();
        zzdb.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zzd() throws RemoteException {
        Parcel zzdb = zzdb(4, zzda());
        int readInt = zzdb.readInt();
        zzdb.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zze() throws RemoteException {
        Parcel zzdb = zzdb(5, zzda());
        int readInt = zzdb.readInt();
        zzdb.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final Map zzf() throws RemoteException {
        Parcel zzdb = zzdb(6, zzda());
        HashMap zzg = zzbfh.zzg(zzdb);
        zzdb.recycle();
        return zzg;
    }
}
