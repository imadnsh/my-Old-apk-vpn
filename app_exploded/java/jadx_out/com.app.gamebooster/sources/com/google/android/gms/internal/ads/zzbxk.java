package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzbxk extends zzbwl {
    private final Adapter zza;
    private final zzcde zzb;

    public zzbxk(Adapter adapter, zzcde zzcdeVar) {
        this.zza = adapter;
        this.zzb = zzcdeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zze() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzl(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzf() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzj(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzg(int i) throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzm(ObjectWrapper.wrap(this.zza), i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzh() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzi() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzh(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzj() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzg(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzk() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzl(String str, String str2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzm(zzbnx zzbnxVar, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzn() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzo() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzi(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzp(zzcdf zzcdfVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzq() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzr(zzcdj zzcdjVar) throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzk(ObjectWrapper.wrap(this.zza), new zzcdf(zzcdjVar.zze(), zzcdjVar.zzf()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzs(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzt() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzo(ObjectWrapper.wrap(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzu() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzv(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzw(int i, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzx(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzy(com.google.android.gms.ads.internal.client.zze zzeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzz() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzp(ObjectWrapper.wrap(this.zza));
        }
    }
}
