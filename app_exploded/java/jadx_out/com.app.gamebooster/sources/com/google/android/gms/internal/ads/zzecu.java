package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzecu implements zzecf {
    private final long zza;
    private final zzecj zzb;
    private final zzflh zzc;

    public zzecu(long j, Context context, zzecj zzecjVar, zzcoo zzcooVar, String str) {
        this.zza = j;
        this.zzb = zzecjVar;
        zzflj zzq = zzcooVar.zzq();
        zzq.zzc(context);
        zzq.zzb(str);
        this.zzc = zzq.zza().zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zza(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            this.zzc.zzb(zzmVar, new zzecs(this));
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzb() {
        try {
            zzflh zzflhVar = this.zzc;
            zzflhVar.zzd(new zzect(this));
            zzflhVar.zza(ObjectWrapper.wrap(null));
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzc() {
    }

    public final /* synthetic */ long zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzecj zze() {
        return this.zzb;
    }
}
