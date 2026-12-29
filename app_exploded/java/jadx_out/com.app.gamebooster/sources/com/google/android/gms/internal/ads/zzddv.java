package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import org.json.JSONException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddv extends com.google.android.gms.ads.internal.client.zzdw {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;
    private final zzeni zzh;
    private final Bundle zzi;
    private final double zzj;
    private final int zzk;

    public zzddv(zzflq zzflqVar, String str, zzeni zzeniVar, zzflt zzfltVar, String str2) {
        String str3 = null;
        this.zzb = zzflqVar == null ? null : zzflqVar.zzab;
        this.zzc = str2;
        this.zzd = zzfltVar == null ? null : zzfltVar.zzb;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzflqVar != null) {
            try {
                str3 = zzflqVar.zzv.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = str3 != null ? str3 : str;
        this.zze = zzeniVar.zzh();
        this.zzh = zzeniVar;
        this.zzj = zzflqVar == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : zzflqVar.zzaz;
        this.zzk = zzflqVar == null ? 2 : zzflqVar.zzaL;
        this.zzf = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() / 1000;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzw)).booleanValue()) {
            Bundle bundle = new Bundle();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhX)).booleanValue() && zzfltVar != null) {
                bundle.putAll(zzfltVar.zzk);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhY)).booleanValue() && zzflqVar != null) {
                bundle.putAll(zzflqVar.zzaH);
            }
            this.zzi = bundle;
        } else {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhX)).booleanValue() || zzfltVar == null) {
                this.zzi = new Bundle();
            } else {
                this.zzi = zzfltVar.zzk;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhY)).booleanValue() && zzflqVar != null) {
                Bundle bundle2 = zzflqVar.zzaH;
                Bundle bundle3 = this.zzi;
                if (bundle3 != null) {
                    bundle3.putAll(bundle2);
                }
            }
        }
        this.zzg = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkT)).booleanValue() || zzfltVar == null || TextUtils.isEmpty(zzfltVar.zzi)) ? "" : zzfltVar.zzi;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final String zze() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final String zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final List zzg() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final com.google.android.gms.ads.internal.client.zzv zzh() {
        zzeni zzeniVar = this.zzh;
        if (zzeniVar != null) {
            return zzeniVar.zzg();
        }
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final Bundle zzi() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final String zzj() {
        return this.zzc;
    }

    public final double zzk() {
        return this.zzj;
    }

    public final int zzl() {
        return this.zzk;
    }
}
