package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbnk;
import com.google.android.gms.internal.ads.zzbnp;
import com.google.android.gms.internal.ads.zzbrt;
import com.google.android.gms.internal.ads.zzbru;
import com.google.android.gms.internal.ads.zzbrx;
import com.google.android.gms.internal.ads.zzbwf;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzccw;
import com.google.android.gms.internal.ads.zzcdm;
import com.google.android.gms.internal.ads.zzcfq;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class zzcn extends zzbfg implements zzco {
    public zzcn() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String readString = parcel.readString();
                zzbwg zze = zzbwf.zze(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zza = zza(asInterface, zzrVar, readString, zze, readInt);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zza);
                return true;
            case 2:
                IObjectWrapper asInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String readString2 = parcel.readString();
                zzbwg zze2 = zzbwf.zze(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzb = zzb(asInterface2, zzrVar2, readString2, zze2, readInt2);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzb);
                return true;
            case 3:
                IObjectWrapper asInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String readString3 = parcel.readString();
                zzbwg zze3 = zzbwf.zze(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbq zzc = zzc(asInterface3, readString3, zze3, readInt3);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzc);
                return true;
            case 4:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                IObjectWrapper asInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper asInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbnk zzd = zzd(asInterface4, asInterface5);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzd);
                return true;
            case 6:
                IObjectWrapper asInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze4 = zzbwf.zze(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzccw zze5 = zze(asInterface6, zze4, readInt4);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zze5);
                return true;
            case 7:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                IObjectWrapper asInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzcaf zzf = zzf(asInterface7);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzf);
                return true;
            case 9:
                IObjectWrapper asInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcy zzh = zzh(asInterface8, readInt5);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzh);
                return true;
            case 10:
                IObjectWrapper asInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String readString4 = parcel.readString();
                int readInt6 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzi = zzi(asInterface9, zzrVar3, readString4, readInt6);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzi);
                return true;
            case 11:
                IObjectWrapper asInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper asInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper asInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbnp zzj = zzj(asInterface10, asInterface11, asInterface12);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzj);
                return true;
            case 12:
                IObjectWrapper asInterface13 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String readString5 = parcel.readString();
                zzbwg zze6 = zzbwf.zze(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcdm zzk = zzk(asInterface13, readString5, zze6, readInt7);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzk);
                return true;
            case 13:
                IObjectWrapper asInterface14 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String readString6 = parcel.readString();
                zzbwg zze7 = zzbwf.zze(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzl = zzl(asInterface14, zzrVar4, readString6, zze7, readInt8);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzl);
                return true;
            case 14:
                IObjectWrapper asInterface15 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze8 = zzbwf.zze(parcel.readStrongBinder());
                int readInt9 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcfq zzm = zzm(asInterface15, zze8, readInt9);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzm);
                return true;
            case 15:
                IObjectWrapper asInterface16 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze9 = zzbwf.zze(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbzy zzn = zzn(asInterface16, zze9, readInt10);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzn);
                return true;
            case 16:
                IObjectWrapper asInterface17 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze10 = zzbwf.zze(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                zzbru zzb2 = zzbrt.zzb(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbrx zzo = zzo(asInterface17, zze10, readInt11, zzb2);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzo);
                return true;
            case 17:
                IObjectWrapper asInterface18 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze11 = zzbwf.zze(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzdt zzp = zzp(asInterface18, zze11, readInt12);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzp);
                return true;
            case 18:
                IObjectWrapper asInterface19 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbwg zze12 = zzbwf.zze(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzch zzg = zzg(asInterface19, zze12, readInt13);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzg);
                return true;
            default:
                return false;
        }
    }
}
