package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbvg;
import com.google.android.gms.internal.ads.zzbvj;
import com.google.android.gms.internal.ads.zzbvm;
import com.google.android.gms.internal.ads.zzcgc;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcgy;
import com.google.android.gms.internal.ads.zzeav;
import com.google.android.gms.internal.ads.zzeaw;
import com.google.android.gms.internal.ads.zzfrj;
import com.google.android.gms.internal.ads.zzfrw;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzheh;
import com.google.android.gms.internal.ads.zzher;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzf {
    private Context zza;
    private long zzb = 0;

    public static final /* synthetic */ ListenableFuture zzd(Long l, zzeaw zzeawVar, zzfrj zzfrjVar, zzfrw zzfrwVar, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (optBoolean) {
            zzt.zzh().zzp().zzh(jSONObject.getString("appSettingsJson"));
            if (l != null) {
                zzf(zzeawVar, "cld_s", zzt.zzk().elapsedRealtime() - l.longValue());
            }
        }
        String optString = jSONObject.optString("errorReason", "");
        if (!TextUtils.isEmpty(optString)) {
            zzfrjVar.zzk(optString);
        }
        zzfrjVar.zzd(optBoolean);
        zzfrwVar.zzb(zzfrjVar.zzm());
        return zzheh.zza(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzeaw zzeawVar, String str, long j) {
        if (zzeawVar != null) {
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzoA)).booleanValue()) {
                zzeav zza = zzeawVar.zza();
                zza.zzc("action", "lat_init");
                zza.zzc(str, Long.toString(j));
                zza.zzd();
            }
        }
    }

    public final void zza(Context context, VersionInfoParcel versionInfoParcel, String str, Runnable runnable, zzfrw zzfrwVar, zzeaw zzeawVar, Long l, boolean z) {
        zzc(context, versionInfoParcel, true, null, str, null, runnable, zzfrwVar, zzeawVar, l, z);
    }

    public final void zzb(Context context, VersionInfoParcel versionInfoParcel, String str, zzcgc zzcgcVar, zzfrw zzfrwVar, boolean z) {
        zzc(context, versionInfoParcel, false, zzcgcVar, zzcgcVar != null ? zzcgcVar.zze() : null, str, null, zzfrwVar, null, null, z);
    }

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, boolean z, zzcgc zzcgcVar, String str, String str2, Runnable runnable, final zzfrw zzfrwVar, final zzeaw zzeawVar, final Long l, boolean z2) {
        zzfrj zzfrjVar;
        Exception exc;
        PackageInfo packageInfo;
        if (zzt.zzk().elapsedRealtime() - this.zzb < C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzt.zzk().elapsedRealtime();
        if (zzcgcVar != null && !TextUtils.isEmpty(zzcgcVar.zzd())) {
            if (zzt.zzk().currentTimeMillis() - zzcgcVar.zzb() <= ((Long) zzba.zzc().zzd(zzbjr.zzfq)).longValue() && zzcgcVar.zzc()) {
                return;
            }
        }
        if (context == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.zza = applicationContext;
        final zzfrj zzn = zzfrj.zzn(context, 4);
        zzn.zza();
        zzbvm zzb = zzt.zzr().zzb(this.zza, versionInfoParcel, zzfrwVar);
        zzbvg zzbvgVar = zzbvj.zza;
        zzbvc zza = zzb.zza("google.afma.config.fetchAppSettings", zzbvgVar, zzbvgVar);
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z);
                jSONObject.put("pn", context.getPackageName());
                zzbji zzbjiVar = zzbjr.zza;
                jSONObject.put("experiment_ids", TextUtils.join(",", zzba.zzb().zze()));
                jSONObject.put("js", versionInfoParcel.afmaVersion);
                if (((Boolean) zzba.zzc().zzd(zzbjr.zzli)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z2);
                }
                try {
                    ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                    if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                        jSONObject.put("version", packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
                }
                ListenableFuture zzb2 = zza.zzb(jSONObject);
                try {
                    zzhdo zzhdoVar = new zzhdo(this) { // from class: com.google.android.gms.ads.internal.zzd
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ ListenableFuture zza(Object obj) {
                            return zzf.zzd(l, zzeawVar, zzn, zzfrwVar, (JSONObject) obj);
                        }
                    };
                    zzfrjVar = zzn;
                    try {
                        zzher zzherVar = zzcgv.zzh;
                        ListenableFuture zzj = zzheh.zzj(zzb2, zzhdoVar, zzherVar);
                        if (runnable != null) {
                            zzb2.addListener(runnable, zzherVar);
                        }
                        if (l != null) {
                            zzb2.addListener(new Runnable(this) { // from class: com.google.android.gms.ads.internal.zze
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzf.zzf(zzeawVar, "cld_r", zzt.zzk().elapsedRealtime() - l.longValue());
                                }
                            }, zzherVar);
                        }
                        if (((Boolean) zzba.zzc().zzd(zzbjr.zziT)).booleanValue()) {
                            zzcgy.zzb(zzj, "ConfigLoader.maybeFetchNewAppSettings");
                        } else {
                            zzcgy.zza(zzj, "ConfigLoader.maybeFetchNewAppSettings", zzherVar);
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error requesting application settings", exc);
                        zzfrjVar.zzj(exc);
                        zzfrjVar.zzd(false);
                        zzfrwVar.zzb(zzfrjVar.zzm());
                    }
                } catch (Exception e2) {
                    e = e2;
                    zzfrjVar = zzn;
                }
            } catch (Exception e3) {
                exc = e3;
                zzfrjVar = zzn;
                int i42 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error requesting application settings", exc);
                zzfrjVar.zzj(exc);
                zzfrjVar.zzd(false);
                zzfrwVar.zzb(zzfrjVar.zzm());
            }
        } catch (Exception e4) {
            e = e4;
            zzfrjVar = zzn;
        }
    }
}
