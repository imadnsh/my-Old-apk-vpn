package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zzfyk {
    private final String zza;
    private zzfzp zzb;
    private long zzc;
    private int zzd;

    public zzfyk(String str) {
        zzp();
        this.zza = str;
        this.zzb = new zzfzp(null);
    }

    public void zza() {
    }

    public void zzb() {
        this.zzb.clear();
    }

    public final void zzc(WebView webView) {
        this.zzb = new zzfzp(webView);
    }

    public final WebView zzd() {
        return (WebView) this.zzb.get();
    }

    public final boolean zze() {
        return this.zzb.get() != null;
    }

    public final void zzf(boolean z) {
        if (zze()) {
            zzfxy.zza().zzf(zzd(), this.zza, true != z ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzg(boolean z) {
        if (zze()) {
            zzfxy.zza().zzg(zzd(), this.zza, true != z ? "unlocked" : "locked");
        }
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfxy.zza().zze(zzd(), this.zza, str);
        }
    }

    public final void zzi(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfxy.zza().zze(zzd(), this.zza, str);
    }

    public final void zzj(zzfwh zzfwhVar) {
        zzfxy.zza().zzb(zzd(), this.zza, zzfwhVar.zzb());
    }

    public void zzk(zzfwk zzfwkVar, zzfwi zzfwiVar) {
        zzl(zzfwkVar, zzfwiVar, null);
    }

    public final void zzl(zzfwk zzfwkVar, zzfwi zzfwiVar, JSONObject jSONObject) {
        String zzh = zzfwkVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfyt.zzc(jSONObject2, "environment", PangleCreativeInfo.f40277a);
        zzfyt.zzc(jSONObject2, "adSessionType", zzfwiVar.zzi());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        zzfyt.zzc(jSONObject3, "deviceType", GD0.m2530l(str, "; ", new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length()), str2));
        zzfyt.zzc(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfyt.zzc(jSONObject3, C4933c7.f34616F, C5126m4.f35738d);
        zzfyt.zzc(jSONObject2, "deviceInfo", jSONObject3);
        zzfyt.zzc(jSONObject2, "deviceCategory", zzfyq.zzb().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfyt.zzc(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfyt.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, zzfwiVar.zzc().zzb());
        zzfyt.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, zzfwiVar.zzc().zzc());
        zzfyt.zzc(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfyt.zzc(jSONObject5, "libraryVersion", "1.6.9-google_20260729");
        zzfyt.zzc(jSONObject5, RemoteConfigConstants.RequestFieldKey.APP_ID, zzfxw.zza().zzb().getApplicationContext().getPackageName());
        zzfyt.zzc(jSONObject2, PangleCreativeInfo.f40277a, jSONObject5);
        if (zzfwiVar.zzg() != null) {
            zzfyt.zzc(jSONObject2, "contentUrl", zzfwiVar.zzg());
        }
        if (zzfwiVar.zzh() != null) {
            zzfyt.zzc(jSONObject2, "customReferenceData", zzfwiVar.zzh());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfwiVar.zzd().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfxy.zza().zzc(zzd(), zzh, jSONObject2, jSONObject6, jSONObject);
    }

    public final void zzm() {
        zzfxy.zza().zzd(zzd(), this.zza);
    }

    public final void zzn(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfyt.zzc(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfxy.zza().zzi(zzd(), jSONObject);
    }

    public final void zzo(float f) {
        zzfxy.zza().zzh(zzd(), this.zza, f);
    }

    public final void zzp() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }
}
