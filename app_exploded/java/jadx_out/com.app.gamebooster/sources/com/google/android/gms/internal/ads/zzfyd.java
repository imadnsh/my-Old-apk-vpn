package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import p000.Mr2;
import p000.Or2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfyd {
    private final WebView zza;
    private final zzfye zzb;

    public zzfyd(WebView webView, zzfye zzfyeVar) {
        zzfyx.zzb(webView, "WebView is null");
        this.zza = webView;
        this.zzb = zzfyeVar;
    }

    public final void zza() {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER")) {
                this.zzb.zze();
                return;
            }
            try {
                zzb();
                Mr2.m4831a(this.zza, this.zzb.zzg(), new HashSet(Arrays.asList("*")), new zzfyc(this));
            } catch (Exception e) {
                zzfyu.zza("Error adding WebView listener", e);
                this.zzb.zze();
            }
        } catch (NoClassDefFoundError unused) {
            this.zzb.zze();
        }
    }

    public final void zzb() {
        Mr2.m4834d(this.zza, this.zzb.zzg());
    }

    public final /* synthetic */ void zzc(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.zzb.zzf(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
        } catch (JSONException e) {
            zzfyu.zza("Error parsing JS message", e);
        }
    }
}
