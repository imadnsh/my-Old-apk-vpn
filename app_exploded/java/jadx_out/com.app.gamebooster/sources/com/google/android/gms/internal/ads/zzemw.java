package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzemw {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zzflq zzc;
    private final zzcly zzd;
    private final zzeaw zze;
    private zzfwu zzf;

    public zzemw(Context context, VersionInfoParcel versionInfoParcel, zzflq zzflqVar, zzcly zzclyVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zzflqVar;
        this.zzd = zzclyVar;
        this.zze = zzeawVar;
    }

    public final synchronized boolean zza(boolean z) {
        zzcly zzclyVar;
        zzflq zzflqVar = this.zzc;
        if (zzflqVar.zzT) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && (zzclyVar = this.zzd) != null) {
                    if (this.zzf != null) {
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid javascript session service already started for ad.");
                        return false;
                    }
                    if (!com.google.android.gms.ads.internal.zzt.zzu().zza(this.zza)) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to initialize omid.");
                        return false;
                    }
                    if (zzflqVar.zzV.zzb()) {
                        zzfwu zzh = com.google.android.gms.ads.internal.zzt.zzu().zzh(this.zzb, zzclyVar.zzD(), true);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgB)).booleanValue()) {
                            zzeaw zzeawVar = this.zze;
                            String str = zzh != null ? "1" : "0";
                            zzeav zza = zzeawVar.zza();
                            zza.zzc("omid_js_session_success", str);
                            zza.zzd();
                        }
                        if (zzh == null) {
                            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to create javascript session service.");
                            return false;
                        }
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Created omid javascript session service.");
                        this.zzf = zzh;
                        zzclyVar.zzal(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized boolean zzb() {
        return this.zzf != null;
    }

    public final synchronized void zzc() {
        zzcly zzclyVar;
        try {
            zzfwu zzfwuVar = this.zzf;
            if (zzfwuVar == null || (zzclyVar = this.zzd) == null) {
                return;
            }
            Iterator it = zzclyVar.zzF().iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.zzt.zzu().zzj(zzfwuVar, (View) it.next());
            }
            zzclyVar.zze("onSdkLoaded", zzgze.zza());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzd() {
        zzcly zzclyVar;
        if (this.zzf == null || (zzclyVar = this.zzd) == null) {
            return;
        }
        zzclyVar.zze("onSdkImpression", zzgze.zza());
    }

    public final synchronized void zze(zzfwt zzfwtVar) {
        zzcly zzclyVar;
        zzfwu zzfwuVar = this.zzf;
        if (zzfwuVar == null || (zzclyVar = this.zzd) == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzi(zzfwuVar, zzfwtVar);
        this.zzf = null;
        zzclyVar.zzal(null);
    }

    public final synchronized void zzf(View view) {
        zzfwu zzfwuVar = this.zzf;
        if (zzfwuVar != null) {
            com.google.android.gms.ads.internal.zzt.zzu().zzj(zzfwuVar, view);
        }
    }
}
