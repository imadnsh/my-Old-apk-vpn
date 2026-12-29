package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzehd {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzcoo zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfmj zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfrt zzi;
    private final zzear zzj;
    private final zzftx zzk;
    private final zzdhg zzl;
    private final Object zzm = new Object();
    private String zzn;
    private List zzo;
    private Bundle zzp;
    private final zzccp zzq;

    public zzehd(zzcoo zzcooVar, Context context, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar, Executor executor, String str, zzfrt zzfrtVar, zzear zzearVar, zzccp zzccpVar, zzejy zzejyVar, ScheduledExecutorService scheduledExecutorService, zzftx zzftxVar, zzdhg zzdhgVar) {
        this.zzb = zzcooVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfmjVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfrtVar;
        zzcooVar.zzB();
        this.zzj = zzearVar;
        this.zzq = zzccpVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzftxVar;
        this.zzl = zzdhgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.common.util.concurrent.ListenableFuture zzg(java.lang.String r18, final java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzehd.zzg(java.lang.String, java.lang.String):com.google.common.util.concurrent.ListenableFuture");
    }

    private final void zzh(zzeaf zzeafVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziu)).booleanValue()) {
            MA2.m4665n(zzeafVar.zza(), this.zzj);
        }
    }

    private final String zzi(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String concat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
            return str;
        }
    }

    private static final String zzj(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0224, code lost:
    
        if (r5.zze(r1, r2, r4) == false) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e2 A[Catch: all -> 0x00d8, TryCatch #3 {all -> 0x00d8, blocks: (B:22:0x0074, B:24:0x0092, B:27:0x009a, B:29:0x00a7, B:31:0x00c1, B:32:0x00f1, B:34:0x00fd, B:36:0x0105, B:37:0x010b, B:41:0x0114, B:44:0x014c, B:47:0x0128, B:50:0x0137, B:52:0x0151, B:55:0x00db, B:57:0x0165, B:60:0x0182, B:64:0x018a, B:66:0x01ac, B:68:0x01c1, B:70:0x01e2, B:71:0x01f7, B:74:0x020b, B:76:0x0211, B:77:0x021e, B:79:0x0220, B:81:0x0229, B:86:0x0226, B:87:0x01ec, B:88:0x01d4, B:91:0x0198, B:94:0x0172, B:95:0x0177), top: B:21:0x0074, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0211 A[Catch: all -> 0x00d8, TryCatch #3 {all -> 0x00d8, blocks: (B:22:0x0074, B:24:0x0092, B:27:0x009a, B:29:0x00a7, B:31:0x00c1, B:32:0x00f1, B:34:0x00fd, B:36:0x0105, B:37:0x010b, B:41:0x0114, B:44:0x014c, B:47:0x0128, B:50:0x0137, B:52:0x0151, B:55:0x00db, B:57:0x0165, B:60:0x0182, B:64:0x018a, B:66:0x01ac, B:68:0x01c1, B:70:0x01e2, B:71:0x01f7, B:74:0x020b, B:76:0x0211, B:77:0x021e, B:79:0x0220, B:81:0x0229, B:86:0x0226, B:87:0x01ec, B:88:0x01d4, B:91:0x0198, B:94:0x0172, B:95:0x0177), top: B:21:0x0074, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0220 A[Catch: all -> 0x00d8, TryCatch #3 {all -> 0x00d8, blocks: (B:22:0x0074, B:24:0x0092, B:27:0x009a, B:29:0x00a7, B:31:0x00c1, B:32:0x00f1, B:34:0x00fd, B:36:0x0105, B:37:0x010b, B:41:0x0114, B:44:0x014c, B:47:0x0128, B:50:0x0137, B:52:0x0151, B:55:0x00db, B:57:0x0165, B:60:0x0182, B:64:0x018a, B:66:0x01ac, B:68:0x01c1, B:70:0x01e2, B:71:0x01f7, B:74:0x020b, B:76:0x0211, B:77:0x021e, B:79:0x0220, B:81:0x0229, B:86:0x0226, B:87:0x01ec, B:88:0x01d4, B:91:0x0198, B:94:0x0172, B:95:0x0177), top: B:21:0x0074, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ec A[Catch: all -> 0x00d8, TryCatch #3 {all -> 0x00d8, blocks: (B:22:0x0074, B:24:0x0092, B:27:0x009a, B:29:0x00a7, B:31:0x00c1, B:32:0x00f1, B:34:0x00fd, B:36:0x0105, B:37:0x010b, B:41:0x0114, B:44:0x014c, B:47:0x0128, B:50:0x0137, B:52:0x0151, B:55:0x00db, B:57:0x0165, B:60:0x0182, B:64:0x018a, B:66:0x01ac, B:68:0x01c1, B:70:0x01e2, B:71:0x01f7, B:74:0x020b, B:76:0x0211, B:77:0x021e, B:79:0x0220, B:81:0x0229, B:86:0x0226, B:87:0x01ec, B:88:0x01d4, B:91:0x0198, B:94:0x0172, B:95:0x0177), top: B:21:0x0074, inners: #0, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.util.concurrent.ListenableFuture zza() {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzehd.zza():com.google.common.util.concurrent.ListenableFuture");
    }

    public final /* synthetic */ ListenableFuture zzb(zzbvc zzbvcVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.SCAR_PRELOADER_PROCESSING_DONE.zza(), this.zzj);
        }
        return zzbvcVar.zzb(jSONObject);
    }

    public final /* synthetic */ ListenableFuture zzc(JSONObject jSONObject) {
        zzfly zzflyVar = new zzfly(this.zze);
        String jSONObject2 = jSONObject.toString();
        return zzheh.zza(new zzfmb(zzflyVar, zzfma.zza(new StringReader(jSONObject2), this.zzp)));
    }

    public final /* synthetic */ String zzd(zzejv zzejvVar) {
        zzh(zzeaf.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i = 0;
        int i2 = -1;
        while (true) {
            try {
                if (i >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzit)).intValue()) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 40);
                    sb.append("Received HTTP error code from ad server:");
                    sb.append(i2);
                    throw new zzeqs(1, sb.toString());
                }
                zzejw zza2 = new zzejx(this.zzc, this.zzd.afmaVersion, this.zzq, Binder.getCallingUid(), null).zza(zzejvVar);
                int i3 = zza2.zza;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziu)).booleanValue()) {
                    this.zzj.zzd("fr", String.valueOf(i));
                }
                if (i3 == 200) {
                    zzh(zzeaf.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return zza2.zzc;
                }
                i++;
                i2 = i3;
            } catch (Exception e) {
                throw new zzeqs(1, e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
            }
        }
    }

    public final /* synthetic */ ListenableFuture zze(List list, Exception exc) {
        zzeqs zzeqsVar;
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzeqsVar = new zzeqs(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzeqs) {
            zzeqsVar = (zzeqs) exc;
        } else {
            zzeqsVar = new zzeqs(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = zzeqsVar.getMessage() == null ? "" : zzeqsVar.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List zzg = zzgwo.zza(zzgvn.zzd(':')).zzg(message);
                    if (zzg.size() == 2) {
                        message = (String) zzg.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzftt.zzc(zzftt.zzc((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            this.zzk.zza(arrayList, null);
        }
        return zzheh.zzc(zzeqsVar);
    }

    public final /* synthetic */ zzdhg zzf() {
        return this.zzl;
    }
}
