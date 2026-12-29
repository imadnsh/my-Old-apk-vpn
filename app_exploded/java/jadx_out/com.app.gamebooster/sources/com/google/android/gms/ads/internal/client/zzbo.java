package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbmv;
import com.google.android.gms.internal.ads.zzbob;
import com.google.android.gms.internal.ads.zzboe;
import com.google.android.gms.internal.ads.zzboh;
import com.google.android.gms.internal.ads.zzbok;
import com.google.android.gms.internal.ads.zzboo;
import com.google.android.gms.internal.ads.zzbor;
import com.google.android.gms.internal.ads.zzbtf;
import com.google.android.gms.internal.ads.zzbto;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzbo extends zzbff implements zzbq {
    public zzbo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final zzbn zze() throws RemoteException {
        zzbn zzblVar;
        Parcel zzdb = zzdb(1, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzblVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            zzblVar = queryLocalInterface instanceof zzbn ? (zzbn) queryLocalInterface : new zzbl(readStrongBinder);
        }
        zzdb.recycle();
        return zzblVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzf(zzbh zzbhVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbhVar);
        zzdc(2, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzg(zzbob zzbobVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzh(zzboe zzboeVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzi(String str, zzbok zzbokVar, zzboh zzbohVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbokVar);
        zzbfh.zze(zzda, zzbohVar);
        zzdc(5, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzj(zzbmv zzbmvVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzbmvVar);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzk(zzboo zzbooVar, zzr zzrVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbooVar);
        zzbfh.zzc(zzda, zzrVar);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzl(PublisherAdViewOptions publisherAdViewOptions) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzm(zzbor zzborVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzborVar);
        zzdc(10, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzn(zzbtf zzbtfVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzo(zzbto zzbtoVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzp(AdManagerAdViewOptions adManagerAdViewOptions) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, adManagerAdViewOptions);
        zzdc(15, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzq(zzcp zzcpVar) throws RemoteException {
        throw null;
    }
}
