package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbrl implements zzbqs {
    private final Object zza = new Object();
    private final Map zzb = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zze(String str, String str2) {
        zzeaw zzw = com.google.android.gms.ads.internal.zzt.zzh().zzw();
        if (zzw != null) {
            zzeav zza = zzw.zza();
            zza.zzc("action", str);
            zza.zzc("fn", str2);
            zza.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get(C5126m4.g.f35853e);
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String concat = TextUtils.isEmpty(str4) ? "" : IOUtils.LINE_SEPARATOR_UNIX.concat(String.valueOf(str4));
        synchronized (this.zza) {
            try {
                zzbrk zzbrkVar = (zzbrk) this.zzb.remove(str);
                if (zzbrkVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
                    sb.append("Received result for unexpected method invocation: ");
                    sb.append(str);
                    String sb2 = sb.toString();
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi(sb2);
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + concat.length());
                    sb3.append(str3);
                    sb3.append(concat);
                    zzbrkVar.zzb(sb3.toString());
                    return;
                }
                if (str5 == null) {
                    zzbrkVar.zza(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                        String jSONObject2 = jSONObject.toString(2);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(jSONObject2).length() + 13);
                        sb4.append("Result GMSG: ");
                        sb4.append(jSONObject2);
                        com.google.android.gms.ads.internal.util.zze.zza(sb4.toString());
                    }
                    zzbrkVar.zza(jSONObject);
                } catch (JSONException e) {
                    zzbrkVar.zzb(e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb(String str, zzbrk zzbrkVar) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbrkVar);
        }
    }

    public final ListenableFuture zzc(zzbuc zzbucVar, String str, JSONObject jSONObject) {
        zzcha zzchaVar = new zzcha();
        com.google.android.gms.ads.internal.zzt.zzc();
        String uuid = UUID.randomUUID().toString();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmH)).booleanValue()) {
            zzb(uuid, new zzbri(this, new WeakReference(zzchaVar), str));
        } else {
            zzb(uuid, new zzbrj(this, zzchaVar));
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", uuid);
            jSONObject2.put("args", jSONObject);
            zzbucVar.zzb(str, jSONObject2);
            return zzchaVar;
        } catch (Exception e) {
            boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmI)).booleanValue();
            if (booleanValue) {
                synchronized (this.zza) {
                    this.zzb.remove(uuid);
                }
            }
            zze(true != booleanValue ? "rl_exception" : "rl_exception_cleanup", str);
            zzchaVar.zzd(e);
            return zzchaVar;
        }
    }
}
