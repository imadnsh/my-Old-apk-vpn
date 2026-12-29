package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface IHsdpDeepLinkServiceWrapper extends IInterface {

    public static abstract class Stub extends zzbfg implements IHsdpDeepLinkServiceWrapper {

        public static class Proxy extends zzbff implements IHsdpDeepLinkServiceWrapper {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void endSession(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
                Parcel zzda = zzda();
                zzbfh.zze(zzda, iObjectWrapper);
                zzda.writeString(str);
                zzdc(2, zzda);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void open(IObjectWrapper iObjectWrapper, String str, String str2, Bundle bundle, boolean z, IHsdpServiceCallback iHsdpServiceCallback) throws RemoteException {
                Parcel zzda = zzda();
                zzbfh.zze(zzda, iObjectWrapper);
                zzda.writeString(str);
                zzda.writeString(str2);
                zzbfh.zzc(zzda, bundle);
                zzda.writeInt(z ? 1 : 0);
                zzbfh.zze(zzda, iHsdpServiceCallback);
                zzdc(3, zzda);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void prewarm(IObjectWrapper iObjectWrapper, List<Bundle> list, IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) throws RemoteException {
                Parcel zzda = zzda();
                zzbfh.zze(zzda, iObjectWrapper);
                zzda.writeTypedList(list);
                zzbfh.zze(zzda, iHsdpPrewarmServiceCallback);
                zzdc(1, zzda);
            }
        }

        public Stub() {
            super("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
        }

        public static IHsdpDeepLinkServiceWrapper asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            return queryLocalInterface instanceof IHsdpDeepLinkServiceWrapper ? (IHsdpDeepLinkServiceWrapper) queryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.ads.zzbfg
        public boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                ArrayList createTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                IHsdpPrewarmServiceCallback asInterface2 = IHsdpPrewarmServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                prewarm(asInterface, createTypedArrayList, asInterface2);
            } else if (i == 2) {
                IObjectWrapper asInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String readString = parcel.readString();
                zzbfh.zzh(parcel);
                endSession(asInterface3, readString);
            } else {
                if (i != 3) {
                    return false;
                }
                IObjectWrapper asInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                Bundle bundle = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
                boolean zza = zzbfh.zza(parcel);
                IHsdpServiceCallback asInterface5 = IHsdpServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                open(asInterface4, readString2, readString3, bundle, zza, asInterface5);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void endSession(IObjectWrapper iObjectWrapper, String str) throws RemoteException;

    void open(IObjectWrapper iObjectWrapper, String str, String str2, Bundle bundle, boolean z, IHsdpServiceCallback iHsdpServiceCallback) throws RemoteException;

    void prewarm(IObjectWrapper iObjectWrapper, List<Bundle> list, IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) throws RemoteException;
}
