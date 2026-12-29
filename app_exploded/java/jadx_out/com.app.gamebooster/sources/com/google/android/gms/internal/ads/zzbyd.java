package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzbyd extends zzbff implements zzbyf {
    public zzbyd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zze(IObjectWrapper iObjectWrapper, String str, Bundle bundle, Bundle bundle2, com.google.android.gms.ads.internal.client.zzr zzrVar, zzbyi zzbyiVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeString(str);
        zzbfh.zzc(zzda, bundle);
        zzbfh.zzc(zzda, bundle2);
        zzbfh.zzc(zzda, zzrVar);
        zzbfh.zze(zzda, zzbyiVar);
        zzdc(1, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzf() throws RemoteException {
        Parcel zzdb = zzdb(2, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(zzdb, zzbyu.CREATOR);
        zzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzg() throws RemoteException {
        Parcel zzdb = zzdb(3, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(zzdb, zzbyu.CREATOR);
        zzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final com.google.android.gms.ads.internal.client.zzea zzh() throws RemoteException {
        Parcel zzdb = zzdb(5, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzi(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxtVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzbfh.zzc(zzda, zzrVar);
        zzdc(13, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzj(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxw zzbxwVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxwVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(14, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(15, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzl(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbycVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(16, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(17, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzn(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxz zzbxzVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxzVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(18, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzo(String str) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzdc(19, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzp(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbycVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(20, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzq(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxtVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzbfh.zzc(zzda, zzrVar);
        zzdc(21, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzr(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxz zzbxzVar, zzbwm zzbwmVar, zzbmv zzbmvVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxzVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzbfh.zzc(zzda, zzbmvVar);
        zzdc(22, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzs(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbxq zzbxqVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbxqVar);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(23, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzt(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(24, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }
}
