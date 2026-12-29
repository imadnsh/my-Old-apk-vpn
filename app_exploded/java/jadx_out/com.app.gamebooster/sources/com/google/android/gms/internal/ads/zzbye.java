package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzbye extends zzbfg implements zzbyf {
    public zzbye() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbyf zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return queryLocalInterface instanceof zzbyf ? (zzbyf) queryLocalInterface : new zzbyd(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbyi zzbyiVar = null;
        zzbxq zzbxqVar = null;
        zzbxz zzbxzVar = null;
        zzbxt zzbxrVar = null;
        zzbyc zzbycVar = null;
        zzbxz zzbxzVar2 = null;
        zzbyc zzbycVar2 = null;
        zzbxw zzbxwVar = null;
        zzbxt zzbxrVar2 = null;
        if (i == 1) {
            IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            String readString = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) zzbfh.zzb(parcel, creator);
            Bundle bundle2 = (Bundle) zzbfh.zzb(parcel, creator);
            com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                zzbyiVar = queryLocalInterface instanceof zzbyi ? (zzbyi) queryLocalInterface : new zzbyg(readStrongBinder);
            }
            zzbfh.zzh(parcel);
            zze(asInterface, readString, bundle, bundle2, zzrVar, zzbyiVar);
            parcel2.writeNoException();
        } else if (i == 2) {
            zzbyu zzf = zzf();
            parcel2.writeNoException();
            zzbfh.zzd(parcel2, zzf);
        } else if (i == 3) {
            zzbyu zzg = zzg();
            parcel2.writeNoException();
            zzbfh.zzd(parcel2, zzg);
        } else if (i == 5) {
            com.google.android.gms.ads.internal.client.zzea zzh = zzh();
            parcel2.writeNoException();
            zzbfh.zze(parcel2, zzh);
        } else if (i == 10) {
            IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            parcel2.writeNoException();
        } else if (i != 11) {
            switch (i) {
                case 13:
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbxrVar2 = queryLocalInterface2 instanceof zzbxt ? (zzbxt) queryLocalInterface2 : new zzbxr(readStrongBinder2);
                    }
                    zzbxt zzbxtVar = zzbxrVar2;
                    zzbwm zzdS = zzbwl.zzdS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbfh.zzh(parcel);
                    zzi(readString2, readString3, zzmVar, asInterface2, zzbxtVar, zzdS, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String readString4 = parcel.readString();
                    String readString5 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 != null) {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbxwVar = queryLocalInterface3 instanceof zzbxw ? (zzbxw) queryLocalInterface3 : new zzbxu(readStrongBinder3);
                    }
                    zzbwm zzdS2 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzj(readString4, readString5, zzmVar2, asInterface3, zzbxwVar, zzdS2);
                    parcel2.writeNoException();
                    break;
                case 15:
                    IObjectWrapper asInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zzk = zzk(asInterface4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zzk ? 1 : 0);
                    break;
                case 16:
                    String readString6 = parcel.readString();
                    String readString7 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder4 = parcel.readStrongBinder();
                    if (readStrongBinder4 != null) {
                        IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbycVar2 = queryLocalInterface4 instanceof zzbyc ? (zzbyc) queryLocalInterface4 : new zzbya(readStrongBinder4);
                    }
                    zzbwm zzdS3 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzl(readString6, readString7, zzmVar3, asInterface5, zzbycVar2, zzdS3);
                    parcel2.writeNoException();
                    break;
                case 17:
                    IObjectWrapper asInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zzm = zzm(asInterface6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zzm ? 1 : 0);
                    break;
                case 18:
                    String readString8 = parcel.readString();
                    String readString9 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder5 = parcel.readStrongBinder();
                    if (readStrongBinder5 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbxzVar2 = queryLocalInterface5 instanceof zzbxz ? (zzbxz) queryLocalInterface5 : new zzbxx(readStrongBinder5);
                    }
                    zzbwm zzdS4 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzn(readString8, readString9, zzmVar4, asInterface7, zzbxzVar2, zzdS4);
                    parcel2.writeNoException();
                    break;
                case 19:
                    String readString10 = parcel.readString();
                    zzbfh.zzh(parcel);
                    zzo(readString10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String readString11 = parcel.readString();
                    String readString12 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder6 = parcel.readStrongBinder();
                    if (readStrongBinder6 != null) {
                        IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbycVar = queryLocalInterface6 instanceof zzbyc ? (zzbyc) queryLocalInterface6 : new zzbya(readStrongBinder6);
                    }
                    zzbwm zzdS5 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzp(readString11, readString12, zzmVar5, asInterface8, zzbycVar, zzdS5);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String readString13 = parcel.readString();
                    String readString14 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder7 = parcel.readStrongBinder();
                    if (readStrongBinder7 != null) {
                        IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbxrVar = queryLocalInterface7 instanceof zzbxt ? (zzbxt) queryLocalInterface7 : new zzbxr(readStrongBinder7);
                    }
                    zzbxt zzbxtVar2 = zzbxrVar;
                    zzbwm zzdS6 = zzbwl.zzdS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbfh.zzh(parcel);
                    zzq(readString13, readString14, zzmVar6, asInterface9, zzbxtVar2, zzdS6, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String readString15 = parcel.readString();
                    String readString16 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder8 = parcel.readStrongBinder();
                    if (readStrongBinder8 != null) {
                        IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbxzVar = queryLocalInterface8 instanceof zzbxz ? (zzbxz) queryLocalInterface8 : new zzbxx(readStrongBinder8);
                    }
                    zzbwm zzdS7 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbmv zzbmvVar = (zzbmv) zzbfh.zzb(parcel, zzbmv.CREATOR);
                    zzbfh.zzh(parcel);
                    zzr(readString15, readString16, zzmVar7, asInterface10, zzbxzVar, zzdS7, zzbmvVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String readString17 = parcel.readString();
                    String readString18 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper asInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    IBinder readStrongBinder9 = parcel.readStrongBinder();
                    if (readStrongBinder9 != null) {
                        IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        zzbxqVar = queryLocalInterface9 instanceof zzbxq ? (zzbxq) queryLocalInterface9 : new zzbxo(readStrongBinder9);
                    }
                    zzbwm zzdS8 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzs(readString17, readString18, zzmVar8, asInterface11, zzbxqVar, zzdS8);
                    parcel2.writeNoException();
                    break;
                case 24:
                    IObjectWrapper asInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zzt = zzt(asInterface12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zzt ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            zzbfh.zzh(parcel);
            parcel2.writeNoException();
        }
        return true;
    }
}
