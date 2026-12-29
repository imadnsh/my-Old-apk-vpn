package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbhn;
import com.google.android.gms.internal.ads.zzbkm;
import com.google.android.gms.internal.ads.zzcao;
import com.google.android.gms.internal.ads.zzcar;
import com.google.android.gms.internal.ads.zzccz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzbs extends zzbff implements zzbu {
    public zzbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzA() throws RemoteException {
        Parcel zzdb = zzdb(23, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzB(zzccz zzcczVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzC(String str) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzD(String str) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzea zzE() throws RemoteException {
        zzea zzdyVar;
        Parcel zzdb = zzdb(26, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzdyVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            zzdyVar = queryLocalInterface instanceof zzea ? (zzea) queryLocalInterface : new zzdy(readStrongBinder);
        }
        zzdb.recycle();
        return zzdyVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzF(zzfw zzfwVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzfwVar);
        zzdc(29, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzG(zzee zzeeVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzH(zzx zzxVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzI(zzbhn zzbhnVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbhnVar);
        zzdc(40, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzJ(boolean z) throws RemoteException {
        Parcel zzda = zzda();
        int i = zzbfh.zza;
        zzda.writeInt(z ? 1 : 0);
        zzdc(34, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzO(zzdq zzdqVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzdqVar);
        zzdc(42, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzP(zzm zzmVar, zzbk zzbkVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzmVar);
        zzbfh.zze(zzda, zzbkVar);
        zzdc(43, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzQ(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzdc(44, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzR(zzcs zzcsVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzcsVar);
        zzdc(45, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzS(long j) throws RemoteException {
        Parcel zzda = zzda();
        zzda.writeLong(j);
        zzdc(48, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final long zzT() throws RemoteException {
        Parcel zzdb = zzdb(47, zzda());
        long readLong = zzdb.readLong();
        zzdb.recycle();
        return readLong;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzX(zzcp zzcpVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final IObjectWrapper zza() throws RemoteException {
        return MA2.m4659h(zzdb(1, zzda()));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzb() throws RemoteException {
        zzdc(2, zzda());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzc() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzd(zzm zzmVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzmVar);
        Parcel zzdb = zzdb(4, zzda);
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzdV(zzcl zzclVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzclVar);
        zzdc(8, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zze() throws RemoteException {
        zzdc(5, zzda());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzf() throws RemoteException {
        zzdc(6, zzda());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzg(zzbh zzbhVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbhVar);
        zzdc(7, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzi(zzby zzbyVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final Bundle zzj() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzk() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzl() throws RemoteException {
        zzdc(11, zzda());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzr zzm() throws RemoteException {
        Parcel zzdb = zzdb(12, zzda());
        zzr zzrVar = (zzr) zzbfh.zzb(zzdb, zzr.CREATOR);
        zzdb.recycle();
        return zzrVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzn(zzr zzrVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zzc(zzda, zzrVar);
        zzdc(13, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzo(zzcao zzcaoVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzp(zzcar zzcarVar, String str) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final String zzq() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final String zzr() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzdx zzs() throws RemoteException {
        zzdx zzdvVar;
        Parcel zzdb = zzdb(41, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzdvVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            zzdvVar = queryLocalInterface instanceof zzdx ? (zzdx) queryLocalInterface : new zzdv(readStrongBinder);
        }
        zzdb.recycle();
        return zzdvVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final String zzt() throws RemoteException {
        Parcel zzdb = zzdb(31, zzda());
        String readString = zzdb.readString();
        zzdb.recycle();
        return readString;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzcl zzu() throws RemoteException {
        zzcl zzcjVar;
        Parcel zzdb = zzdb(32, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzcjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            zzcjVar = queryLocalInterface instanceof zzcl ? (zzcl) queryLocalInterface : new zzcj(readStrongBinder);
        }
        zzdb.recycle();
        return zzcjVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzbh zzv() throws RemoteException {
        zzbh zzbfVar;
        Parcel zzdb = zzdb(33, zzda());
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
            zzbfVar = queryLocalInterface instanceof zzbh ? (zzbh) queryLocalInterface : new zzbf(readStrongBinder);
        }
        zzdb.recycle();
        return zzbfVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzw(zzbkm zzbkmVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzx(zzbe zzbeVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, zzbeVar);
        zzdc(20, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzy(boolean z) throws RemoteException {
        Parcel zzda = zzda();
        int i = zzbfh.zza;
        zzda.writeInt(z ? 1 : 0);
        zzdc(22, zzda);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzz() throws RemoteException {
        Parcel zzdb = zzdb(46, zzda());
        boolean zza = zzbfh.zza(zzdb);
        zzdb.recycle();
        return zza;
    }
}
