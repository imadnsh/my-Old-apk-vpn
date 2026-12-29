package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbpi;
import com.google.android.gms.internal.ads.zzbpk;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcly;
import com.google.android.gms.internal.ads.zzdep;
import com.google.android.gms.internal.ads.zzdmj;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p000.QF0;

@SafeParcelable.Class(creator = "AdOverlayInfoCreator")
@SafeParcelable.Reserved({1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzo();
    private static final AtomicLong zzy = new AtomicLong(0);
    private static final ConcurrentHashMap zzz = new ConcurrentHashMap();

    @SafeParcelable.Field(m16324id = 2)
    public final zzc zza;

    @SafeParcelable.Field(getter = "getAdClickListenerAsBinder", m16324id = 3, type = "android.os.IBinder")
    public final com.google.android.gms.ads.internal.client.zza zzb;

    @SafeParcelable.Field(getter = "getAdOverlayListenerAsBinder", m16324id = 4, type = "android.os.IBinder")
    public final zzr zzc;

    @SafeParcelable.Field(getter = "getAdWebViewAsBinder", m16324id = 5, type = "android.os.IBinder")
    public final zzcly zzd;

    @SafeParcelable.Field(getter = "getAppEventGmsgListenerAsBinder", m16324id = 6, type = "android.os.IBinder")
    public final zzbpk zze;

    @SafeParcelable.Field(m16324id = 7)
    public final String zzf;

    @SafeParcelable.Field(m16324id = 8)
    public final boolean zzg;

    @SafeParcelable.Field(m16324id = 9)
    public final String zzh;

    @SafeParcelable.Field(getter = "getLeaveApplicationListenerAsBinder", m16324id = 10, type = "android.os.IBinder")
    public final zzad zzi;

    @SafeParcelable.Field(m16324id = 11)
    public final int zzj;

    @SafeParcelable.Field(m16324id = 12)
    public final int zzk;

    @SafeParcelable.Field(m16324id = 13)
    public final String zzl;

    @SafeParcelable.Field(m16324id = 14)
    public final VersionInfoParcel zzm;

    @SafeParcelable.Field(m16324id = 16)
    public final String zzn;

    @SafeParcelable.Field(m16324id = 17)
    public final com.google.android.gms.ads.internal.zzl zzo;

    @SafeParcelable.Field(getter = "getAdMetadataGmsgListenerAsBinder", m16324id = 18, type = "android.os.IBinder")
    public final zzbpi zzp;

    @SafeParcelable.Field(m16324id = 19)
    public final String zzq;

    @SafeParcelable.Field(m16324id = 24)
    public final String zzr;

    @SafeParcelable.Field(m16324id = 25)
    public final String zzs;

    @SafeParcelable.Field(getter = "getAdFailedToShowEventEmitterAsBinder", m16324id = 26, type = "android.os.IBinder")
    public final zzdep zzt;

    @SafeParcelable.Field(getter = "getPhysicalClickListenerAsBinder", m16324id = 27, type = "android.os.IBinder")
    public final zzdmj zzu;

    @SafeParcelable.Field(getter = "getOfflineUtilsAsBinder", m16324id = 28, type = "android.os.IBinder")
    public final zzbzy zzv;

    @SafeParcelable.Field(m16324id = 29)
    public final boolean zzw;

    @SafeParcelable.Field(m16324id = 30)
    public final long zzx;

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbpi zzbpiVar, zzbpk zzbpkVar, zzad zzadVar, zzcly zzclyVar, boolean z, int i, String str, VersionInfoParcel versionInfoParcel, zzdmj zzdmjVar, zzbzy zzbzyVar, boolean z2) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzp = zzbpiVar;
        this.zze = zzbpkVar;
        this.zzf = null;
        this.zzg = z;
        this.zzh = null;
        this.zzi = zzadVar;
        this.zzj = i;
        this.zzk = 3;
        this.zzl = str;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdmjVar;
        this.zzv = zzbzyVar;
        this.zzw = z2;
        this.zzx = zzy.getAndIncrement();
    }

    public static AdOverlayInfoParcel zza(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) QF0.m5951E(bundleExtra, "com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", AdOverlayInfoParcel.class);
        } catch (Exception e) {
            if (!((Boolean) zzba.zzc().zzd(zzbjr.zzoY)).booleanValue()) {
                return null;
            }
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdOverlayInfoParcel.getFromIntent");
            return null;
        }
    }

    private static final IBinder zzc(Object obj) {
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzoY)).booleanValue()) {
            return null;
        }
        return ObjectWrapper.wrap(obj).asBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zza, i, false);
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzb;
        SafeParcelWriter.writeIBinder(parcel, 3, zzc(zzaVar), false);
        zzr zzrVar = this.zzc;
        SafeParcelWriter.writeIBinder(parcel, 4, zzc(zzrVar), false);
        zzcly zzclyVar = this.zzd;
        SafeParcelWriter.writeIBinder(parcel, 5, zzc(zzclyVar), false);
        zzbpk zzbpkVar = this.zze;
        SafeParcelWriter.writeIBinder(parcel, 6, zzc(zzbpkVar), false);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzg);
        SafeParcelWriter.writeString(parcel, 9, this.zzh, false);
        zzad zzadVar = this.zzi;
        SafeParcelWriter.writeIBinder(parcel, 10, zzc(zzadVar), false);
        SafeParcelWriter.writeInt(parcel, 11, this.zzj);
        SafeParcelWriter.writeInt(parcel, 12, this.zzk);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeParcelable(parcel, 14, this.zzm, i, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzn, false);
        SafeParcelWriter.writeParcelable(parcel, 17, this.zzo, i, false);
        zzbpi zzbpiVar = this.zzp;
        SafeParcelWriter.writeIBinder(parcel, 18, zzc(zzbpiVar), false);
        SafeParcelWriter.writeString(parcel, 19, this.zzq, false);
        SafeParcelWriter.writeString(parcel, 24, this.zzr, false);
        SafeParcelWriter.writeString(parcel, 25, this.zzs, false);
        zzdep zzdepVar = this.zzt;
        SafeParcelWriter.writeIBinder(parcel, 26, zzc(zzdepVar), false);
        zzdmj zzdmjVar = this.zzu;
        SafeParcelWriter.writeIBinder(parcel, 27, zzc(zzdmjVar), false);
        zzbzy zzbzyVar = this.zzv;
        SafeParcelWriter.writeIBinder(parcel, 28, zzc(zzbzyVar), false);
        SafeParcelWriter.writeBoolean(parcel, 29, this.zzw);
        long j = this.zzx;
        SafeParcelWriter.writeLong(parcel, 30, j);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzoY)).booleanValue()) {
            zzz.put(Long.valueOf(j), new zzp(zzaVar, zzrVar, zzclyVar, zzbpiVar, zzbpkVar, zzadVar, zzdepVar, zzdmjVar, zzbzyVar, zzcgv.zzd.schedule(new zzq(j), ((Integer) zzba.zzc().zzd(zzbjr.zzpa)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbpi zzbpiVar, zzbpk zzbpkVar, zzad zzadVar, zzcly zzclyVar, boolean z, int i, String str, String str2, VersionInfoParcel versionInfoParcel, zzdmj zzdmjVar, zzbzy zzbzyVar) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzp = zzbpiVar;
        this.zze = zzbpkVar;
        this.zzf = str2;
        this.zzg = z;
        this.zzh = str;
        this.zzi = zzadVar;
        this.zzj = i;
        this.zzk = 3;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdmjVar;
        this.zzv = zzbzyVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, zzcly zzclyVar, int i, VersionInfoParcel versionInfoParcel, String str, com.google.android.gms.ads.internal.zzl zzlVar, String str2, String str3, String str4, zzdep zzdepVar, zzbzy zzbzyVar, String str5) {
        this.zza = null;
        this.zzb = null;
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzp = null;
        this.zze = null;
        this.zzg = false;
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzbB)).booleanValue()) {
            this.zzf = null;
            this.zzh = null;
        } else {
            this.zzf = str2;
            this.zzh = str3;
        }
        this.zzi = null;
        this.zzj = i;
        this.zzk = 1;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = str;
        this.zzo = zzlVar;
        this.zzq = str5;
        this.zzr = null;
        this.zzs = str4;
        this.zzt = zzdepVar;
        this.zzu = null;
        this.zzv = zzbzyVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, zzcly zzclyVar, boolean z, int i, VersionInfoParcel versionInfoParcel, zzdmj zzdmjVar, zzbzy zzbzyVar) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = z;
        this.zzh = null;
        this.zzi = zzadVar;
        this.zzj = i;
        this.zzk = 2;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdmjVar;
        this.zzv = zzbzyVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    @SafeParcelable.Constructor
    public AdOverlayInfoParcel(@SafeParcelable.Param(m16325id = 2) zzc zzcVar, @SafeParcelable.Param(m16325id = 3) IBinder iBinder, @SafeParcelable.Param(m16325id = 4) IBinder iBinder2, @SafeParcelable.Param(m16325id = 5) IBinder iBinder3, @SafeParcelable.Param(m16325id = 6) IBinder iBinder4, @SafeParcelable.Param(m16325id = 7) String str, @SafeParcelable.Param(m16325id = 8) boolean z, @SafeParcelable.Param(m16325id = 9) String str2, @SafeParcelable.Param(m16325id = 10) IBinder iBinder5, @SafeParcelable.Param(m16325id = 11) int i, @SafeParcelable.Param(m16325id = 12) int i2, @SafeParcelable.Param(m16325id = 13) String str3, @SafeParcelable.Param(m16325id = 14) VersionInfoParcel versionInfoParcel, @SafeParcelable.Param(m16325id = 16) String str4, @SafeParcelable.Param(m16325id = 17) com.google.android.gms.ads.internal.zzl zzlVar, @SafeParcelable.Param(m16325id = 18) IBinder iBinder6, @SafeParcelable.Param(m16325id = 19) String str5, @SafeParcelable.Param(m16325id = 24) String str6, @SafeParcelable.Param(m16325id = 25) String str7, @SafeParcelable.Param(m16325id = 26) IBinder iBinder7, @SafeParcelable.Param(m16325id = 27) IBinder iBinder8, @SafeParcelable.Param(m16325id = 28) IBinder iBinder9, @SafeParcelable.Param(m16325id = 29) boolean z2, @SafeParcelable.Param(m16325id = 30) long j) {
        this.zza = zzcVar;
        this.zzf = str;
        this.zzg = z;
        this.zzh = str2;
        this.zzj = i;
        this.zzk = i2;
        this.zzl = str3;
        this.zzm = versionInfoParcel;
        this.zzn = str4;
        this.zzo = zzlVar;
        this.zzq = str5;
        this.zzr = str6;
        this.zzs = str7;
        this.zzw = z2;
        this.zzx = j;
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzoY)).booleanValue()) {
            zzp zzpVar = (zzp) zzz.remove(Long.valueOf(j));
            if (zzpVar != null) {
                this.zzb = zzpVar.zza();
                this.zzc = zzpVar.zzb();
                this.zzd = zzpVar.zzc();
                this.zzp = zzpVar.zzd();
                this.zze = zzpVar.zze();
                this.zzt = zzpVar.zzg();
                this.zzu = zzpVar.zzh();
                this.zzv = zzpVar.zzi();
                this.zzi = zzpVar.zzf();
                zzpVar.zzj().cancel(false);
                return;
            }
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.zzb = (com.google.android.gms.ads.internal.client.zza) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder));
        this.zzc = (zzr) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder2));
        this.zzd = (zzcly) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder3));
        this.zzp = (zzbpi) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder6));
        this.zze = (zzbpk) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder4));
        this.zzi = (zzad) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder5));
        this.zzt = (zzdep) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder7));
        this.zzu = (zzdmj) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder8));
        this.zzv = (zzbzy) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder9));
    }

    public AdOverlayInfoParcel(zzc zzcVar, com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, VersionInfoParcel versionInfoParcel, zzcly zzclyVar, zzdmj zzdmjVar, String str) {
        this.zza = zzcVar;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = zzadVar;
        this.zzj = -1;
        this.zzk = 4;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdmjVar;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzr zzrVar, zzcly zzclyVar, int i, VersionInfoParcel versionInfoParcel) {
        this.zzc = zzrVar;
        this.zzd = zzclyVar;
        this.zzj = 1;
        this.zzm = versionInfoParcel;
        this.zza = null;
        this.zzb = null;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzk = 1;
        this.zzl = null;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzcly zzclyVar, VersionInfoParcel versionInfoParcel, String str, String str2, int i, zzbzy zzbzyVar) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzclyVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = 14;
        this.zzk = 5;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = str2;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = zzbzyVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }
}
