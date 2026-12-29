package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import org.json.JSONObject;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzdda implements zzdfq, zzdex, zzdew {
    zzcbe zza;
    zzcbe zzb;
    private final Context zzc;
    private final zzflq zzd;
    private final zzcly zze;
    private final Clock zzf;
    private final zzeaw zzg;
    private final String zzh;
    private final zzdct zzi;

    public zzdda(Context context, zzflq zzflqVar, zzcly zzclyVar, zzcak zzcakVar, zzfmb zzfmbVar, Clock clock, zzeaw zzeawVar, zzdct zzdctVar) {
        this.zzc = context;
        this.zzd = zzflqVar;
        this.zze = zzclyVar;
        this.zzf = clock;
        this.zzg = zzeawVar;
        this.zzi = zzdctVar;
        this.zzh = zzfmbVar.zzb.zzb.zzb;
    }

    private final void zze(boolean z, boolean z2) {
        zzcly zzclyVar;
        Activity zzj;
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null) {
            return;
        }
        if (z) {
            String str = zzcalVar.zze;
            if (!TextUtils.isEmpty(str)) {
                Bundle m4658g = MA2.m4658g("targetPackage", str);
                m4658g.putString(Constants.REFERRER, zzcalVar.zzg);
                m4658g.putBundle("extra_query_params", zzcalVar.zzh);
                if (z2 && (zzclyVar = this.zze) != null && (zzj = zzclyVar.zzj()) != null && zzj.getWindow() != null && zzj.getWindow().getDecorView() != null) {
                    m4658g.putBinder("window_token", zzj.getWindow().getDecorView().getWindowToken());
                }
                zzf(m4658g, "ppfla");
                return;
            }
        }
        zzf(null, "ppwla");
    }

    private final void zzf(Bundle bundle, String str) {
        try {
            zzdcz zzdczVar = new zzdcz(this, str, this.zzf.elapsedRealtime());
            ArrayList arrayList = new ArrayList();
            if (bundle != null) {
                arrayList.add(bundle);
            }
            this.zzi.zza(this.zzc, arrayList, zzdczVar);
        } catch (Throwable th) {
            zzi(th, "invokeHsdpPrewarmOrPrefetch");
        }
    }

    private final void zzi(Throwable th, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoS)).booleanValue()) {
            if (this.zzb == null) {
                this.zzb = zzcbc.zzc(this.zzc);
            }
            this.zzb.zzh(th, "HsdpServiceUnsampled.".concat(str));
        } else {
            if (this.zza == null) {
                this.zza = zzcbc.zza(this.zzc);
            }
            this.zza.zzh(th, "HsdpService.".concat(str));
        }
    }

    private final boolean zzj() {
        zzcal zzcalVar;
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoN)).booleanValue() && (zzcalVar = this.zzd.zzad) != null && zzcalVar.zzd;
    }

    private final boolean zzk(int i) {
        zzcal zzcalVar = this.zzd.zzad;
        return (zzcalVar == null || (i & zzcalVar.zzf) == 0) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zza(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzb(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzc(Context context) {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzj()) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoQ)).booleanValue()) {
            String str = zzcalVar.zze;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                this.zzi.zzb(this.zzc, str);
            } catch (Throwable th) {
                zzi(th, "invokeEndSession");
            }
        }
    }

    public final /* synthetic */ void zzd(String str, long j, String str2, Bundle bundle) {
        String jSONObject = bundle != null ? new com.google.android.gms.ads.internal.util.client.zzf().zzn(bundle, new JSONObject()).toString() : null;
        zzeaw zzeawVar = this.zzg;
        long elapsedRealtime = this.zzf.elapsedRealtime() - j;
        String str3 = this.zzh;
        String encodeToString = jSONObject != null ? Base64.encodeToString(jSONObject.getBytes(), 1) : null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            zzeav zza = zzeawVar.zza();
            zza.zzc("action", str);
            zza.zzc("ppwpfl", String.valueOf(elapsedRealtime));
            zza.zzc("ppwpfst", str2);
            if (str3 != null) {
                zza.zzc("gqi", str3);
            }
            if (encodeToString != null) {
                zza.zzc("ppwpferr", encodeToString);
            }
            zza.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzcalVar.zza) {
            return;
        }
        if (zzj()) {
            if (zzk(4)) {
                zze(zzk(8), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoT)).booleanValue());
                return;
            }
            return;
        }
        if (zzk(256)) {
            ArrayList arrayList = new ArrayList();
            if (zzk(512)) {
                String str = zzcalVar.zzb;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                arrayList.add(str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzcalVar.zza) {
            return;
        }
        if (zzj()) {
            if (zzk(1)) {
                zze(zzk(2), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoU)).booleanValue());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = zzcalVar.zzb;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }
}
