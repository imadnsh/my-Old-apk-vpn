package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzdpa implements zzdfq, com.google.android.gms.ads.internal.overlay.zzr, zzdew {
    zzemy zza;
    private final Context zzb;
    private final zzcly zzc;
    private final zzflq zzd;
    private final VersionInfoParcel zze;
    private final zzemw zzf;

    public zzdpa(Context context, zzcly zzclyVar, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzemw zzemwVar) {
        this.zzb = context;
        this.zzc = zzclyVar;
        this.zzd = zzflqVar;
        this.zze = versionInfoParcel;
        this.zzf = zzemwVar;
    }

    private final boolean zzl() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && this.zzf.zzb();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdA() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdW() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdX(int i) {
        this.zza = null;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcly zzclyVar;
        if (zzl()) {
            this.zzf.zzd();
        } else {
            if (this.zza == null || (zzclyVar = this.zzc) == null) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgD)).booleanValue()) {
                zzclyVar.zze("onSdkImpression", new C1969bi(0));
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdw() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdx() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdy() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdz() {
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzcly zzclyVar;
        zzemv zzemvVar;
        zzemu zzemuVar;
        zzflq zzflqVar = this.zzd;
        if (!zzflqVar.zzT || (zzclyVar = this.zzc) == null) {
            return;
        }
        if (com.google.android.gms.ads.internal.zzt.zzu().zza(this.zzb)) {
            if (zzl()) {
                this.zzf.zzc();
                return;
            }
            VersionInfoParcel versionInfoParcel = this.zze;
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
                zzemvVar = zzflqVar.zzY == 2 ? zzemv.UNSPECIFIED : zzemv.BEGIN_TO_RENDER;
                zzemuVar = zzemu.HTML_DISPLAY;
            }
            zzemu zzemuVar2 = zzemuVar;
            zzemv zzemvVar2 = zzemvVar;
            com.google.android.gms.ads.internal.zzt.zzu();
            zzemy zzm = zzems.zzm(sb2, zzclyVar.zzD(), "", "javascript", zza, "Google", zzemvVar2, zzemuVar2, zzflqVar.zzal);
            this.zza = zzm;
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
                zzclyVar.zzak(this.zza);
                com.google.android.gms.ads.internal.zzt.zzu().zzd(zza2);
                zzclyVar.zze("onSdkLoaded", new C1969bi(0));
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzh() {
        zzcly zzclyVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgD)).booleanValue() || (zzclyVar = this.zzc) == null) {
            return;
        }
        if (this.zza != null || zzl()) {
            if (this.zza != null) {
                zzclyVar.zze("onSdkImpression", new C1969bi(0));
            } else {
                this.zzf.zzd();
            }
        }
    }
}
