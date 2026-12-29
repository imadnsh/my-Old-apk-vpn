package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzcnm extends zzcmj {
    public zzcnm(zzcly zzclyVar, zzbiq zzbiqVar, boolean z, zzemc zzemcVar) {
        super(zzclyVar, zzbiqVar, z, new zzbzj(zzclyVar, zzclyVar.zzK(), new zzbiy(zzclyVar.getContext())), null, zzemcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcmj, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(C5666h.f41169h, view, url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebResourceResponse zzac(WebView webView, String str, Map map) {
        String str2;
        if (!(webView instanceof zzcly)) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcly zzclyVar = (zzcly) webView;
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcerVar.zze(str, map, 1);
        }
        zzgcc.zza();
        zzgch zzgchVar = zzgch.zza;
        if (!"mraid.js".equalsIgnoreCase(Uri.parse(str).getLastPathSegment())) {
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            return zzL(str, map);
        }
        if (zzclyVar.zzP() != null) {
            zzclyVar.zzP().zzN();
        }
        if (zzclyVar.zzN().zzg()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaI);
        } else if (zzclyVar.zzW()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaH);
        } else {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaG);
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        return com.google.android.gms.ads.internal.util.zzs.zzz(zzclyVar.getContext(), zzclyVar.zzs().afmaVersion, str2);
    }
}
