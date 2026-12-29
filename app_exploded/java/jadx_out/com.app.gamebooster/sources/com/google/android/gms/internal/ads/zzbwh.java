package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbwh extends zzbff implements zzbwj {
    public zzbwh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzA(boolean z) throws RemoteException {
        Parcel zzda = zzda();
        int i = zzbfh.zza;
        zzda.writeInt(z ? 1 : 0);
        zzdc(25, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final com.google.android.gms.ads.internal.client.zzea zzB() throws RemoteException {
        Parcel zzdb = zzdb(26, zzda());
        com.google.android.gms.ads.internal.client.zzea zza = com.google.android.gms.ads.internal.client.zzdz.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwv zzC() throws RemoteException {
        zzbwv zzbwtVar;
        Parcel zzdb = zzdb(27, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbwtVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            zzbwtVar = queryLocalInterface instanceof zzbwv ? (zzbwv) queryLocalInterface : new zzbwt(readStrongBinder);
        }
        zzdb.recycle();
        return zzbwtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzD(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(28, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzE(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(30, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzF(IObjectWrapper iObjectWrapper, zzbsx zzbsxVar, List list) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbsxVar);
        zzda.writeTypedList(list);
        zzdc(31, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzG(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(32, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbyu zzH() throws RemoteException {
        Parcel zzdb = zzdb(33, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(zzdb, zzbyu.CREATOR);
        zzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbyu zzI() throws RemoteException {
        Parcel zzdb = zzdb(34, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(zzdb, zzbyu.CREATOR);
        zzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzJ(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzrVar);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(35, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwp zzK() throws RemoteException {
        zzbwp zzbwnVar;
        Parcel zzdb = zzdb(36, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbwnVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            zzbwnVar = queryLocalInterface instanceof zzbwp ? (zzbwp) queryLocalInterface : new zzbwn(readStrongBinder);
        }
        zzdb.recycle();
        return zzbwnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzL(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(37, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzM(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(38, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzN(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(39, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwr zzO() throws RemoteException {
        zzbwr zzbwrVar;
        Parcel zzdb = zzdb(15, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbwrVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            zzbwrVar = queryLocalInterface instanceof zzbwr ? (zzbwr) queryLocalInterface : new zzbwr(readStrongBinder);
        }
        zzdb.recycle();
        return zzbwrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbws zzP() throws RemoteException {
        zzbws zzbwsVar;
        Parcel zzdb = zzdb(16, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbwsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            zzbwsVar = queryLocalInterface instanceof zzbws ? (zzbws) queryLocalInterface : new zzbws(readStrongBinder);
        }
        zzdb.recycle();
        return zzbwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zze(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final IObjectWrapper zzf() throws RemoteException {
        return MA2.m4659h(zzdb(2, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzg(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzh() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzi() throws RemoteException {
        zzdc(5, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzj(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzrVar);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(6, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzk(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zze(zzda, zzbwmVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzl() throws RemoteException {
        zzdc(8, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzm() throws RemoteException {
        zzdc(9, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzn(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzcde zzcdeVar, String str2) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(null);
        zzbfh.zze(zzda, zzcdeVar);
        zzda.writeString(str2);
        zzdc(10, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzo(com.google.android.gms.ads.internal.client.zzm zzmVar, String str) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzdc(11, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzp() throws RemoteException {
        zzdc(12, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final boolean zzq() throws RemoteException {
        Parcel zzdb = zzdb(13, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzr(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar, zzbmv zzbmvVar, List list) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzmVar);
        zzda.writeString(str);
        zzda.writeString(str2);
        zzbfh.zze(zzda, zzbwmVar);
        zzbfh.zzc(zzda, zzbmvVar);
        zzda.writeStringList(list);
        zzdc(14, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzs() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzt() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzu() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzv(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzw(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(21, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final boolean zzx() throws RemoteException {
        Parcel zzdb = zzdb(22, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzy(IObjectWrapper iObjectWrapper, zzcde zzcdeVar, List list) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzcdeVar);
        zzda.writeStringList(list);
        zzdc(23, zzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbnx zzz() throws RemoteException {
        throw null;
    }
}
