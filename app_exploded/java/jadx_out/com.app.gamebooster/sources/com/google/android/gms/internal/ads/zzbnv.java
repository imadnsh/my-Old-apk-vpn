package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbnv extends zzbff implements zzbnx {
    public zzbnv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zze(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(1, zzda);
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbng zzf(String str) throws RemoteException {
        zzbng zzbneVar;
        Parcel zzda = zzda();
        zzda.writeString(str);
        Parcel zzdb = zzdb(2, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbneVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzbneVar = queryLocalInterface instanceof zzbng ? (zzbng) queryLocalInterface : new zzbne(readStrongBinder);
        }
        zzdb.recycle();
        return zzbneVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final List zzg() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        ArrayList<String> createStringArrayList = zzdb.createStringArrayList();
        zzdb.recycle();
        return createStringArrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zzh() throws RemoteException {
        Parcel zzdb = zzdb(4, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzi(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzj() throws RemoteException {
        zzdc(6, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final com.google.android.gms.ads.internal.client.zzea zzk() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzl() throws RemoteException {
        zzdc(8, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final IObjectWrapper zzm() throws RemoteException {
        return MA2.m4659h(zzdb(9, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(10, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzo() throws RemoteException {
        Parcel zzdb = zzdb(12, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzp() throws RemoteException {
        Parcel zzdb = zzdb(13, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzq(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(14, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzr() throws RemoteException {
        zzdc(15, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbnd zzs() throws RemoteException {
        zzbnd zzbnbVar;
        Parcel zzdb = zzdb(16, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbnbVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            zzbnbVar = queryLocalInterface instanceof zzbnd ? (zzbnd) queryLocalInterface : new zzbnb(readStrongBinder);
        }
        zzdb.recycle();
        return zzbnbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzt(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(17, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }
}
