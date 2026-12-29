package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbmv;
import com.google.android.gms.internal.ads.zzboa;
import com.google.android.gms.internal.ads.zzbob;
import com.google.android.gms.internal.ads.zzbod;
import com.google.android.gms.internal.ads.zzboe;
import com.google.android.gms.internal.ads.zzbog;
import com.google.android.gms.internal.ads.zzboh;
import com.google.android.gms.internal.ads.zzboj;
import com.google.android.gms.internal.ads.zzbok;
import com.google.android.gms.internal.ads.zzbon;
import com.google.android.gms.internal.ads.zzboo;
import com.google.android.gms.internal.ads.zzboq;
import com.google.android.gms.internal.ads.zzbor;
import com.google.android.gms.internal.ads.zzbtf;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.internal.ads.zzbto;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class zzbp extends zzbfg implements zzbq {
    public zzbp() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbh zzbhVar = null;
        zzcp zzcpVar = null;
        switch (i) {
            case 1:
                zzbn zze = zze();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zze);
                return true;
            case 2:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbhVar = queryLocalInterface instanceof zzbh ? (zzbh) queryLocalInterface : new zzbf(readStrongBinder);
                }
                zzbfh.zzh(parcel);
                zzf(zzbhVar);
                parcel2.writeNoException();
                return true;
            case 3:
                zzbob zza = zzboa.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzg(zza);
                parcel2.writeNoException();
                return true;
            case 4:
                zzboe zza2 = zzbod.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzh(zza2);
                parcel2.writeNoException();
                return true;
            case 5:
                String readString = parcel.readString();
                zzbok zza3 = zzboj.zza(parcel.readStrongBinder());
                zzboh zza4 = zzbog.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzi(readString, zza3, zza4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbmv zzbmvVar = (zzbmv) zzbfh.zzb(parcel, zzbmv.CREATOR);
                zzbfh.zzh(parcel);
                zzj(zzbmvVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcpVar = queryLocalInterface2 instanceof zzcp ? (zzcp) queryLocalInterface2 : new zzcp(readStrongBinder2);
                }
                zzbfh.zzh(parcel);
                zzq(zzcpVar);
                parcel2.writeNoException();
                return true;
            case 8:
                zzboo zza5 = zzbon.zza(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                zzbfh.zzh(parcel);
                zzk(zza5, zzrVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) zzbfh.zzb(parcel, PublisherAdViewOptions.CREATOR);
                zzbfh.zzh(parcel);
                zzl(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbor zza6 = zzboq.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzm(zza6);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbtf zzbtfVar = (zzbtf) zzbfh.zzb(parcel, zzbtf.CREATOR);
                zzbfh.zzh(parcel);
                zzn(zzbtfVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbto zza7 = zzbtn.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzo(zza7);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) zzbfh.zzb(parcel, AdManagerAdViewOptions.CREATOR);
                zzbfh.zzh(parcel);
                zzp(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
