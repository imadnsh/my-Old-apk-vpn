package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzcdl extends zzbfg implements zzcdm {
    public zzcdl() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzcdm zzs(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return queryLocalInterface instanceof zzcdm ? (zzcdm) queryLocalInterface : new zzcdk(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzcdt zzcdtVar = null;
        zzcdt zzcdtVar2 = null;
        zzcdu zzcduVar = null;
        zzcdp zzcdpVar = null;
        switch (i) {
            case 1:
                com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzcdtVar = queryLocalInterface instanceof zzcdt ? (zzcdt) queryLocalInterface : new zzcdr(readStrongBinder);
                }
                zzbfh.zzh(parcel);
                zzb(zzmVar, zzcdtVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzcdpVar = queryLocalInterface2 instanceof zzcdp ? (zzcdp) queryLocalInterface2 : new zzcdn(readStrongBinder2);
                }
                zzbfh.zzh(parcel);
                zzd(zzcdpVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zzh = zzh();
                parcel2.writeNoException();
                int i3 = zzbfh.zza;
                parcel2.writeInt(zzh ? 1 : 0);
                return true;
            case 4:
                String zzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(zzi);
                return true;
            case 5:
                IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zza(asInterface);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzcduVar = queryLocalInterface3 instanceof zzcdu ? (zzcdu) queryLocalInterface3 : new zzcdu(readStrongBinder3);
                }
                zzbfh.zzh(parcel);
                zzr(zzcduVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzcea zzceaVar = (zzcea) zzbfh.zzb(parcel, zzcea.CREATOR);
                zzbfh.zzh(parcel);
                zzg(zzceaVar);
                parcel2.writeNoException();
                return true;
            case 8:
                com.google.android.gms.ads.internal.client.zzdn zza = com.google.android.gms.ads.internal.client.zzdm.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zze(zza);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle zzf = zzf();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, zzf);
                return true;
            case 10:
                IObjectWrapper asInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                boolean zza2 = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzj(asInterface2, zza2);
                parcel2.writeNoException();
                return true;
            case 11:
                zzcdj zzk = zzk();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzk);
                return true;
            case 12:
                com.google.android.gms.ads.internal.client.zzdx zzl = zzl();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzl);
                return true;
            case 13:
                com.google.android.gms.ads.internal.client.zzdq zza3 = com.google.android.gms.ads.internal.client.zzdp.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzn(zza3);
                parcel2.writeNoException();
                return true;
            case 14:
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzcdtVar2 = queryLocalInterface4 instanceof zzcdt ? (zzcdt) queryLocalInterface4 : new zzcdr(readStrongBinder4);
                }
                zzbfh.zzh(parcel);
                zzc(zzmVar2, zzcdtVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zza4 = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzo(zza4);
                parcel2.writeNoException();
                return true;
            case 16:
                String zzm = zzm();
                parcel2.writeNoException();
                parcel2.writeString(zzm);
                return true;
            case 17:
                long zzp = zzp();
                parcel2.writeNoException();
                parcel2.writeLong(zzp);
                return true;
            case 18:
                long readLong = parcel.readLong();
                zzbfh.zzh(parcel);
                zzq(readLong);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
