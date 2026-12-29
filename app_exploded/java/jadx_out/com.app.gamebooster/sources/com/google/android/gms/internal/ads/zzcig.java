package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcig {
    private final Context zza;
    private final zzcir zzb;
    private final ViewGroup zzc;
    private final zzeaw zzd;
    private zzcif zze;

    public zzcig(Context context, ViewGroup viewGroup, zzcly zzclyVar, zzeaw zzeawVar) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = viewGroup;
        this.zzb = zzclyVar;
        this.zze = null;
        this.zzd = zzeawVar;
    }

    public final Integer zza() {
        zzcif zzcifVar = this.zze;
        if (zzcifVar != null) {
            return zzcifVar.zzl();
        }
        return null;
    }

    public final void zzb(int i, int i2, int i3, int i4) {
        Preconditions.checkMainThread("The underlay may only be modified from the UI thread.");
        zzcif zzcifVar = this.zze;
        if (zzcifVar != null) {
            zzcifVar.zzn(i, i2, i3, i4);
        }
    }

    public final void zzc(int i, int i2, int i3, int i4, int i5, boolean z, zzciq zzciqVar) {
        if (this.zze != null) {
            return;
        }
        zzcir zzcirVar = this.zzb;
        zzbjy.zza(zzcirVar.zzq().zzc(), zzcirVar.zzi(), "vpr2");
        zzcif zzcifVar = new zzcif(this.zza, zzcirVar, i5, z, zzcirVar.zzq().zzc(), zzciqVar, this.zzd);
        this.zze = zzcifVar;
        this.zzc.addView(zzcifVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zze.zzn(i, i2, i3, i4);
        zzcirVar.zzdo(false);
    }

    public final zzcif zzd() {
        return this.zze;
    }

    public final void zze() {
        Preconditions.checkMainThread("onPause must be called from the UI thread.");
        zzcif zzcifVar = this.zze;
        if (zzcifVar != null) {
            zzcifVar.zzr();
        }
    }

    public final void zzf() {
        Preconditions.checkMainThread("onDestroy must be called from the UI thread.");
        zzcif zzcifVar = this.zze;
        if (zzcifVar != null) {
            zzcifVar.zzE();
            this.zzc.removeView(this.zze);
            this.zze = null;
        }
    }

    public final void zzg(int i) {
        zzcif zzcifVar = this.zze;
        if (zzcifVar != null) {
            zzcifVar.zzm(i);
        }
    }
}
