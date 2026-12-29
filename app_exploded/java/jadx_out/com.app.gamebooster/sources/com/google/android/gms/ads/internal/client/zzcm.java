package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbnj;
import com.google.android.gms.internal.ads.zzbnk;
import com.google.android.gms.internal.ads.zzbnp;
import com.google.android.gms.internal.ads.zzbru;
import com.google.android.gms.internal.ads.zzbrw;
import com.google.android.gms.internal.ads.zzbrx;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzbzx;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcae;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzccw;
import com.google.android.gms.internal.ads.zzcdl;
import com.google.android.gms.internal.ads.zzcdm;
import com.google.android.gms.internal.ads.zzcfp;
import com.google.android.gms.internal.ads.zzcfq;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcm extends zzbff implements zzco {
    public zzcm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zza(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbwg zzbwgVar, int i) throws RemoteException {
        zzbu zzbsVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzrVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(1, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = queryLocalInterface instanceof zzbu ? (zzbu) queryLocalInterface : new zzbs(readStrongBinder);
        }
        zzdb.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zzb(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbwg zzbwgVar, int i) throws RemoteException {
        zzbu zzbsVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzrVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(2, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = queryLocalInterface instanceof zzbu ? (zzbu) queryLocalInterface : new zzbs(readStrongBinder);
        }
        zzdb.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbq zzc(IObjectWrapper iObjectWrapper, String str, zzbwg zzbwgVar, int i) throws RemoteException {
        zzbq zzboVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(3, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzboVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            zzboVar = queryLocalInterface instanceof zzbq ? (zzbq) queryLocalInterface : new zzbo(readStrongBinder);
        }
        zzdb.recycle();
        return zzboVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbnk zzd(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, iObjectWrapper2);
        Parcel zzdb = zzdb(5, zzda);
        zzbnk zzdH = zzbnj.zzdH(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzdH;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzccw zze(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcaf zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        Parcel zzdb = zzdb(8, zzda);
        zzcaf zzH = zzcae.zzH(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzH;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzch zzg(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        zzch zzcfVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(18, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzcfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            zzcfVar = queryLocalInterface instanceof zzch ? (zzch) queryLocalInterface : new zzcf(readStrongBinder);
        }
        zzdb.recycle();
        return zzcfVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcy zzh(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        zzcy zzcwVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(9, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzcwVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            zzcwVar = queryLocalInterface instanceof zzcy ? (zzcy) queryLocalInterface : new zzcw(readStrongBinder);
        }
        zzdb.recycle();
        return zzcwVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zzi(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, int i) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbnp zzj(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcdm zzk(IObjectWrapper iObjectWrapper, String str, zzbwg zzbwgVar, int i) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(12, zzda);
        zzcdm zzs = zzcdl.zzs(zzdb.readStrongBinder());
        zzdb.recycle();
        return zzs;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbu zzl(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbwg zzbwgVar, int i) throws RemoteException {
        zzbu zzbsVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zzc(zzda, zzrVar);
        zzda.writeString(str);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(13, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = queryLocalInterface instanceof zzbu ? (zzbu) queryLocalInterface : new zzbs(readStrongBinder);
        }
        zzdb.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzcfq zzm(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(14, zzda);
        zzcfq zza = zzcfp.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbzy zzn(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(15, zzda);
        zzbzy zza = zzbzx.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzbrx zzo(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i, zzbru zzbruVar) throws RemoteException {
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzbfh.zze(zzda, zzbruVar);
        Parcel zzdb = zzdb(16, zzda);
        zzbrx zza = zzbrw.zza(zzdb.readStrongBinder());
        zzdb.recycle();
        return zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final zzdt zzp(IObjectWrapper iObjectWrapper, zzbwg zzbwgVar, int i) throws RemoteException {
        zzdt zzdrVar;
        Parcel zzda = zzda();
        zzbfh.zze(zzda, iObjectWrapper);
        zzbfh.zze(zzda, zzbwgVar);
        zzda.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel zzdb = zzdb(17, zzda);
        IBinder readStrongBinder = zzdb.readStrongBinder();
        if (readStrongBinder == null) {
            zzdrVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            zzdrVar = queryLocalInterface instanceof zzdt ? (zzdt) queryLocalInterface : new zzdr(readStrongBinder);
        }
        zzdb.recycle();
        return zzdrVar;
    }
}
