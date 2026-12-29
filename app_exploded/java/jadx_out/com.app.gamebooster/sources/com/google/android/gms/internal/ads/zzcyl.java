package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcyl implements zzdfq, zzdew {
    private final Context zza;
    private final zzcly zzb;
    private final zzflq zzc;
    private final VersionInfoParcel zzd;
    private zzemy zze;
    private boolean zzf;
    private final zzemw zzg;

    public zzcyl(Context context, zzcly zzclyVar, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzemw zzemwVar) {
        this.zza = context;
        this.zzb = zzclyVar;
        this.zzc = zzflqVar;
        this.zzd = versionInfoParcel;
        this.zzg = zzemwVar;
    }

    private final synchronized void zza() {
        zzcly zzclyVar;
        zzemv zzemvVar;
        zzemu zzemuVar;
        try {
            zzflq zzflqVar = this.zzc;
            if (zzflqVar.zzT && (zzclyVar = this.zzb) != null) {
                if (com.google.android.gms.ads.internal.zzt.zzu().zza(this.zza)) {
                    VersionInfoParcel versionInfoParcel = this.zzd;
                    int i = versionInfoParcel.buddyApkVersion;
                    int i2 = versionInfoParcel.clientJarVersion;
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
                    sb.append(i);
                    sb.append(".");
                    sb.append(i2);
                    String sb2 = sb.toString();
                    zzfmm zzfmmVar = zzflqVar.zzV;
                    String zza = zzfmmVar.zza();
                    if (zzfmmVar.zzc() == 1) {
                        zzemuVar = zzemu.VIDEO;
                        zzemvVar = zzemv.DEFINED_BY_JAVASCRIPT;
                    } else {
                        int i3 = zzflqVar.zze;
                        zzemu zzemuVar2 = zzemu.HTML_DISPLAY;
                        zzemvVar = i3 == 1 ? zzemv.ONE_PIXEL : zzemv.BEGIN_TO_RENDER;
                        zzemuVar = zzemuVar2;
                    }
                    com.google.android.gms.ads.internal.zzt.zzu();
                    zzemy zzm = zzems.zzm(sb2, zzclyVar.zzD(), "", "javascript", zza, "Google", zzemvVar, zzemuVar, zzflqVar.zzal);
                    this.zze = zzm;
                    if (zzm != null) {
                        zzfwg zza2 = zzm.zza();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgz)).booleanValue()) {
                            com.google.android.gms.ads.internal.zzt.zzu().zzg(zza2, zzclyVar.zzD());
                            Iterator it = zzclyVar.zzF().iterator();
                            while (it.hasNext()) {
                                com.google.android.gms.ads.internal.zzt.zzu().zzf(zza2, (View) it.next());
                            }
                        } else {
                            com.google.android.gms.ads.internal.zzt.zzu().zzg(zza2, zzclyVar.zzE());
                        }
                        zzclyVar.zzak(this.zze);
                        com.google.android.gms.ads.internal.zzt.zzu().zzd(zza2);
                        this.zzf = true;
                        zzclyVar.zze("onSdkLoaded", new C1969bi(0));
                    }
                }
            }
        } finally {
        }
    }

    private final boolean zzb() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final synchronized void zzds() {
        zzcly zzclyVar;
        if (zzb()) {
            this.zzg.zzd();
            return;
        }
        if (!this.zzf) {
            zza();
        }
        if (!this.zzc.zzT || this.zze == null || (zzclyVar = this.zzb) == null) {
            return;
        }
        zzclyVar.zze("onSdkImpression", new C1969bi(0));
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final synchronized void zzg() {
        if (zzb()) {
            this.zzg.zzc();
        } else {
            if (this.zzf) {
                return;
            }
            zza();
        }
    }
}
